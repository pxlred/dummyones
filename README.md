# Auvalys GPL Analysis

**Page:** https://realidkroo-pixel.github.io/dummyones/ (English / Bahasa Indonesia)

> **Made with AI assistance.** This analysis was carried out with the help of Claude, an AI model made by Anthropic, at the request of the repository owner. AI can make mistakes: every finding links to the data and scripts in this repository so you can check it. Not legal advice.
>
> **Dibuat dengan bantuan AI.** Analisis ini dikerjakan dengan bantuan Claude, model AI buatan Anthropic, atas permintaan pemilik repositori. AI bisa keliru: setiap temuan ditautkan ke data dan skrip di repositori ini agar bisa diperiksa. Bukan nasihat hukum.

## Summary

The developer of Auvalys (DAPZ.DEV) says the app is "ga dari base manapun" ("not from any base"). The code says otherwise:

- **Auralys**, the developer's previous app, is a GitHub fork of [Metrolist](https://github.com/MetrolistGroup/Metrolist) (GPL-3.0) described as "based on Metrolist (GPL-3.0)". 495 of its 997 source files are Metrolist files.
- **Auvalys 5.0.0** still contains Auralys code: the `auralys-sync-v1` sync protocol, the sound-style presets, the 20 launcher icon names, and DAPZ.DEV's own edit to Metrolist's song-info screen.
- Metrolist's work reaches Auvalys through Auralys: the song-info screen, the AI provider list, the CSV export, the visionOS client, AutoEQ, 402 code strings and 24 Indonesian translations by Metrolist volunteers.
- Auvalys ships as "closed-source software by DAPZ.DEV" with no source code, after Metrolist issue [#5149](https://github.com/MetrolistGroup/Metrolist/issues/5149) had already reported Auralys for the same problem.

## Ringkasan

Pengembang Auvalys (DAPZ.DEV) menyatakan aplikasinya "ga dari base manapun". Kodenya menunjukkan hal lain:

- **Auralys**, aplikasi sebelumnya, adalah fork GitHub dari [Metrolist](https://github.com/MetrolistGroup/Metrolist) (GPL-3.0) dengan deskripsi "based on Metrolist (GPL-3.0)". 495 dari 997 file kodenya adalah file Metrolist.
- **Auvalys 5.0.0** masih memuat kode Auralys: protokol sinkronisasi `auralys-sync-v1`, preset gaya suara, 20 nama ikon peluncur, dan editan DAPZ.DEV pada layar info lagu Metrolist.
- Karya Metrolist sampai ke Auvalys lewat Auralys: layar info lagu, daftar penyedia AI, ekspor CSV, klien visionOS, AutoEQ, 402 string kode, dan 24 terjemahan Indonesia buatan relawan Metrolist.
- Auvalys didistribusikan sebagai "closed-source software by DAPZ.DEV" tanpa kode sumber, setelah issue Metrolist [#5149](https://github.com/MetrolistGroup/Metrolist/issues/5149) melaporkan masalah yang sama pada Auralys.

## Repository layout

| Path | Contents |
|---|---|
| `index.html` | The bilingual GitHub Pages site |
| `evidence/claims/` | Screenshots of the developer's public channel posts |
| `evidence/screenshots/` | Metrolist vs Auvalys screen pairs |
| `evidence/excerpts/` | Side-by-side code excerpts (Metrolist, Auralys, decompiled Auvalys) |
| `evidence/data/` | Hashes, certificates, commit list and every comparison result (`summary.json` has the headline numbers) |
| `scripts/` | `reproduce.sh` and `compare.py` to regenerate `evidence/data/` |

## Reproduce

```sh
scripts/reproduce.sh /path/to/Auvalys-5.0.0.apk [/path/to/auralys.4.1.0.final.apk]
```

The APKs and full decompiled sources are not redistributed here. Check your copy against the SHA-256 hashes in `evidence/data/apk_identities.txt`.

## Corrections

If a finding is wrong, or the developer publishes the source code, please open an issue.
