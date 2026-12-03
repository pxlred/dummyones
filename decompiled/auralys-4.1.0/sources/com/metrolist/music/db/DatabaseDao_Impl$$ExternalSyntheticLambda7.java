package com.metrolist.music.db;

import androidx.media3.exoplayer.offline.Download;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import coil3.util.FileSystemsKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.innertube.models.Artist;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.SpeedDialItem;
import com.metrolist.music.listentogether.ListenTogetherManager;
import com.metrolist.music.listentogether.proto.Listentogether;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.MusicService;
import com.metrolist.music.utils.ArtistNameAliases;
import io.ktor.http.ContentDisposition;
import io.ktor.http.LinkHeader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.uuid.UuidKt;
import kotlinx.serialization.json.JsonBuilder;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class DatabaseDao_Impl$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ DatabaseDao_Impl$$ExternalSyntheticLambda7(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Finally extract failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        SQLiteStatement sQLiteStatementPrepare;
        int i;
        int i2;
        Integer numValueOf;
        int i3;
        int i4;
        Integer numValueOf2;
        switch (this.$r8$classId) {
            case 0:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM event");
                try {
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.close();
                    return Unit.INSTANCE;
                } finally {
                }
            case 1:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                sQLiteStatementPrepare = sQLiteConnection2.prepare("SELECT * FROM album WHERE bookmarkedAt IS NOT NULL ORDER BY title");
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
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        String text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                        String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                        String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                        if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                            i = columnIndexOrThrow2;
                            i2 = columnIndexOrThrow;
                            numValueOf = null;
                        } else {
                            i = columnIndexOrThrow2;
                            i2 = columnIndexOrThrow;
                            numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                        }
                        String text4 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                        Integer numValueOf3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                        int i5 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                        int i6 = columnIndexOrThrow7;
                        int i7 = columnIndexOrThrow6;
                        int i8 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                        int i9 = columnIndexOrThrow8;
                        boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)) != 0;
                        LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                        if (localDateTimeFromTimestamp == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                        }
                        int i10 = columnIndexOrThrow15;
                        int i11 = columnIndexOrThrow13;
                        int i12 = columnIndexOrThrow12;
                        arrayList.add(new AlbumEntity(text, text2, text3, numValueOf, text4, numValueOf3, i5, i8, z, localDateTimeFromTimestamp, Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow11))), Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow12))), Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow13))), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)) != 0, ((int) sQLiteStatementPrepare.getLong(i10)) != 0));
                        columnIndexOrThrow12 = i12;
                        columnIndexOrThrow15 = i10;
                        columnIndexOrThrow13 = i11;
                        columnIndexOrThrow8 = i9;
                        columnIndexOrThrow6 = i7;
                        columnIndexOrThrow = i2;
                        columnIndexOrThrow2 = i;
                        columnIndexOrThrow7 = i6;
                    }
                    return arrayList;
                } catch (Throwable th) {
                    throw th;
                }
            case 2:
                SQLiteConnection sQLiteConnection3 = (SQLiteConnection) obj;
                sQLiteConnection3.getClass();
                sQLiteStatementPrepare = sQLiteConnection3.prepare("SELECT id FROM song WHERE liked");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList2.add(sQLiteStatementPrepare.getText(0));
                    }
                    return arrayList2;
                } finally {
                }
            case 3:
                SQLiteConnection sQLiteConnection4 = (SQLiteConnection) obj;
                sQLiteConnection4.getClass();
                sQLiteStatementPrepare = sQLiteConnection4.prepare("SELECT * FROM album WHERE isUploaded = 1 ORDER BY title");
                try {
                    int columnIndexOrThrow16 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow17 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playlistId");
                    int columnIndexOrThrow18 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow19 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "year");
                    int columnIndexOrThrow20 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow21 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "themeColor");
                    int columnIndexOrThrow22 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "songCount");
                    int columnIndexOrThrow23 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
                    int columnIndexOrThrow24 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "explicit");
                    int columnIndexOrThrow25 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastUpdateTime");
                    int columnIndexOrThrow26 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bookmarkedAt");
                    int columnIndexOrThrow27 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "likedDate");
                    int columnIndexOrThrow28 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "inLibrary");
                    int columnIndexOrThrow29 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
                    int columnIndexOrThrow30 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isUploaded");
                    ArrayList arrayList3 = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow16);
                        String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17);
                        String text7 = sQLiteStatementPrepare.getText(columnIndexOrThrow18);
                        if (sQLiteStatementPrepare.isNull(columnIndexOrThrow19)) {
                            i3 = columnIndexOrThrow17;
                            i4 = columnIndexOrThrow16;
                            numValueOf2 = null;
                        } else {
                            i3 = columnIndexOrThrow17;
                            i4 = columnIndexOrThrow16;
                            numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                        }
                        String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow20) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow20);
                        Integer numValueOf4 = sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow21));
                        int i13 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow22);
                        int i14 = columnIndexOrThrow22;
                        int i15 = columnIndexOrThrow21;
                        int i16 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow23);
                        int i17 = columnIndexOrThrow23;
                        boolean z2 = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow24)) != 0;
                        LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow25) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow25)));
                        if (localDateTimeFromTimestamp2 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                        }
                        int i18 = columnIndexOrThrow30;
                        int i19 = columnIndexOrThrow28;
                        int i20 = columnIndexOrThrow27;
                        arrayList3.add(new AlbumEntity(text5, text6, text7, numValueOf2, text8, numValueOf4, i13, i16, z2, localDateTimeFromTimestamp2, Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow26))), Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow27))), Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow28) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow28))), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow29)) != 0, ((int) sQLiteStatementPrepare.getLong(i18)) != 0));
                        columnIndexOrThrow27 = i20;
                        columnIndexOrThrow30 = i18;
                        columnIndexOrThrow28 = i19;
                        columnIndexOrThrow23 = i17;
                        columnIndexOrThrow21 = i15;
                        columnIndexOrThrow16 = i4;
                        columnIndexOrThrow17 = i3;
                        columnIndexOrThrow22 = i14;
                    }
                    return arrayList3;
                } catch (Throwable th2) {
                    throw th2;
                }
            case 4:
                SQLiteConnection sQLiteConnection5 = (SQLiteConnection) obj;
                sQLiteConnection5.getClass();
                sQLiteStatementPrepare = sQLiteConnection5.prepare("SELECT * FROM artist WHERE bookmarkedAt IS NOT NULL ORDER BY name");
                try {
                    int columnIndexOrThrow31 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow32 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, ContentDisposition.Parameters.Name);
                    int columnIndexOrThrow33 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow34 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "channelId");
                    int columnIndexOrThrow35 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastUpdateTime");
                    int columnIndexOrThrow36 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "bookmarkedAt");
                    int columnIndexOrThrow37 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
                    int columnIndexOrThrow38 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isPodcastChannel");
                    int columnIndexOrThrow39 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "cachedPageJson");
                    ArrayList arrayList4 = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        String text9 = sQLiteStatementPrepare.getText(columnIndexOrThrow31);
                        String text10 = sQLiteStatementPrepare.getText(columnIndexOrThrow32);
                        String text11 = sQLiteStatementPrepare.isNull(columnIndexOrThrow33) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow33);
                        String text12 = sQLiteStatementPrepare.isNull(columnIndexOrThrow34) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow34);
                        LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow35) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow35)));
                        if (localDateTimeFromTimestamp3 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDateTime', but it was NULL.");
                        }
                        arrayList4.add(new ArtistEntity(text9, text10, text11, text12, localDateTimeFromTimestamp3, Converters.fromTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow36) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow36))), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow37)) != 0, ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow38)) != 0, sQLiteStatementPrepare.isNull(columnIndexOrThrow39) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow39)));
                    }
                    return arrayList4;
                } catch (Throwable th3) {
                    throw th3;
                }
            case 5:
                SQLiteConnection sQLiteConnection6 = (SQLiteConnection) obj;
                sQLiteConnection6.getClass();
                sQLiteStatementPrepare = sQLiteConnection6.prepare("SELECT * FROM speed_dial_item ORDER BY createDate ASC");
                try {
                    int columnIndexOrThrow40 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow41 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "secondaryId");
                    int columnIndexOrThrow42 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow43 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "subtitle");
                    int columnIndexOrThrow44 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "subtitleIds");
                    int columnIndexOrThrow45 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow46 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, LinkHeader.Parameters.Type);
                    int columnIndexOrThrow47 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "explicit");
                    int columnIndexOrThrow48 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "createDate");
                    int columnIndexOrThrow49 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "albumId");
                    int columnIndexOrThrow50 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "albumName");
                    ArrayList arrayList5 = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList5.add(new SpeedDialItem(sQLiteStatementPrepare.getText(columnIndexOrThrow40), sQLiteStatementPrepare.isNull(columnIndexOrThrow41) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow41), sQLiteStatementPrepare.getText(columnIndexOrThrow42), sQLiteStatementPrepare.isNull(columnIndexOrThrow43) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow43), sQLiteStatementPrepare.isNull(columnIndexOrThrow44) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow44), sQLiteStatementPrepare.isNull(columnIndexOrThrow45) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow45), sQLiteStatementPrepare.getText(columnIndexOrThrow46), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow47)) != 0, sQLiteStatementPrepare.getLong(columnIndexOrThrow48), sQLiteStatementPrepare.isNull(columnIndexOrThrow49) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow49), sQLiteStatementPrepare.isNull(columnIndexOrThrow50) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow50)));
                    }
                    return arrayList5;
                } finally {
                }
            case 6:
                JsonBuilder jsonBuilder = (JsonBuilder) obj;
                jsonBuilder.getClass();
                jsonBuilder.ignoreUnknownKeys = true;
                jsonBuilder.explicitNulls = false;
                jsonBuilder.encodeDefaults = true;
                return Unit.INSTANCE;
            case 7:
                Artist artist = (Artist) obj;
                artist.getClass();
                return artist.name;
            case 8:
                Artist artist2 = (Artist) obj;
                artist2.getClass();
                String str = artist2.id;
                return str != null ? str : "";
            case 9:
                Artist artist3 = (Artist) obj;
                artist3.getClass();
                return artist3.name;
            case 10:
                Artist artist4 = (Artist) obj;
                artist4.getClass();
                String str2 = artist4.id;
                return str2 != null ? str2 : "";
            case 11:
                MediaMetadata.Artist artist5 = (MediaMetadata.Artist) obj;
                artist5.getClass();
                return artist5.name;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                MediaMetadata.Artist artist6 = (MediaMetadata.Artist) obj;
                artist6.getClass();
                return artist6.name;
            case 13:
                JsonBuilder jsonBuilder2 = (JsonBuilder) obj;
                jsonBuilder2.getClass();
                jsonBuilder2.ignoreUnknownKeys = true;
                jsonBuilder2.encodeDefaults = true;
                return Unit.INSTANCE;
            case 14:
                MediaMetadata.Artist artist7 = (MediaMetadata.Artist) obj;
                artist7.getClass();
                return artist7.name;
            case 15:
                MediaMetadata.Artist artist8 = (MediaMetadata.Artist) obj;
                artist8.getClass();
                return artist8.name;
            case 16:
                Listentogether.TrackInfo trackInfo = (Listentogether.TrackInfo) obj;
                trackInfo.getClass();
                return UuidKt.toMediaItem(ListenTogetherManager.toMediaMetadata(trackInfo));
            case 17:
                Listentogether.TrackInfo trackInfo2 = (Listentogether.TrackInfo) obj;
                trackInfo2.getClass();
                return trackInfo2.getId();
            case 18:
                JsonBuilder jsonBuilder3 = (JsonBuilder) obj;
                jsonBuilder3.getClass();
                jsonBuilder3.ignoreUnknownKeys = true;
                return Unit.INSTANCE;
            case 19:
                ArtistEntity artistEntity = (ArtistEntity) obj;
                artistEntity.getClass();
                ArtistNameAliases artistNameAliases = ArtistNameAliases.INSTANCE;
                return ArtistNameAliases.resolve(artistEntity.id, artistEntity.name);
            case 20:
                ArtistEntity artistEntity2 = (ArtistEntity) obj;
                artistEntity2.getClass();
                ArtistNameAliases artistNameAliases2 = ArtistNameAliases.INSTANCE;
                return ArtistNameAliases.resolve(artistEntity2.id, artistEntity2.name);
            case 21:
                ArtistEntity artistEntity3 = (ArtistEntity) obj;
                artistEntity3.getClass();
                ArtistNameAliases artistNameAliases3 = ArtistNameAliases.INSTANCE;
                return ArtistNameAliases.resolve(artistEntity3.id, artistEntity3.name);
            case 22:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf(((Download) entry.getValue()).state == 3);
            case 23:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                return (String) entry2.getKey();
            case 24:
                Artist artist9 = (Artist) obj;
                ArtistNameAliases artistNameAliases4 = ArtistNameAliases.INSTANCE;
                return ArtistNameAliases.resolve(artist9.id, artist9.name);
            case 25:
                Artist artist10 = (Artist) obj;
                ArtistNameAliases artistNameAliases5 = ArtistNameAliases.INSTANCE;
                return ArtistNameAliases.resolve(artist10.id, artist10.name);
            case 26:
                Artist artist11 = (Artist) obj;
                ArtistNameAliases artistNameAliases6 = ArtistNameAliases.INSTANCE;
                return ArtistNameAliases.resolve(artist11.id, artist11.name);
            case 27:
                Artist artist12 = (Artist) obj;
                ArtistNameAliases artistNameAliases7 = ArtistNameAliases.INSTANCE;
                return ArtistNameAliases.resolve(artist12.id, artist12.name);
            case 28:
                MediaMetadata mediaMetadata = (MediaMetadata) obj;
                boolean z3 = MusicService.isRunning;
                if (mediaMetadata != null) {
                    return mediaMetadata.id;
                }
                return null;
            default:
                ArtistEntity artistEntity4 = (ArtistEntity) obj;
                boolean z4 = MusicService.isRunning;
                artistEntity4.getClass();
                return artistEntity4.name;
        }
    }

    public /* synthetic */ DatabaseDao_Impl$$ExternalSyntheticLambda7(byte b, Object obj) {
        this.$r8$classId = b;
    }
}
