# Auvalys GPL Analysis

**Page:** https://pxlred.github.io/dummyones/ (English / Bahasa Indonesia)

> **Made with AI assistance.** This analysis was made by keikosama ([github.com/realidkroo](https://github.com/realidkroo)) with the help of Claude, an AI model made by Anthropic. AI can make mistakes: every finding links to the data and scripts in this repository so you can check it. Not legal advice.
>
> **Dibuat dengan bantuan AI.** Analisis ini dibuat oleh keikosama ([github.com/realidkroo](https://github.com/realidkroo)) dengan bantuan Claude, model AI buatan Anthropic. AI bisa keliru: setiap temuan ditautkan ke data dan skrip di repositori ini agar bisa diperiksa. Bukan nasihat hukum.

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

## Privacy and security / Privasi dan keamanan

Auvalys may take you to a Google sign-in page inside the app (and Spotify / Apple Music sign-ins). It reads the resulting session cookies, has its own server (`srv.auvalys.id`, address stored encrypted in the app) that receives backups, listening stats and a "taste" profile if you create an account, and installs its own updates without asking on Android 12+. Because it is closed source, nobody outside the developer can check what is done with that data. Details with file and line references: [`evidence/data/privacy_security_findings.md`](evidence/data/privacy_security_findings.md).

## Credit the original creators / Cantumkan kredit pembuat asli

GPL-3.0 requires the Auralys/Auvalys developer to publish the complete source of every distributed version and to credit Metrolist on every website, download page and in the app's About screen, with the license and a source link. Listing Metrolist's maintainers as Auralys "collaborators" (as the Auralys 4.1.0 About screen does) is not a credit to Metrolist.

## Repository layout

| Path | Contents |
|---|---|
| `index.html` | The bilingual GitHub Pages site |
| `evidence/claims/` | Screenshots of the developer's public channel posts |
| `evidence/screenshots/` | Metrolist vs Auvalys screen pairs |
| `evidence/excerpts/` | Side-by-side code excerpts (Metrolist, Auralys, decompiled Auvalys) |
| `evidence/data/` | Hashes, certificates, commit list and every comparison result (`summary.json` has the headline numbers) |
| `apk/` | The two analyzed APKs (hashes in `evidence/data/apk_identities.txt`) |
| `decompiled/` | Full jadx output of Auvalys 5.0.0 and Auralys 4.1.0 (native `.so` libraries omitted; they are inside the APKs) |
| `scripts/` | `reproduce.sh` and `compare.py` regenerate `evidence/data/`; `build_code_compare.py` rebuilds the exact code comparison on the page |

## Reproduce

```sh
scripts/reproduce.sh /path/to/Auvalys-5.0.0.apk [/path/to/auralys.4.1.0.final.apk]
```

The APKs are in `apk/` and their decompiled code in `decompiled/`. If you use your own copy of an APK, check it against the SHA-256 hashes in `evidence/data/apk_identities.txt`.

## Who are you? / Anda siapa?

- **Metrolist developers:** you hold the copyright and are the only ones who can enforce GPL-3.0. Everything needed to verify is here.
- **Auvalys / Auralys developer:** publishing the complete source of every distributed version under GPL-3.0, with Metrolist credited, resolves this. Corrections are welcome via issues.
- **Auvalys users:** consider open alternatives, in this order: 1. [Metrolist](https://github.com/MetrolistGroup/Metrolist), 2. [BitChord](https://github.com/kushagrasinghx/BitChord), 3. the official [YouTube Music](https://play.google.com/store/apps/details?id=com.google.android.apps.youtube.music) app.

## Contact and corrections / Kontak dan koreksi

Analysis by **keikosama** · Discord: [keikosama](https://discord.com/users/916304354070388736) · GitHub: [realidkroo](https://github.com/realidkroo)

If a finding is wrong, or the developer publishes the source code, contact keikosama on Discord or open an issue.
