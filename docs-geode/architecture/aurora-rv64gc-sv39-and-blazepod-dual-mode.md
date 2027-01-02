# Bare-Metal Aurora `RV64GC` Sv39 & Blazepod Dual-Mode Bring-Up

**Language:** EN
**Stamp:** `20261230.154227` (EST)
**Voice:** Teacher Reya & Kyri (Radiant + Gauge + Outreach)
**Style:** `0.0%` prose negation (`radiant_zero_neg_check`), pure 7-bit ASCII,
`<= 80` columns, timeless Stamp-and-Name dharma
**Geode:** `#197 / 197`
**Home:** [Tree Root](../../README.md) | [Docs Geode](../README.md) |
[Complete System & CLI Atlas](grain-complete-system-and-cli-reference.md)

---

## 1. Welcome: Ring-0 Open RISC-V Silicon From Reset to Custody

Grain grows from Ring-0 open RISC-V silicon (`modules/aurora/`) upward with
zero ambient authority. This crystal documents the nine Ring-0 Clear-Written
hardware contracts sealed on metal by
[`aurora_baremetal_bringup_gate.rye`](../../modules/aurora/aurora_baremetal_bringup_gate.rye)
(wired at `grain-ww service aurorabootgate` and `grain-ww aurora`):

```sh
./tools/.build/grain-ww aurora --help
./tools/.build/grain-ww aurora --selftest
./tools/.build/grain-ww service aurorabootgate --selftest
```

---

## 2. Nine Ring-0 Aurora `RV64GC` & Blazepod Pillars (`#1,144..#1,152`)

| # | Timeless Ring-0 Bion (`modules/aurora/`) | Silicon & Custody Invariant |
|---|---|---|
| 1 | [`aurora_sv39_asid_table.glow`](../../modules/aurora/aurora_sv39_asid_table.glow) | Sv39 3-level ASID isolation & W^X zero-overlap |
| 2 | [`aurora_sbi_hart_lifecycle.glow`](../../modules/aurora/aurora_sbi_hart_lifecycle.glow) | OpenSBI HSM multi-hart boot, suspend, & clean reset |
| 3 | [`aurora_plic_priority_router.glow`](../../modules/aurora/aurora_plic_priority_router.glow) | PLIC external interrupt priorities & claim/complete |
| 4 | [`aurora_clint_mtime_horizon.glow`](../../modules/aurora/aurora_clint_mtime_horizon.glow) | CLINT monotonic `mtime`/`mtimecmp` cross-hart clock |
| 5 | [`aurora_qemu_virt_elf_boot.glow`](../../modules/aurora/aurora_qemu_virt_elf_boot.glow) | QEMU `virt` ELF64 (`EM_RISCV=243`) Zig `0.17.1` boot |
| 6 | [`aurora_tally_ram_volatile.glow`](../../modules/aurora/aurora_tally_ram_volatile.glow) | Blazepod `tally-ram` volatile RAM-only zeroize law |
| 7 | [`aurora_tally_vn_superblock.glow`](../../modules/aurora/aurora_tally_vn_superblock.glow) | Blazepod `tally-vn` SHA3-256 WAL & A/B superblocks |
| 8 | [`aurora_caravan_pmp_fence.glow`](../../modules/aurora/aurora_caravan_pmp_fence.glow) | Hardware RISC-V PMP regions locking Ring-0 firmware |
| 9 | [`aurora_baremetal_bringup_seal.glow`](../../modules/aurora/aurora_baremetal_bringup_seal.glow) | Composite `9/9` Ring-0 RV64GC & Blazepod bring-up seal |

---

## 3. Return Home & Neighboring Myofascia

- [Tree Root (`README.md`)](../../README.md)
- [Docs Geode Index (`docs-geode/README.md`)](../README.md)
- [Aurora Module (`modules/aurora/README.md`)](../../modules/aurora/README.md)
- [Blazepod Hardware (`blazepod/README.md`)](../../blazepod/README.md)
- [Journey 1 Main Plan](../../active-pulp-ww/projects/journey1-sovereign-202701-main-plan.md)
