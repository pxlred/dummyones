package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import coil3.util.FileSystemsKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.innertube.YouTube$$ExternalSyntheticLambda2;
import com.metrolist.innertubex.cipher.PlayerScriptParser;
import com.metrolist.music.db.Converters;
import com.metrolist.music.db.entities.AlbumArtistMap;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.Artist;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.FormatEntity;
import com.metrolist.music.db.entities.LyricsEntity;
import com.metrolist.music.db.entities.PlayCountEntity;
import com.metrolist.music.db.entities.SearchHistory;
import com.metrolist.music.db.entities.SetVideoIdEntity;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.UtilsKt;
import io.ktor.http.ContentDisposition;
import io.ktor.http.HttpHeaders;
import io.ktor.http.LinkHeader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.collections.ReversedListReadOnly;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;
import kotlin.text.MatchResult;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class IconKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ IconKt$$ExternalSyntheticLambda1(byte b, Object obj, String str) {
        this.$r8$classId = b;
        this.f$0 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:234:0x04e3  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) throws Exception {
        String str;
        String str2;
        SQLiteStatement sQLiteStatementPrepare;
        boolean z;
        Artist artist;
        FormatEntity formatEntity;
        AlbumEntity albumEntity;
        SetVideoIdEntity setVideoIdEntity;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        String str3 = this.f$0;
        switch (b) {
            case 0:
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str3);
                SemanticsPropertiesKt.m718setRolekuIjeqM(semanticsPropertyReceiver, 5);
                return unit;
            case 1:
                SemanticsPropertyReceiver semanticsPropertyReceiver2 = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver2, str3);
                SemanticsPropertiesKt.m718setRolekuIjeqM(semanticsPropertyReceiver2, 5);
                return unit;
            case 2:
                SemanticsPropertiesKt.setPaneTitle((SemanticsPropertyReceiver) obj, str3);
                return unit;
            case 3:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, str3);
                return unit;
            case 4:
                SemanticsPropertyReceiver semanticsPropertyReceiver3 = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver3, str3);
                SemanticsPropertiesKt.setTraversalIndex(semanticsPropertyReceiver3, CropImageView.DEFAULT_ASPECT_RATIO);
                return unit;
            case 5:
                SemanticsPropertyReceiver semanticsPropertyReceiver4 = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.setTraversalGroup(semanticsPropertyReceiver4);
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver4, str3);
                return unit;
            case 6:
                SemanticsPropertyReceiver semanticsPropertyReceiver5 = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.m718setRolekuIjeqM(semanticsPropertyReceiver5, 3);
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver5, str3);
                return unit;
            case 7:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, str3);
                return unit;
            case 8:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, str3);
                return unit;
            case 9:
                SemanticsPropertyReceiver semanticsPropertyReceiver6 = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.m717setLiveRegionhR3wRGc(semanticsPropertyReceiver6, 1);
                SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver6, str3);
                return unit;
            case 10:
                SemanticsPropertyReceiver semanticsPropertyReceiver7 = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.m717setLiveRegionhR3wRGc(semanticsPropertyReceiver7, 1);
                SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver7, str3);
                return unit;
            case 11:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, str3);
                return unit;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                MatchResult matchResult = (MatchResult) obj;
                matchResult.getClass();
                Regex regex = PlayerScriptParser.functionPattern;
                MatcherMatchResult matcherMatchResult = (MatcherMatchResult) matchResult;
                int iFindFunctionEnd = PlayerScriptParser.findFunctionEnd(matcherMatchResult.getRange().first, str3);
                if (iFindFunctionEnd > matcherMatchResult.getRange().first) {
                    String strSubstring = str3.substring(matcherMatchResult.getRange().first, iFindFunctionEnd);
                    Pattern patternCompile = Pattern.compile("a\\s*=\\s*a\\.split\\s*\\(\\s*\"\"\\s*\\)");
                    patternCompile.getClass();
                    if (patternCompile.matcher(strSubstring).find()) {
                        Pattern patternCompile2 = Pattern.compile("return\\s+a\\.join\\s*\\(\\s*\"\"\\s*\\)");
                        patternCompile2.getClass();
                        if (patternCompile2.matcher(strSubstring).find()) {
                            return new PlayerScriptParser.FunctionMatch((String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(1));
                        }
                    }
                }
                return null;
            case 13:
                HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) obj;
                httpRequestBuilder.getClass();
                UtilsKt.header(httpRequestBuilder, HttpHeaders.UserAgent, "okhttp/5.4.0");
                UtilsKt.header(httpRequestBuilder, HttpHeaders.Accept, "application/json");
                if (str3 != null) {
                    UtilsKt.header(httpRequestBuilder, HttpHeaders.IfNoneMatch, str3);
                }
                HttpTimeoutKt.timeout(httpRequestBuilder, new YouTube$$ExternalSyntheticLambda2((byte) 15));
                return unit;
            case 14:
                Regex regex2 = (Regex) obj;
                regex2.getClass();
                MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(regex2, str3);
                if (matcherMatchResultFind$default == null || (str = (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1)) == null) {
                    return null;
                }
                return StringsKt__StringsJVMKt.toIntOrNull(10, str);
            case 15:
                Regex regex3 = (Regex) obj;
                regex3.getClass();
                MatcherMatchResult matcherMatchResultFind$default2 = Regex.find$default(regex3, str3);
                if (matcherMatchResultFind$default2 == null || (str2 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default2.getGroupValues()).get(1)) == null) {
                    return null;
                }
                return StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(str2, "\\/", "/", false), "\\u0026", "&", false);
            case 16:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM playlist_song_map WHERE playlistId = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str3);
                    sQLiteStatementPrepare.step();
                    return unit;
                } finally {
                }
            case 17:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                sQLiteStatementPrepare = sQLiteConnection2.prepare("SELECT * FROM search_history WHERE `query` LIKE ? || '%' ORDER BY id DESC");
                try {
                    sQLiteStatementPrepare.bindText(1, str3);
                    int columnIndexOrThrow = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow2 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "query");
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList.add(new SearchHistory(sQLiteStatementPrepare.getLong(columnIndexOrThrow), sQLiteStatementPrepare.getText(columnIndexOrThrow2)));
                    }
                    return arrayList;
                } finally {
                }
            case 18:
                SQLiteConnection sQLiteConnection3 = (SQLiteConnection) obj;
                sQLiteConnection3.getClass();
                sQLiteStatementPrepare = sQLiteConnection3.prepare("DELETE FROM playCount WHERE song = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str3);
                    sQLiteStatementPrepare.step();
                    int totalChangedRows = MathKt.getTotalChangedRows(sQLiteConnection3);
                    sQLiteStatementPrepare.close();
                    return Integer.valueOf(totalChangedRows);
                } finally {
                }
            case 19:
                SQLiteConnection sQLiteConnection4 = (SQLiteConnection) obj;
                sQLiteConnection4.getClass();
                sQLiteStatementPrepare = sQLiteConnection4.prepare("SELECT * FROM playCount WHERE song = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str3);
                    int columnIndexOrThrow3 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "song");
                    int columnIndexOrThrow4 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "year");
                    int columnIndexOrThrow5 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "month");
                    int columnIndexOrThrow6 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "count");
                    ArrayList arrayList2 = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList2.add(new PlayCountEntity((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), sQLiteStatementPrepare.getText(columnIndexOrThrow3)));
                    }
                    return arrayList2;
                } finally {
                }
            case 20:
                SQLiteConnection sQLiteConnection5 = (SQLiteConnection) obj;
                sQLiteConnection5.getClass();
                sQLiteStatementPrepare = sQLiteConnection5.prepare("SELECT COUNT(1) FROM related_song_map WHERE songId = ? LIMIT 1");
                try {
                    sQLiteStatementPrepare.bindText(1, str3);
                    if (sQLiteStatementPrepare.step()) {
                        z = ((int) sQLiteStatementPrepare.getLong(0)) != 0;
                    }
                    sQLiteStatementPrepare.close();
                    return Boolean.valueOf(z);
                } finally {
                }
            case 21:
                SQLiteConnection sQLiteConnection6 = (SQLiteConnection) obj;
                sQLiteConnection6.getClass();
                sQLiteStatementPrepare = sQLiteConnection6.prepare("SELECT *, (SELECT COUNT(1) FROM song_artist_map JOIN song ON song_artist_map.songId = song.id WHERE artistId = artist.id AND song.inLibrary IS NOT NULL) AS songCount FROM artist WHERE id = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str3);
                    int columnIndexOrThrow7 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow8 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, ContentDisposition.Parameters.Name);
                    int columnIndexOrThrow9 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow10 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "channelId");
                    int columnIndexOrThrow11 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastUpdateTime");
                    int columnIndexOrThrow12 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bookmarkedAt");
                    int columnIndexOrThrow13 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
                    int columnIndexOrThrow14 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isPodcastChannel");
                    int columnIndexOrThrow15 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "cachedPageJson");
                    int columnIndexOrThrow16 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "songCount");
                    if (sQLiteStatementPrepare.step()) {
                        int i = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16);
                        String text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                        String text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                        String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                        String text4 = sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                        LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow11)));
                        if (localDateTimeFromTimestamp == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                        }
                        artist = new Artist(new ArtistEntity(text, text2, text3, text4, localDateTimeFromTimestamp, Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow12))), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13)) != 0, ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)) != 0, sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15)), i, null);
                    } else {
                        artist = null;
                    }
                    return artist;
                } finally {
                }
            case 22:
                SQLiteConnection sQLiteConnection7 = (SQLiteConnection) obj;
                sQLiteConnection7.getClass();
                sQLiteStatementPrepare = sQLiteConnection7.prepare("SELECT SUM(playTime) FROM event WHERE songId = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str3);
                    return (!sQLiteStatementPrepare.step() || sQLiteStatementPrepare.isNull(0)) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(0));
                } finally {
                }
            case 23:
                SQLiteConnection sQLiteConnection8 = (SQLiteConnection) obj;
                sQLiteConnection8.getClass();
                sQLiteStatementPrepare = sQLiteConnection8.prepare("SELECT * FROM album_artist_map WHERE albumId = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str3);
                    int columnIndexOrThrow17 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "albumId");
                    int columnIndexOrThrow18 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "artistId");
                    int columnIndexOrThrow19 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "order");
                    ArrayList arrayList3 = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList3.add(new AlbumArtistMap(sQLiteStatementPrepare.getText(columnIndexOrThrow17), sQLiteStatementPrepare.getText(columnIndexOrThrow18), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19)));
                    }
                    return arrayList3;
                } finally {
                }
            case 24:
                SQLiteConnection sQLiteConnection9 = (SQLiteConnection) obj;
                sQLiteConnection9.getClass();
                sQLiteStatementPrepare = sQLiteConnection9.prepare("SELECT sum(count) from playCount WHERE song = ?");
                try {
                    if (str3 == null) {
                        sQLiteStatementPrepare.bindNull(1);
                    } else {
                        sQLiteStatementPrepare.bindText(1, str3);
                    }
                    int i2 = sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0;
                    sQLiteStatementPrepare.close();
                    return Integer.valueOf(i2);
                } finally {
                }
            case 25:
                SQLiteConnection sQLiteConnection10 = (SQLiteConnection) obj;
                sQLiteConnection10.getClass();
                sQLiteStatementPrepare = sQLiteConnection10.prepare("SELECT * FROM lyrics WHERE id = ?");
                try {
                    if (str3 == null) {
                        sQLiteStatementPrepare.bindNull(1);
                    } else {
                        sQLiteStatementPrepare.bindText(1, str3);
                    }
                    return sQLiteStatementPrepare.step() ? new LyricsEntity(sQLiteStatementPrepare.getText(FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id")), sQLiteStatementPrepare.getText(FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lyrics")), sQLiteStatementPrepare.getText(FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "provider")), sQLiteStatementPrepare.getText(FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "translatedLyrics")), sQLiteStatementPrepare.getText(FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "translationLanguage")), sQLiteStatementPrepare.getText(FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "translationMode"))) : null;
                } finally {
                }
            case 26:
                SQLiteConnection sQLiteConnection11 = (SQLiteConnection) obj;
                sQLiteConnection11.getClass();
                sQLiteStatementPrepare = sQLiteConnection11.prepare("SELECT * FROM format WHERE id = ?");
                try {
                    if (str3 == null) {
                        sQLiteStatementPrepare.bindNull(1);
                    } else {
                        sQLiteStatementPrepare.bindText(1, str3);
                    }
                    int columnIndexOrThrow20 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow21 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "itag");
                    int columnIndexOrThrow22 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "mimeType");
                    int columnIndexOrThrow23 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "codecs");
                    int columnIndexOrThrow24 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bitrate");
                    int columnIndexOrThrow25 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "sampleRate");
                    int columnIndexOrThrow26 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "contentLength");
                    int columnIndexOrThrow27 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "loudnessDb");
                    int columnIndexOrThrow28 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "perceptualLoudnessDb");
                    int columnIndexOrThrow29 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playbackUrl");
                    if (sQLiteStatementPrepare.step()) {
                        formatEntity = new FormatEntity(sQLiteStatementPrepare.getText(columnIndexOrThrow20), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow21), sQLiteStatementPrepare.getText(columnIndexOrThrow22), sQLiteStatementPrepare.getText(columnIndexOrThrow23), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow24), sQLiteStatementPrepare.isNull(columnIndexOrThrow25) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow25)), sQLiteStatementPrepare.getLong(columnIndexOrThrow26), sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow27)), sQLiteStatementPrepare.isNull(columnIndexOrThrow28) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow28)), sQLiteStatementPrepare.isNull(columnIndexOrThrow29) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow29));
                    } else {
                        formatEntity = null;
                    }
                    return formatEntity;
                } finally {
                }
            case 27:
                SQLiteConnection sQLiteConnection12 = (SQLiteConnection) obj;
                sQLiteConnection12.getClass();
                sQLiteStatementPrepare = sQLiteConnection12.prepare("SELECT COALESCE(MAX(position) + 1, 0) FROM playlist_song_map WHERE playlistId = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str3);
                    int i3 = sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0;
                    sQLiteStatementPrepare.close();
                    return Integer.valueOf(i3);
                } finally {
                }
            case 28:
                SQLiteConnection sQLiteConnection13 = (SQLiteConnection) obj;
                sQLiteConnection13.getClass();
                sQLiteStatementPrepare = sQLiteConnection13.prepare("SELECT * FROM album WHERE id = ? LIMIT 1");
                try {
                    sQLiteStatementPrepare.bindText(1, str3);
                    int columnIndexOrThrow30 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow31 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playlistId");
                    int columnIndexOrThrow32 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow33 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "year");
                    int columnIndexOrThrow34 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow35 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "themeColor");
                    int columnIndexOrThrow36 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "songCount");
                    int columnIndexOrThrow37 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
                    int columnIndexOrThrow38 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "explicit");
                    int columnIndexOrThrow39 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastUpdateTime");
                    int columnIndexOrThrow40 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bookmarkedAt");
                    int columnIndexOrThrow41 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "likedDate");
                    int columnIndexOrThrow42 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "inLibrary");
                    int columnIndexOrThrow43 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
                    int columnIndexOrThrow44 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isUploaded");
                    if (sQLiteStatementPrepare.step()) {
                        String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow30);
                        String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow31) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow31);
                        String text7 = sQLiteStatementPrepare.getText(columnIndexOrThrow32);
                        Integer numValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow33) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow33));
                        String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow34) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow34);
                        Integer numValueOf2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow35) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow35));
                        int i4 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow36);
                        int i5 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow37);
                        boolean z2 = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow38)) != 0;
                        LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow39) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow39)));
                        if (localDateTimeFromTimestamp2 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                        }
                        albumEntity = new AlbumEntity(text5, text6, text7, numValueOf, text8, numValueOf2, i4, i5, z2, localDateTimeFromTimestamp2, Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow40) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow40))), Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow41) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow41))), Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow42) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow42))), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow43)) != 0, ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow44)) != 0);
                    } else {
                        albumEntity = null;
                    }
                    return albumEntity;
                } finally {
                }
            default:
                SQLiteConnection sQLiteConnection14 = (SQLiteConnection) obj;
                sQLiteConnection14.getClass();
                sQLiteStatementPrepare = sQLiteConnection14.prepare("SELECT * FROM set_video_id WHERE videoId = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str3);
                    int columnIndexOrThrow45 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "videoId");
                    int columnIndexOrThrow46 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "setVideoId");
                    if (sQLiteStatementPrepare.step()) {
                        setVideoIdEntity = new SetVideoIdEntity(sQLiteStatementPrepare.getText(columnIndexOrThrow45), sQLiteStatementPrepare.isNull(columnIndexOrThrow46) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow46));
                    } else {
                        setVideoIdEntity = null;
                    }
                    return setVideoIdEntity;
                } finally {
                }
        }
    }

    public /* synthetic */ IconKt$$ExternalSyntheticLambda1(String str, byte b) {
        this.$r8$classId = b;
        this.f$0 = str;
    }
}
