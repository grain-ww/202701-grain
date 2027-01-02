# Journey 2 / Quest 6 Main Plan (`Orbits 16..18`, `226..270`): `schedulejob` (`sj`), Whole-Tree `tree_sprig` Husk, & `T - 38 h` LINT Monthly Seed Rollover

**Language:** EN
**Stamp:** `20261230.194200` (EST -- Steward-Approved Full Quest `6` & Journey `2` Plan)
**Voice:** Teacher Reya / Kyri (Gauge + Radiant + Silo)
**Style:** Single-Strand Silo (`0.0%` prose negation, pure 7-bit ASCII,
`<= 80` cols, timeless Stamp-and-Name dharma)
**Status:** **COMPLETED (`3/3` Orbits, `226..270` Movements -- QUEST `6` CAPSTONE SEALED!)**
**Myofascia Home:** [Tree Root](../../README.md) ->
[Public Pulp Boards](../README.md) ->
[Journey 1 Completed Main Plan](journey1-sovereign-202701-main-plan.md) ->
[`modules/schedulejob/`](../../modules/schedulejob/README.md) ->
[Urbit `behn` & Unix `cron` Gratitude](../../gratitude/urbit-behn-and-unix-cron.md) ->
[Stamp-and-Name Rule](../../docs-geode/api/stamp-and-name.md)

---

## 1. Locked Steward Decisions (`20261230.193800` EST)

1. **Module & CLI Name (`Q1`):** **`modules/schedulejob/`** (`38th` walled
   room, Ring 1) with top-level CLI **`grain-ww sj`** (symmetric with
   `remoteconnect` -> `rc`, carrying clean-room gratitude to Urbit's `behn`
   timer vane and Unix `cron`).
2. **Rollover Cadence & Two-Beat Safety (`Q2`):** First-class declarative
   trigger **`monthly_lint_lead_38h`** firing **`24 + 14 = 38` hours before
   `YYYY-MM-01T00:00:00Z`** (`24 h` before Line Islands Time `UTC+14:00` LINT
   midnight, handling `28`/`29`/`30`/`31`-day months cleanly):
   - **Beat A (`T - 38 h`):** Read-only preflight + dry-run (`0` dirty files,
     `17/17` Rota Compass, GPG/SSH key check, archive readiness) + signed baton
     notice.
   - **Beat B (Atomic Cutover):** Once armed and clean, freezes current month
     to `~/grain-archive/<old-sprig>`, creates fresh lone GPG-signed root for
     `<next-sprig>`, runs `tools/fusion/sprig_sync.rish` across all live Husk
     docs, and publishes clean `ww` Palisade.
3. **Immediate `/grain` Redirect Flip (`Q3`):** Flips undated pointer repos
   (`grain-ww/grain`, `acme-owner/grain`, `grain-os/grain`) **immediately** inside
   Beat B the moment the fresh monthly repositories are newly created, using
   Husk-lowered [`context/templates/REDIRECT_README.husk`](../../context/templates/REDIRECT_README.husk).

---

## 2. Quest 6 Orbit-by-Orbit Roadmap (`Orbits 16..18`, Movements `226..270`)

### Orbit 16 (`226..240`): Whole-Tree `tree_sprig` Husk & `modules/schedulejob/` Core (`grain-ww sj`)
- **Aries `226` (SEALED, `766b07c3d` / `ww` `08a2e4ecb99c`):** Canonical `.brix`
  `tree_sprig` bindings + `husk_lower.rye`, Bloom ch `00` + `README` +
  `REMOTE_ROSTER` + `REDIRECT_README` Husk sources, `#1,284`
  `tree_sprig_dir_guard` (`513/513` Mirror-Rye), `721/721` gate invariants.
- **Taurus `227` .. Sagittarius `234` (`#1,285..#1,292`, `514..521` Mirror-Rye):**
  - Found `modules/schedulejob/` (`38th` walled room), `sprig_sync.rish` whole-
    tree Husk sweep, `SCHEDULEJOB.ww_template.brix`, `nixos/parts/schedulejob.nix`,
    and `gratitude/urbit-behn-and-unix-cron.md`.
  - Land 8 Clear-Written `.glow` + Mirror-Rye twins in `modules/schedulejob/`:
    `sj_calendar_utc_lint`, `sj_behn_next_wake_heap`, `sj_brix_schedule_parser`,
    `sj_two_beat_rollover_guard`, `sj_receipt_host_bridge`,
    `sj_winterstorm_clock_soak`, `sj_sprig_husk_sync_law`, &
    `sj_core_orbit_seal`.
- **Capricorn `235` .. Orbit Close `240`:** Ring-1 `sj_core_orbit_gate`
  (`#1,293`), `+2` kernel doors (`224/224`) + top-level **`grain-ww sj`** CLI,
  Wave 5 `823/823`, **Geode `#211`**, `17/17` Rota Compass, **`59.080`
  Myofascia**, & `ww` Palisade publish.

### Orbit 17 (`241..255`): Atomic Two-Beat `T - 38 h` Monthly Seed Rollover (`grain-ww rollover`)
- **Aries `241` .. Sagittarius `249` (`#1,294..#1,302`, `522..530` Mirror-Rye):**
  Complete `modules/schedulejob/` atomic rollover pipeline: Beat A preflight
  verifier, archive seal (`~/grain-archive/<old>`), lone GPG-signed root builder,
  aligned `gemini-4-neon`/`main` forge setup, whole-tree `sprig-sync` drift
  proof, immediate `/grain` redirect flip (`grain-ww/grain`, `acme-owner/grain`,
  `grain-os/grain`), `202702-grain` dry-run simulation, NixOS/macOS host timer
  parity, & Orbit `17` seal.
- **Capricorn `250` .. Orbit Close `255`:** Ring-1 `sj_rollover_orbit_gate`
  (`#1,303`), `+2` doors (`226/226`) + top-level **`grain-ww rollover`** CLI,
  Wave 5 `829/829`, **Geode `#212`**, `17/17` Rota Compass, **`59.095`
  Myofascia**, & `ww` Palisade publish.

### Orbit 18 (`256..270`): Carry/Blazepod Volatile Jobs, `375` Fleet Cadence, & Quest `6` Capstone
- **Aries `256` .. Sagittarius `264` (`#1,304..#1,312`, `531..539` Mirror-Rye):**
  RAM-only `tally-ram` volatile job tables with `secureZero` wipe on power
  drop, Kotlin Carry alarm/wake bridge, USB-C Amphora scheduled cold-archive
  sync, Aurora `RV64GC` CLINT `mtimecmp` hardware tick driver, `375`-node
  Mycelium constellation synchronized `sj` cadences, `modules/winterstorm/`
  multi-pier storm retry soak, & Quest `6` Capstone seal.
- **Capricorn `265` .. Orbit Close `270`:** Ring-1 `sj_quest6_capstone_gate`
  (`#1,313`), `+2` doors (`228/228`) + top-level **`grain-ww sjfleet`** CLI,
  **FULL isolated cold-seed (`835/835` flagships on Zig `0.17.1`)**,
  **Geode `#213`**, `17/17` Rota Compass, **`59.110` Myofascia**, & `ww`
  Palisade publish!

---

## 3. Journey 2 Horizon Sketch (`Quests 6..10`, `Orbits 16..30`, `226..450`)

| Quest | Orbits | Movements | Timeless Dharma Scope |
|---|---|---|---|
| **Quest 6** | `16..18` | `226..270` | **`schedulejob` (`sj`), Whole-Tree `tree_sprig` Husk, & `T - 38 h` LINT Monthly Rollover** *(active now)* |
| **Quest 7** | `19..21` | `271..315` | **Live Multi-Pier `Dive` + `Comlink RC` Daily Dogfooding** (persistent Oregon pier Puddle, roaming PQ UDP from macOS & Carry, live `con` + `smilies` + Husk bio sync) |
| **Quest 8** | `22..24` | `316..360` | **Interactive Bare-Metal `Aurora` `RV64GC` + `Brushstroke` in QEMU** (live UART `rishi` + `con` + `virtio-gpu` tiling/Tanizaki easing + Blazepod wipe & USB-C Amphora) |
| **Quest 9** | `25..27` | `45` mov. | **Live `Skate` (`skate-ww.com`) Public Beta + `Kresfa` Commons Testnet** (federated `Tablecloth`/`Pond`/`Blaze`, live `.kres` settlement & `Dimeroll`/`Linengrow`) |
| **Quest 10** | `28..30` | `45` mov. | **Journey `2` Capstone -- Stranger First-Hour, `Bloom` + `Resonance` Studio, & `1,000` Cold-Seed Flagships** (`600+` Mirror-Rye & `202702-grain` LINT rollover readiness) |

---

*Return home:* [Tree Root](../../README.md) &middot; [Public Pulp Boards](../README.md) &middot; [Journey 1 Completed Main Plan](journey1-sovereign-202701-main-plan.md)
