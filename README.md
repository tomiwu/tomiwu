<img width="100%" src="assets/banner.svg" alt="Tomasz Wujec · Scala developer" />

<p align="center">
  <a href="mailto:wujec.tomasz@gmail.com"><img src="https://img.shields.io/badge/Email-wujec.tomasz%40gmail.com-D14836?style=for-the-badge&logo=gmail&logoColor=white"/></a>
  <a href="https://www.linkedin.com/in/tomasz-wujec-86633148/"><img src="https://img.shields.io/badge/LinkedIn-Tomasz%20Wujec-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white"/></a>
  <img src="https://img.shields.io/badge/Open%20to%20work-remote%20%C2%B7%20B2B%20%2F%20UoP-2ea44f?style=for-the-badge"/>
</p>

## 👋 About me

I'm a **Scala developer with 12+ years of experience** building backend systems — asynchronous, concurrent and streaming services.
Lately I build developer tooling for **Scala 3**, an on-device dictation app for **iOS**, and automations that run without servers.
I'm into **functional programming** and strongly, statically typed languages — I like type-driven design and catching mistakes at compile time rather than in production. **ZIO** is my go-to effect library.
I care about small reviewable changes, strict CI gates and code that is measurable, not just "working".

## 🟢 Open to work

| What | Details |
|---|---|
| **Mode** | 100% remote |
| **Contract** | B2B or employment contract (UoP) |
| **Focus** | Scala backend, streaming, developer tooling |
| **Contact** | [wujec.tomasz@gmail.com](mailto:wujec.tomasz@gmail.com) · [LinkedIn](https://www.linkedin.com/in/tomasz-wujec-86633148/) |

## 🔨 Featured projects

<sub>Generated automatically from my own active repositories (configure in <a href="profile.conf">profile.conf</a>).</sub>

<!-- START:featured -->
| | |
|---|---|
| <a href="https://github.com/tomiwu/klawe-melodie"><img width="300" src="https://github-readme-stats.vercel.app/api/pin/?username=tomiwu&repo=klawe-melodie&theme=github_dark&hide_border=true" alt="klawe-melodie" /></a> | **[klawe-melodie](https://github.com/tomiwu/klawe-melodie)**<br/>Klawe Melodie: learn songs on a piano with falling colored notes (Web MIDI). First set: Polish Christmas carols.<br/>`TypeScript` · ⭐ 0<br/><sub>last push 2026-12-15</sub> |
| <a href="https://github.com/tomiwu/call-filter"><img width="300" src="https://github-readme-stats.vercel.app/api/pin/?username=tomiwu&repo=call-filter&theme=github_dark&hide_border=true" alt="call-filter" /></a> | **[call-filter](https://github.com/tomiwu/call-filter)**<br/>Personal call filter / AI secretary for Android (Kotlin + Arrow, offline Vosk STT, Telegram pass messages). Private: handles personal call data.<br/>`Kotlin` · ⭐ 0<br/><sub>last push 2026-12-14</sub> |
| <a href="https://github.com/tomiwu/mirage-lens"><img width="300" src="https://github-readme-stats.vercel.app/api/pin/?username=tomiwu&repo=mirage-lens&theme=github_dark&hide_border=true" alt="mirage-lens" /></a> | **[mirage-lens](https://github.com/tomiwu/mirage-lens)**<br/>Live desktop viewer for the Mirage vision model: RTSP video in, masks, boxes, OCR and form answers out (Rust, egui, Cactus).<br/>`Rust` · ⭐ 0<br/><sub>last push 2026-12-11</sub> |
| <a href="https://github.com/tomiwu/automations"><b>📦 automations</b></a> | **[automations](https://github.com/tomiwu/automations)**<br/>Generic watchers for school and after-school activity apps.<br/>`TypeScript` · ⭐ 0<br/><sub>last push 2026-12-11</sub> |
| <a href="https://github.com/tomiwu/xmas-tree-leds"><img width="300" src="https://github-readme-stats.vercel.app/api/pin/?username=tomiwu&repo=xmas-tree-leds&theme=github_dark&hide_border=true" alt="xmas-tree-leds" /></a> | **[xmas-tree-leds](https://github.com/tomiwu/xmas-tree-leds)**<br/>Standalone ESP32 Christmas tree light controller in Rust<br/>`Rust` · ⭐ 0<br/><sub>last push 2026-12-10</sub> |
| <a href="https://github.com/tomiwu/ai-reception"><img width="300" src="https://github-readme-stats.vercel.app/api/pin/?username=tomiwu&repo=ai-reception&theme=github_dark&hide_border=true" alt="ai-reception" /></a> | **[ai-reception](https://github.com/tomiwu/ai-reception)**<br/>AI reception: detect guests who wait at a reception desk and send a Telegram alert.<br/>`TypeScript` · ⭐ 0<br/><sub>last push 2026-12-10</sub> |
<!-- END:featured -->

#### 🔒 Private automation

| Project | What it does | Highlights |
|---|---|---|
| **librus-watch** _(private)_ | Serverless school-gradebook notifier for parents | TypeScript on the Kody platform; 7 watchers (grades, messages, announcements, trips, homework, absences, substitutions) with a silent baseline on first run; Telegram notifications to both parents at 07:00 and 18:00 Warsaw time; Telegram commands (`/librus_check`, `/librus_messages`, `/librus_terminarz`, pause/resume); outbox queue, one-time failure and recovery alerts, behaviour tests against fakes. An AI assistant uses the same connection to summarise school messages. |

## 🤖 Working with AI agents

I use AI coding agents — **Claude Code** and **Cursor** — as pair programmers, and treat their output like any other contributor's:

- 🧩 **Small, focused PRs** — each change does one thing and is reviewed before merge.
- 📏 **Written standards** — e.g. `docs/CODING_STANDARDS.md`, PRDs and ADRs give the agent the same context a human would get.
- 🚦 **Hard CI gates** — formatting, linting, warnings-as-errors and complexity/coverage thresholds, so AI-assisted code meets the same bar as hand-written code.
- 🔁 **Automation everywhere** — this README itself is refreshed every 6 hours by a Scala CLI script in GitHub Actions.

<!-- STACK: DO POTWIERDZENIA (to confirm) — edit the icon list below freely -->
## 🧰 Stack

<p>
  <img src="https://img.shields.io/badge/Scala%203-DC322F?style=flat-square&logo=scala&logoColor=white"/>
  <img src="https://img.shields.io/badge/ZIO-0B4F8A?style=flat-square"/>
  <img src="https://img.shields.io/badge/Functional%20programming-5C2D91?style=flat-square"/>
  <img src="https://img.shields.io/badge/Scala%20CLI-DC322F?style=flat-square&logo=scala&logoColor=white"/>
  <img src="https://img.shields.io/badge/sbt-380D09?style=flat-square&logo=scala&logoColor=white"/>
  <img src="https://img.shields.io/badge/Mill-4B4B4B?style=flat-square"/>
  <img src="https://img.shields.io/badge/fs2-1F6FEB?style=flat-square"/>
  <img src="https://img.shields.io/badge/Apache%20Kafka-231F20?style=flat-square&logo=apachekafka&logoColor=white"/>
  <img src="https://img.shields.io/badge/Kubernetes-326CE5?style=flat-square&logo=kubernetes&logoColor=white"/>
  <img src="https://img.shields.io/badge/Swift-F05138?style=flat-square&logo=swift&logoColor=white"/>
  <img src="https://img.shields.io/badge/SwiftUI-0D96F6?style=flat-square&logo=swift&logoColor=white"/>
  <img src="https://img.shields.io/badge/TypeScript-3178C6?style=flat-square&logo=typescript&logoColor=white"/>
  <img src="https://img.shields.io/badge/GitHub%20Actions-2088FF?style=flat-square&logo=githubactions&logoColor=white"/>
</p>
<!-- /STACK -->

#### Languages in my active repos <sub>(auto, by bytes of code)</sub>
<!-- START:languages -->
<p>
<img src="https://img.shields.io/badge/TypeScript-51.9%25-30363d?style=flat-square" />
<img src="https://img.shields.io/badge/Rust-22.9%25-30363d?style=flat-square" />
<img src="https://img.shields.io/badge/Kotlin-14.5%25-30363d?style=flat-square" />
<img src="https://img.shields.io/badge/Python-5.1%25-30363d?style=flat-square" />
<img src="https://img.shields.io/badge/Shell-3.2%25-30363d?style=flat-square" />
<img src="https://img.shields.io/badge/JavaScript-1.1%25-30363d?style=flat-square" />
</p>
<!-- END:languages -->

## 📡 Live activity
<sub>Updated every 6 hours by <a href=".github/workflows/update-readme.yml">GitHub Actions</a> · <a href="scripts/UpdateReadme.scala">scripts/UpdateReadme.scala</a></sub>

### 🔀 Latest pull requests
<!-- START:recent-prs -->
| Status | Pull request | Repository | Opened |
|---|---|---|---|
| 🟣 merged | [#30: Visible hit line on a Guitar Hero style target row: a block reaches its pad when its note sounds](https://github.com/tomiwu/klawe-melodie/pull/31) | `tomiwu/klawe-melodie` | 2026-12-15 |
| 🟣 merged | [#11: Remaining carols: Dzisiaj w Betlejem, Przybieżeli do Betlejem, Gdy śliczna Panna](https://github.com/tomiwu/klawe-melodie/pull/29) | `tomiwu/klawe-melodie` | 2026-12-14 |
| 🟣 merged | [#10: Mode "Posłuchaj": the Roland plays the melody via MIDI out, blocks fall in sync (Web Audio fallback)](https://github.com/tomiwu/klawe-melodie/pull/28) | `tomiwu/klawe-melodie` | 2026-12-14 |
| 🟣 merged | [#9: Mode "Znajdź kolor": any key of the correct colour in any octave](https://github.com/tomiwu/klawe-melodie/pull/27) | `tomiwu/klawe-melodie` | 2026-12-14 |
| 🟣 merged | [#8: Mode "Poczekaj na mnie": exact key, highlighted, the music waits (default mode)](https://github.com/tomiwu/klawe-melodie/pull/26) | `tomiwu/klawe-melodie` | 2026-12-14 |
<!-- END:recent-prs -->

### 🚀 Latest releases
<!-- START:releases -->
- **call-filter** [e2e-seam-build](https://github.com/tomiwu/call-filter/releases/tag/e2e-seam-build) — 2026-12-08
- **call-filter** [v0.1.1-smoke](https://github.com/tomiwu/call-filter/releases/tag/v0.1.1-smoke) — 2026-12-07
- **call-filter** [v0.1.0-smoke](https://github.com/tomiwu/call-filter/releases/tag/v0.1.0-smoke) — 2026-12-07
- **cemetery-run-demo** [asset-sources-v1](https://github.com/tomiwu/cemetery-run-demo/releases/tag/asset-sources-v1) — 2026-11-26
- **crap4s** [v0.2.1](https://github.com/tomiwu/crap4s/releases/tag/v0.2.1) — 2026-10-23
<!-- END:releases -->

### 📂 Recently active repositories
<!-- START:active-repos -->
- [**klawe-melodie**](https://github.com/tomiwu/klawe-melodie) · `TypeScript` — Klawe Melodie: learn songs on a piano with falling colored notes (Web MIDI). First set: Polish Christmas carols. _(last push 2026-12-15)_
- [**call-filter**](https://github.com/tomiwu/call-filter) · `Kotlin` — Personal call filter / AI secretary for Android (Kotlin + Arrow, offline Vosk STT, Telegram pass messages). Private: handles personal call data. _(last push 2026-12-14)_
- [**mirage-lens**](https://github.com/tomiwu/mirage-lens) · `Rust` — Live desktop viewer for the Mirage vision model: RTSP video in, masks, boxes, OCR and form answers out (Rust, egui, Cactus). _(last push 2026-12-11)_
- [**automations**](https://github.com/tomiwu/automations) · `TypeScript` _(last push 2026-12-11)_
- [**xmas-tree-leds**](https://github.com/tomiwu/xmas-tree-leds) · `Rust` — Standalone ESP32 Christmas tree light controller in Rust _(last push 2026-12-10)_
<!-- END:active-repos -->

## 📊 Stats

<p align="center">
  <img height="165" src="https://github-readme-stats.vercel.app/api?username=tomiwu&show_icons=true&theme=github_dark&hide_border=true&hide=stars,contribs&hide_rank=true" />
  <img height="165" src="https://streak-stats.demolab.com?user=tomiwu&theme=github-dark-blue&hide_border=true" />
</p>


<img width="100%" src="assets/footer.svg" alt="" />
