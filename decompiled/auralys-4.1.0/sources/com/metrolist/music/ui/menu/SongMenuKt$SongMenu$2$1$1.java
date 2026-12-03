package com.metrolist.music.ui.menu;

import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.MutableState;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.exoplayer.ExoPlayerImpl;
import com.google.common.math.IntMath;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.pages.PlaylistPage;
import com.metrolist.innertubex.InnerTube$feedback$2;
import com.metrolist.music.db.DatabaseDao_Impl$$ExternalSyntheticLambda7;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.SyncUtils$executeSyncLikedSongs$2$1;
import com.metrolist.music.utils.SyncUtils$executeSyncLikedSongs$2$2$1$1;
import com.metrolist.music.utils.UtilsKt;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SongMenuKt$SongMenu$2$1$1 extends SuspendLambda implements Function2 {
    public boolean $artistsChanged;
    public Object $database;
    public List $newArtistNames;
    public Object $newTitle;
    public Object $onDismiss;
    public Object $playerConnection;
    public final /* synthetic */ byte $r8$classId = 0;
    public final /* synthetic */ Object $showEditDialog$delegate;
    public Object $song;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SongMenuKt$SongMenu$2$1$1(MusicDatabase musicDatabase, Song song, PlayerConnection playerConnection, Function0 function0, String str, boolean z, List list, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$database = musicDatabase;
        this.$song = song;
        this.$playerConnection = playerConnection;
        this.$onDismiss = function0;
        this.$newTitle = str;
        this.$artistsChanged = z;
        this.$newArtistNames = list;
        this.$showEditDialog$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$showEditDialog$delegate;
        switch (b) {
            case 0:
                return new SongMenuKt$SongMenu$2$1$1((MusicDatabase) this.$database, (Song) this.$song, (PlayerConnection) this.$playerConnection, (Function0) this.$onDismiss, (String) this.$newTitle, this.$artistsChanged, this.$newArtistNames, (MutableState) obj2, continuation);
            default:
                return new SongMenuKt$SongMenu$2$1$1((SyncUtils) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
        }
        return ((SongMenuKt$SongMenu$2$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bc A[Catch: Exception -> 0x01d5, TRY_ENTER, TryCatch #2 {Exception -> 0x01d5, blocks: (B:11:0x003f, B:71:0x01bc, B:72:0x01c1), top: B:135:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01fa  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException {
        Song song;
        Object objFirst;
        Song song2;
        PlayerConnection playerConnection;
        ExoPlayerImpl playerOrNull;
        int mediaItemCount;
        int i;
        Object objIsLoggedIn;
        Object objM1522withRetryBWLJW6A;
        int i2;
        Object obj2;
        Object obj3;
        List list;
        Integer intOrNull;
        boolean z;
        Set setIdsRemovedRemotely;
        Object obj4;
        Set set;
        Object objLikedSongIds;
        List list2;
        Set set2;
        MusicDatabase musicDatabase;
        SyncUtils$executeSyncLikedSongs$2$2$1$1 syncUtils$executeSyncLikedSongs$2$2$1$1;
        SyncUtils syncUtils;
        boolean z2;
        List list3;
        Set set3;
        byte b = this.$r8$classId;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = 1;
        Object obj5 = this.$showEditDialog$delegate;
        Unit unit = Unit.INSTANCE;
        byte b2 = 0;
        Continuation continuation = null;
        switch (b) {
            case 0:
                Song song3 = (Song) this.$song;
                MusicDatabase musicDatabase2 = (MusicDatabase) this.$database;
                byte b3 = this.label;
                if (b3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    InnerTube$feedback$2 innerTube$feedback$2 = new InnerTube$feedback$2(song3, (String) this.$newTitle, this.$artistsChanged, this.$newArtistNames, (Continuation) null);
                    song = song3;
                    this.label = (byte) 1;
                    if (musicDatabase2.withTransaction(innerTube$feedback$2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        objFirst = obj;
                        song2 = (Song) objFirst;
                        if (song2 != null && (playerOrNull = (playerConnection = (PlayerConnection) this.$playerConnection).getPlayerOrNull()) != null) {
                            MediaMetadata mediaMetadata = HexFormatKt.toMediaMetadata(song2);
                            mediaItemCount = playerOrNull.getMediaItemCount();
                            for (i = 0; i < mediaItemCount; i++) {
                                MediaItem mediaItemAt = playerOrNull.getMediaItemAt(i);
                                mediaItemAt.getClass();
                                if (Intrinsics.areEqual(mediaItemAt.mediaId, song2.song.id)) {
                                    MediaMetadata mediaMetadataWithResolvedArtistNameAliases = UuidKt.withResolvedArtistNameAliases(mediaMetadata);
                                    String strJoinToString$default = CollectionsKt.joinToString$default(mediaMetadataWithResolvedArtistNameAliases.artists, null, null, null, new DatabaseDao_Impl$$ExternalSyntheticLambda7((byte) 12), 31);
                                    MediaItem.Builder builderBuildUpon = mediaItemAt.buildUpon();
                                    builderBuildUpon.tag = mediaMetadataWithResolvedArtistNameAliases;
                                    MediaMetadata.Builder builderBuildUpon2 = mediaItemAt.mediaMetadata.buildUpon();
                                    String str = mediaMetadataWithResolvedArtistNameAliases.title;
                                    builderBuildUpon2.title = str;
                                    builderBuildUpon2.displayTitle = str;
                                    builderBuildUpon2.subtitle = strJoinToString$default;
                                    builderBuildUpon2.artist = strJoinToString$default;
                                    String str2 = mediaMetadataWithResolvedArtistNameAliases.thumbnailUrl;
                                    builderBuildUpon2.artworkUri = str2 != null ? Uri.parse(str2) : null;
                                    MediaMetadata.Album album = mediaMetadataWithResolvedArtistNameAliases.album;
                                    builderBuildUpon2.albumTitle = album != null ? album.title : null;
                                    MediaMetadata.Artist artist = (MediaMetadata.Artist) CollectionsKt.firstOrNull(mediaMetadataWithResolvedArtistNameAliases.artists);
                                    builderBuildUpon2.albumArtist = artist != null ? artist.name : null;
                                    Bundle bundle = new Bundle();
                                    if (str2 != null) {
                                        bundle.putString("artwork_uri", str2);
                                    }
                                    if (mediaMetadataWithResolvedArtistNameAliases.explicit) {
                                        bundle.putLong("android.media.IS_EXPLICIT", 1L);
                                    }
                                    builderBuildUpon2.extras = bundle;
                                    builderBuildUpon.mediaMetadata = new androidx.media3.common.MediaMetadata(builderBuildUpon2);
                                    playerOrNull.replaceMediaItem(i, builderBuildUpon.build());
                                }
                            }
                            playerConnection.mediaMetadata.setValue(IntMath.getCurrentMetadata(playerOrNull));
                        }
                        ((MutableState) obj5).setValue(Boolean.FALSE);
                        ((Function0) this.$onDismiss).invoke();
                        return unit;
                    }
                    ResultKt.throwOnFailure(obj);
                    song = song3;
                }
                Flow flowSong = musicDatabase2.$$delegate_0.song(song.song.id);
                this.label = (byte) 2;
                objFirst = StateFlowKt.first(flowSong, this);
                if (objFirst == coroutineSingletons) {
                    return coroutineSingletons;
                }
                song2 = (Song) objFirst;
                if (song2 != null) {
                    com.metrolist.music.models.MediaMetadata mediaMetadata2 = HexFormatKt.toMediaMetadata(song2);
                    mediaItemCount = playerOrNull.getMediaItemCount();
                    while (i < mediaItemCount) {
                    }
                    playerConnection.mediaMetadata.setValue(IntMath.getCurrentMetadata(playerOrNull));
                }
                ((MutableState) obj5).setValue(Boolean.FALSE);
                ((Function0) this.$onDismiss).invoke();
                return unit;
            default:
                SyncUtils syncUtils2 = (SyncUtils) obj5;
                byte b4 = this.label;
                if (b4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = (byte) 1;
                    int i4 = SyncUtils.$r8$clinit;
                    objIsLoggedIn = syncUtils2.isLoggedIn(this);
                    if (objIsLoggedIn == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (b4 == 1) {
                    ResultKt.throwOnFailure(obj);
                    objIsLoggedIn = obj;
                } else {
                    if (b4 != 2) {
                        if (b4 != 3) {
                            if (b4 != 4) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z2 = this.$artistsChanged;
                            set = (Set) this.$newTitle;
                            set3 = (Set) this.$onDismiss;
                            list3 = this.$newArtistNames;
                            obj2 = this.$playerConnection;
                            syncUtils = (SyncUtils) this.$song;
                            obj3 = this.$database;
                            try {
                                ResultKt.throwOnFailure(obj);
                                if (z2) {
                                    int i5 = SyncUtils.$r8$clinit;
                                    syncUtils.writeSyncSnapshot("sync_snapshot_liked_songs", set);
                                }
                                ConnectionPool connectionPool = Timber.Forest;
                                list3.size();
                                set3.size();
                                connectionPool.getClass();
                                ConnectionPool.d(new Object[0]);
                                i2 = 0;
                            } catch (Exception unused) {
                                i2 = 0;
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[0]);
                                objM1522withRetryBWLJW6A = obj3;
                                if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                                }
                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                                }
                                return unit;
                            }
                            objM1522withRetryBWLJW6A = obj3;
                            if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[i2]);
                            }
                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[i2]);
                            }
                            return unit;
                        }
                        boolean z3 = this.$artistsChanged;
                        set = (Set) this.$onDismiss;
                        List list4 = this.$newArtistNames;
                        obj2 = this.$playerConnection;
                        SyncUtils syncUtils3 = (SyncUtils) this.$song;
                        obj4 = this.$database;
                        try {
                            ResultKt.throwOnFailure(obj);
                            z = z3;
                            syncUtils2 = syncUtils3;
                            list = list4;
                            objLikedSongIds = obj;
                            int i6 = SyncUtils.$r8$clinit;
                            setIdsRemovedRemotely = UtilsKt.idsRemovedRemotely((Collection) objLikedSongIds, syncUtils2.readSyncSnapshot("sync_snapshot_liked_songs"), set);
                            list2 = list;
                            set2 = setIdsRemovedRemotely;
                            int i7 = SyncUtils.$r8$clinit;
                            Set setFindSongIdsWithoutArtists = syncUtils2.findSongIdsWithoutArtists(set);
                            LocalDateTime localDateTimeNow = LocalDateTime.now();
                            musicDatabase = syncUtils2.database;
                            syncUtils$executeSyncLikedSongs$2$2$1$1 = new SyncUtils$executeSyncLikedSongs$2$2$1$1(set2, list2, localDateTimeNow, setFindSongIdsWithoutArtists, null);
                            this.$database = obj4;
                            this.$song = syncUtils2;
                            this.$playerConnection = obj2;
                            this.$newArtistNames = list2;
                            this.$onDismiss = set2;
                            this.$newTitle = set;
                            this.$artistsChanged = z;
                            this.label = (byte) 4;
                        } catch (Exception unused2) {
                            obj3 = obj4;
                            i2 = 0;
                            Timber.Forest.getClass();
                            ConnectionPool.e$1(new Object[0]);
                            objM1522withRetryBWLJW6A = obj3;
                            if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                            }
                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                            }
                            return unit;
                        }
                        if (musicDatabase.withTransaction(syncUtils$executeSyncLikedSongs$2$2$1$1, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        syncUtils = syncUtils2;
                        z2 = z;
                        obj3 = obj4;
                        list3 = list2;
                        set3 = set2;
                        if (z2) {
                        }
                        ConnectionPool connectionPool2 = Timber.Forest;
                        list3.size();
                        set3.size();
                        connectionPool2.getClass();
                        ConnectionPool.d(new Object[0]);
                        i2 = 0;
                        objM1522withRetryBWLJW6A = obj3;
                        if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                        }
                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                        }
                        return unit;
                    }
                    ResultKt.throwOnFailure(obj);
                    objM1522withRetryBWLJW6A = ((Result) obj).value;
                    if (!(objM1522withRetryBWLJW6A instanceof Result.Failure)) {
                        i2 = 0;
                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                        }
                        return unit;
                    }
                    obj2 = ((Result) objM1522withRetryBWLJW6A).value;
                    if (obj2 instanceof Result.Failure) {
                        i2 = 0;
                        if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                        }
                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                        }
                        return unit;
                    }
                    PlaylistPage playlistPage = (PlaylistPage) obj2;
                    try {
                        list = playlistPage.songs;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((SongItem) it.next()).id);
                        }
                        Set set4 = CollectionsKt.toSet(arrayList);
                        String str3 = playlistPage.playlist.songCountText;
                        if (str3 != null) {
                            StringBuilder sb = new StringBuilder();
                            int length = str3.length();
                            for (int i8 = 0; i8 < length; i8++) {
                                char cCharAt = str3.charAt(i8);
                                if (Character.isDigit(cCharAt)) {
                                    sb.append(cCharAt);
                                }
                            }
                            intOrNull = StringsKt__StringsJVMKt.toIntOrNull(10, sb.toString());
                        } else {
                            intOrNull = null;
                        }
                        z = intOrNull == null || list.size() >= intOrNull.intValue();
                        if (z) {
                            MusicDatabase musicDatabase3 = syncUtils2.database;
                            this.$database = objM1522withRetryBWLJW6A;
                            this.$song = syncUtils2;
                            this.$playerConnection = obj2;
                            this.$newArtistNames = list;
                            this.$onDismiss = set4;
                            this.$artistsChanged = z;
                            this.label = (byte) 3;
                            objLikedSongIds = musicDatabase3.$$delegate_0.likedSongIds(this);
                            if (objLikedSongIds == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            obj4 = objM1522withRetryBWLJW6A;
                            set = set4;
                            int i62 = SyncUtils.$r8$clinit;
                            setIdsRemovedRemotely = UtilsKt.idsRemovedRemotely((Collection) objLikedSongIds, syncUtils2.readSyncSnapshot("sync_snapshot_liked_songs"), set);
                            list2 = list;
                            set2 = setIdsRemovedRemotely;
                            int i72 = SyncUtils.$r8$clinit;
                            Set setFindSongIdsWithoutArtists2 = syncUtils2.findSongIdsWithoutArtists(set);
                            LocalDateTime localDateTimeNow2 = LocalDateTime.now();
                            musicDatabase = syncUtils2.database;
                            syncUtils$executeSyncLikedSongs$2$2$1$1 = new SyncUtils$executeSyncLikedSongs$2$2$1$1(set2, list2, localDateTimeNow2, setFindSongIdsWithoutArtists2, null);
                            this.$database = obj4;
                            this.$song = syncUtils2;
                            this.$playerConnection = obj2;
                            this.$newArtistNames = list2;
                            this.$onDismiss = set2;
                            this.$newTitle = set;
                            this.$artistsChanged = z;
                            this.label = (byte) 4;
                            if (musicDatabase.withTransaction(syncUtils$executeSyncLikedSongs$2$2$1$1, this) == coroutineSingletons) {
                            }
                        } else {
                            ConnectionPool connectionPool3 = Timber.Forest;
                            list.size();
                            connectionPool3.getClass();
                            ConnectionPool.w(new Object[0]);
                            setIdsRemovedRemotely = EmptySet.INSTANCE;
                            obj4 = objM1522withRetryBWLJW6A;
                            set = set4;
                            list2 = list;
                            set2 = setIdsRemovedRemotely;
                            int i722 = SyncUtils.$r8$clinit;
                            Set setFindSongIdsWithoutArtists22 = syncUtils2.findSongIdsWithoutArtists(set);
                            LocalDateTime localDateTimeNow22 = LocalDateTime.now();
                            musicDatabase = syncUtils2.database;
                            syncUtils$executeSyncLikedSongs$2$2$1$1 = new SyncUtils$executeSyncLikedSongs$2$2$1$1(set2, list2, localDateTimeNow22, setFindSongIdsWithoutArtists22, null);
                            this.$database = obj4;
                            this.$song = syncUtils2;
                            this.$playerConnection = obj2;
                            this.$newArtistNames = list2;
                            this.$onDismiss = set2;
                            this.$newTitle = set;
                            this.$artistsChanged = z;
                            this.label = (byte) 4;
                            if (musicDatabase.withTransaction(syncUtils$executeSyncLikedSongs$2$2$1$1, this) == coroutineSingletons) {
                            }
                        }
                    } catch (Exception unused3) {
                        obj3 = objM1522withRetryBWLJW6A;
                        i2 = 0;
                        Timber.Forest.getClass();
                        ConnectionPool.e$1(new Object[0]);
                        objM1522withRetryBWLJW6A = obj3;
                        if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                        }
                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                        }
                        return unit;
                    }
                }
                if (!((Boolean) objIsLoggedIn).booleanValue()) {
                    Timber.Forest.getClass();
                    ConnectionPool.w(new Object[0]);
                    return unit;
                }
                SyncUtils$executeSyncLikedSongs$2$1 syncUtils$executeSyncLikedSongs$2$1 = new SyncUtils$executeSyncLikedSongs$2$1(i3, continuation, b2);
                this.label = (byte) 2;
                int i9 = SyncUtils.$r8$clinit;
                objM1522withRetryBWLJW6A = syncUtils2.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncLikedSongs$2$1, this);
                if (objM1522withRetryBWLJW6A == coroutineSingletons) {
                    return coroutineSingletons;
                }
                if (!(objM1522withRetryBWLJW6A instanceof Result.Failure)) {
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SongMenuKt$SongMenu$2$1$1(SyncUtils syncUtils, Continuation continuation) {
        super(2, continuation);
        this.$showEditDialog$delegate = syncUtils;
    }
}
