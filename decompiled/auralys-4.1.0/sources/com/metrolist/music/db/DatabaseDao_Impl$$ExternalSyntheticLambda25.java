package com.metrolist.music.db;

import androidx.collection.ArrayMap;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import coil3.util.FileSystemsKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.music.db.entities.Album;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.Event;
import com.metrolist.music.db.entities.EventWithSong;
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
public final /* synthetic */ class DatabaseDao_Impl$$ExternalSyntheticLambda25 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ DatabaseDao_Impl f$1;

    public /* synthetic */ DatabaseDao_Impl$$ExternalSyntheticLambda25(DatabaseDao_Impl databaseDao_Impl, byte b) {
        this.$r8$classId = b;
        this.f$1 = databaseDao_Impl;
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda174(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE isUploaded = 1 ORDER BY totalPlayTime");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda180(Object obj) throws Exception {
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM album WHERE EXISTS(SELECT * FROM song WHERE song.albumId = album.id AND song.inLibrary IS NOT NULL) ORDER BY title");
        try {
            int columnIndexOrThrow = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playlistId");
            int columnIndexOrThrow3 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, LinkHeader.Parameters.Title);
            int columnIndexOrThrow4 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "year");
            int columnIndexOrThrow5 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
            int columnIndexOrThrow6 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "themeColor");
            int columnIndexOrThrow7 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "songCount");
            int columnIndexOrThrow8 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
            int columnIndexOrThrow9 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "explicit");
            int columnIndexOrThrow10 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastUpdateTime");
            int columnIndexOrThrow11 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bookmarkedAt");
            int columnIndexOrThrow12 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "likedDate");
            int columnIndexOrThrow13 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "inLibrary");
            int columnIndexOrThrow14 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
            int columnIndexOrThrow15 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isUploaded");
            int i = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap.containsKey(text)) {
                    arrayMap.put(text, new ArrayList());
                    columnIndexOrThrow11 = columnIndexOrThrow11;
                }
            }
            int i2 = columnIndexOrThrow11;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity_1(sQLiteConnection, arrayMap);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                Integer numValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                String text5 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                Integer numValueOf2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                int i3 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)) != 0;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                if (localDateTimeFromTimestamp == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                }
                int i7 = i2;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i7) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i7)));
                int i8 = i;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i8) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i8)));
                int i9 = columnIndexOrThrow13;
                int i10 = columnIndexOrThrow14;
                int i11 = columnIndexOrThrow15;
                int i12 = columnIndexOrThrow4;
                AlbumEntity albumEntity = new AlbumEntity(text2, text3, text4, numValueOf, text5, numValueOf2, i3, i6, z, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, localDateTimeFromTimestamp3, Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i9))), ((int) sQLiteStatementPrepare.getLong(i10)) != 0, ((int) sQLiteStatementPrepare.getLong(i11)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                arrayList.add(new Album(albumEntity, (List) value, null, null));
                i2 = i7;
                columnIndexOrThrow4 = i12;
                columnIndexOrThrow14 = i10;
                columnIndexOrThrow3 = i5;
                i = i8;
                columnIndexOrThrow15 = i11;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow13 = i9;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda181(Object obj) throws Exception {
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("\n        SELECT album.*\n        FROM album\n                 JOIN song\n                      ON song.albumId = album.id\n        WHERE bookmarkedAt IS NOT NULL\n        GROUP BY album.id\n        ORDER BY SUM(song.totalPlayTime)\n    ");
        try {
            int columnIndexOrThrow = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playlistId");
            int columnIndexOrThrow3 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, LinkHeader.Parameters.Title);
            int columnIndexOrThrow4 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "year");
            int columnIndexOrThrow5 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
            int columnIndexOrThrow6 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "themeColor");
            int columnIndexOrThrow7 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "songCount");
            int columnIndexOrThrow8 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
            int columnIndexOrThrow9 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "explicit");
            int columnIndexOrThrow10 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastUpdateTime");
            int columnIndexOrThrow11 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bookmarkedAt");
            int columnIndexOrThrow12 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "likedDate");
            int columnIndexOrThrow13 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "inLibrary");
            int columnIndexOrThrow14 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
            int columnIndexOrThrow15 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isUploaded");
            int i = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap.containsKey(text)) {
                    arrayMap.put(text, new ArrayList());
                    columnIndexOrThrow11 = columnIndexOrThrow11;
                }
            }
            int i2 = columnIndexOrThrow11;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity_1(sQLiteConnection, arrayMap);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                Integer numValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                String text5 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                Integer numValueOf2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                int i3 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)) != 0;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                if (localDateTimeFromTimestamp == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                }
                int i7 = i2;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i7) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i7)));
                int i8 = i;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i8) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i8)));
                int i9 = columnIndexOrThrow13;
                int i10 = columnIndexOrThrow14;
                int i11 = columnIndexOrThrow15;
                int i12 = columnIndexOrThrow4;
                AlbumEntity albumEntity = new AlbumEntity(text2, text3, text4, numValueOf, text5, numValueOf2, i3, i6, z, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, localDateTimeFromTimestamp3, Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i9))), ((int) sQLiteStatementPrepare.getLong(i10)) != 0, ((int) sQLiteStatementPrepare.getLong(i11)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                arrayList.add(new Album(albumEntity, (List) value, null, null));
                i2 = i7;
                columnIndexOrThrow4 = i12;
                columnIndexOrThrow14 = i10;
                columnIndexOrThrow3 = i5;
                i = i8;
                columnIndexOrThrow15 = i11;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow13 = i9;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda182(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE isUploaded = 1 ORDER BY title");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda184(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE isUploaded = 1 ORDER BY rowId");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda186(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE inLibrary IS NOT NULL ORDER BY rowId");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda189(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE isEpisode = 1 AND isDownloaded = 1 ORDER BY title");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda190(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("\n        SELECT DISTINCT song.*\n        FROM song\n        JOIN playlist_song_map ON playlist_song_map.songId = song.id\n        JOIN playlist ON playlist.id = playlist_song_map.playlistId\n        WHERE playlist.bookmarkedAt IS NOT NULL\n        ");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda194(Object obj) throws Exception {
        EventWithSong eventWithSong;
        Long lValueOf;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM event ORDER BY rowId ASC LIMIT 1");
        try {
            int columnIndexOrThrow = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "songId");
            int columnIndexOrThrow3 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow4 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playTime");
            ArrayMap arrayMap = new ArrayMap(0);
            while (true) {
                eventWithSong = null;
                lValueOf = null;
                if (!sQLiteStatementPrepare.step()) {
                    break;
                }
                arrayMap.put(sQLiteStatementPrepare.getText(columnIndexOrThrow2), null);
            }
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipsongAscomMetrolistMusicDbEntitiesSong(sQLiteConnection, arrayMap);
            if (sQLiteStatementPrepare.step()) {
                long j = sQLiteStatementPrepare.getLong(columnIndexOrThrow);
                String text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    lValueOf = Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                }
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(lValueOf);
                if (localDateTimeFromTimestamp == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                }
                Event event = new Event(j, text, localDateTimeFromTimestamp, sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                Song song = (Song) arrayMap.get(sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                if (song == null) {
                    throw new IllegalStateException("Relationship item 'song' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'songId' and entityColumn named 'id'.");
                }
                eventWithSong = new EventWithSong(event, song);
            }
            sQLiteStatementPrepare.close();
            return eventWithSong;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda44(Object obj) throws Exception {
        int i;
        Integer numValueOf;
        int i2;
        int i3;
        String text;
        int i4;
        int i5;
        String str;
        String text2;
        int i6;
        int i7;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT *, (SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id) AS songCount FROM playlist WHERE bookmarkedAt IS NOT NULL ORDER BY rowId");
        try {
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
            int i8 = columnIndexOrThrow12;
            int i9 = columnIndexOrThrow11;
            ArrayMap arrayMap = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap.containsKey(text3)) {
                    arrayMap.put(text3, new ArrayList());
                    columnIndexOrThrow10 = columnIndexOrThrow10;
                }
            }
            int i10 = columnIndexOrThrow10;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipsongAsjavaLangString(sQLiteConnection, arrayMap);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i11 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15);
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow4)));
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                ArrayMap arrayMap2 = arrayMap;
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)) != 0;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow8)) {
                    i = columnIndexOrThrow15;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow15;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                }
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                int i12 = i10;
                if (sQLiteStatementPrepare.isNull(i12)) {
                    int i13 = i9;
                    i2 = columnIndexOrThrow2;
                    i3 = i13;
                    text = null;
                } else {
                    int i14 = i9;
                    i2 = columnIndexOrThrow2;
                    i3 = i14;
                    text = sQLiteStatementPrepare.getText(i12);
                }
                if (sQLiteStatementPrepare.isNull(i3)) {
                    int i15 = i8;
                    i4 = i3;
                    i5 = i15;
                    str = null;
                } else {
                    String text8 = sQLiteStatementPrepare.getText(i3);
                    int i16 = i8;
                    i4 = i3;
                    i5 = i16;
                    str = text8;
                }
                if (sQLiteStatementPrepare.isNull(i5)) {
                    text2 = null;
                    i7 = i5;
                    i6 = columnIndexOrThrow4;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i5);
                    i6 = columnIndexOrThrow4;
                    i7 = i5;
                }
                int i17 = columnIndexOrThrow13;
                int i18 = columnIndexOrThrow3;
                int i19 = columnIndexOrThrow14;
                int i20 = columnIndexOrThrow5;
                PlaylistEntity playlistEntity = new PlaylistEntity(text4, text5, text6, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z, localDateTimeFromTimestamp3, numValueOf, text7, text, str, text2, ((int) sQLiteStatementPrepare.getLong(i17)) != 0, ((int) sQLiteStatementPrepare.getLong(i19)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                arrayList.add(new Playlist(playlistEntity, i11, (List) value));
                columnIndexOrThrow5 = i20;
                columnIndexOrThrow14 = i19;
                arrayMap = arrayMap2;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow3 = i18;
                columnIndexOrThrow13 = i17;
                columnIndexOrThrow2 = i2;
                i9 = i4;
                i8 = i7;
                i10 = i12;
                columnIndexOrThrow15 = i;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda48(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE liked ORDER BY likedDate");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda70(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE liked ORDER BY rowId");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda76(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE liked ORDER BY totalPlayTime");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda80(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda86(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE inLibrary IS NOT NULL ORDER BY inLibrary");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda90(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String text;
        int i3;
        int i4;
        String text2;
        int i5;
        int i6;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE liked ORDER BY title");
        try {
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
            int i7 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i8 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i9 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i10 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text3)) {
                    i6 = columnIndexOrThrow8;
                } else {
                    i6 = columnIndexOrThrow8;
                    arrayMap.put(text3, new ArrayList());
                }
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text4)) {
                    arrayMap2.put(text4, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i6;
            }
            int i11 = columnIndexOrThrow8;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i13 = i11;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                int i14 = i10;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i14) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i14)));
                int i15 = i9;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i15)));
                i10 = i14;
                int i16 = i8;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i16)) != 0;
                int i17 = i7;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i18);
                int i19 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow14 = i19;
                int i20 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                columnIndexOrThrow15 = i20;
                i7 = i17;
                int i21 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i21)) != 0;
                int i22 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    text = null;
                    i4 = i21;
                    i3 = i22;
                } else {
                    text = sQLiteStatementPrepare.getText(i23);
                    i3 = i22;
                    i4 = i21;
                }
                int i24 = columnIndexOrThrow19;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow5;
                int i27 = columnIndexOrThrow20;
                int i28 = columnIndexOrThrow4;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                int i29 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                columnIndexOrThrow21 = i29;
                int i30 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i30)) != 0;
                int i31 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow23 = i31;
                int i32 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i33) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i33));
                int i34 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    text2 = null;
                    i5 = i24;
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i34);
                    columnIndexOrThrow25 = i33;
                    columnIndexOrThrow26 = i34;
                    i5 = i24;
                }
                int i35 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text5, text6, i12, text7, text8, text9, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text, i25, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i35)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow27 = i35;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i23;
                columnIndexOrThrow19 = i5;
                i9 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow24 = i32;
                i11 = i13;
                i8 = i16;
                columnIndexOrThrow4 = i28;
                columnIndexOrThrow20 = i27;
                arrayMap = arrayMap5;
                columnIndexOrThrow22 = i30;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow5 = i26;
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
        int i2;
        String text2;
        int i3;
        int i4;
        int i5;
        String text3;
        int i6;
        int i7;
        String text4;
        int i8;
        int i9;
        int i10;
        byte b = this.$r8$classId;
        DatabaseDao_Impl databaseDao_Impl = this.f$1;
        switch (b) {
            case 0:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE isDownloaded = 1 AND (isEpisode = 0 OR isEpisode IS NULL) ORDER BY dateDownload");
                try {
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
                    int i11 = columnIndexOrThrow13;
                    ArrayMap arrayMap = new ArrayMap(0);
                    int i12 = columnIndexOrThrow12;
                    ArrayMap arrayMap2 = new ArrayMap(0);
                    int i13 = columnIndexOrThrow11;
                    ArrayMap arrayMap3 = new ArrayMap(0);
                    int i14 = columnIndexOrThrow10;
                    ArrayMap arrayMap4 = new ArrayMap(0);
                    while (sQLiteStatementPrepare.step()) {
                        String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                        if (arrayMap.containsKey(text5)) {
                            i5 = columnIndexOrThrow9;
                        } else {
                            i5 = columnIndexOrThrow9;
                            arrayMap.put(text5, new ArrayList());
                        }
                        String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                        if (!arrayMap2.containsKey(text6)) {
                            arrayMap2.put(text6, new ArrayList());
                        }
                        arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                        arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                        columnIndexOrThrow9 = i5;
                    }
                    int i15 = columnIndexOrThrow9;
                    sQLiteStatementPrepare.reset();
                    databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
                    databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
                    databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
                    databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        String text7 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                        String text8 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                        int i16 = columnIndexOrThrow6;
                        int i17 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                        String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                        String text10 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                        String text11 = sQLiteStatementPrepare.isNull(i16) ? null : sQLiteStatementPrepare.getText(i16);
                        int i18 = columnIndexOrThrow4;
                        int i19 = columnIndexOrThrow2;
                        boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                        Integer numValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                        int i20 = i15;
                        LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                        int i21 = i14;
                        LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i21) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i21)));
                        i15 = i20;
                        int i22 = i13;
                        boolean z2 = ((int) sQLiteStatementPrepare.getLong(i22)) != 0;
                        int i23 = i12;
                        LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i23) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i23)));
                        int i24 = i11;
                        long j = sQLiteStatementPrepare.getLong(i24);
                        int i25 = columnIndexOrThrow14;
                        LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i25) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i25)));
                        columnIndexOrThrow14 = i25;
                        int i26 = columnIndexOrThrow15;
                        LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i26) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i26)));
                        columnIndexOrThrow15 = i26;
                        i11 = i24;
                        int i27 = columnIndexOrThrow16;
                        boolean z3 = ((int) sQLiteStatementPrepare.getLong(i27)) != 0;
                        int i28 = columnIndexOrThrow17;
                        String text12 = sQLiteStatementPrepare.isNull(i28) ? null : sQLiteStatementPrepare.getText(i28);
                        int i29 = columnIndexOrThrow18;
                        if (sQLiteStatementPrepare.isNull(i29)) {
                            text = null;
                            i2 = i27;
                            i = i28;
                        } else {
                            text = sQLiteStatementPrepare.getText(i29);
                            i = i28;
                            i2 = i27;
                        }
                        int i30 = columnIndexOrThrow19;
                        int i31 = (int) sQLiteStatementPrepare.getLong(i30);
                        i14 = i21;
                        int i32 = columnIndexOrThrow20;
                        boolean z4 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                        int i33 = columnIndexOrThrow21;
                        boolean z5 = ((int) sQLiteStatementPrepare.getLong(i33)) != 0;
                        columnIndexOrThrow21 = i33;
                        int i34 = columnIndexOrThrow22;
                        boolean z6 = ((int) sQLiteStatementPrepare.getLong(i34)) != 0;
                        columnIndexOrThrow22 = i34;
                        int i35 = columnIndexOrThrow23;
                        boolean z7 = ((int) sQLiteStatementPrepare.getLong(i35)) != 0;
                        columnIndexOrThrow23 = i35;
                        int i36 = columnIndexOrThrow24;
                        boolean z8 = ((int) sQLiteStatementPrepare.getLong(i36)) != 0;
                        int i37 = columnIndexOrThrow25;
                        Long lValueOf = sQLiteStatementPrepare.isNull(i37) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i37));
                        int i38 = columnIndexOrThrow26;
                        if (sQLiteStatementPrepare.isNull(i38)) {
                            text2 = null;
                            columnIndexOrThrow25 = i37;
                            columnIndexOrThrow24 = i36;
                            i3 = i32;
                            i4 = columnIndexOrThrow27;
                        } else {
                            text2 = sQLiteStatementPrepare.getText(i38);
                            columnIndexOrThrow25 = i37;
                            i3 = i32;
                            i4 = columnIndexOrThrow27;
                            columnIndexOrThrow24 = i36;
                        }
                        SongEntity songEntity = new SongEntity(text7, text8, i17, text9, text10, text11, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text12, text, i31, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i4)) != 0);
                        Object value = MapsKt__MapsKt.getValue(arrayMap, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                        value.getClass();
                        List list = (List) value;
                        Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                        value2.getClass();
                        arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                        int i39 = i3;
                        columnIndexOrThrow26 = i38;
                        columnIndexOrThrow2 = i19;
                        i13 = i22;
                        i12 = i23;
                        columnIndexOrThrow16 = i2;
                        columnIndexOrThrow17 = i;
                        columnIndexOrThrow18 = i29;
                        columnIndexOrThrow19 = i30;
                        columnIndexOrThrow20 = i39;
                        columnIndexOrThrow27 = i4;
                        columnIndexOrThrow6 = i16;
                        columnIndexOrThrow4 = i18;
                    }
                    sQLiteStatementPrepare.close();
                    return arrayList;
                } catch (Throwable th) {
                    sQLiteStatementPrepare.close();
                    throw th;
                }
            case 1:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda174(obj);
            case 2:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                SQLiteStatement sQLiteStatementPrepare2 = sQLiteConnection2.prepare("SELECT * FROM album WHERE EXISTS(SELECT * FROM song WHERE song.albumId = album.id AND song.inLibrary IS NOT NULL) ORDER BY duration");
                try {
                    int columnIndexOrThrow28 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "id");
                    int columnIndexOrThrow29 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "playlistId");
                    int columnIndexOrThrow30 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow31 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "year");
                    int columnIndexOrThrow32 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "thumbnailUrl");
                    int columnIndexOrThrow33 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "themeColor");
                    int columnIndexOrThrow34 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "songCount");
                    int columnIndexOrThrow35 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "duration");
                    int columnIndexOrThrow36 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "explicit");
                    int columnIndexOrThrow37 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "lastUpdateTime");
                    int columnIndexOrThrow38 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "bookmarkedAt");
                    int columnIndexOrThrow39 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "likedDate");
                    int columnIndexOrThrow40 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "inLibrary");
                    int columnIndexOrThrow41 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isLocal");
                    int columnIndexOrThrow42 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isUploaded");
                    int i40 = columnIndexOrThrow41;
                    ArrayMap arrayMap5 = new ArrayMap(0);
                    while (sQLiteStatementPrepare2.step()) {
                        String text13 = sQLiteStatementPrepare2.getText(columnIndexOrThrow28);
                        if (!arrayMap5.containsKey(text13)) {
                            arrayMap5.put(text13, new ArrayList());
                            columnIndexOrThrow40 = columnIndexOrThrow40;
                        }
                    }
                    int i41 = columnIndexOrThrow40;
                    sQLiteStatementPrepare2.reset();
                    databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity_1(sQLiteConnection2, arrayMap5);
                    ArrayList arrayList2 = new ArrayList();
                    while (sQLiteStatementPrepare2.step()) {
                        String text14 = sQLiteStatementPrepare2.getText(columnIndexOrThrow28);
                        String text15 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow29) ? null : sQLiteStatementPrepare2.getText(columnIndexOrThrow29);
                        String text16 = sQLiteStatementPrepare2.getText(columnIndexOrThrow30);
                        Integer numValueOf2 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow31) ? null : Integer.valueOf((int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow31));
                        String text17 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow32) ? null : sQLiteStatementPrepare2.getText(columnIndexOrThrow32);
                        Integer numValueOf3 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow33) ? null : Integer.valueOf((int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow33));
                        int i42 = (int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow34);
                        int i43 = (int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow35);
                        int i44 = columnIndexOrThrow36;
                        int i45 = columnIndexOrThrow32;
                        int i46 = columnIndexOrThrow30;
                        boolean z9 = ((int) sQLiteStatementPrepare2.getLong(i44)) != 0;
                        int i47 = columnIndexOrThrow37;
                        LocalDateTime localDateTimeFromTimestamp6 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i47) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i47)));
                        if (localDateTimeFromTimestamp6 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                        }
                        LocalDateTime localDateTimeFromTimestamp7 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(columnIndexOrThrow38) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(columnIndexOrThrow38)));
                        LocalDateTime localDateTimeFromTimestamp8 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(columnIndexOrThrow39) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(columnIndexOrThrow39)));
                        int i48 = i41;
                        LocalDateTime localDateTimeFromTimestamp9 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i48) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i48)));
                        columnIndexOrThrow37 = i47;
                        i41 = i48;
                        int i49 = i40;
                        int i50 = columnIndexOrThrow42;
                        AlbumEntity albumEntity = new AlbumEntity(text14, text15, text16, numValueOf2, text17, numValueOf3, i42, i43, z9, localDateTimeFromTimestamp6, localDateTimeFromTimestamp7, localDateTimeFromTimestamp8, localDateTimeFromTimestamp9, ((int) sQLiteStatementPrepare2.getLong(i49)) != 0, ((int) sQLiteStatementPrepare2.getLong(i50)) != 0);
                        Object value3 = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare2.getText(columnIndexOrThrow28));
                        value3.getClass();
                        i40 = i49;
                        columnIndexOrThrow42 = i50;
                        arrayList2.add(new Album(albumEntity, (List) value3, null, null));
                        columnIndexOrThrow30 = i46;
                        columnIndexOrThrow36 = i44;
                        columnIndexOrThrow32 = i45;
                    }
                    sQLiteStatementPrepare2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    sQLiteStatementPrepare2.close();
                    throw th2;
                }
            case 3:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda180(obj);
            case 4:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda181(obj);
            case 5:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda182(obj);
            case 6:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda184(obj);
            case 7:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda186(obj);
            case 8:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda189(obj);
            case 9:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda190(obj);
            case 10:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda194(obj);
            case 11:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda44(obj);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda48(obj);
            case 13:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda70(obj);
            case 14:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda76(obj);
            case 15:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda80(obj);
            case 16:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda86(obj);
            case 17:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda90(obj);
            default:
                SQLiteConnection sQLiteConnection3 = (SQLiteConnection) obj;
                sQLiteConnection3.getClass();
                SQLiteStatement sQLiteStatementPrepare3 = sQLiteConnection3.prepare("SELECT * FROM song WHERE isEpisode = 1 ORDER BY inLibrary");
                try {
                    int columnIndexOrThrow43 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "id");
                    int columnIndexOrThrow44 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow45 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "duration");
                    int columnIndexOrThrow46 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "thumbnailUrl");
                    int columnIndexOrThrow47 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "albumId");
                    int columnIndexOrThrow48 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "albumName");
                    int columnIndexOrThrow49 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "explicit");
                    int columnIndexOrThrow50 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "year");
                    int columnIndexOrThrow51 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "date");
                    int columnIndexOrThrow52 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "dateModified");
                    int columnIndexOrThrow53 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "liked");
                    int columnIndexOrThrow54 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "likedDate");
                    int columnIndexOrThrow55 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "totalPlayTime");
                    int columnIndexOrThrow56 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "inLibrary");
                    int columnIndexOrThrow57 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "dateDownload");
                    int columnIndexOrThrow58 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "isLocal");
                    int columnIndexOrThrow59 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "libraryAddToken");
                    int columnIndexOrThrow60 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "libraryRemoveToken");
                    int columnIndexOrThrow61 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "lyricsOffset");
                    int columnIndexOrThrow62 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "romanizeLyrics");
                    int columnIndexOrThrow63 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "isDownloaded");
                    int columnIndexOrThrow64 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "isUploaded");
                    int columnIndexOrThrow65 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "isVideo");
                    int columnIndexOrThrow66 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "isEpisode");
                    int columnIndexOrThrow67 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "playbackPosition");
                    int columnIndexOrThrow68 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "uploadEntityId");
                    int columnIndexOrThrow69 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare3, "isCached");
                    int i51 = columnIndexOrThrow55;
                    ArrayMap arrayMap6 = new ArrayMap(0);
                    int i52 = columnIndexOrThrow54;
                    ArrayMap arrayMap7 = new ArrayMap(0);
                    int i53 = columnIndexOrThrow53;
                    ArrayMap arrayMap8 = new ArrayMap(0);
                    int i54 = columnIndexOrThrow52;
                    ArrayMap arrayMap9 = new ArrayMap(0);
                    while (sQLiteStatementPrepare3.step()) {
                        String text18 = sQLiteStatementPrepare3.getText(columnIndexOrThrow43);
                        if (arrayMap6.containsKey(text18)) {
                            i10 = columnIndexOrThrow51;
                        } else {
                            i10 = columnIndexOrThrow51;
                            arrayMap6.put(text18, new ArrayList());
                        }
                        String text19 = sQLiteStatementPrepare3.getText(columnIndexOrThrow43);
                        if (!arrayMap7.containsKey(text19)) {
                            arrayMap7.put(text19, new ArrayList());
                        }
                        arrayMap8.put(sQLiteStatementPrepare3.getText(columnIndexOrThrow43), null);
                        arrayMap9.put(sQLiteStatementPrepare3.getText(columnIndexOrThrow43), null);
                        columnIndexOrThrow51 = i10;
                    }
                    int i55 = columnIndexOrThrow51;
                    sQLiteStatementPrepare3.reset();
                    databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection3, arrayMap6);
                    databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection3, arrayMap7);
                    databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection3, arrayMap8);
                    databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection3, arrayMap9);
                    ArrayList arrayList3 = new ArrayList();
                    while (sQLiteStatementPrepare3.step()) {
                        String text20 = sQLiteStatementPrepare3.getText(columnIndexOrThrow43);
                        String text21 = sQLiteStatementPrepare3.getText(columnIndexOrThrow44);
                        ArrayMap arrayMap10 = arrayMap9;
                        int i56 = (int) sQLiteStatementPrepare3.getLong(columnIndexOrThrow45);
                        String text22 = sQLiteStatementPrepare3.isNull(columnIndexOrThrow46) ? null : sQLiteStatementPrepare3.getText(columnIndexOrThrow46);
                        String text23 = sQLiteStatementPrepare3.isNull(columnIndexOrThrow47) ? null : sQLiteStatementPrepare3.getText(columnIndexOrThrow47);
                        String text24 = sQLiteStatementPrepare3.isNull(columnIndexOrThrow48) ? null : sQLiteStatementPrepare3.getText(columnIndexOrThrow48);
                        boolean z10 = ((int) sQLiteStatementPrepare3.getLong(columnIndexOrThrow49)) != 0;
                        Integer numValueOf4 = sQLiteStatementPrepare3.isNull(columnIndexOrThrow50) ? null : Integer.valueOf((int) sQLiteStatementPrepare3.getLong(columnIndexOrThrow50));
                        int i57 = i55;
                        LocalDateTime localDateTimeFromTimestamp10 = Converters.fromTimestamp(sQLiteStatementPrepare3.isNull(i57) ? null : Long.valueOf(sQLiteStatementPrepare3.getLong(i57)));
                        int i58 = i54;
                        LocalDateTime localDateTimeFromTimestamp11 = Converters.fromTimestamp(sQLiteStatementPrepare3.isNull(i58) ? null : Long.valueOf(sQLiteStatementPrepare3.getLong(i58)));
                        int i59 = columnIndexOrThrow46;
                        i55 = i57;
                        int i60 = i53;
                        boolean z11 = ((int) sQLiteStatementPrepare3.getLong(i60)) != 0;
                        int i61 = i52;
                        LocalDateTime localDateTimeFromTimestamp12 = Converters.fromTimestamp(sQLiteStatementPrepare3.isNull(i61) ? null : Long.valueOf(sQLiteStatementPrepare3.getLong(i61)));
                        int i62 = i51;
                        long j2 = sQLiteStatementPrepare3.getLong(i62);
                        int i63 = columnIndexOrThrow56;
                        LocalDateTime localDateTimeFromTimestamp13 = Converters.fromTimestamp(sQLiteStatementPrepare3.isNull(i63) ? null : Long.valueOf(sQLiteStatementPrepare3.getLong(i63)));
                        columnIndexOrThrow56 = i63;
                        int i64 = columnIndexOrThrow57;
                        LocalDateTime localDateTimeFromTimestamp14 = Converters.fromTimestamp(sQLiteStatementPrepare3.isNull(i64) ? null : Long.valueOf(sQLiteStatementPrepare3.getLong(i64)));
                        columnIndexOrThrow57 = i64;
                        i52 = i61;
                        int i65 = columnIndexOrThrow58;
                        boolean z12 = ((int) sQLiteStatementPrepare3.getLong(i65)) != 0;
                        int i66 = columnIndexOrThrow59;
                        String text25 = sQLiteStatementPrepare3.isNull(i66) ? null : sQLiteStatementPrepare3.getText(i66);
                        int i67 = columnIndexOrThrow60;
                        if (sQLiteStatementPrepare3.isNull(i67)) {
                            text3 = null;
                            i7 = i65;
                            i6 = i66;
                        } else {
                            text3 = sQLiteStatementPrepare3.getText(i67);
                            i6 = i66;
                            i7 = i65;
                        }
                        int i68 = columnIndexOrThrow61;
                        int i69 = (int) sQLiteStatementPrepare3.getLong(i68);
                        int i70 = columnIndexOrThrow62;
                        int i71 = columnIndexOrThrow44;
                        boolean z13 = ((int) sQLiteStatementPrepare3.getLong(i70)) != 0;
                        int i72 = columnIndexOrThrow63;
                        boolean z14 = ((int) sQLiteStatementPrepare3.getLong(i72)) != 0;
                        columnIndexOrThrow63 = i72;
                        int i73 = columnIndexOrThrow64;
                        boolean z15 = ((int) sQLiteStatementPrepare3.getLong(i73)) != 0;
                        columnIndexOrThrow64 = i73;
                        int i74 = columnIndexOrThrow65;
                        boolean z16 = ((int) sQLiteStatementPrepare3.getLong(i74)) != 0;
                        columnIndexOrThrow65 = i74;
                        int i75 = columnIndexOrThrow66;
                        boolean z17 = ((int) sQLiteStatementPrepare3.getLong(i75)) != 0;
                        int i76 = columnIndexOrThrow67;
                        Long lValueOf2 = sQLiteStatementPrepare3.isNull(i76) ? null : Long.valueOf(sQLiteStatementPrepare3.getLong(i76));
                        int i77 = columnIndexOrThrow68;
                        if (sQLiteStatementPrepare3.isNull(i77)) {
                            text4 = null;
                            columnIndexOrThrow67 = i76;
                            columnIndexOrThrow66 = i75;
                            i8 = i70;
                            i9 = columnIndexOrThrow69;
                        } else {
                            text4 = sQLiteStatementPrepare3.getText(i77);
                            columnIndexOrThrow67 = i76;
                            i8 = i70;
                            i9 = columnIndexOrThrow69;
                            columnIndexOrThrow66 = i75;
                        }
                        SongEntity songEntity2 = new SongEntity(text20, text21, i56, text22, text23, text24, z10, numValueOf4, localDateTimeFromTimestamp10, localDateTimeFromTimestamp11, z11, localDateTimeFromTimestamp12, j2, localDateTimeFromTimestamp13, localDateTimeFromTimestamp14, z12, text25, text3, i69, z13, z14, z15, z16, z17, lValueOf2, text4, ((int) sQLiteStatementPrepare3.getLong(i9)) != 0);
                        Object value4 = MapsKt__MapsKt.getValue(arrayMap6, sQLiteStatementPrepare3.getText(columnIndexOrThrow43));
                        value4.getClass();
                        List list2 = (List) value4;
                        Object value5 = MapsKt__MapsKt.getValue(arrayMap7, sQLiteStatementPrepare3.getText(columnIndexOrThrow43));
                        value5.getClass();
                        arrayMap9 = arrayMap10;
                        arrayList3.add(new Song(songEntity2, list2, (List) value5, (AlbumEntity) arrayMap8.get(sQLiteStatementPrepare3.getText(columnIndexOrThrow43)), (FormatEntity) arrayMap9.get(sQLiteStatementPrepare3.getText(columnIndexOrThrow43))));
                        int i78 = i8;
                        columnIndexOrThrow68 = i77;
                        columnIndexOrThrow44 = i71;
                        columnIndexOrThrow62 = i78;
                        columnIndexOrThrow69 = i9;
                        columnIndexOrThrow46 = i59;
                        i54 = i58;
                        i53 = i60;
                        i51 = i62;
                        columnIndexOrThrow58 = i7;
                        columnIndexOrThrow59 = i6;
                        columnIndexOrThrow60 = i67;
                        columnIndexOrThrow61 = i68;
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
