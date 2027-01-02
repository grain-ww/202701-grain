# `modules/apps/fieldnote/` -- Simplest Lovable Complete Puddle Loopback Web App

**Language:** EN
**Stamp:** `20261230.211800` (EST -- Orbit `20`, Quest `7`)
**Voice:** Teacher Reya / Kyri (Gauge + Radiant, `0.0%` prose negation)
**Style:** Single-Strand Silo (`0.0%` prose negation, pure 7-bit ASCII,
`<= 80` cols)
**Myofascia Home:** [Tree Root](../../../README.md) ->
[Modules Map](../../README.md) ->
[Quest 7 Active Plan](../../../active-pulp-ww/projects/quest7-zero-python-comlink-rc-and-live-dive.md)

---

## 1. What `fieldnote` Does

`fieldnote` is Grain's simplest lovable complete live web + Carry Tablet demo
application, authored 100% Glow-first and zero-`-lc` Rye with zero JavaScript
dependencies and zero external network calls:

- Binds strictly to **`127.0.0.1:<port>`** (default `8742`) behind an encrypted
  **`Comlink RC`** tunnel (always sheltered inside the loopback boundary).
- Serves an Oat (`#F5EFE6`) / Hibiscus (`#4A1942`) / Lavender (`#9B7EDE`)
  sunlight-friendly RLCD HTML interface (`GET /`), a live signed note post form
  (`POST /note`), and a deterministic JSON feed (`GET /api/notes`).
- Seals every posted field note into an in-memory bounded Blaze hash chain with
  an Ed25519 receipt and displays live `202701-grain` Myofascia & `schedulejob`
  (`sj`) `202702-grain` LINT `38 h` rollover status.
- Pairs directly with the Android Studio Carry Tablet Kotlin Emulator shell in
  [`terrarium/carry-tablet/android-studio-carry/`](../../../terrarium/carry-tablet/android-studio-carry/app/src/main/java/com/grainww/carry/MainActivity.kt).

```sh
./tools/.build/grain-ww fieldnote --selftest
./tools/.build/fieldnote_puddle_orbit_gate --serve 8742
```

---

*May the smallest honest loopback server light up the whole sovereign path from
tablet glass to Oregon pier and back.*
