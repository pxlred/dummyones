package com.metrolist.music.db;

import androidx.collection.ArrayMap;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import coil3.util.FileSystemsKt;
import com.metrolist.music.db.entities.Album;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.FormatEntity;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import io.ktor.http.ContentDisposition;
import io.ktor.http.LinkHeader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class DatabaseDao_Impl$$ExternalSyntheticLambda98 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ int f$2;
    public final /* synthetic */ DatabaseDao_Impl f$3;

    public /* synthetic */ DatabaseDao_Impl$$ExternalSyntheticLambda98(String str, int i, DatabaseDao_Impl databaseDao_Impl, byte b) {
        this.$r8$classId = b;
        this.f$1 = str;
        this.f$2 = i;
        this.f$3 = databaseDao_Impl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda149(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        int i7;
        String str = this.f$1;
        int i8 = this.f$2;
        DatabaseDao_Impl databaseDao_Impl = this.f$3;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE title LIKE '%' || ? || '%' AND inLibrary IS NOT NULL LIMIT ?");
        try {
            sQLiteStatementPrepare.bindText(1, str);
            sQLiteStatementPrepare.bindLong(2, i8);
            int columnIndexOrThrow = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, LinkHeader.Parameters.Title);
            int columnIndexOrThrow3 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
            int columnIndexOrThrow4 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
            int columnIndexOrThrow5 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "albumId");
            int columnIndexOrThrow6 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "albumName");
            int columnIndexOrThrow7 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "explicit");
            int columnIndexOrThrow8 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "year");
            int columnIndexOrThrow9 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow10 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "dateModified");
            int columnIndexOrThrow11 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "liked");
            int columnIndexOrThrow12 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "likedDate");
            int columnIndexOrThrow13 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalPlayTime");
            int columnIndexOrThrow14 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "inLibrary");
            int columnIndexOrThrow15 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "dateDownload");
            int columnIndexOrThrow16 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
            int columnIndexOrThrow17 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "libraryAddToken");
            int columnIndexOrThrow18 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "libraryRemoveToken");
            int columnIndexOrThrow19 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lyricsOffset");
            int columnIndexOrThrow20 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "romanizeLyrics");
            int columnIndexOrThrow21 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDownloaded");
            int columnIndexOrThrow22 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isUploaded");
            int columnIndexOrThrow23 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isVideo");
            int columnIndexOrThrow24 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isEpisode");
            int columnIndexOrThrow25 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playbackPosition");
            int columnIndexOrThrow26 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "uploadEntityId");
            int columnIndexOrThrow27 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isCached");
            int i9 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i10 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i11 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i12 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i7 = columnIndexOrThrow8;
                } else {
                    i7 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i7;
            }
            int i13 = columnIndexOrThrow8;
            String str2 = null;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                int i14 = columnIndexOrThrow2;
                int i15 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? str2 : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? str2 : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? str2 : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i16 = i13;
                if (sQLiteStatementPrepare.isNull(i16)) {
                    i = columnIndexOrThrow3;
                    i2 = columnIndexOrThrow4;
                    numValueOf = str2;
                } else {
                    i = columnIndexOrThrow3;
                    i2 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i16));
                }
                int i17 = i12;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? str2 : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = i11;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i18) ? str2 : Long.valueOf(sQLiteStatementPrepare.getLong(i18)));
                i13 = i16;
                int i19 = i10;
                int i20 = i;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i19)) != 0;
                int i21 = i9;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i21) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i21)));
                int i22 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i22);
                i9 = i21;
                int i23 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i23) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i23)));
                columnIndexOrThrow14 = i23;
                int i24 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i24) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i24)));
                columnIndexOrThrow15 = i24;
                i12 = i17;
                int i25 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i25)) != 0;
                int i26 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i26) ? null : sQLiteStatementPrepare.getText(i26);
                int i27 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    text = null;
                    i4 = i25;
                    i3 = i26;
                } else {
                    text = sQLiteStatementPrepare.getText(i27);
                    i3 = i26;
                    i4 = i25;
                }
                int i28 = columnIndexOrThrow19;
                int i29 = (int) sQLiteStatementPrepare.getLong(i28);
                columnIndexOrThrow13 = i22;
                int i30 = columnIndexOrThrow20;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow21 = i31;
                int i32 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                columnIndexOrThrow22 = i32;
                int i33 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i33)) != 0;
                columnIndexOrThrow23 = i33;
                int i34 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i34)) != 0;
                int i35 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i35) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i35));
                int i36 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i36)) {
                    text2 = null;
                    columnIndexOrThrow25 = i35;
                    columnIndexOrThrow24 = i34;
                    i5 = i30;
                    i6 = columnIndexOrThrow27;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i36);
                    columnIndexOrThrow25 = i35;
                    i5 = i30;
                    i6 = columnIndexOrThrow27;
                    columnIndexOrThrow24 = i34;
                }
                SongEntity songEntity = new SongEntity(text5, text6, i15, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i29, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i6)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i6;
                columnIndexOrThrow2 = i14;
                i11 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i27;
                columnIndexOrThrow19 = i28;
                columnIndexOrThrow20 = i5;
                columnIndexOrThrow3 = i20;
                columnIndexOrThrow4 = i2;
                columnIndexOrThrow26 = i36;
                i10 = i19;
                str2 = null;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        String text;
        int i;
        String text2;
        int i2;
        int i3;
        String text3;
        int i4;
        int i5;
        String text4;
        int i6;
        int i7;
        int i8;
        Integer numValueOf;
        byte b = this.$r8$classId;
        DatabaseDao_Impl databaseDao_Impl = this.f$3;
        int i9 = this.f$2;
        String str = this.f$1;
        switch (b) {
            case 0:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT *, (SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id) AS songCount FROM playlist WHERE name LIKE '%' || ? || '%' LIMIT ?");
                try {
                    sQLiteStatementPrepare.bindText(1, str);
                    sQLiteStatementPrepare.bindLong(2, i9);
                    int columnIndexOrThrow = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow2 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, ContentDisposition.Parameters.Name);
                    int columnIndexOrThrow3 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "browseId");
                    int columnIndexOrThrow4 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "createdAt");
                    int columnIndexOrThrow5 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastUpdateTime");
                    int columnIndexOrThrow6 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isEditable");
                    int columnIndexOrThrow7 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bookmarkedAt");
                    int columnIndexOrThrow8 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "remoteSongCount");
                    int columnIndexOrThrow9 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playEndpointParams");
                    int columnIndexOrThrow10 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow11 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "shuffleEndpointParams");
                    int columnIndexOrThrow12 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "radioEndpointParams");
                    int columnIndexOrThrow13 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
                    int columnIndexOrThrow14 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAutoSync");
                    int columnIndexOrThrow15 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "songCount");
                    int i10 = columnIndexOrThrow14;
                    int i11 = columnIndexOrThrow12;
                    ArrayMap arrayMap = new ArrayMap(0);
                    while (sQLiteStatementPrepare.step()) {
                        String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                        if (!arrayMap.containsKey(text5)) {
                            arrayMap.put(text5, new ArrayList());
                            columnIndexOrThrow10 = columnIndexOrThrow10;
                        }
                    }
                    int i12 = columnIndexOrThrow10;
                    sQLiteStatementPrepare.reset();
                    databaseDao_Impl.__fetchRelationshipsongAsjavaLangString(sQLiteConnection, arrayMap);
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        ArrayMap arrayMap2 = arrayMap;
                        int i13 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15);
                        String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                        String text7 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                        String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                        LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow4)));
                        LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                        boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)) != 0;
                        LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                        Integer numValueOf2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                        String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                        int i14 = i12;
                        String text10 = sQLiteStatementPrepare.isNull(i14) ? null : sQLiteStatementPrepare.getText(i14);
                        int i15 = columnIndexOrThrow11;
                        String text11 = sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15);
                        int i16 = i11;
                        if (sQLiteStatementPrepare.isNull(i16)) {
                            text = null;
                            i11 = i16;
                            i = columnIndexOrThrow7;
                        } else {
                            text = sQLiteStatementPrepare.getText(i16);
                            i = columnIndexOrThrow7;
                            i11 = i16;
                        }
                        int i17 = columnIndexOrThrow13;
                        int i18 = columnIndexOrThrow5;
                        int i19 = i10;
                        int i20 = columnIndexOrThrow2;
                        PlaylistEntity playlistEntity = new PlaylistEntity(text6, text7, text8, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z, localDateTimeFromTimestamp3, numValueOf2, text9, text10, text11, text, ((int) sQLiteStatementPrepare.getLong(i17)) != 0, ((int) sQLiteStatementPrepare.getLong(i19)) != 0);
                        int i21 = columnIndexOrThrow;
                        Object value = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                        value.getClass();
                        arrayList.add(new Playlist(playlistEntity, i13, (List) value));
                        columnIndexOrThrow5 = i18;
                        columnIndexOrThrow13 = i17;
                        columnIndexOrThrow2 = i20;
                        columnIndexOrThrow = i21;
                        i10 = i19;
                        columnIndexOrThrow7 = i;
                        i12 = i14;
                        arrayMap = arrayMap2;
                        columnIndexOrThrow11 = i15;
                    }
                    sQLiteStatementPrepare.close();
                    return arrayList;
                } catch (Throwable th) {
                    sQLiteStatementPrepare.close();
                    throw th;
                }
            case 1:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                SQLiteStatement sQLiteStatementPrepare2 = sQLiteConnection2.prepare("\n    SELECT * FROM song \n    WHERE (\n        title LIKE '%' || ? || '%' \n        OR EXISTS (\n            SELECT 1 FROM song_artist_map \n            JOIN artist ON song_artist_map.artistId = artist.id \n            WHERE song_artist_map.songId = song.id \n            AND artist.name LIKE '%' || ? || '%'\n        ) \n        OR EXISTS (\n            SELECT 1 FROM album \n            WHERE album.id = song.albumId \n            AND album.title LIKE '%' || ? || '%'\n        )\n        OR EXISTS (\n            SELECT 1 FROM playlist_song_map \n            JOIN playlist ON playlist_song_map.playlistId = playlist.id \n            WHERE playlist_song_map.songId = song.id \n            AND playlist.name LIKE '%' || ? || '%'\n        )\n    )\n    ORDER BY totalPlayTime DESC, id ASC\n    LIMIT ?\n    ");
                try {
                    sQLiteStatementPrepare2.bindText(1, str);
                    sQLiteStatementPrepare2.bindText(2, str);
                    sQLiteStatementPrepare2.bindText(3, str);
                    sQLiteStatementPrepare2.bindText(4, str);
                    sQLiteStatementPrepare2.bindLong(5, i9);
                    int columnIndexOrThrow16 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "id");
                    int columnIndexOrThrow17 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow18 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "duration");
                    int columnIndexOrThrow19 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "thumbnailUrl");
                    int columnIndexOrThrow20 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "albumId");
                    int columnIndexOrThrow21 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "albumName");
                    int columnIndexOrThrow22 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "explicit");
                    int columnIndexOrThrow23 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "year");
                    int columnIndexOrThrow24 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "date");
                    int columnIndexOrThrow25 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "dateModified");
                    int columnIndexOrThrow26 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "liked");
                    int columnIndexOrThrow27 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "likedDate");
                    int columnIndexOrThrow28 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "totalPlayTime");
                    int columnIndexOrThrow29 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "inLibrary");
                    int columnIndexOrThrow30 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "dateDownload");
                    int columnIndexOrThrow31 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isLocal");
                    int columnIndexOrThrow32 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "libraryAddToken");
                    int columnIndexOrThrow33 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "libraryRemoveToken");
                    int columnIndexOrThrow34 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "lyricsOffset");
                    int columnIndexOrThrow35 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "romanizeLyrics");
                    int columnIndexOrThrow36 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isDownloaded");
                    int columnIndexOrThrow37 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isUploaded");
                    int columnIndexOrThrow38 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isVideo");
                    int columnIndexOrThrow39 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isEpisode");
                    int columnIndexOrThrow40 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "playbackPosition");
                    int columnIndexOrThrow41 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "uploadEntityId");
                    int columnIndexOrThrow42 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isCached");
                    int i22 = columnIndexOrThrow36;
                    ArrayMap arrayMap3 = new ArrayMap(0);
                    int i23 = columnIndexOrThrow30;
                    ArrayMap arrayMap4 = new ArrayMap(0);
                    int i24 = columnIndexOrThrow28;
                    ArrayMap arrayMap5 = new ArrayMap(0);
                    int i25 = columnIndexOrThrow26;
                    ArrayMap arrayMap6 = new ArrayMap(0);
                    while (sQLiteStatementPrepare2.step()) {
                        String text12 = sQLiteStatementPrepare2.getText(columnIndexOrThrow16);
                        if (arrayMap3.containsKey(text12)) {
                            i7 = columnIndexOrThrow24;
                        } else {
                            i7 = columnIndexOrThrow24;
                            arrayMap3.put(text12, new ArrayList());
                        }
                        String text13 = sQLiteStatementPrepare2.getText(columnIndexOrThrow16);
                        if (!arrayMap4.containsKey(text13)) {
                            arrayMap4.put(text13, new ArrayList());
                        }
                        arrayMap5.put(sQLiteStatementPrepare2.getText(columnIndexOrThrow16), null);
                        arrayMap6.put(sQLiteStatementPrepare2.getText(columnIndexOrThrow16), null);
                        columnIndexOrThrow24 = i7;
                    }
                    int i26 = columnIndexOrThrow24;
                    sQLiteStatementPrepare2.reset();
                    databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection2, arrayMap3);
                    databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection2, arrayMap4);
                    databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection2, arrayMap5);
                    databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection2, arrayMap6);
                    ArrayList arrayList2 = new ArrayList();
                    while (sQLiteStatementPrepare2.step()) {
                        String text14 = sQLiteStatementPrepare2.getText(columnIndexOrThrow16);
                        String text15 = sQLiteStatementPrepare2.getText(columnIndexOrThrow17);
                        ArrayMap arrayMap7 = arrayMap6;
                        int i27 = (int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow18);
                        String text16 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow19) ? null : sQLiteStatementPrepare2.getText(columnIndexOrThrow19);
                        String text17 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow20) ? null : sQLiteStatementPrepare2.getText(columnIndexOrThrow20);
                        if (sQLiteStatementPrepare2.isNull(columnIndexOrThrow21)) {
                            text2 = null;
                            i3 = columnIndexOrThrow18;
                            i2 = columnIndexOrThrow19;
                        } else {
                            text2 = sQLiteStatementPrepare2.getText(columnIndexOrThrow21);
                            i2 = columnIndexOrThrow19;
                            i3 = columnIndexOrThrow18;
                        }
                        boolean z2 = ((int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow22)) != 0;
                        Integer numValueOf3 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow23) ? null : Integer.valueOf((int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow23));
                        int i28 = i26;
                        LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i28) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i28)));
                        int i29 = columnIndexOrThrow25;
                        LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i29) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i29)));
                        int i30 = columnIndexOrThrow17;
                        i26 = i28;
                        int i31 = i25;
                        int i32 = columnIndexOrThrow22;
                        boolean z3 = ((int) sQLiteStatementPrepare2.getLong(i31)) != 0;
                        int i33 = columnIndexOrThrow27;
                        LocalDateTime localDateTimeFromTimestamp6 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i33)));
                        int i34 = i24;
                        long j = sQLiteStatementPrepare2.getLong(i34);
                        int i35 = columnIndexOrThrow29;
                        LocalDateTime localDateTimeFromTimestamp7 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i35) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i35)));
                        columnIndexOrThrow29 = i35;
                        int i36 = i23;
                        LocalDateTime localDateTimeFromTimestamp8 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i36) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i36)));
                        i23 = i36;
                        columnIndexOrThrow27 = i33;
                        int i37 = columnIndexOrThrow31;
                        boolean z4 = ((int) sQLiteStatementPrepare2.getLong(i37)) != 0;
                        int i38 = columnIndexOrThrow32;
                        String text18 = sQLiteStatementPrepare2.isNull(i38) ? null : sQLiteStatementPrepare2.getText(i38);
                        int i39 = columnIndexOrThrow33;
                        if (sQLiteStatementPrepare2.isNull(i39)) {
                            text3 = null;
                            i5 = i37;
                            i4 = i38;
                        } else {
                            text3 = sQLiteStatementPrepare2.getText(i39);
                            i4 = i38;
                            i5 = i37;
                        }
                        int i40 = columnIndexOrThrow34;
                        int i41 = (int) sQLiteStatementPrepare2.getLong(i40);
                        int i42 = columnIndexOrThrow35;
                        int i43 = columnIndexOrThrow23;
                        boolean z5 = ((int) sQLiteStatementPrepare2.getLong(i42)) != 0;
                        int i44 = i22;
                        boolean z6 = ((int) sQLiteStatementPrepare2.getLong(i44)) != 0;
                        i22 = i44;
                        int i45 = columnIndexOrThrow37;
                        boolean z7 = ((int) sQLiteStatementPrepare2.getLong(i45)) != 0;
                        int i46 = columnIndexOrThrow38;
                        boolean z8 = ((int) sQLiteStatementPrepare2.getLong(i46)) != 0;
                        columnIndexOrThrow38 = i46;
                        int i47 = columnIndexOrThrow39;
                        boolean z9 = ((int) sQLiteStatementPrepare2.getLong(i47)) != 0;
                        int i48 = columnIndexOrThrow40;
                        Long lValueOf = sQLiteStatementPrepare2.isNull(i48) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i48));
                        int i49 = columnIndexOrThrow41;
                        if (sQLiteStatementPrepare2.isNull(i49)) {
                            text4 = null;
                            i6 = i40;
                            columnIndexOrThrow40 = i48;
                            columnIndexOrThrow41 = i49;
                        } else {
                            text4 = sQLiteStatementPrepare2.getText(i49);
                            columnIndexOrThrow40 = i48;
                            columnIndexOrThrow41 = i49;
                            i6 = i40;
                        }
                        int i50 = columnIndexOrThrow42;
                        SongEntity songEntity = new SongEntity(text14, text15, i27, text16, text17, text2, z2, numValueOf3, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, localDateTimeFromTimestamp6, j, localDateTimeFromTimestamp7, localDateTimeFromTimestamp8, z4, text18, text3, i41, z5, z6, z7, z8, z9, lValueOf, text4, ((int) sQLiteStatementPrepare2.getLong(i50)) != 0);
                        Object value2 = MapsKt__MapsKt.getValue(arrayMap3, sQLiteStatementPrepare2.getText(columnIndexOrThrow16));
                        value2.getClass();
                        List list = (List) value2;
                        Object value3 = MapsKt__MapsKt.getValue(arrayMap4, sQLiteStatementPrepare2.getText(columnIndexOrThrow16));
                        value3.getClass();
                        arrayList2.add(new Song(songEntity, list, (List) value3, (AlbumEntity) arrayMap5.get(sQLiteStatementPrepare2.getText(columnIndexOrThrow16)), (FormatEntity) arrayMap7.get(sQLiteStatementPrepare2.getText(columnIndexOrThrow16))));
                        columnIndexOrThrow37 = i45;
                        columnIndexOrThrow23 = i43;
                        columnIndexOrThrow35 = i42;
                        columnIndexOrThrow42 = i50;
                        columnIndexOrThrow18 = i3;
                        columnIndexOrThrow22 = i32;
                        columnIndexOrThrow17 = i30;
                        arrayMap6 = arrayMap7;
                        i25 = i31;
                        columnIndexOrThrow25 = i29;
                        i24 = i34;
                        columnIndexOrThrow31 = i5;
                        columnIndexOrThrow32 = i4;
                        columnIndexOrThrow33 = i39;
                        columnIndexOrThrow34 = i6;
                        columnIndexOrThrow39 = i47;
                        columnIndexOrThrow19 = i2;
                    }
                    sQLiteStatementPrepare2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    sQLiteStatementPrepare2.close();
                    throw th2;
                }
            case 2:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda149(obj);
            default:
                SQLiteConnection sQLiteConnection3 = (SQLiteConnection) obj;
                sQLiteConnection3.getClass();
                SQLiteStatement sQLiteStatementPrepare3 = sQLiteConnection3.prepare("SELECT * FROM album WHERE title LIKE '%' || ? || '%' AND EXISTS(SELECT * FROM song WHERE song.albumId = album.id AND song.inLibrary IS NOT NULL) LIMIT ?");
                try {
                    sQLiteStatementPrepare3.bindText(1, str);
                    sQLiteStatementPrepare3.bindLong(2, i9);
                    int columnIndexOrThrow43 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "id");
                    int columnIndexOrThrow44 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "playlistId");
                    int columnIndexOrThrow45 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow46 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "year");
                    int columnIndexOrThrow47 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "thumbnailUrl");
                    int columnIndexOrThrow48 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "themeColor");
                    int columnIndexOrThrow49 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "songCount");
                    int columnIndexOrThrow50 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "duration");
                    int columnIndexOrThrow51 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "explicit");
                    int columnIndexOrThrow52 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "lastUpdateTime");
                    int columnIndexOrThrow53 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "bookmarkedAt");
                    int columnIndexOrThrow54 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "likedDate");
                    int columnIndexOrThrow55 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "inLibrary");
                    int columnIndexOrThrow56 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "isLocal");
                    int columnIndexOrThrow57 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "isUploaded");
                    int i51 = columnIndexOrThrow56;
                    ArrayMap arrayMap8 = new ArrayMap(0);
                    while (sQLiteStatementPrepare3.step()) {
                        String text19 = sQLiteStatementPrepare3.getText(columnIndexOrThrow43);
                        if (!arrayMap8.containsKey(text19)) {
                            arrayMap8.put(text19, new ArrayList());
                            columnIndexOrThrow55 = columnIndexOrThrow55;
                        }
                    }
                    int i52 = columnIndexOrThrow55;
                    sQLiteStatementPrepare3.reset();
                    databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity_1(sQLiteConnection3, arrayMap8);
                    ArrayList arrayList3 = new ArrayList();
                    while (sQLiteStatementPrepare3.step()) {
                        String text20 = sQLiteStatementPrepare3.getText(columnIndexOrThrow43);
                        String text21 = sQLiteStatementPrepare3.isNull(columnIndexOrThrow44) ? null : sQLiteStatementPrepare3.getText(columnIndexOrThrow44);
                        String text22 = sQLiteStatementPrepare3.getText(columnIndexOrThrow45);
                        if (sQLiteStatementPrepare3.isNull(columnIndexOrThrow46)) {
                            i8 = columnIndexOrThrow45;
                            numValueOf = null;
                        } else {
                            i8 = columnIndexOrThrow45;
                            numValueOf = Integer.valueOf((int) sQLiteStatementPrepare3.getLong(columnIndexOrThrow46));
                        }
                        String text23 = sQLiteStatementPrepare3.isNull(columnIndexOrThrow47) ? null : sQLiteStatementPrepare3.getText(columnIndexOrThrow47);
                        Integer numValueOf4 = sQLiteStatementPrepare3.isNull(columnIndexOrThrow48) ? null : Integer.valueOf((int) sQLiteStatementPrepare3.getLong(columnIndexOrThrow48));
                        int i53 = (int) sQLiteStatementPrepare3.getLong(columnIndexOrThrow49);
                        int i54 = columnIndexOrThrow49;
                        int i55 = columnIndexOrThrow46;
                        int i56 = (int) sQLiteStatementPrepare3.getLong(columnIndexOrThrow50);
                        int i57 = columnIndexOrThrow50;
                        boolean z10 = ((int) sQLiteStatementPrepare3.getLong(columnIndexOrThrow51)) != 0;
                        LocalDateTime localDateTimeFromTimestamp9 = Converters.fromTimestamp(sQLiteStatementPrepare3.isNull(columnIndexOrThrow52) ? null : Long.valueOf(sQLiteStatementPrepare3.getLong(columnIndexOrThrow52)));
                        if (localDateTimeFromTimestamp9 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                        }
                        LocalDateTime localDateTimeFromTimestamp10 = Converters.fromTimestamp(sQLiteStatementPrepare3.isNull(columnIndexOrThrow53) ? null : Long.valueOf(sQLiteStatementPrepare3.getLong(columnIndexOrThrow53)));
                        LocalDateTime localDateTimeFromTimestamp11 = Converters.fromTimestamp(sQLiteStatementPrepare3.isNull(columnIndexOrThrow54) ? null : Long.valueOf(sQLiteStatementPrepare3.getLong(columnIndexOrThrow54)));
                        int i58 = i52;
                        int i59 = columnIndexOrThrow54;
                        int i60 = i51;
                        int i61 = columnIndexOrThrow53;
                        int i62 = columnIndexOrThrow57;
                        int i63 = columnIndexOrThrow52;
                        AlbumEntity albumEntity = new AlbumEntity(text20, text21, text22, numValueOf, text23, numValueOf4, i53, i56, z10, localDateTimeFromTimestamp9, localDateTimeFromTimestamp10, localDateTimeFromTimestamp11, Converters.fromTimestamp(sQLiteStatementPrepare3.isNull(i58) ? null : Long.valueOf(sQLiteStatementPrepare3.getLong(i58))), ((int) sQLiteStatementPrepare3.getLong(i60)) != 0, ((int) sQLiteStatementPrepare3.getLong(i62)) != 0);
                        Object value4 = MapsKt__MapsKt.getValue(arrayMap8, sQLiteStatementPrepare3.getText(columnIndexOrThrow43));
                        value4.getClass();
                        arrayList3.add(new Album(albumEntity, (List) value4, null, null));
                        columnIndexOrThrow45 = i8;
                        columnIndexOrThrow52 = i63;
                        columnIndexOrThrow57 = i62;
                        columnIndexOrThrow53 = i61;
                        columnIndexOrThrow54 = i59;
                        i52 = i58;
                        i51 = i60;
                        columnIndexOrThrow50 = i57;
                        columnIndexOrThrow46 = i55;
                        columnIndexOrThrow49 = i54;
                    }
                    sQLiteStatementPrepare3.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    sQLiteStatementPrepare3.close();
                    throw th3;
                }
        }
    }
}
