#!/usr/bin/env python3
"""
Builds the "Code comparison" section of index.html from the real source files,
so every line shown on the page is copied verbatim with its true line number.

Env: METRO_OLD (Metrolist e6fea3b36 snapshot), AURALYS (zouvaa040/Auralys @ 1045b0af),
     INNERTUBEX (MetrolistGroup/innertubex @ a9f8bef9), REPO (this repository root).
Replaces everything between <!-- CODE-CMP:START --> and <!-- CODE-CMP:END --> in index.html.
"""
import html
import os
import re

METRO_OLD = os.environ["METRO_OLD"]
AURALYS = os.environ["AURALYS"]
INNERTUBEX = os.environ["INNERTUBEX"]
REPO = os.environ["REPO"]

U_METRO = "https://github.com/MetrolistGroup/Metrolist/blob/e6fea3b36c68841bad21daa6252e1d69ecd3afbe/"
U_AURALYS = "https://github.com/zouvaa040/Auralys/blob/1045b0af42084247ccbfb6a90ccd4c5a818e35a7/"
U_ITX = "https://github.com/MetrolistGroup/innertubex/blob/a9f8bef9c3a398e4e9821d7eeccaef0391cd7c9c/"
U_SELF = "https://github.com/pxlred/dummyones/blob/main/"

ML = "app/src/main/kotlin/com/metrolist/music/"
AV = "decompiled/auvalys-5.0.0/sources/defpackage/"


def src(app, rel):
    root, url = {
        "metrolist": (METRO_OLD, U_METRO),
        "auralys": (AURALYS, U_AURALYS),
        "innertubex": (INNERTUBEX, U_ITX),
        "auvalys": (REPO, U_SELF),
    }[app]
    return os.path.join(root, rel), url + rel


def lines_of(path):
    return open(path, encoding="utf-8", errors="replace").read().split("\n")


def find(app, rel, needle, start=1):
    path, _ = src(app, rel)
    for i, line in enumerate(lines_of(path)[start - 1:], start):
        if needle in line:
            return i
    raise SystemExit(f"needle not found: {needle!r} in {rel}")


def pane(app, rel, label, ranges, marks=(), regex=None):
    """ranges: list of (first, last) line numbers, inclusive. regex: keep only matching lines."""
    path, url = src(app, rel)
    text = lines_of(path)
    picked = []
    for a, b in ranges:
        for n in range(a, b + 1):
            if regex is None or re.search(regex, text[n - 1]):
                picked.append(n)
    # Remove only the indentation shared by every shown line (no other character changes).
    indents = [len(text[n - 1]) - len(text[n - 1].lstrip()) for n in picked if text[n - 1].strip()]
    cut = min(indents) if indents else 0
    rows, prev = [], None
    for n in picked:
        if prev is not None and n != prev + 1:
            rows.append('<span class="row gap"><span class="ln"></span><span class="tx">⋯</span></span>')
        body = html.escape(text[n - 1][cut:])
        for m in sorted(marks, key=len, reverse=True):
            em = html.escape(m)
            body = body.replace(em, f"\x00{em}\x01")
        body = body.replace("\x00", "<mark>").replace("\x01", "</mark>")
        rows.append(f'<span class="row"><span class="ln">{n}</span><span class="tx">{body or " "}</span></span>')
        prev = n
    first, last = picked[0], picked[-1]
    anchor = f"#L{first}" + (f"-L{last}" if last != first else "")
    name = rel.split("/")[-1]
    return (f'<div class="pane {app}" data-dedent="{cut}"><div class="pane-head"><span class="app-dot {app}"></span>'
            f'<b>{label}</b><a href="{url}{anchor}" title="{html.escape(rel)}">{html.escape(name)}:{first}'
            f'{"–" + str(last) if last != first else ""} ↗</a></div>'
            f'<pre class="code"><code>{"".join(rows)}</code></pre></div>')


def item(anchor, title_en, title_id, text_en, text_id, panes):
    return (f'<article class="cmp-item" id="{anchor}"><h3><span class="t-en">{title_en}</span>'
            f'<span class="t-id">{title_id}</span></h3><p class="muted"><span class="t-en">{text_en}</span>'
            f'<span class="t-id">{text_id}</span></p><div class="cmp">{"".join(panes)}</div></article>')


items = []

# 1. Song-info sheet --------------------------------------------------------------
f = ML + "ui/utils/ShowMediaInfo.kt"
a, b = find("metrolist", f, "val baseList = listOf"), find("metrolist", f, "emptyList()")
v = find("auralys", f, "// video mode")
g = AV + "gh4.java"
g1 = find("auvalys", g, "R.string.menus_d_title")
w = AV + "w02.java"
w1 = find("auvalys", w, "R.string.menus_d_views")
w2 = find("auvalys", w, "R.string.menus_d_size", w1)
items.append(item(
    "code-song-info", "1 · Song-info screen", "1 · Layar info lagu",
    "First: Metrolist's rows and icons. Then: the “Video mode” row DAPZ.DEV added to the same file in Auralys. Last: the same rows in the unpacked Auvalys code. In Auvalys, <code>l80.U()</code> is the <code>play</code> icon and <code>l80.Z()</code> is the <code>volume</code> icon (defpackage/l80.java:406, :431).",
    "Pertama: baris dan ikon Metrolist. Lalu: baris “Video mode” yang ditambahkan DAPZ.DEV ke file yang sama di Auralys. Terakhir: baris yang sama di kode Auvalys hasil bongkaran. Di Auvalys, <code>l80.U()</code> adalah ikon <code>play</code> dan <code>l80.Z()</code> adalah ikon <code>volume</code> (defpackage/l80.java:406, :431).",
    [
        pane("metrolist", f, "Metrolist", [(a, b)],
             ["media3_icon_bookmark_filled", "R.drawable.key", "R.drawable.play", "R.drawable.info", "R.drawable.radio",
              "R.drawable.contrast", "R.drawable.content_copy", "R.drawable.volume_up", '"%.2f dB"', "R.string.stream_client"]),
        pane("auralys", f, "Auralys (DAPZ.DEV edit)", [(v, v + 10)],
             ["video3_mode", "R.drawable.play", "cardsBaseList"]),
        pane("auvalys", g, "Auvalys · General", [(g1, g1 + 6)],
             ['"music"', '"user"', '"bookmark"', "l80.U()", "menus_d_video_mode"]),
        pane("auvalys", w, "Auvalys · Information", [(w1 - 1, w2)],
             ['"views"', '"thumb_up"', '"thumb_down"', '"key"', '"info"', '"radio"', '"contrast"', '"copy"', "l80.U()", "l80.Z()",
              '"%.2f dB"', "menus_d_client"], regex=r"l80\.|menus_d_"),
    ]))

# 2. Sync protocol ---------------------------------------------------------------
f = ML + "sync/SyncProtocol.kt"
p1, p2 = find("auralys", f, "val AAD_PREFIX"), find("auralys", f, 'private const val PREFIX = "auralys://sync"')
items.append(item(
    "code-sync", "2 · Sync feature", "2 · Fitur sinkronisasi",
    "The Auralys sync code uses the label <code>auralys-sync-v1</code> and links that start with <code>auralys://sync</code>. Auvalys still uses both, exactly.",
    "Kode sinkronisasi Auralys memakai label <code>auralys-sync-v1</code> dan tautan yang diawali <code>auralys://sync</code>. Auvalys masih memakai keduanya, sama persis.",
    [
        pane("auralys", f, "Auralys", [(p1, p1), (p2 - 2, p2 + 5)], ["auralys-sync-v1", "auralys://sync"]),
        pane("auvalys", AV + "vv8.java", "Auvalys", [(find("auvalys", AV + "vv8.java", "auralys-sync-v1"),) * 2], ["auralys-sync-v1"]),
        pane("auvalys", AV + "lu8.java", "Auvalys", [(find("auvalys", AV + "lu8.java", "auralys://sync"),) * 2], ["auralys://sync", "zaneva://sync"]),
    ]))

# 3. Sound styles ----------------------------------------------------------------
f = ML + "playback/audio/SoundVibe.kt"
s1 = find("auralys", f, "enum class SoundVibe")
y = AV + "yd8.java"
y1 = find("auvalys", y, 'new yd8("NORMAL"')
nums = ["1.25f", "0.85f", "1.4f", "0.94f", "0.45f", "0.35f", "0.75f"]
items.append(item(
    "code-sound", "3 · Sound styles", "3 · Gaya suara",
    "The same six styles, in the same order, with the same numbers for speed, echo (reverb), lo-fi and 8D. Only <code>SPATIAL_8D</code> was renamed to <code>EIGHT_D</code>.",
    "Enam gaya yang sama, urutan sama, dengan angka yang sama untuk kecepatan, gema (reverb), lo-fi, dan 8D. Hanya <code>SPATIAL_8D</code> yang diganti nama menjadi <code>EIGHT_D</code>.",
    [
        pane("auralys", f, "Auralys", [(s1, s1 + 14)], nums + ["SPED_UP", "SLOWED_REVERB", "NIGHTCORE", "LOFI", "CONCERT"]),
        pane("auvalys", y, "Auvalys", [(y1, y1 + 2)], nums + ["SPED_UP", "SLOWED_REVERB", "NIGHTCORE", "LOFI", "CONCERT"]),
    ]))

# 4. AI providers -----------------------------------------------------------------
f = ML + "ui/screens/settings/AiSettings.kt"
m1 = find("metrolist", f, '"OpenRouter" to "https')
r1 = find("auralys", f, '"Google" to ""')
e = AV + "ye9.java"
e1, e2 = find("auvalys", e, 'new ye9("GOOGLE"'), find("auvalys", e, 'new ye9("DEEPL"')
ai_marks = ["api.inceptionlabs.ai", "v1beta/openai/chat/completions", "api.perplexity.ai", "api.x.ai", "api.mistral.ai", "api.deepl.com"]
items.append(item(
    "code-ai", "4 · AI translation services", "4 · Layanan terjemahan AI",
    "Metrolist's ten services and their server addresses; Auralys adds “Google” at the front; Auvalys has the same eleven, in the same order.",
    "Sepuluh layanan Metrolist dan alamat servernya; Auralys menambahkan “Google” di depan; Auvalys punya sebelas yang sama, dengan urutan yang sama.",
    [
        pane("metrolist", f, "Metrolist", [(m1, m1 + 9)], ai_marks),
        pane("auralys", f, "Auralys", [(r1, r1 + 10)], ai_marks + ['"Google"']),
        pane("auvalys", e, "Auvalys", [(e1, e2)], ai_marks + ['"GOOGLE"', "Google Translate"], regex=r"new ye9\("),
    ]))

# 5. CSV export --------------------------------------------------------------------
f = ML + "utils/PlaylistExporter.kt"
c1 = find("metrolist", f, "buildString {")
k = AV + "kk6.java"
k1 = find("auvalys", k, "Title,Artist,Album,YouTube Video ID")
csv_marks = [r"Title,Artist,Album,YouTube Video ID\n", '"; "']
items.append(item(
    "code-csv", "5 · Playlist CSV export", "5 · Ekspor playlist ke CSV",
    "Same first line, same column order, same way of handling quote marks (<code>\"\"</code>), artists joined with <code>\"; \"</code>, and the video ID without quote marks. Auvalys adds a safety check against spreadsheet formulas.",
    "Baris pertama sama, urutan kolom sama, cara menangani tanda kutip (<code>\"\"</code>) sama, artis digabung dengan <code>\"; \"</code>, dan ID video tanpa tanda kutip. Auvalys menambahkan pengaman terhadap rumus spreadsheet.",
    [
        pane("metrolist", f, "Metrolist", [(c1, c1 + 18)], csv_marks),
        pane("auvalys", k, "Auvalys", [(k1, k1 + 27)], csv_marks),
    ]))

# 6. visionOS client ----------------------------------------------------------------
f = "src/commonMain/kotlin/com/metrolist/innertubex/models/YouTubeClient.kt"
i1 = find("innertubex", f, "val VISIONOS =")
x = AV + "w21.java"
x1 = find("auvalys", x, '"VISIONOS"')
vis = ["RealityDevice17,1", "26.5.23O471", '"1.02"', "15_7_3", "Version/26.0", '"VISIONOS"', "visionOS"]
items.append(item(
    "code-visionos", "6 · visionOS YouTube client", "6 · Klien YouTube visionOS",
    "Every setting of the visionOS client in InnerTubeX (Metrolist's GPL-3.0 library for talking to YouTube) is in Auvalys. Both apps show “Stream client: VISIONOS”.",
    "Semua pengaturan klien visionOS di InnerTubeX (library GPL-3.0 milik Metrolist untuk berkomunikasi dengan YouTube) ada di Auvalys. Kedua aplikasi menampilkan “Stream client: VISIONOS”.",
    [
        pane("innertubex", f, "InnerTubeX (Metrolist)", [(i1, i1 + 15)], vis),
        pane("auvalys", x, "Auvalys", [(x1, x1)], vis),
    ]))

# 7. AutoEQ --------------------------------------------------------------------------
f = ML + "eq/data/GitHubAutoEqSearch.kt"
q1, q2 = find("metrolist", f, "api.github.com/repos"), find("metrolist", f, "Filter to only ParametricEQ.txt")
eq_marks = ["ParametricEQ.txt", "results/", "git/trees", "api.github.com/repos"]
items.append(item(
    "code-autoeq", "7 · AutoEQ download", "7 · Unduhan AutoEQ",
    "Same method: get the list of files in the AutoEq project from GitHub, then keep the files inside <code>results/</code> whose names end with <code>\" ParametricEQ.txt\"</code>.",
    "Caranya sama: ambil daftar file proyek AutoEq dari GitHub, lalu pilih file di dalam <code>results/</code> yang namanya berakhiran <code>\" ParametricEQ.txt\"</code>.",
    [
        pane("metrolist", f, "Metrolist", [(q1, q1), (q2, q2 + 4)], eq_marks),
        pane("auvalys", AV + "w20.java", "Auvalys", [(find("auvalys", AV + "w20.java", "jaakkopasanen"),) * 2,
                                                   (find("auvalys", AV + "w20.java", "ParametricEQ.txt"),) * 2], eq_marks + ["jaakkopasanen/AutoEq"]),
        pane("auvalys", AV + "w10.java", "Auvalys", [(find("auvalys", AV + "w10.java", "ParametricEQ.txt"),) * 2], eq_marks),
    ]))

# 8. History grouping --------------------------------------------------------------
f = ML + "viewmodels/HistoryViewModel.kt"
h1, h2 = find("metrolist", f, "private val today"), find("metrolist", f, "daysAgo == 0")
hs = ML + "ui/screens/HistoryScreen.kt"
hs1 = find("metrolist", hs, "fun dateAgoToString")
j = AV + "mj7.java"
j1 = find("auvalys", j, "R.string.you_today")
j2 = find("auvalys", j, "%04d/%02d", j1)
hist = ["MONDAY", "minusWeeks", "minusDays", "%04d/%02d", '"yyyy/MM"', "thisMonday", "lastMonday", "you_today", "you_yesterday",
        "you_this_week", "you_last_week", "R.string.today", "R.string.yesterday", "R.string.this_week", "R.string.last_week"]
items.append(item(
    "code-history", "8 · Listening history groups", "8 · Pengelompokan riwayat dengar",
    "Today → Yesterday → since Monday → since last Monday → month as <code>yyyy/MM</code>. This logic was first written for InnerTune in 2023 and passed on to Metrolist (both GPL-3.0).",
    "Hari ini → Kemarin → sejak Senin → sejak Senin lalu → bulan dengan format <code>yyyy/MM</code>. Logika ini pertama ditulis untuk InnerTune pada 2023, lalu diwarisi Metrolist (keduanya GPL-3.0).",
    [
        pane("metrolist", f, "Metrolist", [(h1, h1 + 2), (h2, h2 + 4)], hist),
        pane("metrolist", hs, "Metrolist", [(hs1, hs1 + 6)], hist),
        pane("auvalys", j, "Auvalys", [(j1, j1), (j1 + 30, j2)], hist,
             regex=r"you_today|LocalDate|MONDAY|minusWeeks|minusDays|listZ\.get|%04d"),
    ]))

# 9. Loudness presets ----------------------------------------------------------------
f = ML + "constants/PreferenceKeys.kt"
l1 = find("metrolist", f, "enum class LoudnessLevel")
xs = "app/src/main/res/values/metrolist_strings.xml"
xs1 = find("metrolist", xs, "loudness_level_aggressive")
av_xml = "decompiled/auvalys-5.0.0/resources/res/values-en/strings.xml"
z1 = find("auvalys", av_xml, '"sound_loudness_aggressive"')
loud = ["-7", "-11", "-14", "-19", "Aggressive", "Loud", "Balanced", "Quiet"]
items.append(item(
    "code-loudness", "9 · Loudness levels", "9 · Level loudness",
    "Metrolist's four loudness levels (added in #3358) with their names and numbers, and the same four in Auvalys.",
    "Empat level loudness Metrolist (ditambahkan di #3358) dengan nama dan angkanya, dan empat yang sama di Auvalys.",
    [
        pane("metrolist", f, "Metrolist", [(l1, l1 + 7)], loud),
        pane("metrolist", xs, "Metrolist", [(xs1, xs1 + 3)], loud),
        pane("auvalys", av_xml, "Auvalys", [(z1, z1 + 4)], loud, regex=r"sound_loudness_(aggressive|loud|balanced|quiet)\""),
    ]))

# 10. Launcher icon styles -------------------------------------------------------------
am = "app/src/main/AndroidManifest.xml"
amf, _ = src("auralys", am)
a_lines = [n for n, t in enumerate(lines_of(amf), 1) if re.search(r'android:name="\.MainActivity[A-Z]', t)]
vm = "decompiled/auvalys-5.0.0/resources/AndroidManifest.xml"
vmf, _ = src("auvalys", vm)
v_lines = [n for n, t in enumerate(lines_of(vmf), 1) if 'android:name="com.auvalys.music.Launcher' in t]
names = ["Aurora", "Bintang", "Cair", "Forest", "Gema", "Glass", "Gold", "Kopi", "Lavender", "Matcha", "Mewah", "Mono", "Neon",
         "Night", "Ocean", "Piringan", "Ruby", "Sakura", "Senja", "Static"]
items.append(item(
    "code-launcher", "10 · App icon styles", "10 · Gaya ikon aplikasi",
    "All twenty app-icon style names from Auralys show up again in Auvalys, with a new prefix.",
    "Kedua puluh nama gaya ikon aplikasi dari Auralys muncul lagi di Auvalys, dengan awalan baru.",
    [
        pane("auralys", am, "Auralys", [(a_lines[0], a_lines[-1])], names, regex=r'android:name="\.MainActivity[A-Z]'),
        pane("auvalys", vm, "Auvalys", [(v_lines[0], v_lines[-1])], names, regex=r'android:name="com\.auvalys\.music\.Launcher'),
    ]))

# 11. Playback error card ---------------------------------------------------------------
f = ML + "ui/player/PlaybackError.kt"
pe_403 = find("metrolist", f, 'it.contains("403"')
pe_job = find("metrolist", f, 'it.contains("job"')
pe_sum = find("metrolist", f, "val causeSummary")
pe_code = find("metrolist", f, 'text = "Code: $errorCodeName')
pe_cause = find("metrolist", f, "text = causeSummary")
pe_rep = find("metrolist", f, 'appendLine("Metrolist Playback Error Report")')
pe_link = find("metrolist", f, 'appendLine("Link: ')
ar_rep = find("auralys", f, 'appendLine("Auralys Playback Error Report")')
ar_link = find("auralys", f, '"Link: ')
hg = AV + "hg6.java"
hg_code = find("auvalys", hg, 'vf6Var.X + ")"')
hg_name = find("auvalys", hg, "getSimpleName()", hg_code)
o = AV + "o32.java"
o_kw = find("auvalys", o, 'rp8.R(lowerCase, "403"')
o_link = find("auvalys", o, "R.string.playback_device_file", o_kw)
o_rep = find("auvalys", o, '"Auvalys playback report')
o_mono = find("auvalys", o, "o33 o33Var2 = aw2.Z;")
o_code = find("auvalys", o, "R.string.core_error_code", o_mono)
o_chain = find("auvalys", o, '" → "', o_code)
o_small = find("auvalys", o, "hk8.h(10)", o_chain)
pe_marks = ['" → "', "simpleName", "getSimpleName()", "drop(1)", "i81.F0(list, 1)", '"Code: ', "core_error_code",
            "FontFamily.Monospace", "aw2.Z", "11.sp", "hk8.h(11)", "10.sp", "hk8.h(10)", "0.7f", "maxLines = 1",
            '"403"', '"job"', '"cancel"', "music.youtube.com/watch?v=", "Device file (no link)", "playback_device_file",
            "Playback Error Report", "playback report"]
items.append(item(
    "code-playback-error", "11 · Playback error box", "11 · Kotak error pemutaran",
    "Metrolist's error box under the player shows the error code as <code>Code: NAME (number)</code> in 11 sp fixed-width text, then the chain of error names joined with <code>“ → ”</code> in 10 sp fixed-width text on one line, both at 70% opacity (a little faded), then Retry and Copy. Both apps choose the hint text using the same words (<code>403</code>, <code>job</code> + <code>cancel</code>). In Auralys, DAPZ.DEV made local songs show a “device file” link in the copied report, and Auvalys has that same case. Auvalys's names are scrambled, which is why its box shows <code>hk2 → qv5</code>. To read the Auvalys names: <code>aw2.Z</code> is <code>FontFamily.Monospace</code> (defpackage/aw2.java:8), <code>hk8.h(n)</code> is <code>n.sp</code> (a text size), and <code>p81.c(color, 0.7f)</code> sets 70% opacity.",
    "Kotak error Metrolist di bawah pemutar menampilkan kode error sebagai <code>Code: NAMA (angka)</code> dengan huruf berlebar tetap 11 sp, lalu rantai nama error yang digabung dengan <code>“ → ”</code> dengan huruf berlebar tetap 10 sp dalam satu baris, keduanya dengan opasitas 70% (agak pudar), lalu Retry dan Copy. Kedua aplikasi memilih teks petunjuk dengan kata yang sama (<code>403</code>, <code>job</code> + <code>cancel</code>). Di Auralys, DAPZ.DEV membuat lagu lokal menampilkan tautan “device file” di laporan yang disalin, dan Auvalys punya kasus yang sama. Nama-nama di Auvalys diacak, karena itu kotaknya menampilkan <code>hk2 → qv5</code>. Cara membaca nama Auvalys: <code>aw2.Z</code> adalah <code>FontFamily.Monospace</code> (defpackage/aw2.java:8), <code>hk8.h(n)</code> adalah <code>n.sp</code> (ukuran teks), dan <code>p81.c(warna, 0.7f)</code> mengatur opasitas 70%.",
    [
        pane("metrolist", f, "Metrolist", [(pe_403, pe_403), (pe_job, pe_job), (pe_sum, pe_sum + 7), (pe_code, pe_code + 6), (pe_cause, pe_cause + 9),
                                          (pe_rep, pe_rep), (pe_link, pe_link)], pe_marks,
             regex=r'"403"|"job"|causeSummary|remember\(causes\) \{$|^\s+causes$|drop\(1\)|joinToString\(" → "\)|simpleName|Code: |FontFamily\.Monospace|fontSize|alpha = 0\.7f|maxLines = 1|Error Report|Link: '),
        pane("auralys", f, "Auralys (DAPZ.DEV edit)", [(ar_rep, ar_rep), (ar_link, ar_link)], pe_marks),
        pane("auvalys", hg, "Auvalys", [(hg_code, hg_code), (hg_name, hg_name)], pe_marks),
        pane("auvalys", o, "Auvalys", [(o_kw, o_kw), (o_link, o_link), (o_rep, o_rep), (o_mono, o_mono), (o_code, o_code),
                                       (o_chain, o_chain), (o_small, o_small)], pe_marks),
    ]))

# 12. Floating buttons ---------------------------------------------------------------------
fab = "app/src/main/kotlin/com/metrolist/music/ui/component/HideOnScrollFAB.kt"
fb1 = find("metrolist", fab, "visible = visible && lazyListState.isScrollingUp()")
fb2 = find("metrolist", fab, "onClick = onClick,", fb1) - 1
hm = ML + "ui/screens/HomeScreen.kt"
hm1 = find("metrolist", hm, "HideOnScrollFAB(", 2400)
hm2 = find("metrolist", hm, "onRecognitionClick = {", hm1)
ar = ML + "ui/screens/artist/ArtistScreen.kt"
ar1 = find("metrolist", ar, "icon = if (showLocal) R.drawable.language else R.drawable.library_music")
ar2 = find("metrolist", ar, "// Play All FAB (Stacked above Library/Local FAB if visible)", ar1)
ar3 = find("metrolist", ar, 'contentDescription = "Play All"', ar2)
fe = AV + "fe3.java"
fe1 = find("auvalys", fe, 'wl1.f(null, "mic")')
fe2 = find("auvalys", fe, "R.string.home_shuffle", fe1)
avj = AV + "av.java"
av1 = find("auvalys", avj, 'wl1.f(hl3Var, "play")')
av_g = find("auvalys", avj, 'wl1.f(null, "globe")', av1)
av2 = find("auvalys", avj, '"Rounded.LibraryMusic"', av_g)
gf = AV + "gf8.java"
gf1 = find("auvalys", gf, "oe0Var.a(ll5Var3, t.r0)")
ib = AV + "ib3.java"
ib1 = find("auvalys", ib, "ia1.a(new ys(12.0f, true")
fab_marks = ["isScrollingUp", "slideInVertically { it * 2 }", "Alignment.BottomEnd", "Alignment.CenterHorizontally", "height(12.dp)",
             "R.drawable.mic", "R.drawable.shuffle", "onRecognitionClick", "R.drawable.language", "R.drawable.library_music", '"Play All"',
             '"mic"', '"shuffle"', "home_recognize", "home_shuffle", '"play"', "pages_play_all", '"globe"', '"Rounded.LibraryMusic"',
             "t.r0", "12.0f", "t.w0"]
items.append(item(
    "code-fab", "12 · Floating buttons", "12 · Tombol mengambang",
    "Metrolist keeps its floating buttons in one shared piece of code. It sits at the bottom right, shows when you scroll up and hides when you scroll down, "
    "and can put a small mic button (song recognition) above the main button, in a centered column with 12 dp between them. The home screen uses it with a shuffle button "
    "and the mic. The artist page adds a Play All button above a button that switches between a globe icon (<code>language</code>) and a music-library icon "
    "(<code>library_music</code>). Auvalys has the same stacks: on the home screen a mic button (“Identify a song”) above a shuffle button, and on the artist page a “Play all” "
    "button above a button that switches between <code>\"globe\"</code> and <code>Rounded.LibraryMusic</code>. Its floating box is also at the bottom right "
    "(<code>t.r0</code> is <code>(1, 1)</code>, the bottom-right corner, t.java:72) and is a centered column with 12 dp between buttons "
    "(<code>t.w0</code> is the center, t.java:77). Auvalys's scrolling code is written differently.",
    "Metrolist menyimpan tombol-tombol mengambangnya di satu potongan kode bersama. Tombolnya ada di kanan bawah, muncul saat kamu menggulir ke atas dan hilang saat menggulir ke bawah, "
    "dan bisa menaruh tombol mic kecil (pengenal lagu) di atas tombol utama, dalam satu kolom di tengah dengan jarak 12 dp. Beranda memakainya dengan tombol acak (shuffle) "
    "dan mic. Halaman artis menambahkan tombol Play All di atas tombol yang berganti antara ikon globe (<code>language</code>) dan ikon perpustakaan musik "
    "(<code>library_music</code>). Auvalys punya susunan yang sama: di beranda tombol mic (“Identify a song”) di atas tombol shuffle, dan di halaman artis tombol “Play all” "
    "di atas tombol yang berganti antara <code>\"globe\"</code> dan <code>Rounded.LibraryMusic</code>. Kotak mengambangnya juga ada di kanan bawah "
    "(<code>t.r0</code> adalah <code>(1, 1)</code>, pojok kanan bawah, t.java:72) dan berupa kolom di tengah dengan jarak 12 dp antar tombol "
    "(<code>t.w0</code> adalah tengah, t.java:77). Kode pengatur gulir di Auvalys ditulis dengan cara lain.",
    [
        pane("metrolist", fab, "Metrolist · shared floating button", [(fb1, fb2)], fab_marks,
             regex=r"isScrollingUp|slideInVertically|Alignment\.BottomEnd|CenterHorizontally|onRecognitionClick != null|SmallFloatingActionButton|R\.drawable\.mic|height\(12\.dp\)|FloatingActionButton\("),
        pane("metrolist", hm, "Metrolist · home", [(hm1, hm1 + 3), (hm2, hm2)], fab_marks, regex=r"HideOnScrollFAB|icon =|onRecognitionClick"),
        pane("metrolist", ar, "Metrolist · artist page", [(ar1, ar1), (ar2, ar2), (ar3 - 1, ar3)], fab_marks),
        pane("auvalys", fe, "Auvalys · home", [(fe1, fe1 + 1), (fe2 - 1, fe2)], fab_marks),
        pane("auvalys", avj, "Auvalys · artist page", [(av1, av1 + 1), (av_g, av_g), (av2, av2)], fab_marks),
        pane("auvalys", gf, "Auvalys · floating box", [(gf1, gf1)], fab_marks),
        pane("auvalys", ib, "Auvalys · floating box", [(ib1, ib1)], fab_marks),
    ]))

block = "\n".join(items)
path = os.path.join(REPO, "index.html")
page = open(path, encoding="utf-8").read()
start, end = "<!-- CODE-CMP:START -->", "<!-- CODE-CMP:END -->"
i, k = page.index(start) + len(start), page.index(end)
open(path, "w", encoding="utf-8").write(page[:i] + "\n" + block + "\n" + page[k:])
n_panes = block.count('class="pane ')
n_rows = block.count('<span class="row">')
print("wrote %d comparisons, %d panes, %d code lines" % (len(items), n_panes, n_rows))
