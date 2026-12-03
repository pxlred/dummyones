# 05 · Playlist CSV export

## Metrolist (pre-v14, introduced in `e7890f158`, 2026-03-06) — utils/PlaylistExporter.kt:24-40
```kotlin
                buildString {
                    // Add CSV header
                    append("Title,Artist,Album,YouTube Video ID\n")

                    // Add each song as a CSV row
                    songs.forEach { playlistSong ->
                        val song = playlistSong.song.song
                        val artists = playlistSong.song.artists
                        val album = playlistSong.song.album
                        append("\"${song.title.replace("\"", "\"\"")}\"")
                        append(",")
                        append("\"${artists.joinToString("; ") { it.name.replace("\"", "\"\"") }}\"")
                        append(",")
                        append("\"${album?.title?.replace("\"", "\"\"") ?: ""}\"")
                        append(",")
                        append("${song.id}")
                        append("\n")
```

## Auvalys 5.0.0 — defpackage/kk6.java:184-211
```java
StringBuilder sb = new StringBuilder("Title,Artist,Album,YouTube Video ID\n");
for (xb8 xb8Var : list2) {
    String strK = zp8.K(xb8Var.b, '\n', ' ');
    if (rw.Z(strK)) {
        strK = "'".concat(strK);
    }
    sb.append("\"" + zp8.L(strK, "\"", "\"\"") + "\"");
    sb.append(',');
    String strQ0 = i81.Q0(a(xb8Var), "; ", null, null, null, 62);
    if (rw.Z(strQ0)) {
        strQ0 = "'".concat(strQ0);
    }
    sb.append(d(strQ0));
    sb.append(',');
    String strConcat = xb8Var.f;
    String str2 = "";
    if (strConcat == null) {
        strConcat = "";
    }
    if (rw.Z(strConcat)) {
        strConcat = "'".concat(strConcat);
    }
    sb.append(d(strConcat));
    sb.append(',');
    if (!n72.I(xb8Var)) {
        str2 = xb8Var.a;
    }
    sb.append(str2);
```
