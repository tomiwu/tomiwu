<img width="100%" src="assets/banner.svg" alt="Tomasz Wujec. Scala developer, functional programming, 12+ years.">

**[Email](mailto:wujec.tomasz@gmail.com)** · **[LinkedIn](https://www.linkedin.com/in/tomasz-wujec-86633148/)** · Open to work

## About me

I am a **Scala developer with 12+ years of experience**. I build backend systems: asynchronous, concurrent, and streaming services.

- I prefer **functional programming** and statically typed languages. Type-driven design catches errors at compile time. **ZIO** is my primary effect library.
- My recent public projects include developer tooling for **Scala 3**, embedded and desktop software in **Rust**, an on-device dictation keyboard for **iOS**, and serverless **TypeScript** automations.
- I focus on small reviewable pull requests, strict CI gates, and measurable code quality.

## Open to work

- **Mode:** 100% remote
- **Contract:** B2B or employment contract (UoP)
- **Focus:** Scala backend, streaming, developer tooling
- **Contact:** [wujec.tomasz@gmail.com](mailto:wujec.tomasz@gmail.com) · [LinkedIn](https://www.linkedin.com/in/tomasz-wujec-86633148/)

## Featured projects

<!-- START:featured -->
<p>
<a href="https://github.com/tomiwu/klawe-melodie"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/klawe-melodie-dark.svg"><img width="400" src="assets/cards/klawe-melodie-light.svg" alt="klawe-melodie: Klawe Melodie: learn songs on a piano with falling colored notes (Web MIDI). First set: Polish Christmas carols."></picture></a>
<a href="https://github.com/tomiwu/xmas-tree-leds"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/xmas-tree-leds-dark.svg"><img width="400" src="assets/cards/xmas-tree-leds-light.svg" alt="xmas-tree-leds: Standalone ESP32 Christmas tree light controller in Rust"></picture></a>
<a href="https://github.com/tomiwu/e1003-firmware"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/e1003-firmware-dark.svg"><img width="400" src="assets/cards/e1003-firmware-light.svg" alt="e1003-firmware: Rust firmware for the Seeed reTerminal E1003 10.3-inch e-paper display (ESP32-S3, IT8951, touch)"></picture></a>
<a href="https://github.com/tomiwu/automations"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/automations-dark.svg"><img width="400" src="assets/cards/automations-light.svg" alt="automations: Generic watchers and Telegram notifications for school and activity apps (TypeScript, Supabase)"></picture></a>
<a href="https://github.com/tomiwu/crap4s"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/crap4s-dark.svg"><img width="400" src="assets/cards/crap4s-light.svg" alt="crap4s: CRAP score, cyclomatic complexity and coverage for Scala 3 (TASTy + Scala CLI)"></picture></a>
<a href="https://github.com/tomiwu/mirage-lens"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/mirage-lens-dark.svg"><img width="400" src="assets/cards/mirage-lens-light.svg" alt="mirage-lens: Live desktop viewer for the Mirage vision model: RTSP video in, masks, boxes, OCR and form answers out (Rust, egui, Cactus)."></picture></a>
<a href="https://github.com/tomiwu/mowa"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/mowa-dark.svg"><img width="400" src="assets/cards/mowa-light.svg" alt="mowa: On-device Polish and English dictation app and keyboard for iOS (Swift, SwiftUI, Parakeet TDT)"></picture></a>
<a href="https://github.com/tomiwu/crap4blood"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/crap4blood-dark.svg"><img width="400" src="assets/cards/crap4blood-light.svg" alt="crap4blood: CI tool for the Blood language: CRAP scores from code complexity and test coverage"></picture></a>
</p>
<!-- END:featured -->

## New and recently active

<!-- START:automatic -->
<p>
<a href="https://github.com/tomiwu/actions"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/actions-dark.svg"><img width="400" src="assets/cards/actions-light.svg" alt="actions: Reusable GitHub Actions workflows and actions for many languages, with shared CI checks and releases"></picture></a>
<a href="https://github.com/tomiwu/actors4blood"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/actors4blood-dark.svg"><img width="400" src="assets/cards/actors4blood-light.svg" alt="actors4blood: Typed Blood actor library with bounded mailboxes, error supervision and parallel tasks"></picture></a>
<a href="https://github.com/tomiwu/miasteczko"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/miasteczko-dark.svg"><img width="400" src="assets/cards/miasteczko-light.svg" alt="miasteczko: Low-poly 3D browser game in TypeScript: create a character and explore a small town"></picture></a>
<a href="https://github.com/tomiwu/streamdeck-status"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/cards/streamdeck-status-dark.svg"><img width="400" src="assets/cards/streamdeck-status-light.svg" alt="streamdeck-status: macOS daemon that shows live AI agent status on a Stream Deck and adds push-to-talk dictation"></picture></a>
</p>
<!-- END:automatic -->

## Working with AI agents

I use AI coding agents, **Claude Code** and **Cursor**, as pair programmers. I apply the same review standards to every change.

- **Small, focused pull requests.** Each change does one thing and passes review before merge.
- **Written engineering standards.** `docs/CODING_STANDARDS.md`, PRDs, and ADRs give agents and humans the same context.
- **Hard CI gates.** Formatting, linting, warnings-as-errors, and complexity and coverage thresholds (`crap4s`, `cargo-crap`) enforce consistent code quality.
- **Automated maintenance.** A Scala CLI script in GitHub Actions refreshes this README. The schedule is hourly, but GitHub can delay a run.

## Stack

| | |
|---|---|
| **Scala** | Scala 3 · ZIO · fs2 · Functional programming · Scala CLI · sbt · Mill |
| **Other languages** | Rust · Swift · SwiftUI · TypeScript |
| **Platform** | Apache Kafka · Kubernetes · GitHub Actions |

<sub>Languages in the repositories on this page, by bytes of code:</sub><br>
<!-- START:languages -->
<sub>TypeScript 57% · Rust 31% · Shell 3% · Python 3% · Swift 2% · Scala 1%</sub>
<!-- END:languages -->

## Latest activity

<!-- START:recent-prs -->
| Pull request | Repository | Status | Opened |
|---|---|---|---|
| [#35: Design: v0.2 contracts for streams, network adapters and agents, compiling stubs, TLA+ model of stream backpressure and cancellation](https://github.com/tomiwu/actors4blood/pull/52) | `tomiwu/actors4blood` | Open | 2027&#8209;01&#8209;02 |
| [#14: Python reusable CI workflow with a CRAP gate](https://github.com/tomiwu/actions/pull/35) | `tomiwu/actions` | Open | 2027&#8209;01&#8209;02 |
| [Buy clothes and verify the full MVP path (#15)](https://github.com/tomiwu/miasteczko/pull/67) | `tomiwu/miasteczko` | Merged | 2027&#8209;01&#8209;02 |
| [docs: add configurable due days to README](https://github.com/tomiwu/automations/pull/385) | `tomiwu/automations` | Merged | 2027&#8209;01&#8209;02 |
| [#13: Swift reusable CI workflow with a CRAP gate](https://github.com/tomiwu/actions/pull/34) | `tomiwu/actions` | Merged | 2027&#8209;01&#8209;02 |
<!-- END:recent-prs -->

**Latest releases**

<!-- START:releases -->
- **crap4blood** [v0.1.0](https://github.com/tomiwu/crap4blood/releases/tag/v0.1.0), 2027-01-02
- **crap4s** [v0.2.1](https://github.com/tomiwu/crap4s/releases/tag/v0.2.1), 2026-10-23
<!-- END:releases -->

<sub>[GitHub Actions](.github/workflows/update-readme.yml) runs [UpdateReadme.scala](scripts/UpdateReadme.scala) on an hourly schedule. GitHub can delay a run. [profile.conf](profile.conf) controls the project lists.</sub>
