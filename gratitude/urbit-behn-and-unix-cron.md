# Clean-Room Gratitude: Urbit `behn` Timer Vane & Unix `cron`

**Language:** EN
**Stamp:** `20261230.194200` (EST -- `modules/schedulejob/` Founding Gratitude)
**Voice:** Teacher Reya / Kyri (Radiant + Gauge, `0.0%` prose negation)
**Myofascia Home:** [Tree Root](../README.md) ->
[Gratitude Index](README.md) ->
[`modules/schedulejob/`](../modules/schedulejob/README.md) ->
[Journey 2 / Quest 6 Plan](../active-pulp-ww/projects/journey2-schedulejob-and-sovereign-rollover-plan.md)

---

## 1. What We Honor & Thank

Grain's [`modules/schedulejob/`](../modules/schedulejob/README.md) (`grain-ww
sj`) is authored clean-room in Clear-Written Glow and Rye, standing on the
shoulders of two enduring timing designs we study with gratitude:

1. **Urbit's `behn` Timer Vane (`urbit/urbit`, MIT License):** Thank you to the
   Urbit stewards for showing how an operating system can manage every future
   wake-up through a single deterministic, ordered timer queue (`wait`, `rest`,
   `wake`) with one explicit next-alarm boundary passed cleanly to the host
   runtime.
2. **Unix `cron` (Ken Thompson's Version 7 Unix `cron` & Paul Vixie's `cron`):**
   Thank you to Ken Thompson, Brian Kernighan, Dennis Ritchie, and Paul Vixie
   for proving across five decades that plain human-readable text schedules can
   keep servers, backups, and community infrastructure dependable around the
   clock.

---

## 2. How Grain Reimagines Scheduling Clean-Room

Following Grain's [Silo Technique](../context/SILO_TECHNIQUE.md) and
[TAME Guidance](../context/TAME_CORE.md), `modules/schedulejob/` (`grain-ww
sj`) keeps zero copied upstream code and unites both lessons under explicit
bounds:

- Static `64`-slot min-heap (`behn`-style single next-wake discipline, zero
  background daemon surprise).
- Plain declarative `.brix` job cards (`SCHEDULEJOB.ww_template.brix`) plus
  native `monthly_lint_lead_38h` (`UTC+14:00` Line Islands Time + `24 h` lead)
  so monthly immutable seeds ship cleanly ahead of every timezone on Earth.
- SHA3-256 + Ed25519 Blaze execution receipts and full `modules/winterstorm/`
  clock-jump and leap-year deterministic simulation fuzzing.

---

*May every dependable timepiece that came before us be thanked plainly, and may
every scheduled work in Grain run on honest, inspectable ticks.*
