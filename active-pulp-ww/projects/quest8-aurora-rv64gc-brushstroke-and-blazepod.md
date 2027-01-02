# Quest 8 Main Plan (`Orbits 22..24`, `316..360`): Interactive Bare-Metal `Aurora` `RV64GC`, `Brushstroke` in QEMU, & `Blazepod` Field Kit

**Language:** EN
**Stamp:** `20261230.213500` (EST -- Fully Planned Next Quest Opening After Quest `7` Capstone `315`)
**Voice:** Teacher Reya / Kyri (Gauge + Radiant + Silo)
**Style:** Single-Strand Silo (`0.0%` prose negation, pure 7-bit ASCII,
`<= 80` cols, timeless Stamp-and-Name dharma)
**Status:** **ACTIVE (TOP PRIORITY -- Ready to Launch Orbit `22`, Movement `316`!)**
**Myofascia Home:** [Tree Root](../../README.md) ->
[Public Pulp Boards](../README.md) ->
[Quest 7 Completed Plan](quest7-zero-python-comlink-rc-and-live-dive.md) ->
[Quest 6 Completed Plan](journey2-schedulejob-and-sovereign-rollover-plan.md) ->
[MAP](../../MAP.md)

---

## 1. Dharma Essence & Zero-Python Glow-First Discipline

Quest `8` moves Grain from host-accelerated Linux execution to **interactive
bare-metal open RISC-V silicon inside QEMU `virt` `RV64GC`**, authored 100%
Glow-first with zero Python across all `45` movements (`Orbits 22..24`,
`316..360`) and following strict Sameness Macro zero-overlap boundaries.

---

## 2. Full Movement-Level Quest 8 Roadmap (`Orbits 22..24`, `316..360`)

### Orbit 22 (`316..330`, Ring-0 `modules/aurora/`): Interactive Bare-Metal `Aurora` `RV64GC` Boot in QEMU
- **Aries `316` (`#1,344`, `567` Mirror-Rye):** `aurora_qemu_virt_boot_elf` --
  OpenSBI handoff & freestanding `RV64GC` ELF64 entry at `0x8020_0000`.
- **Taurus `317` (`#1,345`, `568`):** `aurora_sv39_page_table_map` -- 3-level
  Sv39 virtual memory W^X page tables with zero RWX pages.
- **Gemini `318` (`#1,346`, `569`):** `aurora_uart16550_console_io` --
  MMIO 16550 UART interactive serial console ring over `Chipring`.
- **Cancer `319` (`#1,347`, `570`):** `aurora_plic_trap_dispatch` -- PLIC
  external interrupt & synchronous trap vector isolation.
- **Leo `320` (`#1,348`, `571`):** `aurora_clint_sj_tick_bridge` -- real
  RISC-V CLINT `mtimecmp` hardware ticks driving `modules/schedulejob/`.
- **Virgo `321` (`#1,349`, `572`):** `aurora_rishi_repl_prompt` -- interactive
  Ring-0/Ring-1 `rishi` prompt running directly over QEMU `virt` UART.
- **Libra `322` (`#1,350`, `573`):** `aurora_caravan_hart_airlock` -- Caravan
  capability isolation across bare-metal RISC-V tasks.
- **Scorpio `323` (`#1,351`, `574`):** `aurora_winterstorm_trap_soak` --
  Winterstorm fault-injection soak across page faults, timer skew, & UART drops.
- **Sagittarius `324` (`#1,352`, `575`):** `aurora_qemu_boot_orbit_seal` --
  Orbit `22` Ring-0 interactive boot seal (`575/575` Mirror-Rye!).
- **Capricorn `325` .. Orbit Close `330`:** `#1,353` live metal gate, `+2`
  doors (`236/236`) + **`grain-ww auroravirt`** CLI (`42` CLIs), Wave 5
  `859/859`, **Geode `#217`**, `17/17` Rota Compass, **`59.170` Myofascia**, &
  `ww` Palisade publish.

### Orbit 23 (`331..345`, `modules/brushstroke/`): Live `virtio-gpu` `Brushstroke` & `Conifer` (`con`) Inside `Aurora`
- **Aries `331` (`#1,354`, `576`):** `virtio_gpu_scanout_init` -- bare-metal
  `virtio-gpu` MMIO queue & double-buffered RLCD scanout setup.
- **Taurus `332` (`#1,355`, `577`):** `brushstroke_oat_palette_blit` -- Oat /
  Hibiscus / Lavender deterministic pixel blit with zero floating-point drift.
- **Gemini `333` (`#1,356`, `578`):** `brushstroke_tanizaki_60hz_fb` --
  Tanizaki calm easing frames bounded to `16.6 ms` damage rectangles.
- **Cancer `334` (`#1,357`, `579`):** `brushstroke_bsp_tile_virtio` --
  zero-Wayland BSP window tiling directly on bare-metal `virtio-gpu`.
- **Leo `335` (`#1,358`, `580`):** `conifer_baremetal_piece_rope` -- fixed-
  garden `con` piece-rope editor running freestanding on `Aurora`.
- **Virgo `336` (`#1,359`, `581`):** `conifer_kakoune_key_dispatch` -- full
  multi-selection Kakoune-equivalent keybindings over `virtio-input`.
- **Libra `337` (`#1,360`, `582`):** `brushstroke_smilies_bitmap_fb` --
  trademark-free `smilies` pixel atlas rendered on `virtio-gpu`.
- **Scorpio `338` (`#1,361`, `583`):** `brushstroke_winterstorm_fb` --
  Winterstorm frame-drop, resize, and input-burst soak.
- **Sagittarius `339` (`#1,362`, `584`):** `brushstroke_virtio_orbit_seal` --
  Orbit `23` bare-metal compositor & `con` seal (`584/584` Mirror-Rye!).
- **Capricorn `340` .. Orbit Close `345`:** `#1,363` live metal gate, `+2`
  doors (`238/238`) + **`grain-ww virtiogpu`** CLI (`43` CLIs), Wave 5
  `865/865`, **Geode `#218`**, `17/17` Rota Compass, **`59.185` Myofascia**, &
  `ww` Palisade publish.

### Orbit 24 (`346..360`, `modules/amphora/` — Quest `8` Capstone): Real `Blazepod` Dual-Mode & USB-C `Amber`/`Amphora`
- **Aries `346` (`#1,364`, `585`):** `blazepod_tally_ram_power_wipe` --
  RAM-only `tally-ram` power-drop wipe proving zero disk touches.
- **Taurus `347` (`#1,365`, `586`):** `blazepod_tally_vn_ab_superblk` --
  crash-safe SHA3-256 WAL A/B superblock recovery on `tally-vn`.
- **Gemini `348` (`#1,366`, `587`):** `amber_cold_pack_merkle_seal` --
  content-addressed `Amber` cold tree packs for offline archival.
- **Cancer `349` (`#1,367`, `588`):** `amphora_usbc_beacon_xfer` -- USB-C PD
  power+data beacon transfer between Carry tablet and Galaxy/Star pier.
- **Leo `350` (`#1,368`, `589`):** `blazepod_sj_scheduled_archive` --
  `grain-ww sj` scheduled `Amber`/`Amphora` archive snapshots & revived
  **`grain-ww blaze bin`** recycling-bin fold (`stage`/`list`/`restore`/`purge
  --steward-nib`, rendering `mitra-shed/shed-prep.md` from Blaze SHA3 facts).
- **Virgo `351` (`#1,369`, `590`):** `blazepod_pq_boot_attestation` --
  post-quantum Ed25519 + SHA3-WOTS+ hardware boot measurement.
- **Libra `352` (`#1,370`, `591`):** `blazepod_winterstorm_powercut` --
  Winterstorm mid-write power-cut & cable-yank storm recovery soak.
- **Scorpio `353` (`#1,371`, `592`):** `quest8_to_quest9_handoff` -- clean
  handoff baton to **Quest `9`** (Live `Skate` Beta + `Kresfa` Commons Testnet).
- **Sagittarius `354` (`#1,372`, `593`):** `quest8_blazepod_capstone_seal` --
  Quest `8` Capstone seal (`593/593` Mirror-Rye!).
- **Capricorn `355` .. Orbit Close `360`:** `#1,373` Quest `8` Capstone gate,
  `+2` doors (`240/240`) + **`grain-ww blazepodlive`** CLI (`44` CLIs), **FULL
  isolated cold-seed (`871/871` flagships on Zig `0.17.1`)**, **Geode `#219`**,
  `17/17` Rota Compass, **`59.200` Myofascia**, & `ww` Palisade publish!

---

## 3. Quest 9 & Quest 10 Remaining Journey 2 Horizon (`361..450`)

- **Quest `9` (`Orbits 25..27`, `45` mov.):** Live `Skate` (`skate-ww.com`)
  Public Beta + `Kresfa` (`.kres`) Commons Testnet + `Dimeroll`/`Linengrow`
  real-socket clearing (`620` Mirror-Rye, `246` doors, `889` cold-seed).
- **Quest `10` (`Orbits 28..30`, `45` mov.):** Journey `2` Capstone -- True
  Stranger First-Hour, Interactive `Bloom` + `Resonance` Studio Release, &
  `1,000`-class Cold-Seed Readiness + `202702-grain` LINT Rollover (`647`
  Mirror-Rye, `252` doors, `59.290` Myofascia).

---

*Return home:* [Tree Root](../../README.md) &middot; [Public Pulp Boards](../README.md) &middot; [Quest 7 Completed Plan](quest7-zero-python-comlink-rc-and-live-dive.md)
