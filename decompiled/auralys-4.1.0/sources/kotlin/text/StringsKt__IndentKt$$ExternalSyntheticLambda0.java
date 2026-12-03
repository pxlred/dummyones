package kotlin.text;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import coil3.util.FileSystemsKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.music.db.Converters;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.PlaylistSongMap;
import com.metrolist.music.db.entities.PodcastEntity;
import com.metrolist.music.db.entities.SearchHistory;
import com.metrolist.music.db.entities.SongArtistMap;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.eq.data.SavedEQProfile;
import io.ktor.http.ContentDisposition;
import io.ktor.http.LinkHeader;
import io.ktor.http.ParametersBuilder;
import java.time.LocalDateTime;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class StringsKt__IndentKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ StringsKt__IndentKt$$ExternalSyntheticLambda0(String str, byte b) {
        this.$r8$classId = b;
        this.f$0 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) throws Exception {
        SQLiteStatement sQLiteStatementPrepare;
        boolean z;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        String str = this.f$0;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                str2.getClass();
                return StringsKt.isBlank(str2) ? str2.length() < str.length() ? str : str2 : str.concat(str2);
            case 1:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song_artist_map WHERE songId = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    int columnIndexOrThrow = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "songId");
                    int columnIndexOrThrow2 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "artistId");
                    int columnIndexOrThrow3 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "position");
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList.add(new SongArtistMap(sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.getText(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)));
                    }
                    return arrayList;
                } finally {
                }
            case 2:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                sQLiteStatementPrepare = sQLiteConnection2.prepare("SELECT * FROM artist WHERE name = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    int columnIndexOrThrow4 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow5 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, ContentDisposition.Parameters.Name);
                    int columnIndexOrThrow6 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow7 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "channelId");
                    int columnIndexOrThrow8 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastUpdateTime");
                    int columnIndexOrThrow9 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bookmarkedAt");
                    int columnIndexOrThrow10 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
                    int columnIndexOrThrow11 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isPodcastChannel");
                    int columnIndexOrThrow12 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "cachedPageJson");
                    if (sQLiteStatementPrepare.step()) {
                        String text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                        String text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                        String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                        String text4 = sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                        LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow8)));
                        if (localDateTimeFromTimestamp == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                        }
                        artistEntity = new ArtistEntity(text, text2, text3, text4, localDateTimeFromTimestamp, Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow9))), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)) != 0, ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11)) != 0, sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                    }
                    return artistEntity;
                } finally {
                }
            case 3:
                SQLiteConnection sQLiteConnection3 = (SQLiteConnection) obj;
                sQLiteConnection3.getClass();
                sQLiteStatementPrepare = sQLiteConnection3.prepare("SELECT playbackPosition FROM song WHERE id = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    if (sQLiteStatementPrepare.step() && !sQLiteStatementPrepare.isNull(0)) {
                        artistEntity = Long.valueOf(sQLiteStatementPrepare.getLong(0));
                    }
                    return artistEntity;
                } finally {
                }
            case 4:
                SQLiteConnection sQLiteConnection4 = (SQLiteConnection) obj;
                sQLiteConnection4.getClass();
                sQLiteStatementPrepare = sQLiteConnection4.prepare("SELECT * FROM song WHERE id = ? LIMIT 1");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    int columnIndexOrThrow13 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow14 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow15 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
                    int columnIndexOrThrow16 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow17 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "albumId");
                    int columnIndexOrThrow18 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "albumName");
                    int columnIndexOrThrow19 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "explicit");
                    int columnIndexOrThrow20 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "year");
                    int columnIndexOrThrow21 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
                    int columnIndexOrThrow22 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "dateModified");
                    int columnIndexOrThrow23 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "liked");
                    int columnIndexOrThrow24 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "likedDate");
                    int columnIndexOrThrow25 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalPlayTime");
                    int columnIndexOrThrow26 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "inLibrary");
                    int columnIndexOrThrow27 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "dateDownload");
                    int columnIndexOrThrow28 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
                    int columnIndexOrThrow29 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "libraryAddToken");
                    int columnIndexOrThrow30 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "libraryRemoveToken");
                    int columnIndexOrThrow31 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lyricsOffset");
                    int columnIndexOrThrow32 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "romanizeLyrics");
                    int columnIndexOrThrow33 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDownloaded");
                    int columnIndexOrThrow34 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isUploaded");
                    int columnIndexOrThrow35 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isVideo");
                    int columnIndexOrThrow36 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isEpisode");
                    int columnIndexOrThrow37 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playbackPosition");
                    int columnIndexOrThrow38 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "uploadEntityId");
                    int columnIndexOrThrow39 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isCached");
                    if (sQLiteStatementPrepare.step()) {
                        artistEntity = new SongEntity(sQLiteStatementPrepare.getText(columnIndexOrThrow13), sQLiteStatementPrepare.getText(columnIndexOrThrow14), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15), sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow16), sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17), sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow18), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19)) != 0, sQLiteStatementPrepare.isNull(columnIndexOrThrow20) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow20)), Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow21))), Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow22) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow22))), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow23)) != 0, Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow24))), sQLiteStatementPrepare.getLong(columnIndexOrThrow25), Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow26))), Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow27))), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow28)) != 0, sQLiteStatementPrepare.isNull(columnIndexOrThrow29) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow29), sQLiteStatementPrepare.isNull(columnIndexOrThrow30) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow30), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow31), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow32)) != 0, ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow33)) != 0, ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow34)) != 0, ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow35)) != 0, ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow36)) != 0, sQLiteStatementPrepare.isNull(columnIndexOrThrow37) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow37)), sQLiteStatementPrepare.isNull(columnIndexOrThrow38) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow38), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow39)) != 0);
                    }
                    return artistEntity;
                } finally {
                }
            case 5:
                SQLiteConnection sQLiteConnection5 = (SQLiteConnection) obj;
                sQLiteConnection5.getClass();
                sQLiteStatementPrepare = sQLiteConnection5.prepare("SELECT * FROM podcast WHERE id = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    int columnIndexOrThrow40 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow41 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow42 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "author");
                    int columnIndexOrThrow43 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow44 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "channelId");
                    int columnIndexOrThrow45 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bookmarkedAt");
                    int columnIndexOrThrow46 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastUpdateTime");
                    int columnIndexOrThrow47 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "libraryAddToken");
                    int columnIndexOrThrow48 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "libraryRemoveToken");
                    if (sQLiteStatementPrepare.step()) {
                        String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow40);
                        String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow41);
                        String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow42) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow42);
                        String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow43) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow43);
                        String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow44) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow44);
                        LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow45) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow45)));
                        LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow46) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow46)));
                        if (localDateTimeFromTimestamp3 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                        }
                        artistEntity = new PodcastEntity(text5, text6, text7, text8, text9, localDateTimeFromTimestamp2, localDateTimeFromTimestamp3, sQLiteStatementPrepare.isNull(columnIndexOrThrow47) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow47), sQLiteStatementPrepare.isNull(columnIndexOrThrow48) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow48));
                    }
                    return artistEntity;
                } finally {
                }
            case 6:
                SQLiteConnection sQLiteConnection6 = (SQLiteConnection) obj;
                sQLiteConnection6.getClass();
                sQLiteStatementPrepare = sQLiteConnection6.prepare("SELECT * FROM artist WHERE id = ? LIMIT 1");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    int columnIndexOrThrow49 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow50 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, ContentDisposition.Parameters.Name);
                    int columnIndexOrThrow51 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow52 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "channelId");
                    int columnIndexOrThrow53 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastUpdateTime");
                    int columnIndexOrThrow54 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bookmarkedAt");
                    int columnIndexOrThrow55 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
                    int columnIndexOrThrow56 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isPodcastChannel");
                    int columnIndexOrThrow57 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "cachedPageJson");
                    if (sQLiteStatementPrepare.step()) {
                        String text10 = sQLiteStatementPrepare.getText(columnIndexOrThrow49);
                        String text11 = sQLiteStatementPrepare.getText(columnIndexOrThrow50);
                        String text12 = sQLiteStatementPrepare.isNull(columnIndexOrThrow51) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow51);
                        String text13 = sQLiteStatementPrepare.isNull(columnIndexOrThrow52) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow52);
                        LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow53) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow53)));
                        if (localDateTimeFromTimestamp4 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                        }
                        artistEntity = new ArtistEntity(text10, text11, text12, text13, localDateTimeFromTimestamp4, Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow54) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow54))), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow55)) != 0, ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow56)) != 0, sQLiteStatementPrepare.isNull(columnIndexOrThrow57) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow57));
                    }
                    return artistEntity;
                } finally {
                }
            case 7:
                SQLiteConnection sQLiteConnection7 = (SQLiteConnection) obj;
                sQLiteConnection7.getClass();
                sQLiteStatementPrepare = sQLiteConnection7.prepare("SELECT * FROM playlist_song_map WHERE playlistId = ? AND position >= ? ORDER BY position");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    sQLiteStatementPrepare.bindLong(2, 0L);
                    int columnIndexOrThrow58 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow59 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playlistId");
                    int columnIndexOrThrow60 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "songId");
                    int columnIndexOrThrow61 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "position");
                    int columnIndexOrThrow62 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "setVideoId");
                    ArrayList arrayList2 = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList2.add(new PlaylistSongMap((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow58), sQLiteStatementPrepare.getText(columnIndexOrThrow59), sQLiteStatementPrepare.getText(columnIndexOrThrow60), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow61), sQLiteStatementPrepare.isNull(columnIndexOrThrow62) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow62)));
                    }
                    return arrayList2;
                } finally {
                }
            case 8:
                SQLiteConnection sQLiteConnection8 = (SQLiteConnection) obj;
                sQLiteConnection8.getClass();
                sQLiteStatementPrepare = sQLiteConnection8.prepare("DELETE FROM format WHERE id = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    sQLiteStatementPrepare.step();
                    return unit;
                } finally {
                }
            case 9:
                SQLiteConnection sQLiteConnection9 = (SQLiteConnection) obj;
                sQLiteConnection9.getClass();
                sQLiteStatementPrepare = sQLiteConnection9.prepare("\n        SELECT song.id FROM song\n        JOIN playlist_song_map ON playlist_song_map.songId = song.id\n        WHERE playlist_song_map.playlistId = ?\n          AND NOT EXISTS (\n              SELECT 1 FROM song_artist_map WHERE song_artist_map.songId = song.id\n          )\n        ");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    ArrayList arrayList3 = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList3.add(sQLiteStatementPrepare.getText(0));
                    }
                    return arrayList3;
                } finally {
                }
            case 10:
                SQLiteConnection sQLiteConnection10 = (SQLiteConnection) obj;
                sQLiteConnection10.getClass();
                sQLiteStatementPrepare = sQLiteConnection10.prepare("SELECT EXISTS(SELECT * FROM speed_dial_item WHERE id = ?)");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    if (sQLiteStatementPrepare.step()) {
                        z = ((int) sQLiteStatementPrepare.getLong(0)) != 0;
                    }
                    sQLiteStatementPrepare.close();
                    return Boolean.valueOf(z);
                } finally {
                }
            case 11:
                SQLiteConnection sQLiteConnection11 = (SQLiteConnection) obj;
                sQLiteConnection11.getClass();
                sQLiteStatementPrepare = sQLiteConnection11.prepare("DELETE FROM speed_dial_item WHERE id = ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    sQLiteStatementPrepare.step();
                    return unit;
                } finally {
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ParametersBuilder parametersBuilder = (ParametersBuilder) obj;
                parametersBuilder.getClass();
                parametersBuilder.append("refresh_token", str);
                return unit;
            case 13:
                return Boolean.valueOf(Intrinsics.areEqual(((SavedEQProfile) obj).id, str));
            case 14:
                MusicDatabase musicDatabase = (MusicDatabase) obj;
                SearchHistory searchHistory = new SearchHistory(0L, str);
                musicDatabase.getClass();
                musicDatabase.$$delegate_0.insert(searchHistory);
                return unit;
            case 15:
                MusicDatabase musicDatabase2 = (MusicDatabase) obj;
                SearchHistory searchHistory2 = new SearchHistory(0L, str);
                musicDatabase2.getClass();
                musicDatabase2.$$delegate_0.insert(searchHistory2);
                return unit;
            case 16:
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver.getClass();
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
                return unit;
            case 17:
                SemanticsPropertyReceiver semanticsPropertyReceiver2 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver2.getClass();
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver2, str);
                return unit;
            default:
                IntRange intRange = (IntRange) obj;
                intRange.getClass();
                return StringsKt.substring((CharSequence) str, intRange);
        }
    }

    public /* synthetic */ StringsKt__IndentKt$$ExternalSyntheticLambda0(String str, DatabaseDao_Impl databaseDao_Impl, byte b) {
        this.$r8$classId = b;
        this.f$0 = str;
    }
}
