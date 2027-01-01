//> using scala 3.5.2
//> using jvm 21
//> using dep com.lihaoyi::upickle:4.0.2

import java.net.URI
import java.net.http.{HttpClient, HttpRequest, HttpResponse}
import java.nio.file.{Files, Path}
import java.time.{Duration, LocalDate, ZoneOffset}
import scala.jdk.CollectionConverters.*
import scala.util.Using

/** Reads profile.conf. Each line is `key = value`. A line that starts with # is a comment. */
final class Conf(values: Map[String, String]):
  def text(key: String): Option[String]  = values.get(key).filter(_.nonEmpty)
  def int(key: String, default: Int): Int = text(key).flatMap(_.toIntOption).getOrElse(default)
  def list(key: String): Seq[String] =
    text(key).toSeq.flatMap(_.split(",")).map(_.trim).filter(_.nonEmpty)

object Conf:
  def load(path: Path): Conf =
    val lines = if Files.exists(path) then Files.readAllLines(path).asScala.toSeq.map(_.trim) else Seq.empty
    Conf(lines
      .filter(l => !l.startsWith("#") && l.contains("="))
      .map { l => val (k, v) = l.splitAt(l.indexOf('=')); k.trim -> v.drop(1).trim }
      .toMap)

final case class Repo(
    name: String,
    url: String,
    description: Option[String],
    language: Option[String],
    stars: Int,
    created: LocalDate,
    pushed: LocalDate
)

/** Small client for the public GitHub REST API. */
final class GitHub(user: String):
  private val base   = sys.env.getOrElse("GITHUB_API_URL", "https://api.github.com")
  private val token  = sys.env.get("GITHUB_TOKEN").filter(_.nonEmpty)
  private val client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build()

  /** Tries a request three times. If all attempts fail, the run stops and no file changes. */
  def get(path: String, attempts: Int = 3): ujson.Value =
    val request = HttpRequest.newBuilder(URI.create(base + path))
      .timeout(Duration.ofSeconds(30))
      .header("Accept", "application/vnd.github+json")
      .header("User-Agent", s"$user-readme-updater")
    token.foreach(t => request.header("Authorization", s"Bearer $t"))
    val result = scala.util.Try(client.send(request.build(), HttpResponse.BodyHandlers.ofString()))
    result.toOption.filter(_.statusCode == 200) match
      case Some(response) => ujson.read(response.body)
      case None if attempts > 1 && result.toOption.forall(_.statusCode >= 500) =>
        Thread.sleep(2000)
        get(path, attempts - 1)
      case None => sys.error(s"GET $path -> ${result.fold(_.toString, _.statusCode.toString)}")

  def pages(path: String, page: Int = 1): Seq[ujson.Value] =
    val items = get(s"$path&per_page=100&page=$page").arr.toSeq
    if items.size < 100 then items else items ++ pages(path, page + 1)

/** Draws one repository card as a standalone SVG. The card needs no external service. */
object Card:
  enum Theme(val id: String, val surface: String, val border: String, val title: String,
             val body: String, val muted: String, val badge: String):
    case Light extends Theme("light", "#ffffff", "#d1d9e0", "#0969da", "#1f2328", "#59636e", "#1a7f37")
    case Dark  extends Theme("dark", "#0d1117", "#3d444d", "#4493f8", "#f0f6fc", "#9198a1", "#3fb950")

  val Width    = 400
  val WideWidth = 804
  val Height   = 148
  val Pad      = 20
  val MaxLines = 3

  // These are the language colors that GitHub uses.
  private val dots = Map(
    "Scala" -> "#c22d40", "Rust" -> "#dea584", "TypeScript" -> "#3178c6", "Swift" -> "#f05138",
    "Kotlin" -> "#a97bff", "Java" -> "#b07219", "Python" -> "#3572a5", "JavaScript" -> "#f1e05a",
    "Shell" -> "#89e051", "HTML" -> "#e34c26", "C" -> "#555555", "C++" -> "#f34b7d", "Go" -> "#00add8"
  )

  def escape(s: String): String =
    s.filter(c => c >= ' ')
      .replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
      .replace("\"", "&quot;").replace("'", "&#39;")

  /** Estimates the text width. SVG has no line wrap, and the viewer selects the font.
    * The estimate is a little wide on purpose. */
  def textWidth(s: String, size: Double): Double =
    s.codePoints.toArray.map { c =>
      if c > 0x2e7f then 1.4
      else if "iIjl.,:;'|!()[] ".indexOf(c) >= 0 then 0.33
      else if "mwMW@%".indexOf(c) >= 0 then 0.92
      else if Character.isUpperCase(c) then 0.70
      else 0.56
    }.sum * size

  /** Shortens the text with an ellipsis if it is too wide. */
  def fit(s: String, size: Double, max: Double): String =
    if textWidth(s, size) <= max then s
    else
      // Remove full code points, because half of an emoji is not valid text.
      def shorter(t: String) = t.substring(0, t.offsetByCodePoints(t.length, -1))
      Iterator.iterate(s)(shorter).find(t => textWidth(t + "…", size) <= max).get.stripTrailing + "…"

  def wrap(s: String, size: Double, max: Double): Seq[String] =
    val lines = s.split("\\s+").filter(_.nonEmpty).foldLeft(Vector.empty[String]) { (acc, word) =>
      acc.lastOption match
        case Some(line) if textWidth(s"$line $word", size) <= max => acc.init :+ s"$line $word"
        case _                                                    => acc :+ word
    }
    val (shown, rest) = lines.splitAt(MaxLines)
    val last = if rest.isEmpty then shown else shown.init :+ s"${shown.last} ${rest.mkString(" ")}"
    last.map(fit(_, size, max))

  def svg(repo: Repo, isNew: Boolean, theme: Theme, Width: Int = Width): String =
    val inner = Width - 2 * Pad
    val title = fit(repo.name, 17, if isNew then inner - 60 else inner)
    val lines = wrap(repo.description.getOrElse(""), 13.5, inner)
    val badge =
      if !isNew then ""
      else s"""
  <rect x="${Width - Pad - 44}" y="18" width="44" height="20" rx="10" fill="none" stroke="${theme.badge}"/>
  <text x="${Width - Pad - 22}" y="32" text-anchor="middle" font-size="11" font-weight="600" fill="${theme.badge}">NEW</text>"""
    val body = lines.zipWithIndex.map { (line, i) =>
      s"""
  <text x="$Pad" y="${59 + i * 20}" font-size="13.5" fill="${theme.body}">${escape(line)}</text>"""
    }.mkString
    val language = repo.language.fold("") { l =>
      s"""
  <circle cx="${Pad + 5}" cy="124" r="5" fill="${dots.getOrElse(l, theme.muted)}"/>
  <text x="${Pad + 17}" y="128" font-size="12" fill="${theme.muted}">${escape(l)}</text>"""
    }
    val stars = if repo.stars > 0 then s"★ ${repo.stars} · " else ""
    s"""<svg xmlns="http://www.w3.org/2000/svg" width="$Width" height="$Height" viewBox="0 0 $Width $Height" font-family="-apple-system,BlinkMacSystemFont,'Segoe UI','Noto Sans',Helvetica,Arial,sans-serif">
  <rect x="0.5" y="0.5" width="${Width - 1}" height="${Height - 1}" rx="8" fill="${theme.surface}" stroke="${theme.border}"/>
  <text x="$Pad" y="33" font-size="17" font-weight="600" fill="${theme.title}">${escape(title)}</text>$badge$body$language
  <text x="${Width - Pad}" y="128" text-anchor="end" font-size="12" fill="${theme.muted}">${stars}Last push ${repo.pushed}</text>
</svg>
"""

/** Refreshes the <!-- START:x --> ... <!-- END:x --> sections of README.md
  * and the cards in assets/cards with live data from GitHub. */
object UpdateReadme:
  val user  = sys.env.getOrElse("GH_USER", "tomiwu")
  val conf  = Conf.load(Path.of(sys.env.getOrElse("PROFILE_CONF", "profile.conf")))
  val gh    = GitHub(user)
  val today = LocalDate.now(ZoneOffset.UTC)
  val cards = "assets/cards"

  def day(json: ujson.Value): LocalDate = LocalDate.parse(json.str.take(10))

  def toRepo(r: ujson.Value): Repo =
    val name = r("name").str
    Repo(
      name = name,
      url = r("html_url").str,
      description = conf.text(s"description.$name").orElse(r("description").strOpt).map(_.trim).filter(_.nonEmpty),
      language = conf.text(s"language.$name").orElse(r("language").strOpt),
      stars = r("stargazers_count").num.toInt,
      created = day(r("created_at")),
      pushed = day(r("pushed_at"))
    )

  /** Finds a blocked word in a text. It compares full words and ignores case. */
  def blockedWord(text: String): Option[String] =
    val words = text.toLowerCase.split("[^\\p{L}\\p{N}]+").toSet
    conf.list("exclude.words").map(_.toLowerCase).find(words)

  /** Public repositories that the README can show. Forks and archived repositories are never in this list. */
  lazy val visible: Seq[Repo] =
    val excluded = conf.list("exclude").toSet
    val pins     = conf.list("pinned").toSet
    gh.pages(s"/users/$user/repos?type=owner&sort=pushed")
      .filterNot(r => r("fork").bool || r("archived").bool || excluded(r("name").str))
      .map(toRepo)
      .filter { r =>
        val blocked = if pins(r.name) then None else blockedWord(s"${r.name} ${r.description.getOrElse("")}")
        blocked.foreach(w => println(s"Skipped ${r.name}: it contains the blocked word '$w'"))
        blocked.isEmpty
      }

  lazy val featured: Seq[Repo] =
    val found = conf.list("pinned").flatMap { name =>
      val repo = visible.find(_.name == name)
      if repo.isEmpty then println(s"Skipped pinned repository $name: it is not visible")
      repo
    }
    found.take(conf.int("featured.max", 6))

  def isNew(r: Repo): Boolean = !r.created.isBefore(today.minusDays(conf.int("auto.new.days", 30)))

  /** New repositories come first. Then the list shows the repositories with the latest push. */
  lazy val automatic: Seq[Repo] =
    val since = today.minusMonths(conf.int("auto.months", 3))
    val pins  = conf.list("pinned").toSet
    val (ready, noText) = visible
      .filter(r => !pins(r.name) && !r.pushed.isBefore(since))
      .partition(_.description.nonEmpty)
    noText.foreach(r => println(s"Skipped ${r.name}: it has no description"))
    val (fresh, older) = ready.partition(isNew)
    (fresh.sortBy(r => (-r.created.toEpochDay, r.name)) ++ older.sortBy(r => (-r.pushed.toEpochDay, r.name)))
      .take(conf.int("auto.max", 4))

  def cardPath(r: Repo, theme: Card.Theme): String = s"$cards/${r.name}-${theme.id}.svg"

  // An odd last card uses the width of two cards.
  def cardWidth(repos: Seq[Repo], r: Repo): Int =
    if repos.size % 2 == 1 && repos.lastOption.exists(_.name == r.name) then Card.WideWidth
    else Card.Width

  def grid(repos: Seq[Repo]): String =
    if repos.isEmpty then "_No repositories to show now._"
    else repos.map { r =>
      val alt = Card.escape(s"${r.name}: ${r.description.getOrElse("no description")}")
      s"""<a href="${r.url}"><picture><source media="(prefers-color-scheme: dark)" srcset="${cardPath(r, Card.Theme.Dark)}"><img width="${cardWidth(repos, r)}" src="${cardPath(r, Card.Theme.Light)}" alt="$alt"></picture></a>"""
    }.mkString("<p>\n", "\n", "\n</p>")

  def languages: String =
    val bytes = (featured ++ automatic)
      .flatMap(r => gh.get(s"/repos/$user/${r.name}/languages").obj.toSeq.map((k, v) => k -> v.num))
      .groupMapReduce(_._1)(_._2)(_ + _).toSeq.sortBy((name, n) => (-n, name))
    val total = bytes.map(_._2).sum
    val shown = bytes.filter((_, n) => n / total >= 0.01)
    if shown.isEmpty then "_No data._"
    else shown.map((name, n) => s"$name ${math.round(n * 100 / total)}%").mkString("<sub>", " · ", "</sub>")

  def markdown(s: String): String =
    s.flatMap(c => if "\\|[]<>*_`".contains(c) then s"\\$c" else c.toString)

  def pullRequests: String =
    val skipped = conf.list("activity.exclude").map(n => s"+-repo:$user/$n").mkString
    val rows = gh.get(s"/search/issues?q=author:$user+type:pr+is:public$skipped&sort=created&order=desc&per_page=100")("items")
      .arr.toSeq
      .map(pr => pr("repository_url").str.split("/repos/").last -> pr)
      .filter { (repo, _) =>
        if repo.startsWith(s"$user/") then visible.exists(r => s"$user/${r.name}" == repo)
        else blockedWord(repo).isEmpty
      }
    // A limit for each repository keeps one busy repository from filling the table.
    val perRepo = conf.int("prs.per.repo", 2)
    val picked = rows.zipWithIndex.groupBy(_._1._1).values.flatMap(_.take(perRepo)).toSeq
      .sortBy(_._2).map(_._1).take(conf.int("prs.max", 5))
    if picked.isEmpty then "_No recent pull requests._"
    else ("| Pull request | Repository | Status | Opened |" +: "|---|---|---|---|" +: picked.map { (repo, pr) =>
      val status =
        if pr("state").str == "open" then "Open"
        else if pr("pull_request")("merged_at").isNull then "Closed"
        else "Merged"
      s"| [${markdown(pr("title").str)}](${pr("html_url").str}) | `$repo` | $status | ${day(pr("created_at")).toString.replace("-", "&#8209;")} |"
    }).mkString("\n")

  /** Shows the latest release of each repository on the page. */
  def releases: String =
    val skipped = conf.list("activity.exclude").toSet
    val latest = (featured ++ automatic).filterNot(r => skipped(r.name)).flatMap { r =>
      gh.get(s"/repos/$user/${r.name}/releases?per_page=5").arr.find(!_("draft").bool).map(r -> _)
    }.sortBy((r, rel) => (-day(rel("published_at")).toEpochDay, r.name)).take(conf.int("releases.max", 3))
    if latest.isEmpty then "_No releases yet._"
    else latest.map((r, rel) =>
      s"- **${r.name}** [${markdown(rel("tag_name").str)}](${rel("html_url").str}), ${day(rel("published_at"))}").mkString("\n")

  def replace(doc: String, key: String, body: String): String =
    val (start, end) = (s"<!-- START:$key -->", s"<!-- END:$key -->")
    val from = doc.indexOf(start)
    val to   = doc.indexOf(end, from)
    require(from >= 0 && to >= 0, s"The README has no marker pair for '$key'")
    doc.take(from) + start + "\n" + body + "\n" + doc.drop(to)

  /** Writes a file only if the content is different. Returns true after a write. */
  def write(path: Path, content: String): Boolean =
    val changed = !Files.exists(path) || Files.readString(path) != content
    if changed then
      Option(path.getParent).foreach(Files.createDirectories(_))
      Files.writeString(path, content)
    changed

  def main(args: Array[String]): Unit =
    val readme = Path.of(args.headOption.getOrElse("README.md")).toAbsolutePath
    val root   = readme.getParent

    // Get all data first. If a request fails, no file changes.
    val text = Seq(
      "featured"   -> grid(featured),
      "automatic"  -> grid(automatic),
      "languages"  -> languages,
      "recent-prs" -> pullRequests,
      "releases"   -> releases
    ).foldLeft(Files.readString(readme)) { case (doc, (key, body)) => replace(doc, key, body) }
    val files = (for
      (r, badge, width) <- featured.map(r => (r, false, cardWidth(featured, r))) ++
        automatic.map(r => (r, isNew(r), cardWidth(automatic, r)))
      theme      <- Card.Theme.values
    yield root.resolve(cardPath(r, theme)) -> Card.svg(r, badge, theme, width)).toMap

    val written = files.count((path, svg) => write(path, svg))
    val dir     = root.resolve(cards)
    val old =
      if !Files.isDirectory(dir) then Seq.empty
      else Using.resource(Files.list(dir))(_.iterator.asScala.toSeq)
        .filter(p => p.toString.endsWith(".svg") && !files.contains(p))
    old.foreach(Files.delete)
    val readmeChanged = write(readme, text)

    println(s"README.md ${if readmeChanged then "updated" else "unchanged"}")
    println(if written + old.size == 0 then "Cards unchanged" else s"Cards: $written written, ${old.size} deleted")
