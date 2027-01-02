# `modules/schedulejob/` (`grain-ww sj`) -- TAME Deterministic Timer & Rollover Vane

**Language:** EN
**Stamp:** `20261230.194200` (EST -- `38th` Walled Room Founded in Orbit `16`)
**Voice:** Teacher Reya / Kyri (Gauge + Radiant)
**Style:** Single-Strand Silo (`0.0%` prose negation, pure 7-bit ASCII,
`<= 80` cols)
**Ring:** Ring `1` (Isolation, Crypto, Timing, & Gates)
**Myofascia Home:** [Tree Root](../../README.md) ->
[Modules Map](../README.md) ->
[MAP](../../MAP.md) ->
[Journey 2 / Quest 6 Plan](../../active-pulp-ww/projects/journey2-schedulejob-and-sovereign-rollover-plan.md) ->
[Urbit `behn` & Unix `cron` Gratitude](../../gratitude/urbit-behn-and-unix-cron.md)

---

## 1. What `schedulejob` (`sj`) Does

`modules/schedulejob/` is Grain's bounded, deterministic counterpart to elder
**Urbit's `behn` timer vane** and **Unix `cron`**, invoked plainly as
**`grain-ww sj`** (symmetric with `remoteconnect` -> `grain-ww rc`):

- **Fixed `64`-Slot Next-Wake Heap:** Zero heap allocation and zero busy
  polling; one explicit next-wake timestamp governs the whole scheduler.
- **Exact UTC + Line Islands Time (`UTC+14:00` LINT) Calendar:** Native
  `monthly_lint_lead_38h` trigger fires **`24 + 14 = 38` hours before
  `YYYY-MM-01T00:00:00Z`**, handling `28`/`29`/`30`/`31`-day months cleanly so
  every new immutable monthly seed (`YYYYMM-grain`) and its `/grain` redirects
  go live a full day before the earliest timezone on Earth enters the new month.
- **Two-Beat Rollover Guard:** Beat A runs read-only preflight + dry-run +
  baton notice; Beat B executes the atomic cutover and immediately flips
  `/grain` redirect pointers once armed and `0`-dirty.
- **Signed Blaze Receipts & Multi-Host Export:** Every run seals a SHA3-256 +
  Ed25519 receipt and exports deterministic host units (`systemd.timer` for
  NixOS, `launchd` `.plist` for macOS, and CLINT `mtimecmp` for bare-metal
  Aurora `RV64GC`).

---

## 2. Public Starter & Declarative Pier Blueprint

- Starter schedule manifest:
  [`context/templates/SCHEDULEJOB.ww_template.brix`](../../context/templates/SCHEDULEJOB.ww_template.brix)
- Declarative NixOS pier timer module:
  [`nixos/parts/schedulejob.nix`](../../nixos/parts/schedulejob.nix)
- Whole-tree `tree_sprig` Husk refresher:
  [`tools/fusion/sprig_sync.rish`](../../tools/fusion/sprig_sync.rish)

---

*May every clock tell honest UTC, every monthly seed arrive early for the whole
earth, and every scheduled duty leave a signed receipt in clear daylight.*
