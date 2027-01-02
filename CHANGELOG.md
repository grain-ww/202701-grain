# Changelog

**Language:** EN
**Stamp:** `20261230.135840` (EST -- **`202701-grain` Epoch Launch**, Two-Field Palisade Disclosure)
**Voice:** Kyri
**Style:** Gauge + Radiant (`0.0%` prose negation, pure 7-bit ASCII)
**Status:** Living (`Room: checkable` -- projected cleanly to public seed `ww`)
**Home:** [Tree Root](README.md) &middot; [MAP](MAP.md) &middot;
[Orbit Harvest Ledgers](active-development-ww/README.md) &middot;
[The First Hour](docs-geode/tutorials/the-first-hour.md)

---

## Two Fields, One Honest Record

Grain distinguishes between the **private working pier** and the **public
Palisade seed (`ww`)** so that citizen privacy and public verifiability both
hold at once:

- **Public Seed (`grain-ww/202701-grain`, `gemini-4-neon` default & `main` aligned):**
  Publishes on every `15`th-movement Orbit Close as a verified, single-commit
  **Palisade** snapshot (`publish-seed.rish`). Running `git log` on a public
  `ww` clone shows **one clean squashed Palisade commit** per published wave
  (with zero private operator paths, emails, or personal files in history).
  Provenance and continuity travel openly inside the tree itself:
  - **Epoch Lineage (`202701-grain` from frozen `202612-grain`):**
    `202701-grain` opens from a lone GPG-signed root commit on `gemini-4-neon`
    (default branch, with `main` aligned and zero side branches), resetting
    Calfive cleanly to Movement `1`, Orbit `1`, Quest `1`, Journey `1`, Section
    `1`, Chapter `1` while pointing explicitly back to frozen `202612-grain`
    (`2,340` signed commits, private SHA `5a07b074fa253be321730b74a9b25adc4643b529`,
    public `ww` Palisade `af974ef3e4f319b952e470c251b835bd01e69fed`, see
    [Geode `#195`](docs-geode/architecture/sovereign-production-stack-and-epoch-handoff.md)).
  - **[`active-development-ww/README.md`](active-development-ww/README.md)** --
    chronological **Orbit Harvest Ledgers** (`orbit-126-harvest.md` through
    `orbit-156-harvest.md` and onward into `202701-grain`) recording every
    movement, bion, cold-seed timing, and Geode crystal added in each orbit.
  - **Executable Witnesses & Fusion Closure (`tools/`, `modules/sundial/`):**
    every claim on the front door is backed by live metal witnesses you can
    run on your own CPU inside [The First Hour](docs-geode/tutorials/the-first-hour.md),
    plus deterministic SHA3-256 `fusion_sow` (`IDENT_CLEAN`, `NO_PERSONAL`).
- **Private Working Pier (personal operator field, withheld from `ww`):**
  Every individual movement commit on the private working branch carries a
  full GPG signature, chronological stamp, and sign prefix (`Aries` through
  `Orbit Close`), accompanied by local operator session logs withheld by
  `template-manifest.kyri`.

## On Versions

Grain uses monotonic chronological stamps (`YYYYMMDD.HHMMSS` -- later is
always a larger number, zero semver guesswork; see
[`docs-geode/api/chronological-versioning.md`](docs-geode/api/chronological-versioning.md))
and stands in its **`incense`** stewardship watch. When tagged public releases
cut, each release tag anchors both a clean Palisade snapshot and its signed
Orbit Harvest Ledger.

*May the record stay honest, and may every claim be runnable on your own metal.*
