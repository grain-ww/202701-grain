# Remote Roster -- Canonical Remotes (`xy`, `ww`, & `/grain` Pointers)

**Language:** EN
**Now Stamp:** `20261230.183500` (EST)
**Voice:** Reya / Kyri (`Synonym` twin companion voices)
**Style:** Gauge + Radiant (`0.0%` prose negation, verified by
`grain-ww radiant-check`)
**Generated From:** [`REMOTE_ROSTER.husk`](REMOTE_ROSTER.husk) + root
[`.brix`](../.brix) (`tree_sprig 202701-grain`)
**Front Doors:** [`../README.md`](../README.md) |
[`../LEXICON.md`](../LEXICON.md) | [`SPELLBOOK.md`](SPELLBOOK.md)
**Status:** Living (`Room: checkable` -- authoritative roster of Git remotes
and public pointer repositories)

---

## 1. Active Remotes in This Checkout (`202701-grain`)

| Remote | Forge Repository | Role & Custody |
|---|---|---|
| **`xy`** | `git@github.com:acme-owner/202701-grain.git` | **Anointed Private / Field Ordering Remote:** Holds full OpenPGP-signed development history (`gemini-4-neon` active bench branch, `main` aligned spine; frozen `202612-grain` & elder archives preserved in `~/grain-archive/`). |
| **`ww`** | `git@github.com:grain-ww/202701-grain.git` | **Depersonalized Public `Palisade` Seed (`202701-grain`):** Single-commit parentless projection built from [`../template-manifest.kyri`](../template-manifest.kyri), verified clean by `grain-ww palisade-gate`, and published exclusively via [`../publish-seed.rish`](../publish-seed.rish). |

---

## 2. Undated `/grain` Single-README Pointer Repositories

Maintained identically in one pass by
[`../publish-redirect.rish`](../publish-redirect.rish) (`1` orphan commit, `1`
Husk-lowered `README.md` from
[`templates/REDIRECT_README.husk`](templates/REDIRECT_README.husk)), guiding
visitors straight to **`https://github.com/grain-ww/202701-grain`**:

| Pointer Repository | Target |
|---|---|
| `https://github.com/grain-ww/grain` | Redirects to `https://github.com/grain-ww/202701-grain` |
| `https://github.com/grain-os/grain` | Redirects to `https://github.com/grain-ww/202701-grain` |
| `https://github.com/acme-owner/grain` | Redirects to `https://github.com/grain-ww/202701-grain` |

---

## 3. Push Discipline

1. **Daily Bench Sends (`xy`):** Always OpenPGP-signed (`git commit -S`) and
   fast-forward pushed to `origin` (`git push origin gemini-4-neon`
   with `main` aligned), keeping full field history inside `xy`.
2. **Public Seed Projection (`ww`):** Run
   `languages/rishi/bin/rishi run publish-seed.rish` (dry-run confirmation)
   followed by `languages/rishi/bin/rishi run publish-seed.rish --force-seed`
   (publishes solely the single clean parentless `Palisade` commit to
   `grain-ww/202701-grain`).
3. **Pointer Refresh (`/grain`):** Run
   `languages/rishi/bin/rishi run publish-redirect.rish --push`.

---

*May every key stay in its rightful hand, every public seed prove itself clean
ahead of release, and every pointer lead travelers straight to the living well.*
