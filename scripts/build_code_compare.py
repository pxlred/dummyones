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
    "code-song-info", "1 · Song-info sheet", "1 · Lembar info lagu",
    "Metrolist's rows and icon list; the “Video mode” row DAPZ.DEV added to that same file in Auralys; the same rows in decompiled Auvalys. "
    "In Auvalys <code>l80.U()</code> is the <code>play</code> icon and <code>l80.Z()</code> is <code>volume</code> (defpackage/l80.java:406, :431).",
    "Baris dan daftar ikon Metrolist; baris “Video mode” yang ditambahkan DAPZ.DEV ke file yang sama di Auralys; baris yang sama di Auvalys hasil dekompilasi. "
    "Di Auvalys <code>l80.U()</code> adalah ikon <code>play</code> dan <code>l80.Z()</code> adalah <code>volume</code> (defpackage/l80.java:406, :431).",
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
    "code-sync", "2 · Sync protocol", "2 · Protokol sinkronisasi",
    "The Auralys sync code uses the byte prefix <code>auralys-sync-v1</code> and the <code>auralys://sync</code> scheme. Auvalys still uses both, byte for byte.",
    "Kode sinkronisasi Auralys memakai prefix <code>auralys-sync-v1</code> dan skema <code>auralys://sync</code>. Auvalys masih memakai keduanya, sama persis.",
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
    "Same six presets, same order, same speed / reverb / lo-fi / 8D values. Only <code>SPATIAL_8D</code> was renamed <code>EIGHT_D</code>.",
    "Enam preset yang sama, urutan sama, nilai speed / reverb / lo-fi / 8D sama. Hanya <code>SPATIAL_8D</code> yang diganti nama menjadi <code>EIGHT_D</code>.",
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
    "code-ai", "4 · AI translation providers", "4 · Penyedia terjemahan AI",
    "Metrolist's ten providers and endpoints; Auralys puts “Google” in front; Auvalys has the same eleven, in the same order.",
    "Sepuluh penyedia dan endpoint Metrolist; Auralys menambahkan “Google” di depan; Auvalys memiliki sebelas yang sama, dengan urutan yang sama.",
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
    "code-csv", "5 · Playlist CSV export", "5 · Ekspor CSV playlist",
    "Same header, same column order, same <code>\"\"</code> quote escaping, artists joined with <code>\"; \"</code>, video ID left unquoted. Auvalys adds a guard against spreadsheet formulas.",
    "Header sama, urutan kolom sama, cara escape tanda kutip <code>\"\"</code> sama, artis digabung dengan <code>\"; \"</code>, ID video tanpa tanda kutip. Auvalys menambah pengaman terhadap formula spreadsheet.",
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
    "Every field of InnerTubeX's visionOS client (Metrolist's GPL-3.0 library) appears in Auvalys. Both apps show “Stream client: VISIONOS”.",
    "Semua field klien visionOS milik InnerTubeX (library GPL-3.0 Metrolist) muncul di Auvalys. Kedua aplikasi menampilkan “Stream client: VISIONOS”.",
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
    "Same method: list the AutoEq repo through GitHub's tree API, keep files under <code>results/</code> ending in <code>\" ParametricEQ.txt\"</code>.",
    "Metode yang sama: membaca daftar file repo AutoEq lewat tree API GitHub, lalu memilih file di bawah <code>results/</code> yang berakhiran <code>\" ParametricEQ.txt\"</code>.",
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
    "code-history", "8 · Listening-history grouping", "8 · Pengelompokan riwayat",
    "Today → Yesterday → since Monday → since last Monday → month as <code>yyyy/MM</code>. This logic was written for InnerTune in 2023 and inherited by Metrolist (also GPL-3.0).",
    "Hari ini → Kemarin → sejak Senin → sejak Senin lalu → bulan dengan format <code>yyyy/MM</code>. Logika ini ditulis untuk InnerTune pada 2023 dan diwarisi Metrolist (juga GPL-3.0).",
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
    "code-loudness", "9 · Loudness presets", "9 · Preset loudness",
    "Metrolist's four loudness levels (added in #3358) with their names and values, and the same four in Auvalys.",
    "Empat level loudness Metrolist (ditambahkan di #3358) beserta nama dan nilainya, dan empat yang sama di Auvalys.",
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
    "code-launcher", "10 · Launcher icon styles", "10 · Gaya ikon peluncur",
    "All twenty icon-style names from the Auralys manifest reappear in Auvalys with a new prefix.",
    "Kedua puluh nama gaya ikon dari manifest Auralys muncul lagi di Auvalys dengan prefix baru.",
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
    "code-playback-error", "11 · Playback error card", "11 · Kartu error pemutaran",
    "Metrolist's error card under the player: the error code as <code>Code: NAME (number)</code> in 11 sp monospace, then the chain of exception "
    "class names joined with <code>“ → ”</code> in 10 sp monospace, one line, both at 70% opacity, then Retry and Copy. The same keywords "
    "(<code>403</code>, <code>job</code> + <code>cancel</code>) pick the hint text. DAPZ.DEV's Auralys edit gave local songs a “device file” link "
    "in the copied report, and Auvalys has that same branch. Auvalys's class names are obfuscated, which is why its card shows <code>hk2 → qv5</code>. "
    "In Auvalys <code>aw2.Z</code> is <code>FontFamily.Monospace</code> (defpackage/aw2.java:8), <code>hk8.h(n)</code> is <code>n.sp</code> "
    "and <code>p81.c(color, 0.7f)</code> sets 70% opacity.",
    "Kartu error Metrolist di bawah pemutar: kode error sebagai <code>Code: NAMA (angka)</code> dengan monospace 11 sp, lalu rantai nama kelas "
    "exception yang digabung dengan <code>“ → ”</code> dengan monospace 10 sp, satu baris, keduanya dengan opasitas 70%, lalu Retry dan Copy. "
    "Kata kunci yang sama (<code>403</code>, <code>job</code> + <code>cancel</code>) memilih teks petunjuk. Editan DAPZ.DEV di Auralys memberi lagu lokal "
    "tautan “device file” di laporan yang disalin, dan Auvalys punya cabang yang sama. Nama kelas Auvalys diobfuscate, karena itu kartunya "
    "menampilkan <code>hk2 → qv5</code>. "
    "Di Auvalys <code>aw2.Z</code> adalah <code>FontFamily.Monospace</code> (defpackage/aw2.java:8), <code>hk8.h(n)</code> adalah <code>n.sp</code>, "
    "dan <code>p81.c(warna, 0.7f)</code> mengatur opasitas 70%.",
    [
        pane("metrolist", f, "Metrolist", [(pe_403, pe_403), (pe_job, pe_job), (pe_sum, pe_sum + 7), (pe_code, pe_code + 6), (pe_cause, pe_cause + 9),
                                          (pe_rep, pe_rep), (pe_link, pe_link)], pe_marks,
             regex=r'"403"|"job"|causeSummary|remember\(causes\) \{$|^\s+causes$|drop\(1\)|joinToString\(" → "\)|simpleName|Code: |FontFamily\.Monospace|fontSize|alpha = 0\.7f|maxLines = 1|Error Report|Link: '),
        pane("auralys", f, "Auralys (DAPZ.DEV edit)", [(ar_rep, ar_rep), (ar_link, ar_link)], pe_marks),
        pane("auvalys", hg, "Auvalys", [(hg_code, hg_code), (hg_name, hg_name)], pe_marks),
        pane("auvalys", o, "Auvalys", [(o_kw, o_kw), (o_link, o_link), (o_rep, o_rep), (o_mono, o_mono), (o_code, o_code),
                                       (o_chain, o_chain), (o_small, o_small)], pe_marks),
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
