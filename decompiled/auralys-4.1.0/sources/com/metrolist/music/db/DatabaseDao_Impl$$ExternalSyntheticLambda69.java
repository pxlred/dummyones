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
public final /* synthetic */ class DatabaseDao_Impl$$ExternalSyntheticLambda69 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ int f$1;
    public final /* synthetic */ int f$2;
    public final /* synthetic */ DatabaseDao_Impl f$3;

    public /* synthetic */ DatabaseDao_Impl$$ExternalSyntheticLambda69(int i, int i2, DatabaseDao_Impl databaseDao_Impl, byte b) {
        this.$r8$classId = b;
        this.f$1 = i;
        this.f$2 = i2;
        this.f$3 = databaseDao_Impl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda154(Object obj) throws Exception {
        String text;
        int i;
        int i2;
        int i3;
        Integer numValueOf;
        String text2;
        int i4;
        int i5;
        String text3;
        int i6;
        int i7;
        int i8 = this.f$1;
        int i9 = this.f$2;
        DatabaseDao_Impl databaseDao_Impl = this.f$3;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM song WHERE liked ORDER BY likedDate DESC, rowId DESC LIMIT ? OFFSET ?");
        try {
            sQLiteStatementPrepare.bindLong(1, i8);
            sQLiteStatementPrepare.bindLong(2, i9);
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
            int i10 = columnIndexOrThrow12;
            ArrayMap arrayMap = new ArrayMap(0);
            int i11 = columnIndexOrThrow11;
            ArrayMap arrayMap2 = new ArrayMap(0);
            int i12 = columnIndexOrThrow10;
            ArrayMap arrayMap3 = new ArrayMap(0);
            int i13 = columnIndexOrThrow9;
            ArrayMap arrayMap4 = new ArrayMap(0);
            while (sQLiteStatementPrepare.step()) {
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (arrayMap.containsKey(text4)) {
                    i7 = columnIndexOrThrow8;
                } else {
                    i7 = columnIndexOrThrow8;
                    arrayMap.put(text4, new ArrayList());
                }
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                if (!arrayMap2.containsKey(text5)) {
                    arrayMap2.put(text5, new ArrayList());
                }
                arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), null);
                columnIndexOrThrow8 = i7;
            }
            int i14 = columnIndexOrThrow8;
            String str = null;
            sQLiteStatementPrepare.reset();
            databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
            databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
            databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
            databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text7 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayMap arrayMap5 = arrayMap4;
                int i15 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? str : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? str : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow6)) {
                    text = str;
                    i2 = columnIndexOrThrow2;
                    i = columnIndexOrThrow3;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                    i = columnIndexOrThrow3;
                    i2 = columnIndexOrThrow2;
                }
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                int i16 = i14;
                if (sQLiteStatementPrepare.isNull(i16)) {
                    i3 = columnIndexOrThrow4;
                    numValueOf = str;
                } else {
                    i3 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i16));
                }
                int i17 = i13;
                LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i17) ? str : Long.valueOf(sQLiteStatementPrepare.getLong(i17)));
                int i18 = i12;
                LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i18) ? str : Long.valueOf(sQLiteStatementPrepare.getLong(i18)));
                i13 = i17;
                int i19 = i11;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i19)) != 0;
                int i20 = i10;
                LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i20)));
                int i21 = columnIndexOrThrow13;
                long j = sQLiteStatementPrepare.getLong(i21);
                int i22 = columnIndexOrThrow14;
                LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i22) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i22)));
                columnIndexOrThrow14 = i22;
                int i23 = columnIndexOrThrow15;
                LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i23) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i23)));
                columnIndexOrThrow15 = i23;
                i10 = i20;
                int i24 = columnIndexOrThrow16;
                boolean z3 = ((int) sQLiteStatementPrepare.getLong(i24)) != 0;
                int i25 = columnIndexOrThrow17;
                String text10 = sQLiteStatementPrepare.isNull(i25) ? null : sQLiteStatementPrepare.getText(i25);
                int i26 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    text2 = null;
                    i5 = i24;
                    i4 = i25;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i26);
                    i4 = i25;
                    i5 = i24;
                }
                int i27 = columnIndexOrThrow19;
                int i28 = (int) sQLiteStatementPrepare.getLong(i27);
                int i29 = columnIndexOrThrow20;
                int i30 = columnIndexOrThrow5;
                boolean z4 = ((int) sQLiteStatementPrepare.getLong(i29)) != 0;
                int i31 = columnIndexOrThrow21;
                boolean z5 = ((int) sQLiteStatementPrepare.getLong(i31)) != 0;
                columnIndexOrThrow21 = i31;
                int i32 = columnIndexOrThrow22;
                boolean z6 = ((int) sQLiteStatementPrepare.getLong(i32)) != 0;
                int i33 = columnIndexOrThrow23;
                boolean z7 = ((int) sQLiteStatementPrepare.getLong(i33)) != 0;
                columnIndexOrThrow23 = i33;
                int i34 = columnIndexOrThrow24;
                boolean z8 = ((int) sQLiteStatementPrepare.getLong(i34)) != 0;
                int i35 = columnIndexOrThrow25;
                Long lValueOf = sQLiteStatementPrepare.isNull(i35) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i35));
                int i36 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i36)) {
                    text3 = null;
                    i6 = i27;
                    columnIndexOrThrow25 = i35;
                    columnIndexOrThrow26 = i36;
                } else {
                    text3 = sQLiteStatementPrepare.getText(i36);
                    columnIndexOrThrow25 = i35;
                    columnIndexOrThrow26 = i36;
                    i6 = i27;
                }
                int i37 = columnIndexOrThrow27;
                SongEntity songEntity = new SongEntity(text6, text7, i15, text8, text9, text, z, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z2, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z3, text10, text2, i28, z4, z5, z6, z7, z8, lValueOf, text3, ((int) sQLiteStatementPrepare.getLong(i37)) != 0);
                Object value = MapsKt__MapsKt.getValue(arrayMap, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value.getClass();
                List list = (List) value;
                Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                value2.getClass();
                arrayList.add(new Song(songEntity, list, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap5.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                columnIndexOrThrow22 = i32;
                columnIndexOrThrow5 = i30;
                columnIndexOrThrow20 = i29;
                columnIndexOrThrow27 = i37;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow13 = i21;
                columnIndexOrThrow16 = i5;
                columnIndexOrThrow17 = i4;
                columnIndexOrThrow18 = i26;
                columnIndexOrThrow19 = i6;
                i12 = i18;
                arrayMap4 = arrayMap5;
                columnIndexOrThrow24 = i34;
                columnIndexOrThrow3 = i;
                columnIndexOrThrow4 = i3;
                i14 = i16;
                i11 = i19;
                str = null;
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
        SQLiteStatement sQLiteStatementPrepare;
        String text;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Integer numValueOf;
        String text2;
        int i6;
        int i7;
        String text3;
        int i8;
        int i9;
        byte b = this.$r8$classId;
        DatabaseDao_Impl databaseDao_Impl = this.f$3;
        int i10 = this.f$2;
        int i11 = this.f$1;
        switch (b) {
            case 0:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementPrepare2 = sQLiteConnection.prepare("SELECT * FROM album WHERE EXISTS(SELECT * FROM song WHERE song.albumId = album.id AND song.inLibrary IS NOT NULL) ORDER BY rowId LIMIT ? OFFSET ?");
                try {
                    sQLiteStatementPrepare2.bindLong(1, i11);
                    sQLiteStatementPrepare2.bindLong(2, i10);
                    int columnIndexOrThrow = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "id");
                    int columnIndexOrThrow2 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "playlistId");
                    int columnIndexOrThrow3 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow4 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "year");
                    int columnIndexOrThrow5 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "thumbnailUrl");
                    int columnIndexOrThrow6 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "themeColor");
                    int columnIndexOrThrow7 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "songCount");
                    int columnIndexOrThrow8 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "duration");
                    int columnIndexOrThrow9 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "explicit");
                    int columnIndexOrThrow10 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "lastUpdateTime");
                    int columnIndexOrThrow11 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "bookmarkedAt");
                    int columnIndexOrThrow12 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "likedDate");
                    int columnIndexOrThrow13 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "inLibrary");
                    int columnIndexOrThrow14 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isLocal");
                    int columnIndexOrThrow15 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare2, "isUploaded");
                    int i12 = columnIndexOrThrow13;
                    ArrayMap arrayMap = new ArrayMap(0);
                    while (sQLiteStatementPrepare2.step()) {
                        String text4 = sQLiteStatementPrepare2.getText(columnIndexOrThrow);
                        if (!arrayMap.containsKey(text4)) {
                            arrayMap.put(text4, new ArrayList());
                            columnIndexOrThrow12 = columnIndexOrThrow12;
                        }
                    }
                    int i13 = columnIndexOrThrow12;
                    sQLiteStatementPrepare2.reset();
                    databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity_1(sQLiteConnection, arrayMap);
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare2.step()) {
                        String text5 = sQLiteStatementPrepare2.getText(columnIndexOrThrow);
                        String text6 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare2.getText(columnIndexOrThrow2);
                        String text7 = sQLiteStatementPrepare2.getText(columnIndexOrThrow3);
                        Integer numValueOf2 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow4) ? null : Integer.valueOf((int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow4));
                        String text8 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare2.getText(columnIndexOrThrow5);
                        Integer numValueOf3 = sQLiteStatementPrepare2.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow6));
                        int i14 = (int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow7);
                        int i15 = columnIndexOrThrow2;
                        int i16 = columnIndexOrThrow3;
                        int i17 = (int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow8);
                        boolean z = ((int) sQLiteStatementPrepare2.getLong(columnIndexOrThrow9)) != 0;
                        LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(columnIndexOrThrow10) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(columnIndexOrThrow10)));
                        if (localDateTimeFromTimestamp == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                        }
                        LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(columnIndexOrThrow11) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(columnIndexOrThrow11)));
                        int i18 = i13;
                        int i19 = i12;
                        int i20 = columnIndexOrThrow7;
                        int i21 = columnIndexOrThrow11;
                        int i22 = columnIndexOrThrow14;
                        int i23 = columnIndexOrThrow10;
                        int i24 = columnIndexOrThrow15;
                        AlbumEntity albumEntity = new AlbumEntity(text5, text6, text7, numValueOf2, text8, numValueOf3, i14, i17, z, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i18) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i18))), Converters.fromTimestamp(sQLiteStatementPrepare2.isNull(i19) ? null : Long.valueOf(sQLiteStatementPrepare2.getLong(i19))), ((int) sQLiteStatementPrepare2.getLong(i22)) != 0, ((int) sQLiteStatementPrepare2.getLong(i24)) != 0);
                        Object value = MapsKt__MapsKt.getValue(arrayMap, sQLiteStatementPrepare2.getText(columnIndexOrThrow));
                        value.getClass();
                        arrayList.add(new Album(albumEntity, (List) value, null, null));
                        columnIndexOrThrow10 = i23;
                        columnIndexOrThrow15 = i24;
                        columnIndexOrThrow2 = i15;
                        columnIndexOrThrow7 = i20;
                        columnIndexOrThrow11 = i21;
                        columnIndexOrThrow14 = i22;
                        i13 = i18;
                        i12 = i19;
                        columnIndexOrThrow3 = i16;
                    }
                    sQLiteStatementPrepare2.close();
                    return arrayList;
                } catch (Throwable th) {
                    sQLiteStatementPrepare2.close();
                    throw th;
                }
            case 1:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                sQLiteStatementPrepare = sQLiteConnection2.prepare("SELECT *, (SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id) AS songCount FROM playlist WHERE bookmarkedAt IS NOT NULL ORDER BY rowId LIMIT ? OFFSET ?");
                try {
                    sQLiteStatementPrepare.bindLong(1, i11);
                    sQLiteStatementPrepare.bindLong(2, i10);
                    int columnIndexOrThrow16 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow17 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, ContentDisposition.Parameters.Name);
                    int columnIndexOrThrow18 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "browseId");
                    int columnIndexOrThrow19 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "createdAt");
                    int columnIndexOrThrow20 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastUpdateTime");
                    int columnIndexOrThrow21 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isEditable");
                    int columnIndexOrThrow22 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bookmarkedAt");
                    int columnIndexOrThrow23 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "remoteSongCount");
                    int columnIndexOrThrow24 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playEndpointParams");
                    int columnIndexOrThrow25 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow26 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "shuffleEndpointParams");
                    int columnIndexOrThrow27 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "radioEndpointParams");
                    int columnIndexOrThrow28 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
                    int columnIndexOrThrow29 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAutoSync");
                    int columnIndexOrThrow30 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "songCount");
                    int i25 = columnIndexOrThrow27;
                    int i26 = columnIndexOrThrow26;
                    ArrayMap arrayMap2 = new ArrayMap(0);
                    while (sQLiteStatementPrepare.step()) {
                        String text9 = sQLiteStatementPrepare.getText(columnIndexOrThrow16);
                        if (!arrayMap2.containsKey(text9)) {
                            arrayMap2.put(text9, new ArrayList());
                            columnIndexOrThrow25 = columnIndexOrThrow25;
                        }
                    }
                    int i27 = columnIndexOrThrow25;
                    sQLiteStatementPrepare.reset();
                    databaseDao_Impl.__fetchRelationshipsongAsjavaLangString(sQLiteConnection2, arrayMap2);
                    ArrayList arrayList2 = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        int i28 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow30);
                        String text10 = sQLiteStatementPrepare.getText(columnIndexOrThrow16);
                        String text11 = sQLiteStatementPrepare.getText(columnIndexOrThrow17);
                        String text12 = sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow18);
                        LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow19)));
                        LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow20) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow20)));
                        int i29 = columnIndexOrThrow18;
                        int i30 = columnIndexOrThrow19;
                        boolean z2 = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow21)) != 0;
                        LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow22) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow22)));
                        Integer numValueOf4 = sQLiteStatementPrepare.isNull(columnIndexOrThrow23) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow23));
                        String text13 = sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow24);
                        int i31 = i27;
                        String text14 = sQLiteStatementPrepare.isNull(i31) ? null : sQLiteStatementPrepare.getText(i31);
                        int i32 = i26;
                        String text15 = sQLiteStatementPrepare.isNull(i32) ? null : sQLiteStatementPrepare.getText(i32);
                        int i33 = i25;
                        if (sQLiteStatementPrepare.isNull(i33)) {
                            text = null;
                            i2 = columnIndexOrThrow28;
                            i3 = columnIndexOrThrow17;
                            i = columnIndexOrThrow22;
                        } else {
                            text = sQLiteStatementPrepare.getText(i33);
                            i = columnIndexOrThrow22;
                            i2 = columnIndexOrThrow28;
                            i3 = columnIndexOrThrow17;
                        }
                        int i34 = columnIndexOrThrow29;
                        int i35 = columnIndexOrThrow20;
                        PlaylistEntity playlistEntity = new PlaylistEntity(text10, text11, text12, localDateTimeFromTimestamp3, localDateTimeFromTimestamp4, z2, localDateTimeFromTimestamp5, numValueOf4, text13, text14, text15, text, ((int) sQLiteStatementPrepare.getLong(i2)) != 0, ((int) sQLiteStatementPrepare.getLong(i34)) != 0);
                        Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow16));
                        value2.getClass();
                        int i36 = columnIndexOrThrow30;
                        arrayList2.add(new Playlist(playlistEntity, i28, (List) value2));
                        columnIndexOrThrow20 = i35;
                        columnIndexOrThrow29 = i34;
                        i27 = i31;
                        columnIndexOrThrow22 = i;
                        columnIndexOrThrow30 = i36;
                        columnIndexOrThrow18 = i29;
                        columnIndexOrThrow17 = i3;
                        i26 = i32;
                        i25 = i33;
                        columnIndexOrThrow28 = i2;
                        columnIndexOrThrow19 = i30;
                    }
                    sQLiteStatementPrepare.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    throw th2;
                }
            case 2:
                return invoke$com$metrolist$music$db$DatabaseDao_Impl$$ExternalSyntheticLambda154(obj);
            default:
                SQLiteConnection sQLiteConnection3 = (SQLiteConnection) obj;
                sQLiteConnection3.getClass();
                sQLiteStatementPrepare = sQLiteConnection3.prepare("SELECT * FROM song WHERE inLibrary IS NOT NULL ORDER BY inLibrary, rowId LIMIT ? OFFSET ?");
                try {
                    sQLiteStatementPrepare.bindLong(1, i11);
                    sQLiteStatementPrepare.bindLong(2, i10);
                    int columnIndexOrThrow31 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow32 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow33 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
                    int columnIndexOrThrow34 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow35 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "albumId");
                    int columnIndexOrThrow36 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "albumName");
                    int columnIndexOrThrow37 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "explicit");
                    int columnIndexOrThrow38 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "year");
                    int columnIndexOrThrow39 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
                    int columnIndexOrThrow40 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "dateModified");
                    int columnIndexOrThrow41 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "liked");
                    int columnIndexOrThrow42 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "likedDate");
                    int columnIndexOrThrow43 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalPlayTime");
                    int columnIndexOrThrow44 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "inLibrary");
                    int columnIndexOrThrow45 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "dateDownload");
                    int columnIndexOrThrow46 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
                    int columnIndexOrThrow47 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "libraryAddToken");
                    int columnIndexOrThrow48 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "libraryRemoveToken");
                    int columnIndexOrThrow49 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lyricsOffset");
                    int columnIndexOrThrow50 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "romanizeLyrics");
                    int columnIndexOrThrow51 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDownloaded");
                    int columnIndexOrThrow52 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isUploaded");
                    int columnIndexOrThrow53 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isVideo");
                    int columnIndexOrThrow54 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isEpisode");
                    int columnIndexOrThrow55 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playbackPosition");
                    int columnIndexOrThrow56 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "uploadEntityId");
                    int columnIndexOrThrow57 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isCached");
                    int i37 = columnIndexOrThrow45;
                    ArrayMap arrayMap3 = new ArrayMap(0);
                    int i38 = columnIndexOrThrow43;
                    ArrayMap arrayMap4 = new ArrayMap(0);
                    int i39 = columnIndexOrThrow41;
                    ArrayMap arrayMap5 = new ArrayMap(0);
                    int i40 = columnIndexOrThrow39;
                    ArrayMap arrayMap6 = new ArrayMap(0);
                    while (sQLiteStatementPrepare.step()) {
                        String text16 = sQLiteStatementPrepare.getText(columnIndexOrThrow31);
                        if (arrayMap3.containsKey(text16)) {
                            i9 = columnIndexOrThrow38;
                        } else {
                            i9 = columnIndexOrThrow38;
                            arrayMap3.put(text16, new ArrayList());
                        }
                        String text17 = sQLiteStatementPrepare.getText(columnIndexOrThrow31);
                        if (!arrayMap4.containsKey(text17)) {
                            arrayMap4.put(text17, new ArrayList());
                        }
                        arrayMap5.put(sQLiteStatementPrepare.getText(columnIndexOrThrow31), null);
                        arrayMap6.put(sQLiteStatementPrepare.getText(columnIndexOrThrow31), null);
                        columnIndexOrThrow38 = i9;
                    }
                    int i41 = columnIndexOrThrow38;
                    sQLiteStatementPrepare.reset();
                    databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection3, arrayMap3);
                    databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection3, arrayMap4);
                    databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection3, arrayMap5);
                    databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection3, arrayMap6);
                    ArrayList arrayList3 = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        String text18 = sQLiteStatementPrepare.getText(columnIndexOrThrow31);
                        String text19 = sQLiteStatementPrepare.getText(columnIndexOrThrow32);
                        ArrayMap arrayMap7 = arrayMap6;
                        ArrayMap arrayMap8 = arrayMap5;
                        int i42 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow33);
                        String text20 = sQLiteStatementPrepare.isNull(columnIndexOrThrow34) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow34);
                        String text21 = sQLiteStatementPrepare.isNull(columnIndexOrThrow35) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow35);
                        String text22 = sQLiteStatementPrepare.isNull(columnIndexOrThrow36) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow36);
                        boolean z3 = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow37)) != 0;
                        int i43 = i41;
                        if (sQLiteStatementPrepare.isNull(i43)) {
                            i4 = columnIndexOrThrow33;
                            i5 = columnIndexOrThrow34;
                            numValueOf = null;
                        } else {
                            i4 = columnIndexOrThrow33;
                            i5 = columnIndexOrThrow34;
                            numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i43));
                        }
                        int i44 = i40;
                        LocalDateTime localDateTimeFromTimestamp6 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i44) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i44)));
                        int i45 = columnIndexOrThrow40;
                        LocalDateTime localDateTimeFromTimestamp7 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i45) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i45)));
                        i40 = i44;
                        columnIndexOrThrow40 = i45;
                        int i46 = i39;
                        boolean z4 = ((int) sQLiteStatementPrepare.getLong(i46)) != 0;
                        int i47 = columnIndexOrThrow42;
                        LocalDateTime localDateTimeFromTimestamp8 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i47) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i47)));
                        int i48 = i38;
                        long j = sQLiteStatementPrepare.getLong(i48);
                        int i49 = columnIndexOrThrow32;
                        int i50 = columnIndexOrThrow44;
                        LocalDateTime localDateTimeFromTimestamp9 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i50) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i50)));
                        columnIndexOrThrow44 = i50;
                        int i51 = i37;
                        LocalDateTime localDateTimeFromTimestamp10 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i51) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i51)));
                        i37 = i51;
                        i38 = i48;
                        int i52 = columnIndexOrThrow46;
                        boolean z5 = ((int) sQLiteStatementPrepare.getLong(i52)) != 0;
                        int i53 = columnIndexOrThrow47;
                        String text23 = sQLiteStatementPrepare.isNull(i53) ? null : sQLiteStatementPrepare.getText(i53);
                        int i54 = columnIndexOrThrow48;
                        if (sQLiteStatementPrepare.isNull(i54)) {
                            text2 = null;
                            i7 = i52;
                            i6 = i53;
                        } else {
                            text2 = sQLiteStatementPrepare.getText(i54);
                            i6 = i53;
                            i7 = i52;
                        }
                        int i55 = columnIndexOrThrow49;
                        int i56 = (int) sQLiteStatementPrepare.getLong(i55);
                        int i57 = columnIndexOrThrow50;
                        int i58 = columnIndexOrThrow37;
                        boolean z6 = ((int) sQLiteStatementPrepare.getLong(i57)) != 0;
                        int i59 = columnIndexOrThrow51;
                        boolean z7 = ((int) sQLiteStatementPrepare.getLong(i59)) != 0;
                        int i60 = columnIndexOrThrow52;
                        boolean z8 = ((int) sQLiteStatementPrepare.getLong(i60)) != 0;
                        columnIndexOrThrow51 = i59;
                        int i61 = columnIndexOrThrow53;
                        boolean z9 = ((int) sQLiteStatementPrepare.getLong(i61)) != 0;
                        columnIndexOrThrow53 = i61;
                        int i62 = columnIndexOrThrow54;
                        boolean z10 = ((int) sQLiteStatementPrepare.getLong(i62)) != 0;
                        int i63 = columnIndexOrThrow55;
                        Long lValueOf = sQLiteStatementPrepare.isNull(i63) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i63));
                        int i64 = columnIndexOrThrow56;
                        if (sQLiteStatementPrepare.isNull(i64)) {
                            text3 = null;
                            i8 = i55;
                            columnIndexOrThrow55 = i63;
                            columnIndexOrThrow56 = i64;
                        } else {
                            text3 = sQLiteStatementPrepare.getText(i64);
                            columnIndexOrThrow55 = i63;
                            columnIndexOrThrow56 = i64;
                            i8 = i55;
                        }
                        int i65 = columnIndexOrThrow57;
                        SongEntity songEntity = new SongEntity(text18, text19, i42, text20, text21, text22, z3, numValueOf, localDateTimeFromTimestamp6, localDateTimeFromTimestamp7, z4, localDateTimeFromTimestamp8, j, localDateTimeFromTimestamp9, localDateTimeFromTimestamp10, z5, text23, text2, i56, z6, z7, z8, z9, z10, lValueOf, text3, ((int) sQLiteStatementPrepare.getLong(i65)) != 0);
                        Object value3 = MapsKt__MapsKt.getValue(arrayMap3, sQLiteStatementPrepare.getText(columnIndexOrThrow31));
                        value3.getClass();
                        List list = (List) value3;
                        Object value4 = MapsKt__MapsKt.getValue(arrayMap4, sQLiteStatementPrepare.getText(columnIndexOrThrow31));
                        value4.getClass();
                        arrayMap6 = arrayMap7;
                        arrayList3.add(new Song(songEntity, list, (List) value4, (AlbumEntity) arrayMap8.get(sQLiteStatementPrepare.getText(columnIndexOrThrow31)), (FormatEntity) arrayMap6.get(sQLiteStatementPrepare.getText(columnIndexOrThrow31))));
                        columnIndexOrThrow57 = i65;
                        columnIndexOrThrow52 = i60;
                        i39 = i46;
                        columnIndexOrThrow37 = i58;
                        columnIndexOrThrow33 = i4;
                        columnIndexOrThrow32 = i49;
                        columnIndexOrThrow50 = i57;
                        i41 = i43;
                        columnIndexOrThrow42 = i47;
                        columnIndexOrThrow46 = i7;
                        columnIndexOrThrow47 = i6;
                        columnIndexOrThrow48 = i54;
                        columnIndexOrThrow49 = i8;
                        arrayMap5 = arrayMap8;
                        columnIndexOrThrow54 = i62;
                        columnIndexOrThrow34 = i5;
                    }
                    sQLiteStatementPrepare.close();
                    return arrayList3;
                } finally {
                    sQLiteStatementPrepare.close();
                }
        }
    }
}
