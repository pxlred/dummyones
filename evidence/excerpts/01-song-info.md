# 01 · Song info sheet

Metrolist → Auralys → Auvalys. Metrolist sources: `03da12d2f` (2026-03-01, redesign + icons), `346c67e01` (#3358, loudness level row), `223d8eefa` (#3950, stream client row).

## A. Metrolist (pre-v14, `e6fea3b36`) — app/src/main/kotlin/com/metrolist/music/ui/utils/ShowMediaInfo.kt:126-188
```kotlin
                    val baseList = listOf(
                        stringResource(R.string.song_title) to (info?.title ?: song?.title),
                        stringResource(R.string.song_artists) to (
                            song?.artists?.joinToString {
                                ArtistNameAliases.resolve(artistNameAliases, it.id, it.name)
                            } ?: info?.author?.let {
                                ArtistNameAliases.resolve(artistNameAliases, null, it)
                            }
                        ),
                        stringResource(R.string.media_id) to (song?.id ?: info?.videoId)
                    )

                    val baseIconsList = listOf(
                        R.drawable.music_note,
                        R.drawable.person,
                        R.drawable.media3_icon_bookmark_filled,
                    )

                    val iconsList = listOf(
                        R.drawable.media3_icon_feed,
                        R.drawable.media3_icon_thumb_up_unfilled,
                        R.drawable.media3_icon_thumb_down_unfilled,
                        R.drawable.key,
                        R.drawable.play,
                        R.drawable.info,
                        R.drawable.radio,
                        R.drawable.gradient,
                        R.drawable.contrast,
                        R.drawable.volume_up,
                        R.drawable.volume_up,
                        R.drawable.volume_mute,
                        R.drawable.content_copy
                    )

                    val measuredLufs: Double? = currentFormat?.perceptualLoudnessDb ?: currentFormat?.loudnessDb?.let { it + LoudnessLevel.AGGRESSIVE.targetLufs }

                    val extendedList = if (currentFormat != null) {
                        listOf(
                            stringResource(R.string.views) to info?.viewCount?.let(::numberFormatter).orEmpty(),
                            stringResource(R.string.likes) to info?.like?.let(::numberFormatter).orEmpty(),
                            stringResource(R.string.dislikes) to info?.dislike?.let(::numberFormatter).orEmpty(),
                            "Itag" to currentFormat?.itag?.toString(),
                            stringResource(R.string.stream_client) to currentStreamClient,
                            stringResource(R.string.mime_type) to currentFormat?.mimeType,
                            stringResource(R.string.codecs) to currentFormat?.codecs,
                            stringResource(R.string.bitrate) to currentFormat?.bitrate?.let { "${it / 1000} Kbps" },
                            stringResource(R.string.sample_rate) to currentFormat?.sampleRate?.let { "$it Hz" },
                            stringResource(R.string.loudness) to measuredLufs?.let {
                                String.format(LocalLocale.current.platformLocale, "%.2f dB", it - targetLufs)
                            },
                            stringResource(R.string.loudness_level) to getLoudnessLevelLabel(loudnessLevel),
                            stringResource(R.string.volume) to if (playerConnection != null) "${(playerConnection.player.volume * 100).toInt()}%" else null,
                            stringResource(R.string.file_size) to
                                    currentFormat?.contentLength?.let {
                                        Formatter.formatShortFileSize(
                                            context,
                                            it
                                        )
                                    },
                        )
                    } else {
                        emptyList()
                    }
```

## B. Auralys (DAPZ.DEV commit `f40dbe1d`) — diff against Metrolist: adds a "Video mode" row to the General group with the `play` icon
```diff
+                    // video mode: one status line (available / no clip / failed: reason / paused), see video/VideoStatusText.kt
+                    val videoStatus = com.metrolist.music.video.rememberVideoStatusText(videoId)
+                    cardsBaseList += Material3SettingsItem(
+                        title = { Text(stringResource(R.string.video3_mode)) },
+                        description = { Text(videoStatus) },
+                        icon = painterResource(R.drawable.play),
+                        onClick = {
+                            cm.setPrimaryClip(ClipData.newPlainText("text", videoStatus))
+                            Toast.makeText(context, R.string.copied, Toast.LENGTH_SHORT).show()
+                        },
+                    )
+
                     extendedList.forEachIndexed { index, (label, text) ->
                         val displayText = text ?: stringResource(R.string.unknown)
```

## C. Auvalys 5.0.0 (decompiled with jadx, R8-obfuscated) — General group: title(music), artists(user), media id(bookmark), **video mode(play)**  — defpackage/gh4.java:145-151
```java
            w02.i(str2, context, l80.K(tq1.r, "music"), un9.i(R.string.menus_d_title, b33Var), xb8Var.b, b33Var, 0);
            hl3 hl3VarK = l80.K(null, "user");
            String strI = un9.i(R.string.menus_d_artists, b33Var);
            String str3 = xb8Var.c;
            w02.i(str2, context, hl3VarK, strI, rp8.e0(str3) ? null : str3, b33Var, 0);
            w02.i(str2, context, l80.S("bookmark"), un9.i(R.string.menus_d_id, b33Var), xb8Var.a, b33Var, 0);
            w02.i(str2, context, l80.U(), un9.i(R.string.menus_d_video_mode, b33Var), str, b33Var, 0);
```

Information group, same order and icons as Metrolist — defpackage/w02.java:1912-1985 (lines that carry a label)
```java
hl3 hl3VarS = l80.S("views");
String strI4 = un9.i(R.string.menus_d_views, b33Var4);
hl3 hl3VarS2 = l80.S("thumb_up");
String strI5 = un9.i(R.string.menus_d_likes, b33Var4);
hl3 hl3VarS3 = l80.S("thumb_down");
String strI6 = un9.i(R.string.menus_d_dislikes, b33Var4);
hl3 hl3VarK = l80.K(null, "key");
String strI7 = un9.i(R.string.menus_d_itag, b33Var4);
w02.i(str15, context5, l80.U(), un9.i(R.string.menus_d_client, b33Var4), un8Var3 == null ? un8Var3.f : null, b33Var4, 0);
w02.i(str15, context5, l80.K(null, "info"), un9.i(R.string.menus_d_mime, b33Var4), str8, b33Var4, 0);
w02.i(str15, context5, l80.K(tq1.o, "radio"), un9.i(R.string.menus_d_codec, b33Var4), str9, b33Var4, 0);
hl3 hl3VarS4 = l80.S("bitrate");
String strI8 = un9.i(R.string.menus_d_bitrate, b33Var4);
String strJ = un9.j(R.string.menus_d_kbps, new Object[]{Integer.valueOf(num6.intValue() / 1000)}, b33Var4);
hl3 hl3VarK2 = l80.K(null, "contrast");
String strI9 = un9.i(R.string.menus_d_sample_rate, b33Var4);
String strJ2 = un9.j(R.string.menus_d_hz, new Object[]{Integer.valueOf(num7.intValue())}, b33Var4);
hl3 hl3VarZ = l80.Z();
String strI10 = un9.i(R.string.menus_d_loudness, b33Var4);
w02.i(str15, context5, hl3VarZ, strI10, d5 == null ? String.format(locale4, "%.2f dB", Arrays.copyOf(new Object[]{Double.valueOf(d5.doubleValue())}, 1)) : null, b33Var4, 0);
w02.i(str15, context5, l80.Z(), un9.i(R.string.menus_d_level, b33Var4), un9.i(((rz4) pj8Var.getValue()).Y, b33Var4), b33Var4, 0);
w02.i(str15, context5, l80.S("volume_down"), un9.i(R.string.menus_d_volume, b33Var4), fo0.o(k75.m0(((Number) pj8Var2.getValue()).floatValue() * 100.0f), "%"), b33Var4, 0);
w02.i(str15, context5, l80.K(null, "copy"), un9.i(R.string.menus_d_size, b33Var4), ((Long) zq5Var22.getValue()) != null ? String.format(locale4, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(r0
w02.i(str15, context5, l80.U(), un9.i(R.string.menus_d_client, b33Var4), un8Var3 == null ? un8Var3.f : null, b33Var4, 0);
```

Notes on reading the decompiled code:
- `l80.U()` resolves to the icon named `"play"` and `l80.Z()` to `"volume"` (see `defpackage/l80.java:406` and `:431`), so the full icon order is: music, user, bookmark, **play** (video mode) · views, thumb_up, thumb_down, **key** (itag), play (client), **info** (MIME), **radio** (codec), bitrate, **contrast** (sample rate), volume, volume (level), volume_down, **copy** (file size).
- Metrolist's icon list for the same rows: music_note, person, bookmark · feed, thumb_up, thumb_down, **key**, play, **info**, **radio**, gradient, **contrast**, volume_up, volume_up, volume_mute, **content_copy**.
- jadx emits the Information block twice (two compiled code paths); only the first copy is shown.
- Value formats match Metrolist: `"%.2f dB"` loudness, `/ 1000` → Kbps, `Hz`, volume `× 100` + `%`.
