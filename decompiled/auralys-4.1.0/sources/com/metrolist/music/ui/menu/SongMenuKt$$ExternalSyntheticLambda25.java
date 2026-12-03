package com.metrolist.music.ui.menu;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.datastore.core.DataStoreImpl$writeData$2;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.navigation.NavHostController;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.models.EpisodeItem;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.PodcastItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda21;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.PlaylistSong;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.db.entities.SpeedDialItem;
import com.metrolist.music.lyrics.LyricsUtils$$ExternalSyntheticLambda0;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.playback.queues.ListQueue;
import com.metrolist.music.playback.queues.Queue;
import com.metrolist.music.playback.queues.YouTubeQueue;
import com.metrolist.music.ui.screens.HomeScreenKt$HomeScreen$10$1$2$1$1;
import com.metrolist.music.ui.screens.StatsScreenKt$$ExternalSyntheticLambda7;
import com.metrolist.music.utils.SyncOperation;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.viewmodels.HomeViewModel;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.AbstractPlatformRandom;
import kotlin.random.Random;
import kotlin.text.HexFormatKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class SongMenuKt$$ExternalSyntheticLambda25 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ boolean f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ Object f$4;
    public final /* synthetic */ Object f$5;

    public /* synthetic */ SongMenuKt$$ExternalSyntheticLambda25(Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MusicDatabase musicDatabase, boolean z) {
        this.$r8$classId = (byte) 6;
        this.f$0 = z;
        this.f$2 = musicDatabase;
        this.f$1 = mutableState;
        this.f$3 = mutableState2;
        this.f$4 = mutableState3;
        this.f$5 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0096  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        SongEntity songEntity;
        String str;
        String str2;
        Object next;
        Queue listQueue;
        boolean z;
        byte b = this.$r8$classId;
        boolean z2 = this.f$0;
        Unit unit = Unit.INSTANCE;
        Object obj = this.f$5;
        Object obj2 = this.f$4;
        Object obj3 = this.f$3;
        Object obj4 = this.f$1;
        Object obj5 = this.f$2;
        switch (b) {
            case 0:
                Song song = (Song) obj4;
                MusicDatabase musicDatabase = (MusicDatabase) obj5;
                CoroutineScope coroutineScope = (CoroutineScope) obj3;
                SyncUtils syncUtils = (SyncUtils) obj2;
                Context context = (Context) obj;
                SongEntity songEntity2 = song.song;
                if (!z2) {
                    SongEntity songEntity3 = songEntity2.toggleLike(true);
                    musicDatabase.query(new SongMenuKt$$ExternalSyntheticLambda60(songEntity3, (byte) 0));
                    syncUtils.getClass();
                    syncUtils.enqueue(new SyncOperation.LikeSong(songEntity3));
                    break;
                } else {
                    boolean z3 = songEntity2.inLibrary != null;
                    musicDatabase.query(new SongMenuKt$$ExternalSyntheticLambda59(song, z3, (byte) 0));
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    AwaitKt.launch$default(coroutineScope, DefaultIoScheduler.INSTANCE, null, new DataStoreImpl$writeData$2(z3, musicDatabase, song, context, (Continuation) null, (byte) 3), 2);
                    break;
                }
            case 1:
                Function0 function0 = (Function0) obj4;
                List list = (List) obj5;
                Function1 function1 = (Function1) obj3;
                Function1 function12 = (Function1) obj2;
                MutableState mutableState = (MutableState) obj;
                if (z2) {
                    function0.invoke();
                }
                if (list != null && function1 != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((TextFieldValue) ((Pair) it.next()).second).annotatedString.text);
                    }
                    function1.invoke(arrayList);
                    break;
                } else {
                    function12.invoke(((TextFieldValue) mutableState.getValue()).annotatedString.text);
                    break;
                }
            case 2:
                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                AwaitKt.launch$default((CoroutineScope) obj3, DefaultIoScheduler.INSTANCE, null, new SongMenuKt$SongMenu$14$1$3$1$6$1$1(this.f$0, (MusicDatabase) obj5, (Song) obj4, (SyncUtils) obj2, null), 2);
                ((Function0) obj).invoke();
                break;
            case 3:
                MusicDatabase musicDatabase2 = (MusicDatabase) obj5;
                CoroutineScope coroutineScope2 = (CoroutineScope) obj3;
                State state = (State) obj4;
                SongItem songItem = (SongItem) obj;
                SyncUtils syncUtils2 = (SyncUtils) obj2;
                if (!z2) {
                    musicDatabase2.transaction(new MainActivity$$ExternalSyntheticLambda21((Object) state, (Object) songItem, (Object) syncUtils2, (byte) 18));
                    break;
                } else {
                    Song song2 = (Song) state.getValue();
                    boolean z4 = ((song2 == null || (songEntity = song2.song) == null) ? null : songEntity.inLibrary) != null;
                    boolean z5 = !z4;
                    musicDatabase2.query(new LyricsUtils$$ExternalSyntheticLambda0(song2, z5, songItem, (byte) 9));
                    DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                    AwaitKt.launch$default(coroutineScope2, DefaultIoScheduler.INSTANCE, null, new HomeViewModel.C02082(z4, songItem, musicDatabase2, syncUtils2, z5, (Continuation) null), 2);
                    break;
                }
            case 4:
                YTItem yTItem = (YTItem) obj4;
                PlayerConnection playerConnection = (PlayerConnection) obj5;
                NavHostController navHostController = (NavHostController) obj3;
                MutableState mutableState2 = (MutableState) obj2;
                State state2 = (State) obj;
                if (!(yTItem instanceof SongItem)) {
                    if (!(yTItem instanceof AlbumItem)) {
                        if (!(yTItem instanceof ArtistItem)) {
                            if (!(yTItem instanceof PlaylistItem)) {
                                if (!(yTItem instanceof PodcastItem)) {
                                    if (!(yTItem instanceof EpisodeItem)) {
                                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                                        break;
                                    } else if (!z2) {
                                        EpisodeItem episodeItem = (EpisodeItem) yTItem;
                                        playerConnection.playQueue(new ListQueue(episodeItem.title, CollectionsKt__IterablesKt.listOf(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(episodeItem))), 0, 0L, 12, null));
                                    }
                                } else {
                                    str = ((PodcastItem) yTItem).id;
                                    str2 = "online_podcast/";
                                }
                            } else {
                                Iterator it2 = ((List) state2.getValue()).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        if (Intrinsics.areEqual(((SpeedDialItem) next).id, ((PlaylistItem) yTItem).id)) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                SpeedDialItem speedDialItem = (SpeedDialItem) next;
                                if (Intrinsics.areEqual(speedDialItem != null ? speedDialItem.type : null, "LOCAL_PLAYLIST")) {
                                    str = ((PlaylistItem) yTItem).id;
                                    str2 = "local_playlist/";
                                } else {
                                    str = ((PlaylistItem) yTItem).id;
                                    str2 = "online_playlist/";
                                }
                            }
                        } else {
                            str = ((ArtistItem) yTItem).id;
                            str2 = "artist/";
                        }
                    } else {
                        str = ((AlbumItem) yTItem).id;
                        str2 = "album/";
                    }
                    Format$$ExternalSyntheticOutline0.m(str2, str, navHostController);
                } else if (!z2) {
                    if (((Boolean) mutableState2.getValue()).booleanValue()) {
                        SongItem songItem2 = (SongItem) yTItem;
                        WatchEndpoint watchEndpoint = songItem2.endpoint;
                        if (watchEndpoint == null) {
                            watchEndpoint = new WatchEndpoint(62, songItem2.id, null, null);
                        }
                        listQueue = new YouTubeQueue(watchEndpoint, HexFormatKt.toMediaMetadata(songItem2));
                    } else {
                        SongItem songItem3 = (SongItem) yTItem;
                        listQueue = new ListQueue(songItem3.title, CollectionsKt__IterablesKt.listOf(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(songItem3))), 0, 0L, 12, null);
                    }
                    playerConnection.playQueue(listQueue);
                }
                break;
            case 5:
                CoroutineScope coroutineScope3 = (CoroutineScope) obj3;
                State state3 = (State) obj4;
                State state4 = (State) obj2;
                PlayerConnection playerConnection2 = (PlayerConnection) obj;
                MusicDatabase musicDatabase3 = (MusicDatabase) obj5;
                if (!z2) {
                    if (((List) state3.getValue()).isEmpty() || ((List) state4.getValue()).isEmpty()) {
                        z = !((List) state3.getValue()).isEmpty();
                    } else {
                        AbstractPlatformRandom abstractPlatformRandom = Random.defaultRandom;
                        if (Random.defaultRandom.getImpl().nextFloat() < 0.5d) {
                        }
                    }
                    DefaultScheduler defaultScheduler4 = Dispatchers.Default;
                    AwaitKt.launch$default(coroutineScope3, MainDispatcherLoader.dispatcher, null, new HomeScreenKt$HomeScreen$10$1$2$1$1(z, playerConnection2, state3, musicDatabase3, state4, null), 2);
                    break;
                }
                break;
            default:
                MusicDatabase musicDatabase4 = (MusicDatabase) obj5;
                MutableState mutableState3 = (MutableState) obj3;
                MutableState mutableState4 = (MutableState) obj2;
                Context context2 = (Context) obj;
                ((MutableState) obj4).setValue(Boolean.FALSE);
                if (!z2) {
                    musicDatabase4.transaction(new StatsScreenKt$$ExternalSyntheticLambda7(mutableState3, (byte) 10));
                }
                Iterator it3 = ((List) mutableState4.getValue()).iterator();
                while (it3.hasNext()) {
                    DownloadService.sendRemoveDownload(context2, ((PlaylistSong) it3.next()).song.song.id);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ SongMenuKt$$ExternalSyntheticLambda25(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.$r8$classId = b;
        this.f$0 = z;
        this.f$1 = obj;
        this.f$2 = obj2;
        this.f$3 = obj3;
        this.f$4 = obj4;
        this.f$5 = obj5;
    }

    public /* synthetic */ SongMenuKt$$ExternalSyntheticLambda25(YTItem yTItem, boolean z, PlayerConnection playerConnection, NavHostController navHostController, MutableState mutableState, State state) {
        this.$r8$classId = (byte) 4;
        this.f$1 = yTItem;
        this.f$0 = z;
        this.f$2 = playerConnection;
        this.f$3 = navHostController;
        this.f$4 = mutableState;
        this.f$5 = state;
    }

    public /* synthetic */ SongMenuKt$$ExternalSyntheticLambda25(CoroutineScope coroutineScope, Function0 function0, boolean z, MusicDatabase musicDatabase, Song song, SyncUtils syncUtils) {
        this.$r8$classId = (byte) 2;
        this.f$3 = coroutineScope;
        this.f$5 = function0;
        this.f$0 = z;
        this.f$2 = musicDatabase;
        this.f$1 = song;
        this.f$4 = syncUtils;
    }

    public /* synthetic */ SongMenuKt$$ExternalSyntheticLambda25(boolean z, MusicDatabase musicDatabase, CoroutineScope coroutineScope, State state, SongItem songItem, SyncUtils syncUtils) {
        this.$r8$classId = (byte) 3;
        this.f$0 = z;
        this.f$2 = musicDatabase;
        this.f$3 = coroutineScope;
        this.f$1 = state;
        this.f$5 = songItem;
        this.f$4 = syncUtils;
    }

    public /* synthetic */ SongMenuKt$$ExternalSyntheticLambda25(boolean z, CoroutineScope coroutineScope, State state, State state2, PlayerConnection playerConnection, MusicDatabase musicDatabase) {
        this.$r8$classId = (byte) 5;
        this.f$0 = z;
        this.f$3 = coroutineScope;
        this.f$1 = state;
        this.f$4 = state2;
        this.f$5 = playerConnection;
        this.f$2 = musicDatabase;
    }
}
