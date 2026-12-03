package com.metrolist.music.db;

import androidx.collection.ArrayMap;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import coil3.util.FileSystemsKt;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.FormatEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import io.ktor.http.LinkHeader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class DatabaseDao_Impl$$ExternalSyntheticLambda166 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ long f$1;
    public final /* synthetic */ DatabaseDao_Impl f$2;

    public /* synthetic */ DatabaseDao_Impl$$ExternalSyntheticLambda166(long j, DatabaseDao_Impl databaseDao_Impl, byte b) {
        this.$r8$classId = b;
        this.f$1 = j;
        this.f$2 = databaseDao_Impl;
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
        byte b = this.$r8$classId;
        DatabaseDao_Impl databaseDao_Impl = this.f$2;
        long j = this.f$1;
        switch (b) {
            case 0:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("\n        SELECT song.*\n        FROM (SELECT *, COUNT(1) AS referredCount\n              FROM related_song_map\n              GROUP BY relatedSongId) map\n                 JOIN song ON song.id = map.relatedSongId\n        WHERE songId IN (SELECT songId\n                         FROM (SELECT songId\n                               FROM event\n                               ORDER BY ROWID DESC\n                               LIMIT 5)\n                         UNION\n                         SELECT songId\n                         FROM (SELECT songId\n                               FROM event\n                               WHERE timestamp > ? - 86400000 * 7\n                               GROUP BY songId\n                               ORDER BY SUM(playTime) DESC\n                               LIMIT 5)\n                         UNION\n                         SELECT id\n                         FROM (SELECT id\n                               FROM song\n                               ORDER BY totalPlayTime DESC\n                               LIMIT 10))\n        ORDER BY referredCount DESC\n        LIMIT 100\n    ");
                try {
                    sQLiteStatementPrepare.bindLong(1, j);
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
                    int i9 = columnIndexOrThrow13;
                    ArrayMap arrayMap = new ArrayMap(0);
                    int i10 = columnIndexOrThrow12;
                    ArrayMap arrayMap2 = new ArrayMap(0);
                    int i11 = columnIndexOrThrow11;
                    ArrayMap arrayMap3 = new ArrayMap(0);
                    int i12 = columnIndexOrThrow10;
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
                    int i13 = columnIndexOrThrow9;
                    sQLiteStatementPrepare.reset();
                    databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
                    databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
                    databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
                    databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        String text7 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                        String text8 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                        int i14 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                        String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                        String text10 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                        String text11 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                        int i15 = columnIndexOrThrow3;
                        int i16 = columnIndexOrThrow2;
                        boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                        Integer numValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                        int i17 = i13;
                        LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                        int i18 = i12;
                        LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i18) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i18)));
                        i13 = i17;
                        int i19 = columnIndexOrThrow5;
                        int i20 = i11;
                        int i21 = columnIndexOrThrow4;
                        boolean z2 = ((int) sQLiteStatementPrepare.getLong(i20)) != 0;
                        int i22 = i10;
                        LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i22) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i22)));
                        int i23 = i9;
                        long j2 = sQLiteStatementPrepare.getLong(i23);
                        int i24 = columnIndexOrThrow14;
                        LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i24) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i24)));
                        columnIndexOrThrow14 = i24;
                        int i25 = columnIndexOrThrow15;
                        LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i25) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i25)));
                        columnIndexOrThrow15 = i25;
                        i9 = i23;
                        int i26 = columnIndexOrThrow16;
                        boolean z3 = ((int) sQLiteStatementPrepare.getLong(i26)) != 0;
                        int i27 = columnIndexOrThrow17;
                        String text12 = sQLiteStatementPrepare.isNull(i27) ? null : sQLiteStatementPrepare.getText(i27);
                        int i28 = columnIndexOrThrow18;
                        if (sQLiteStatementPrepare.isNull(i28)) {
                            text = null;
                            i2 = i26;
                            i = i27;
                        } else {
                            text = sQLiteStatementPrepare.getText(i28);
                            i = i27;
                            i2 = i26;
                        }
                        int i29 = columnIndexOrThrow19;
                        int i30 = (int) sQLiteStatementPrepare.getLong(i29);
                        int i31 = columnIndexOrThrow20;
                        boolean z4 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                        int i32 = columnIndexOrThrow21;
                        boolean z5 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                        columnIndexOrThrow21 = i32;
                        int i33 = columnIndexOrThrow22;
                        boolean z6 = ((int) sQLiteStatementPrepare.getLong(i33)) != 0;
                        columnIndexOrThrow22 = i33;
                        int i34 = columnIndexOrThrow23;
                        boolean z7 = ((int) sQLiteStatementPrepare.getLong(i34)) != 0;
                        columnIndexOrThrow23 = i34;
                        int i35 = columnIndexOrThrow24;
                        boolean z8 = ((int) sQLiteStatementPrepare.getLong(i35)) != 0;
                        int i36 = columnIndexOrThrow25;
                        Long lValueOf = sQLiteStatementPrepare.isNull(i36) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i36));
                        int i37 = columnIndexOrThrow26;
                        if (sQLiteStatementPrepare.isNull(i37)) {
                            text2 = null;
                            columnIndexOrThrow25 = i36;
                            columnIndexOrThrow24 = i35;
                            i3 = i31;
                            i4 = columnIndexOrThrow27;
                        } else {
                            text2 = sQLiteStatementPrepare.getText(i37);
                            columnIndexOrThrow25 = i36;
                            i3 = i31;
                            i4 = columnIndexOrThrow27;
                            columnIndexOrThrow24 = i35;
                        }
                        SongEntity songEntity = new SongEntity(text7, text8, i14, text9, text10, text11, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j2, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text12, text, i30, z4, z5, z6, z7, z8, lValueOf, text2, ((int) sQLiteStatementPrepare.getLong(i4)) != 0);
                        Object value = MapsKt__MapsKt.getValue(arrayMap, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                        value.getClass();
                        List list = (List) value;
                        Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                        value2.getClass();
                        arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                        columnIndexOrThrow27 = i4;
                        columnIndexOrThrow4 = i21;
                        columnIndexOrThrow5 = i19;
                        columnIndexOrThrow3 = i15;
                        i11 = i20;
                        i12 = i18;
                        columnIndexOrThrow20 = i3;
                        columnIndexOrThrow26 = i37;
                        columnIndexOrThrow2 = i16;
                        i10 = i22;
                        columnIndexOrThrow16 = i2;
                        columnIndexOrThrow17 = i;
                        columnIndexOrThrow18 = i28;
                        columnIndexOrThrow19 = i29;
                    }
                    sQLiteStatementPrepare.close();
                    return arrayList;
                } catch (Throwable th) {
                    sQLiteStatementPrepare.close();
                    throw th;
                }
            default:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                SQLiteStatement sQLiteStatementPrepare2 = sQLiteConnection2.prepare("\n        SELECT song.*\n        FROM (SELECT n.songId      AS eid,\n                     SUM(playTime) AS oldPlayTime,\n                     newPlayTime\n              FROM event\n                       JOIN\n                   (SELECT songId, SUM(playTime) AS newPlayTime\n                    FROM event\n                    WHERE timestamp > (? - 86400000 * 30 * 1)\n                    GROUP BY songId\n                    ORDER BY newPlayTime) as n\n                   ON event.songId = n.songId\n              WHERE timestamp < (? - 86400000 * 30 * 1)\n              GROUP BY n.songId\n              ORDER BY oldPlayTime) AS t\n                 JOIN song on song.id = t.eid\n        WHERE 0.2 * t.oldPlayTime > t.newPlayTime\n        LIMIT 100\n    ");
                try {
                    sQLiteStatementPrepare2.bindLong(1, j);
                    sQLiteStatementPrepare2.bindLong(2, j);
                    int columnIndexOrThrow28 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "id");
                    int columnIndexOrThrow29 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow30 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "duration");
                    int columnIndexOrThrow31 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "thumbnailUrl");
                    int columnIndexOrThrow32 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "albumId");
                    int columnIndexOrThrow33 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "albumName");
                    int columnIndexOrThrow34 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "explicit");
                    int columnIndexOrThrow35 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "year");
                    int columnIndexOrThrow36 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "date");
                    int columnIndexOrThrow37 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "dateModified");
                    int columnIndexOrThrow38 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "liked");
                    int columnIndexOrThrow39 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "likedDate");
                    int columnIndexOrThrow40 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "totalPlayTime");
                    int columnIndexOrThrow41 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "inLibrary");
                    int columnIndexOrThrow42 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "dateDownload");
                    int columnIndexOrThrow43 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isLocal");
                    int columnIndexOrThrow44 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "libraryAddToken");
                    int columnIndexOrThrow45 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "libraryRemoveToken");
                    int columnIndexOrThrow46 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "lyricsOffset");
                    int columnIndexOrThrow47 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "romanizeLyrics");
                    int columnIndexOrThrow48 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isDownloaded");
                    int columnIndexOrThrow49 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isUploaded");
                    int columnIndexOrThrow50 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isVideo");
                    int columnIndexOrThrow51 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isEpisode");
                    int columnIndexOrThrow52 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "playbackPosition");
                    int columnIndexOrThrow53 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "uploadEntityId");
                    int columnIndexOrThrow54 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isCached");
                    int i38 = columnIndexOrThrow41;
                    ArrayMap arrayMap5 = new ArrayMap(0);
                    int i39 = columnIndexOrThrow40;
                    ArrayMap arrayMap6 = new ArrayMap(0);
                    int i40 = columnIndexOrThrow39;
                    ArrayMap arrayMap7 = new ArrayMap(0);
                    int i41 = columnIndexOrThrow38;
                    ArrayMap arrayMap8 = new ArrayMap(0);
                    while (sQLiteStatementPrepare2.step()) {
                        String text13 = sQLiteStatementPrepare2.getText(columnIndexOrThrow28);
                        if (arrayMap5.containsKey(text13)) {
                            i8 = columnIndexOrThrow37;
                        } else {
                            i8 = columnIndexOrThrow37;
                            arrayMap5.put(text13, new ArrayList());
                        }
                        String text14 = sQLiteStatementPrepare2.getText(columnIndexOrThrow28);
                        if (!arrayMap6.containsKey(text14)) {
                            arrayMap6.put(text14, new ArrayList());
                        }
                        arrayMap7.put(sQLiteStatementPrepare2.getText(columnIndexOrThrow28), null);
                        arrayMap8.put(sQLiteStatementPrepare2.getText(columnIndexOrThrow28), null);
                        columnIndexOrThrow37 = i8;
                    }
                    int i42 = columnIndexOrThrow37;
                    sQLiteStatementPrepare2.reset();
                    databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection2, arrayMap5);
                    databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection2, arrayMap6);
                    databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection2, arrayMap7);
                    databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection2, arrayMap8);
                    ArrayList arrayList2 = new ArrayList();
                    while (sQLiteStatementPrepare2.step()) {
                        String text15 = sQLiteStatementPrepare2.getText(columnIndexOrThrow28);
                        String text16 = sQLiteStatementPrepare2.getText(columnIndexOrThrow29);
                        ArrayMap arrayMap9 = arrayMap8;
                        ArrayList arrayList3 = arrayList2;
                        int i43 = (int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow30);
                        String text17 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow31) ? null : sQLiteStatementPrepare2.getText(columnIndexOrThrow31);
                        String text18 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow32) ? null : sQLiteStatementPrepare2.getText(columnIndexOrThrow32);
                        String text19 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow33) ? null : sQLiteStatementPrepare2.getText(columnIndexOrThrow33);
                        int i44 = columnIndexOrThrow30;
                        int i45 = columnIndexOrThrow29;
                        boolean z9 = ((int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow34)) != 0;
                        Integer numValueOf2 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow35) ? null : Integer.valueOf((int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow35));
                        LocalDateTime localDateTimeFromTimestamp6 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(columnIndexOrThrow36) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(columnIndexOrThrow36)));
                        int i46 = i42;
                        LocalDateTime localDateTimeFromTimestamp7 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i46) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i46)));
                        int i47 = columnIndexOrThrow32;
                        int i48 = i41;
                        int i49 = columnIndexOrThrow31;
                        boolean z10 = ((int) sQLiteStatementPrepare2.getLong(i48)) != 0;
                        int i50 = i40;
                        LocalDateTime localDateTimeFromTimestamp8 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i50) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i50)));
                        int i51 = i39;
                        long j3 = sQLiteStatementPrepare2.getLong(i51);
                        int i52 = i38;
                        LocalDateTime localDateTimeFromTimestamp9 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i52) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i52)));
                        int i53 = columnIndexOrThrow42;
                        LocalDateTime localDateTimeFromTimestamp10 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i53) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i53)));
                        columnIndexOrThrow42 = i53;
                        i40 = i50;
                        int i54 = columnIndexOrThrow43;
                        boolean z11 = ((int) sQLiteStatementPrepare2.getLong(i54)) != 0;
                        int i55 = columnIndexOrThrow44;
                        String text20 = sQLiteStatementPrepare2.isNull(i55) ? null : sQLiteStatementPrepare2.getText(i55);
                        int i56 = columnIndexOrThrow45;
                        if (sQLiteStatementPrepare2.isNull(i56)) {
                            text3 = null;
                            i7 = i54;
                            i6 = i55;
                        } else {
                            text3 = sQLiteStatementPrepare2.getText(i56);
                            i6 = i55;
                            i7 = i54;
                        }
                        int i57 = columnIndexOrThrow46;
                        int i58 = (int) sQLiteStatementPrepare2.getLong(i57);
                        int i59 = columnIndexOrThrow47;
                        boolean z12 = ((int) sQLiteStatementPrepare2.getLong(i59)) != 0;
                        int i60 = columnIndexOrThrow48;
                        boolean z13 = ((int) sQLiteStatementPrepare2.getLong(i60)) != 0;
                        i39 = i51;
                        int i61 = columnIndexOrThrow49;
                        boolean z14 = ((int) sQLiteStatementPrepare2.getLong(i61)) != 0;
                        columnIndexOrThrow49 = i61;
                        int i62 = columnIndexOrThrow50;
                        boolean z15 = ((int) sQLiteStatementPrepare2.getLong(i62)) != 0;
                        columnIndexOrThrow50 = i62;
                        int i63 = columnIndexOrThrow51;
                        boolean z16 = ((int) sQLiteStatementPrepare2.getLong(i63)) != 0;
                        int i64 = columnIndexOrThrow52;
                        Long lValueOf2 = sQLiteStatementPrepare2.isNull(i64) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i64));
                        int i65 = columnIndexOrThrow53;
                        if (sQLiteStatementPrepare2.isNull(i65)) {
                            text4 = null;
                            columnIndexOrThrow51 = i63;
                            columnIndexOrThrow52 = i64;
                            columnIndexOrThrow53 = i65;
                        } else {
                            text4 = sQLiteStatementPrepare2.getText(i65);
                            columnIndexOrThrow52 = i64;
                            columnIndexOrThrow53 = i65;
                            columnIndexOrThrow51 = i63;
                        }
                        int i66 = columnIndexOrThrow54;
                        SongEntity songEntity2 = new SongEntity(text15, text16, i43, text17, text18, text19, z9, numValueOf2, localDateTimeFromTimestamp6, localDateTimeFromTimestamp7, z10, localDateTimeFromTimestamp8, j3, localDateTimeFromTimestamp9, localDateTimeFromTimestamp10, z11, text20, text3, i58, z12, z13, z14, z15, z16, lValueOf2, text4, ((int) sQLiteStatementPrepare2.getLong(i66)) != 0);
                        Object value3 = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare2.getText(columnIndexOrThrow28));
                        value3.getClass();
                        List list2 = (List) value3;
                        Object value4 = MapsKt__MapsKt.getValue(arrayMap6, sQLiteStatementPrepare2.getText(columnIndexOrThrow28));
                        value4.getClass();
                        arrayList3.add(new Song(songEntity2, list2, (List) value4, (AlbumEntity) arrayMap7.get(sQLiteStatementPrepare2.getText(columnIndexOrThrow28)), (FormatEntity) arrayMap9.get(sQLiteStatementPrepare2.getText(columnIndexOrThrow28))));
                        columnIndexOrThrow54 = i66;
                        arrayMap8 = arrayMap9;
                        columnIndexOrThrow29 = i45;
                        columnIndexOrThrow31 = i49;
                        columnIndexOrThrow30 = i44;
                        i41 = i48;
                        columnIndexOrThrow43 = i7;
                        columnIndexOrThrow44 = i6;
                        columnIndexOrThrow45 = i56;
                        columnIndexOrThrow46 = i57;
                        columnIndexOrThrow47 = i59;
                        columnIndexOrThrow48 = i60;
                        columnIndexOrThrow32 = i47;
                        i42 = i46;
                        i38 = i52;
                        arrayList2 = arrayList3;
                    }
                    ArrayList arrayList4 = arrayList2;
                    sQLiteStatementPrepare2.close();
                    return arrayList4;
                } catch (Throwable th2) {
                    sQLiteStatementPrepare2.close();
                    throw th2;
                }
        }
    }
}
