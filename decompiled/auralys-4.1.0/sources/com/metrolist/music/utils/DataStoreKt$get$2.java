package com.metrolist.music.utils;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.foundation.lazy.LazyListKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntSize;
import androidx.core.app.NotificationManagerCompat;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import coil3.ImageLoader$Builder;
import coil3.disk.DiskLruCache;
import coil3.disk.RealDiskCache;
import coil3.size.SizeKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.AccountInfo;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.models.MediaInfo;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.pages.ArtistPage;
import com.metrolist.innertube.pages.PlaylistContinuationPage;
import com.metrolist.innertubex.InnerTube;
import com.metrolist.innertubex.extraction.InnerTubeExtractor;
import com.metrolist.music.App;
import com.metrolist.music.DaggerApp_HiltComponents_SingletonC$SingletonCImpl;
import com.metrolist.music.MainActivity;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Album;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.AlbumWithSongs;
import com.metrolist.music.db.entities.Artist;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.ArtistPageCacheKt;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.di.LyricsHelperEntryPoint;
import com.metrolist.music.discord.DiscordRpcManager;
import com.metrolist.music.discord.DiscordUser;
import com.metrolist.music.eq.data.EQProfileRepository;
import com.metrolist.music.eq.data.ParametricEQ;
import com.metrolist.music.eq.data.SavedEQProfile;
import com.metrolist.music.lyrics.LyricsWithProvider;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.playback.MusicService;
import com.metrolist.music.playback.MusicService$onCreate$19$$ExternalSyntheticLambda0;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.playback.queues.ListQueue;
import com.metrolist.music.playback.queues.LocalAlbumRadio;
import com.metrolist.music.recognition.RecognitionForegroundService;
import com.metrolist.music.ui.component.SquigglySliderKt$SquigglySlider$1$1$1;
import com.metrolist.music.ui.menu.AlbumMenuKt$AlbumMenu$1$1$1;
import com.metrolist.music.ui.menu.AlbumMenuKt$AlbumMenu$11$1$5$4$1$1;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda4;
import com.metrolist.music.ui.menu.SongMenuKt$SongMenu$podcastEntity$2$1$1;
import com.metrolist.music.ui.player.MediaItemsData;
import com.metrolist.music.ui.player.QueueKt$Queue$5$1$1;
import com.metrolist.music.ui.screens.AuthData;
import com.metrolist.music.ui.screens.HomeScreenKt$CommunityPlaylistCard$1$3$5$1$1$1;
import com.metrolist.music.ui.screens.Screens;
import com.metrolist.music.ui.screens.settings.AlarmSettingsKt;
import com.metrolist.music.utils.InnerTubeXPlayer;
import com.metrolist.music.utils.SyncUtils$createPlaylist$1;
import com.metrolist.music.viewmodels.ArtistViewModel;
import com.metrolist.music.viewmodels.HomeViewModel;
import com.metrolist.music.viewmodels.OnlinePlaylistViewModel;
import com.metrolist.shazamkit.models.RecognitionResult;
import com.yalantis.ucrop.R;
import dagger.hilt.EntryPoints;
import java.io.File;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.CharsKt;
import kotlin.text.HexFormatKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.RegexKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1;
import kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.ByteString;
import okio.Path;
import sh.calvin.reorderable.ReorderableCollectionItemScopeImpl;
import sh.calvin.reorderable.ReorderableLazyListState;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DataStoreKt$get$2 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object $defaultValue;
    public final /* synthetic */ Object $key;
    public final /* synthetic */ byte $r8$classId;
    public Object $this_get;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DataStoreKt$get$2(Object obj, boolean z, MutableState mutableState, MutableState mutableState2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$this_get = obj;
        this.label = z;
        this.$key = mutableState;
        this.$defaultValue = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$key;
        switch (b) {
            case 0:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 0);
            case 1:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 1);
            case 2:
                return new DataStoreKt$get$2((List) this.$this_get, this.label, (MutableState) obj2, (MutableState) this.$defaultValue, continuation, (byte) 2);
            case 3:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 3);
            case 4:
                DataStoreKt$get$2 dataStoreKt$get$2 = new DataStoreKt$get$2((MusicService) this.$this_get, (ListQueue) obj2, continuation, (byte) 4);
                dataStoreKt$get$2.$defaultValue = obj;
                return dataStoreKt$get$2;
            case 5:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 5);
            case 6:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 6);
            case 7:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 7);
            case 8:
                return new DataStoreKt$get$2((CoroutineScope) this.$this_get, this.label, (MutableState) obj2, (ParcelableSnapshotMutableFloatState) this.$defaultValue, continuation, (byte) 8);
            case 9:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 9);
            case 10:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 10);
            case 11:
                DataStoreKt$get$2 dataStoreKt$get$22 = new DataStoreKt$get$2((Song) this.$this_get, (MusicDatabase) obj2, continuation, (byte) 11);
                dataStoreKt$get$22.$defaultValue = obj;
                return dataStoreKt$get$22;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 12);
            case 13:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 13);
            case 14:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 14);
            case 15:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 15);
            case 16:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 16);
            case 17:
                return new DataStoreKt$get$2((byte) 17, obj2, this.$defaultValue, continuation, false);
            case 18:
                return new DataStoreKt$get$2((byte) 18, obj2, this.$defaultValue, continuation, false);
            case 19:
                DataStoreKt$get$2 dataStoreKt$get$23 = new DataStoreKt$get$2((RealDiskCache) this.$this_get, (ParcelableSnapshotMutableLongState) obj2, continuation, (byte) 19);
                dataStoreKt$get$23.$defaultValue = obj;
                return dataStoreKt$get$23;
            case 20:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 20);
            case 21:
                return new DataStoreKt$get$2((byte) 21, obj2, this.$defaultValue, continuation, false);
            case 22:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 22);
            case 23:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 23);
            case 24:
                return new DataStoreKt$get$2((byte) 24, obj2, this.$defaultValue, continuation, false);
            case 25:
                DataStoreKt$get$2 dataStoreKt$get$24 = new DataStoreKt$get$2((OnlinePlaylistViewModel) obj2, continuation);
                dataStoreKt$get$24.$defaultValue = obj;
                return dataStoreKt$get$24;
            case 26:
                DataStoreKt$get$2 dataStoreKt$get$25 = new DataStoreKt$get$2((FlowCollector) this.$this_get, (ChannelFlow) obj2, continuation, (byte) 26);
                dataStoreKt$get$25.$defaultValue = obj;
                return dataStoreKt$get$25;
            case 27:
                DataStoreKt$get$2 dataStoreKt$get$26 = new DataStoreKt$get$2((FlowKt__DelayKt$debounceInternal$1) this.$this_get, (FlowCollector) obj2, continuation, (byte) 27);
                dataStoreKt$get$26.$defaultValue = obj;
                return dataStoreKt$get$26;
            default:
                return new DataStoreKt$get$2(this.$this_get, obj2, this.$defaultValue, continuation, (byte) 28);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case 2:
                ((DataStoreKt$get$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                break;
            case 8:
                ((DataStoreKt$get$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                break;
        }
        return ((DataStoreKt$get$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0373 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0177  */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r8v82 */
    /* JADX WARN: Type inference failed for: r8v86 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:157:0x0362 -> B:159:0x0366). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0143 -> B:53:0x0147). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objFirst;
        NavDestination navDestination;
        Object objWithTimeoutOrNull;
        Bitmap bitmap;
        Object objWithContext;
        Object obj2;
        SongItem songItem;
        Object lyrics;
        Integer intOrNull;
        Object objAlarmSettingsSection$loadAlarms;
        MutableState mutableState;
        LinkedHashSet<String> linkedHashSet;
        Object objFirst2;
        LinkedHashSet linkedHashSet2;
        List<Song> list;
        File file;
        File[] fileArrListFiles;
        String str;
        long j;
        DiscordUser discordUserFetchCurrentUser;
        Object objM1008getMediaInfogIAlus;
        MutableState mutableState2;
        Object objFirstOrNull;
        String str2;
        Ref$ObjectRef ref$ObjectRefM5m;
        DataStoreKt$get$2 dataStoreKt$get$2 = this;
        byte b = 5;
        byte b2 = 10;
        int i = 2;
        byte b3 = 3;
        boolean z = false;
        z = false;
        z = false;
        byte b4 = 1;
        Object obj3 = 0;
        Bitmap bitmap2 = null;
        obj3 = 0;
        switch (dataStoreKt$get$2.$r8$classId) {
            case 0:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z2 = dataStoreKt$get$2.label;
                if (!z2) {
                    ResultKt.throwOnFailure(obj);
                    Flow data = ((DataStore) dataStoreKt$get$2.$this_get).getData();
                    dataStoreKt$get$2.label = true;
                    objFirst = StateFlowKt.first(data, dataStoreKt$get$2);
                    if (objFirst == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    objFirst = obj;
                }
                Object obj4 = ((MutablePreferences) objFirst).get((Preferences$Key) dataStoreKt$get$2.$key);
                return obj4 == null ? dataStoreKt$get$2.$defaultValue : obj4;
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z3 = dataStoreKt$get$2.label;
                if (z3) {
                    if (z3) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                InnerTube innerTube = ((InnerTubeExtractor) dataStoreKt$get$2.$this_get).innerTube;
                String str3 = (String) dataStoreKt$get$2.$key;
                Map map = (Map) dataStoreKt$get$2.$defaultValue;
                dataStoreKt$get$2.label = true;
                Object objMediaContentLength = innerTube.mediaContentLength(str3, map, dataStoreKt$get$2);
                return objMediaContentLength == coroutineSingletons2 ? coroutineSingletons2 : objMediaContentLength;
            case 2:
                ResultKt.throwOnFailure(obj);
                MutableState mutableState3 = (MutableState) dataStoreKt$get$2.$key;
                int i2 = MainActivity.$r8$clinit;
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) mutableState3.getValue();
                if (navBackStackEntry != null && (navDestination = navBackStackEntry.destination) != null) {
                    obj3 = (String) navDestination.impl.layoutNodes;
                }
                Screens.ListenTogether listenTogether = Screens.ListenTogether.INSTANCE;
                boolean z4 = Intrinsics.areEqual(obj3, "listen_together") || Intrinsics.areEqual(obj3, "listen_together_from_topbar");
                MutableState mutableState4 = (MutableState) dataStoreKt$get$2.$defaultValue;
                if (CollectionsKt.contains((List) dataStoreKt$get$2.$this_get, obj3) && !Intrinsics.areEqual(obj3, "settings") && (!z4 || !dataStoreKt$get$2.label)) {
                    z = true;
                }
                mutableState4.setValue(Boolean.valueOf(z));
                return Unit.INSTANCE;
            case 3:
                String str4 = (String) dataStoreKt$get$2.$this_get;
                Unit unit = Unit.INSTANCE;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z5 = dataStoreKt$get$2.label;
                if (!z5) {
                    ResultKt.throwOnFailure(obj);
                    String str5 = "custom_" + System.currentTimeMillis() + "_" + str4.hashCode();
                    ParametricEQ parametricEQ = (ParametricEQ) dataStoreKt$get$2.$key;
                    SavedEQProfile savedEQProfile = new SavedEQProfile(str5, str4, str4, parametricEQ.bands, parametricEQ.preamp, null, null, 608);
                    EQProfileRepository eQProfileRepository = (EQProfileRepository) dataStoreKt$get$2.$defaultValue;
                    dataStoreKt$get$2.label = true;
                    eQProfileRepository.getClass();
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    Object objWithContext2 = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new DownloadUtil.AnonymousClass2(eQProfileRepository, savedEQProfile, obj3, b2), dataStoreKt$get$2);
                    if (objWithContext2 != coroutineSingletons3) {
                        objWithContext2 = unit;
                    }
                    if (objWithContext2 == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                } else {
                    if (!z5) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
            case 4:
                MusicService musicService = (MusicService) dataStoreKt$get$2.$this_get;
                CoroutineScope coroutineScope = (CoroutineScope) dataStoreKt$get$2.$defaultValue;
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z6 = dataStoreKt$get$2.label;
                if (!z6) {
                    ResultKt.throwOnFailure(obj);
                    StateFlowImpl stateFlowImpl = musicService.playerInitialized;
                    DiscordRpcManager.C01441 c01441 = new DiscordRpcManager.C01441(i, obj3, b3);
                    dataStoreKt$get$2.$defaultValue = coroutineScope;
                    dataStoreKt$get$2.label = true;
                    if (StateFlowKt.first(stateFlowImpl, c01441, dataStoreKt$get$2) == coroutineSingletons4) {
                        return coroutineSingletons4;
                    }
                } else {
                    if (!z6) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (AwaitKt.isActive(coroutineScope)) {
                    musicService.playQueue((ListQueue) dataStoreKt$get$2.$key, false, true);
                }
                return Unit.INSTANCE;
            case 5:
                String str6 = (String) dataStoreKt$get$2.$key;
                MusicService musicService2 = (MusicService) dataStoreKt$get$2.$this_get;
                Set set = musicService2.recoveringSongs;
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z7 = dataStoreKt$get$2.label;
                try {
                    if (!z7) {
                        ResultKt.throwOnFailure(obj);
                        InnerTubeXPlayer.PlaybackData playbackData = (InnerTubeXPlayer.PlaybackData) dataStoreKt$get$2.$defaultValue;
                        dataStoreKt$get$2.label = true;
                        boolean z8 = MusicService.isRunning;
                        if (musicService2.recoverSong(str6, playbackData, dataStoreKt$get$2) == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                    } else {
                        if (!z7) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    set.remove(str6);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    set.remove(str6);
                    throw th;
                }
            case 6:
                RecognitionForegroundService recognitionForegroundService = (RecognitionForegroundService) dataStoreKt$get$2.$key;
                RecognitionResult recognitionResult = (RecognitionResult) dataStoreKt$get$2.$this_get;
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z9 = dataStoreKt$get$2.label;
                if (!z9) {
                    ResultKt.throwOnFailure(obj);
                    String coverArtHqUrl = recognitionResult.getCoverArtHqUrl();
                    if (coverArtHqUrl == null) {
                        coverArtHqUrl = recognitionResult.getCoverArtUrl();
                    }
                    if (coverArtHqUrl != null) {
                        App.C01391 c01391 = new App.C01391(recognitionForegroundService, coverArtHqUrl, obj3, (byte) 24);
                        dataStoreKt$get$2.label = true;
                        objWithTimeoutOrNull = AwaitKt.withTimeoutOrNull(1500L, c01391, dataStoreKt$get$2);
                        if (objWithTimeoutOrNull == coroutineSingletons6) {
                            return coroutineSingletons6;
                        }
                    }
                    bitmap = bitmap2;
                    if (bitmap != null) {
                        String title = recognitionResult.getTitle();
                        String artist = recognitionResult.getArtist();
                        PendingIntent pendingIntent = (PendingIntent) dataStoreKt$get$2.$defaultValue;
                        String string = recognitionForegroundService.getString(R.string.listen_on_metrolist);
                        recognitionForegroundService.getClass();
                        new NotificationManagerCompat(recognitionForegroundService).notify(9100, recognitionForegroundService.buildNotification(title, artist, true, pendingIntent, bitmap, pendingIntent, string));
                    }
                    int i3 = RecognitionForegroundService.$r8$clinit;
                    recognitionForegroundService.keepNotificationOnStop = true;
                    recognitionForegroundService.stopForeground(2);
                    recognitionForegroundService.stopSelf();
                    return Unit.INSTANCE;
                }
                if (!z9) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                objWithTimeoutOrNull = obj;
                bitmap2 = (Bitmap) objWithTimeoutOrNull;
                bitmap = bitmap2;
                if (bitmap != null) {
                }
                int i32 = RecognitionForegroundService.$r8$clinit;
                recognitionForegroundService.keepNotificationOnStop = true;
                recognitionForegroundService.stopForeground(2);
                recognitionForegroundService.stopSelf();
                return Unit.INSTANCE;
            case 7:
                CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z10 = dataStoreKt$get$2.label;
                if (!z10) {
                    ResultKt.throwOnFailure(obj);
                    DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    AlbumMenuKt$AlbumMenu$11$1$5$4$1$1 albumMenuKt$AlbumMenu$11$1$5$4$1$1 = new AlbumMenuKt$AlbumMenu$11$1$5$4$1$1((MusicDatabase) dataStoreKt$get$2.$this_get, (Album) dataStoreKt$get$2.$key, (Continuation) null);
                    dataStoreKt$get$2.label = true;
                    objWithContext = AwaitKt.withContext(defaultIoScheduler, albumMenuKt$AlbumMenu$11$1$5$4$1$1, dataStoreKt$get$2);
                    if (objWithContext == coroutineSingletons7) {
                        return coroutineSingletons7;
                    }
                } else {
                    if (!z10) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                }
                AlbumWithSongs albumWithSongs = (AlbumWithSongs) objWithContext;
                if (albumWithSongs != null) {
                    ((PlayerConnection) dataStoreKt$get$2.$defaultValue).playQueue(new LocalAlbumRadio(albumWithSongs, z ? 1 : 0, i, obj3));
                }
                return Unit.INSTANCE;
            case 8:
                ResultKt.throwOnFailure(obj);
                AwaitKt.launch$default((CoroutineScope) dataStoreKt$get$2.$this_get, null, null, new SquigglySliderKt$SquigglySlider$1$1$1(dataStoreKt$get$2.label, (MutableState) dataStoreKt$get$2.$key, (ParcelableSnapshotMutableFloatState) dataStoreKt$get$2.$defaultValue, null), 3);
                return Unit.INSTANCE;
            case 9:
                CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z11 = dataStoreKt$get$2.label;
                if (!z11) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowAlbumSongs = ((MusicDatabase) dataStoreKt$get$2.$this_get).albumSongs(((Album) dataStoreKt$get$2.$key).album.id);
                    AlbumMenuKt$AlbumMenu$1$1$1 albumMenuKt$AlbumMenu$1$1$1 = new AlbumMenuKt$AlbumMenu$1$1$1((MutableState) dataStoreKt$get$2.$defaultValue, z ? (byte) 1 : (byte) 0);
                    dataStoreKt$get$2.label = true;
                    if (flowAlbumSongs.collect(albumMenuKt$AlbumMenu$1$1$1, dataStoreKt$get$2) == coroutineSingletons8) {
                        return coroutineSingletons8;
                    }
                } else {
                    if (!z11) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            case 10:
                CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z12 = dataStoreKt$get$2.label;
                if (!z12) {
                    ResultKt.throwOnFailure(obj);
                    YouTube youTube = YouTube.INSTANCE;
                    List listListOf = CollectionsKt__IterablesKt.listOf(((MediaMetadata) dataStoreKt$get$2.$this_get).id);
                    dataStoreKt$get$2.label = true;
                    Serializable serializableM989queue0E7RQCE$default = YouTube.m989queue0E7RQCE$default(listListOf, dataStoreKt$get$2);
                    if (serializableM989queue0E7RQCE$default == coroutineSingletons9) {
                        return coroutineSingletons9;
                    }
                    obj2 = serializableM989queue0E7RQCE$default;
                } else {
                    if (!z12) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    obj2 = ((Result) obj).value;
                }
                MusicDatabase musicDatabase = (MusicDatabase) dataStoreKt$get$2.$key;
                MutableState mutableState5 = (MutableState) dataStoreKt$get$2.$defaultValue;
                if (!(obj2 instanceof Result.Failure) && (songItem = (SongItem) CollectionsKt.firstOrNull((List) obj2)) != null && ((Song) mutableState5.getValue()) != null) {
                    musicDatabase.transaction(new SongMenuKt$$ExternalSyntheticLambda4(songItem, mutableState5, b));
                }
                return Unit.INSTANCE;
            case 11:
                ProduceStateScopeImpl produceStateScopeImpl = (ProduceStateScopeImpl) dataStoreKt$get$2.$defaultValue;
                CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z13 = dataStoreKt$get$2.label;
                if (!z13) {
                    ResultKt.throwOnFailure(obj);
                    SongEntity songEntity = ((Song) dataStoreKt$get$2.$this_get).song;
                    String str7 = songEntity.albumId;
                    if (songEntity.isEpisode && str7 != null) {
                        Flow flowPodcast = ((MusicDatabase) dataStoreKt$get$2.$key).$$delegate_0.podcast(str7);
                        SongMenuKt$SongMenu$podcastEntity$2$1$1 songMenuKt$SongMenu$podcastEntity$2$1$1 = new SongMenuKt$SongMenu$podcastEntity$2$1$1(produceStateScopeImpl, (byte) 0);
                        dataStoreKt$get$2.$defaultValue = null;
                        dataStoreKt$get$2.label = true;
                        if (flowPodcast.collect(songMenuKt$SongMenu$podcastEntity$2$1$1, dataStoreKt$get$2) == coroutineSingletons10) {
                            return coroutineSingletons10;
                        }
                    }
                } else {
                    if (!z13) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                MediaMetadata mediaMetadata = (MediaMetadata) dataStoreKt$get$2.$key;
                CoroutineSingletons coroutineSingletons11 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z14 = dataStoreKt$get$2.label;
                try {
                    if (!z14) {
                        ResultKt.throwOnFailure(obj);
                        Context applicationContext = ((Context) dataStoreKt$get$2.$this_get).getApplicationContext();
                        applicationContext.getClass();
                        ImageLoader$Builder imageLoader$BuilderLyricsHelper = ((DaggerApp_HiltComponents_SingletonC$SingletonCImpl) ((LyricsHelperEntryPoint) EntryPoints.get(CharsKt.getApplication(applicationContext.getApplicationContext()), LyricsHelperEntryPoint.class))).lyricsHelper();
                        dataStoreKt$get$2.label = true;
                        lyrics = imageLoader$BuilderLyricsHelper.getLyrics(mediaMetadata, dataStoreKt$get$2);
                        if (lyrics == coroutineSingletons11) {
                            return coroutineSingletons11;
                        }
                    } else {
                        if (!z14) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        lyrics = obj;
                    }
                    ((MusicDatabase) dataStoreKt$get$2.$defaultValue).query(new MusicService$onCreate$19$$ExternalSyntheticLambda0(mediaMetadata, (LyricsWithProvider) lyrics, b4));
                } catch (Exception unused) {
                }
                return Unit.INSTANCE;
            case 13:
                CoroutineSingletons coroutineSingletons12 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z15 = dataStoreKt$get$2.label;
                if (!z15) {
                    ResultKt.throwOnFailure(obj);
                    int i4 = ((MediaItemsData) ((State) dataStoreKt$get$2.$key).getValue()).currentIndex;
                    if (i4 >= 0 && i4 != ((Number) ((State) dataStoreKt$get$2.$defaultValue).getValue()).intValue()) {
                        LazyGridState lazyGridState = (LazyGridState) dataStoreKt$get$2.$this_get;
                        dataStoreKt$get$2.label = true;
                        if (LazyGridState.scrollToItem$default(lazyGridState, i4, dataStoreKt$get$2) == coroutineSingletons12) {
                            return coroutineSingletons12;
                        }
                    }
                } else {
                    if (!z15) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            case 14:
                LazyListState lazyListState = (LazyListState) dataStoreKt$get$2.$this_get;
                CoroutineSingletons coroutineSingletons13 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z16 = dataStoreKt$get$2.label;
                if (!z16) {
                    ResultKt.throwOnFailure(obj);
                    SafeFlow safeFlowSnapshotFlow = Stack.snapshotFlow(new LazyListKt$$ExternalSyntheticLambda0(lazyListState, b3));
                    FlowKt__LimitKt$take$2$1 flowKt__LimitKt$take$2$1 = new FlowKt__LimitKt$take$2$1(lazyListState, (HomeViewModel) dataStoreKt$get$2.$key, (MutableState) dataStoreKt$get$2.$defaultValue, b);
                    dataStoreKt$get$2.label = true;
                    if (safeFlowSnapshotFlow.collect(flowKt__LimitKt$take$2$1, dataStoreKt$get$2) == coroutineSingletons13) {
                        return coroutineSingletons13;
                    }
                } else {
                    if (!z16) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            case 15:
                CoroutineSingletons coroutineSingletons14 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z17 = dataStoreKt$get$2.label;
                if (z17) {
                    if (z17) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Context context = (Context) dataStoreKt$get$2.$this_get;
                SyncUtils$createPlaylist$1.AnonymousClass1 anonymousClass1 = new SyncUtils$createPlaylist$1.AnonymousClass1((AuthData) dataStoreKt$get$2.$key, (AccountInfo) dataStoreKt$get$2.$defaultValue, obj3, (byte) 13);
                dataStoreKt$get$2.label = true;
                Object objSafeDataStoreEdit = UtilsKt.safeDataStoreEdit(context, anonymousClass1, dataStoreKt$get$2);
                return objSafeDataStoreEdit == coroutineSingletons14 ? coroutineSingletons14 : objSafeDataStoreEdit;
            case 16:
                PlaylistItem playlistItem = (PlaylistItem) dataStoreKt$get$2.$this_get;
                CoroutineSingletons coroutineSingletons15 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z18 = dataStoreKt$get$2.label;
                if (!z18) {
                    ResultKt.throwOnFailure(obj);
                    String str8 = playlistItem.title;
                    String str9 = playlistItem.id;
                    String str10 = playlistItem.thumbnail;
                    boolean z19 = playlistItem.isEditable;
                    String str11 = playlistItem.songCountText;
                    Continuation continuation = null;
                    if (str11 != null) {
                        Pattern patternCompile = Pattern.compile("\\d+");
                        patternCompile.getClass();
                        Matcher matcher = patternCompile.matcher(str11);
                        matcher.getClass();
                        MatcherMatchResult matcherMatchResultFindNext = RegexKt.findNext(matcher, 0, str11);
                        intOrNull = matcherMatchResultFindNext != null ? StringsKt__StringsJVMKt.toIntOrNull(10, matcherMatchResultFindNext.getValue()) : null;
                    } else {
                        intOrNull = null;
                    }
                    WatchEndpoint watchEndpoint = playlistItem.playEndpoint;
                    String str12 = watchEndpoint != null ? watchEndpoint.params : null;
                    WatchEndpoint watchEndpoint2 = playlistItem.shuffleEndpoint;
                    String str13 = watchEndpoint2 != null ? watchEndpoint2.params : null;
                    WatchEndpoint watchEndpoint3 = playlistItem.radioEndpoint;
                    PlaylistEntity playlistEntity = new PlaylistEntity(null, str8, str9, null, z19, null, intOrNull, str12, str10, str13, watchEndpoint3 != null ? watchEndpoint3.params : null, 12377).toggleLike();
                    List list2 = (List) dataStoreKt$get$2.$key;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(HexFormatKt.toMediaMetadata((SongItem) it.next()));
                    }
                    MusicDatabase musicDatabase2 = (MusicDatabase) dataStoreKt$get$2.$defaultValue;
                    HomeScreenKt$CommunityPlaylistCard$1$3$5$1$1$1 homeScreenKt$CommunityPlaylistCard$1$3$5$1$1$1 = new HomeScreenKt$CommunityPlaylistCard$1$3$5$1$1$1(playlistEntity, arrayList, musicDatabase2, continuation, (byte) 1);
                    dataStoreKt$get$2.label = true;
                    if (musicDatabase2.withTransaction(homeScreenKt$CommunityPlaylistCard$1$3$5$1$1$1, dataStoreKt$get$2) == coroutineSingletons15) {
                        return coroutineSingletons15;
                    }
                } else {
                    if (!z18) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            case 17:
                CoroutineSingletons coroutineSingletons16 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z20 = dataStoreKt$get$2.label;
                if (!z20) {
                    ResultKt.throwOnFailure(obj);
                    MutableState mutableState6 = (MutableState) dataStoreKt$get$2.$defaultValue;
                    Context context2 = (Context) dataStoreKt$get$2.$key;
                    dataStoreKt$get$2.$this_get = mutableState6;
                    dataStoreKt$get$2.label = true;
                    objAlarmSettingsSection$loadAlarms = AlarmSettingsKt.AlarmSettingsSection$loadAlarms(context2, dataStoreKt$get$2);
                    if (objAlarmSettingsSection$loadAlarms == coroutineSingletons16) {
                        return coroutineSingletons16;
                    }
                    mutableState = mutableState6;
                } else {
                    if (!z20) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutableState = (MutableState) dataStoreKt$get$2.$this_get;
                    ResultKt.throwOnFailure(obj);
                    objAlarmSettingsSection$loadAlarms = obj;
                }
                mutableState.setValue((List) objAlarmSettingsSection$loadAlarms);
                return Unit.INSTANCE;
            case 18:
                RealDiskCache realDiskCache = (RealDiskCache) dataStoreKt$get$2.$defaultValue;
                CoroutineSingletons coroutineSingletons17 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z21 = dataStoreKt$get$2.label;
                if (!z21) {
                    ResultKt.throwOnFailure(obj);
                    linkedHashSet = new LinkedHashSet();
                    try {
                        Flow flowDownloadedSongsByNameAsc = ((MusicDatabase) dataStoreKt$get$2.$key).$$delegate_0.downloadedSongsByNameAsc();
                        dataStoreKt$get$2.$this_get = linkedHashSet;
                        dataStoreKt$get$2.label = true;
                        objFirst2 = StateFlowKt.first(flowDownloadedSongsByNameAsc, dataStoreKt$get$2);
                        if (objFirst2 == coroutineSingletons17) {
                            return coroutineSingletons17;
                        }
                    } catch (Exception unused2) {
                        linkedHashSet2 = linkedHashSet;
                        linkedHashSet = linkedHashSet2;
                        list = EmptyList.INSTANCE;
                        while (r1.hasNext()) {
                        }
                        file = realDiskCache.directory.toFile();
                        if (file.exists()) {
                        }
                        realDiskCache.clear();
                        return Unit.INSTANCE;
                    }
                } else {
                    if (!z21) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    linkedHashSet2 = (LinkedHashSet) dataStoreKt$get$2.$this_get;
                    try {
                        ResultKt.throwOnFailure(obj);
                        linkedHashSet = linkedHashSet2;
                        objFirst2 = obj;
                    } catch (Exception unused3) {
                        linkedHashSet = linkedHashSet2;
                        list = EmptyList.INSTANCE;
                        while (r1.hasNext()) {
                        }
                        file = realDiskCache.directory.toFile();
                        if (file.exists()) {
                            while (i < r2) {
                            }
                        }
                        realDiskCache.clear();
                        return Unit.INSTANCE;
                    }
                }
                list = (List) objFirst2;
                for (Song song : list) {
                    String str14 = song.song.thumbnailUrl;
                    if (str14 != null) {
                        ByteString byteString = ByteString.EMPTY;
                        linkedHashSet.add(Path.Companion.encodeUtf8(str14).digest$okio("SHA-256").hex());
                    }
                    AlbumEntity albumEntity = song.album;
                    if (albumEntity != null && (str = albumEntity.thumbnailUrl) != null) {
                        ByteString byteString2 = ByteString.EMPTY;
                        linkedHashSet.add(Path.Companion.encodeUtf8(str).digest$okio("SHA-256").hex());
                    }
                }
                file = realDiskCache.directory.toFile();
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isFile()) {
                            String name = file2.getName();
                            name.getClass();
                            if (!StringsKt__StringsJVMKt.startsWith(name, "journal", false)) {
                                if (linkedHashSet == null || !linkedHashSet.isEmpty()) {
                                    for (String str15 : linkedHashSet) {
                                        String name2 = file2.getName();
                                        name2.getClass();
                                        if (StringsKt__StringsJVMKt.startsWith(name2, str15, false)) {
                                            break;
                                        }
                                    }
                                    file2.delete();
                                } else {
                                    file2.delete();
                                }
                            }
                        }
                    }
                }
                realDiskCache.clear();
                return Unit.INSTANCE;
            case 19:
                CoroutineScope coroutineScope2 = (CoroutineScope) dataStoreKt$get$2.$defaultValue;
                CoroutineSingletons coroutineSingletons18 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z22 = dataStoreKt$get$2.label;
                if (!z22) {
                    ResultKt.throwOnFailure(obj);
                    if (AwaitKt.isActive(coroutineScope2)) {
                    }
                } else {
                    if (!z22) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = (ParcelableSnapshotMutableLongState) dataStoreKt$get$2.$key;
                    DiskLruCache diskLruCache = ((RealDiskCache) dataStoreKt$get$2.$this_get).cache;
                    synchronized (diskLruCache.lock) {
                        diskLruCache.initialize();
                        j = diskLruCache.size;
                    }
                    parcelableSnapshotMutableLongState.setLongValue(j);
                    if (AwaitKt.isActive(coroutineScope2)) {
                        return Unit.INSTANCE;
                    }
                    dataStoreKt$get$2.$defaultValue = coroutineScope2;
                    dataStoreKt$get$2.label = true;
                    if (AwaitKt.delay(500L, dataStoreKt$get$2) == coroutineSingletons18) {
                        return coroutineSingletons18;
                    }
                    ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2 = (ParcelableSnapshotMutableLongState) dataStoreKt$get$2.$key;
                    DiskLruCache diskLruCache2 = ((RealDiskCache) dataStoreKt$get$2.$this_get).cache;
                    synchronized (diskLruCache2.lock) {
                    }
                }
            case 20:
                CoroutineSingletons coroutineSingletons19 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z23 = dataStoreKt$get$2.label;
                if (!z23) {
                    ResultKt.throwOnFailure(obj);
                    DiscordRpcManager discordRpcManager = DiscordRpcManager.INSTANCE;
                    String accessToken = discordRpcManager.getAccessToken();
                    if (accessToken != null && (discordUserFetchCurrentUser = discordRpcManager.fetchCurrentUser(accessToken)) != null) {
                        DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                        HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                        QueueKt$Queue$5$1$1 queueKt$Queue$5$1$1 = new QueueKt$Queue$5$1$1(discordUserFetchCurrentUser, (MutableState) dataStoreKt$get$2.$this_get, (MutableState) dataStoreKt$get$2.$key, (MutableState) dataStoreKt$get$2.$defaultValue, null, (byte) 9);
                        dataStoreKt$get$2.label = true;
                        if (AwaitKt.withContext(handlerContext, queueKt$Queue$5$1$1, dataStoreKt$get$2) == coroutineSingletons19) {
                            return coroutineSingletons19;
                        }
                    }
                } else {
                    if (!z23) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            case 21:
                CoroutineSingletons coroutineSingletons20 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z24 = dataStoreKt$get$2.label;
                if (!z24) {
                    ResultKt.throwOnFailure(obj);
                    MutableState mutableState7 = (MutableState) dataStoreKt$get$2.$defaultValue;
                    YouTube youTube2 = YouTube.INSTANCE;
                    String str16 = (String) dataStoreKt$get$2.$key;
                    dataStoreKt$get$2.$this_get = mutableState7;
                    dataStoreKt$get$2.label = true;
                    objM1008getMediaInfogIAlus = youTube2.m1008getMediaInfogIAlus(str16, dataStoreKt$get$2);
                    if (objM1008getMediaInfogIAlus == coroutineSingletons20) {
                        return coroutineSingletons20;
                    }
                    mutableState2 = mutableState7;
                } else {
                    if (!z24) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutableState2 = (MutableState) dataStoreKt$get$2.$this_get;
                    ResultKt.throwOnFailure(obj);
                    objM1008getMediaInfogIAlus = ((Result) obj).value;
                }
                mutableState2.setValue((MediaInfo) (objM1008getMediaInfogIAlus instanceof Result.Failure ? null : objM1008getMediaInfogIAlus));
                return Unit.INSTANCE;
            case 22:
                CoroutineSingletons coroutineSingletons21 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z25 = dataStoreKt$get$2.label;
                if (!z25) {
                    ResultKt.throwOnFailure(obj);
                    Context context3 = (Context) dataStoreKt$get$2.$this_get;
                    SyncUtils$createPlaylist$1.AnonymousClass1 anonymousClass12 = new SyncUtils$createPlaylist$1.AnonymousClass1((Preferences$Key) dataStoreKt$get$2.$key, dataStoreKt$get$2.$defaultValue, obj3, (byte) 21);
                    dataStoreKt$get$2.label = true;
                    if (UtilsKt.safeDataStoreEdit(context3, anonymousClass12, dataStoreKt$get$2) == coroutineSingletons21) {
                        return coroutineSingletons21;
                    }
                } else {
                    if (!z25) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            case 23:
                SyncUtils syncUtils = (SyncUtils) dataStoreKt$get$2.$this_get;
                CoroutineSingletons coroutineSingletons22 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z26 = dataStoreKt$get$2.label;
                try {
                    if (!z26) {
                        ResultKt.throwOnFailure(obj);
                        BufferedChannel bufferedChannel = syncUtils.syncChannel;
                        SyncOperation syncOperation = (SyncOperation) dataStoreKt$get$2.$key;
                        dataStoreKt$get$2.label = true;
                        Object objSend = bufferedChannel.send(syncOperation, dataStoreKt$get$2);
                        dataStoreKt$get$2 = objSend;
                        if (objSend == coroutineSingletons22) {
                            return coroutineSingletons22;
                        }
                    } else {
                        if (!z26) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        dataStoreKt$get$2 = dataStoreKt$get$2;
                    }
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    String str17 = (String) dataStoreKt$get$2.$defaultValue;
                    if (str17 != null) {
                        ConcurrentHashMap.KeySetView keySetView = syncUtils.queuedOperationKeys;
                        keySetView.getClass();
                        keySetView.remove(str17);
                    }
                    throw e;
                }
            case 24:
                ArtistViewModel artistViewModel = (ArtistViewModel) dataStoreKt$get$2.$defaultValue;
                MusicDatabase musicDatabase3 = artistViewModel.database;
                ArtistPage artistPage = (ArtistPage) dataStoreKt$get$2.$key;
                ArtistItem artistItem = artistPage.artist;
                CoroutineSingletons coroutineSingletons23 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z27 = dataStoreKt$get$2.label;
                try {
                    if (!z27) {
                        ResultKt.throwOnFailure(obj);
                        String strSerializeArtistPage = ArtistPageCacheKt.serializeArtistPage(artistPage.sections, artistPage.description, artistPage.subscriberCountText, artistPage.monthlyListenerCount, artistPage.isSubscribed, artistItem);
                        Flow flowArtist = musicDatabase3.artist(artistViewModel.artistId);
                        dataStoreKt$get$2.$this_get = strSerializeArtistPage;
                        dataStoreKt$get$2.label = true;
                        objFirstOrNull = StateFlowKt.firstOrNull(flowArtist, dataStoreKt$get$2);
                        if (objFirstOrNull == coroutineSingletons23) {
                            return coroutineSingletons23;
                        }
                        str2 = strSerializeArtistPage;
                    } else {
                        if (!z27) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        String str18 = (String) dataStoreKt$get$2.$this_get;
                        ResultKt.throwOnFailure(obj);
                        str2 = str18;
                        objFirstOrNull = obj;
                    }
                    Artist artist2 = (Artist) objFirstOrNull;
                    ArtistEntity artistEntity = artist2 != null ? artist2.artist : null;
                    if (artistEntity != null) {
                        ArtistNameAliases artistNameAliases = ArtistNameAliases.INSTANCE;
                        String strResolve = ArtistNameAliases.resolve(artistEntity.id, artistItem.title);
                        String str19 = artistItem.channelId;
                        if (str19 == null) {
                            str19 = artistEntity.channelId;
                        }
                        String str20 = str19;
                        String str21 = artistItem.thumbnail;
                        if (str21 == null) {
                            str21 = artistEntity.thumbnailUrl;
                        }
                        LocalDateTime localDateTimeNow = LocalDateTime.now();
                        localDateTimeNow.getClass();
                        ArtistEntity artistEntityCopy$default = ArtistEntity.copy$default(artistEntity, strResolve, str21, str20, localDateTimeNow, null, false, str2, 225);
                        musicDatabase3.getClass();
                        musicDatabase3.$$delegate_0.update(artistEntityCopy$default);
                    } else {
                        String str22 = artistViewModel.artistId;
                        ArtistNameAliases artistNameAliases2 = ArtistNameAliases.INSTANCE;
                        ArtistEntity artistEntity2 = new ArtistEntity(str22, ArtistNameAliases.resolve(str22, artistItem.title), artistItem.thumbnail, artistItem.channelId, null, false, str2, 240);
                        musicDatabase3.getClass();
                        musicDatabase3.$$delegate_0.insert(artistEntity2);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return Unit.INSTANCE;
            case 25:
                OnlinePlaylistViewModel onlinePlaylistViewModel = (OnlinePlaylistViewModel) dataStoreKt$get$2.$key;
                CoroutineScope coroutineScope3 = (CoroutineScope) dataStoreKt$get$2.$defaultValue;
                CoroutineSingletons coroutineSingletons24 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z28 = dataStoreKt$get$2.label;
                if (!z28) {
                    ref$ObjectRefM5m = IntIntPair$$ExternalSyntheticOutline0.m5m(obj);
                    ref$ObjectRefM5m.element = onlinePlaylistViewModel.continuation;
                    if (ref$ObjectRefM5m.element != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (!z28) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$ObjectRefM5m = (Ref$ObjectRef) dataStoreKt$get$2.$this_get;
                ResultKt.throwOnFailure(obj);
                Object objM1026playlistContinuationgIAlus = ((Result) obj).value;
                if (!(objM1026playlistContinuationgIAlus instanceof Result.Failure)) {
                    PlaylistContinuationPage playlistContinuationPage = (PlaylistContinuationPage) objM1026playlistContinuationgIAlus;
                    ArrayList mutableList = CollectionsKt.toMutableList((Collection) onlinePlaylistViewModel.playlistSongs.getValue());
                    mutableList.addAll(playlistContinuationPage.songs);
                    StateFlowImpl stateFlowImpl2 = onlinePlaylistViewModel.playlistSongs;
                    List listApplySongFilters = onlinePlaylistViewModel.applySongFilters(mutableList);
                    stateFlowImpl2.getClass();
                    stateFlowImpl2.updateState(null, listApplySongFilters);
                    String str23 = playlistContinuationPage.continuation;
                    ref$ObjectRefM5m.element = str23;
                    onlinePlaylistViewModel.continuation = str23;
                }
                Throwable thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM1026playlistContinuationgIAlus);
                if (thM1866exceptionOrNullimpl != null) {
                    thM1866exceptionOrNullimpl.printStackTrace();
                    ref$ObjectRefM5m.element = null;
                }
                if (ref$ObjectRefM5m.element != null || !AwaitKt.isActive(coroutineScope3) || ((Boolean) onlinePlaylistViewModel._isLoadingMore.getValue()).booleanValue()) {
                    return Unit.INSTANCE;
                }
                YouTube youTube3 = YouTube.INSTANCE;
                String str24 = (String) ref$ObjectRefM5m.element;
                dataStoreKt$get$2.$defaultValue = coroutineScope3;
                dataStoreKt$get$2.$this_get = ref$ObjectRefM5m;
                dataStoreKt$get$2.label = true;
                objM1026playlistContinuationgIAlus = youTube3.m1026playlistContinuationgIAlus(str24, dataStoreKt$get$2);
                if (objM1026playlistContinuationgIAlus == coroutineSingletons24) {
                    return coroutineSingletons24;
                }
                if (!(objM1026playlistContinuationgIAlus instanceof Result.Failure)) {
                }
                Throwable thM1866exceptionOrNullimpl2 = Result.m1866exceptionOrNullimpl(objM1026playlistContinuationgIAlus);
                if (thM1866exceptionOrNullimpl2 != null) {
                }
                if (ref$ObjectRefM5m.element != null) {
                }
                return Unit.INSTANCE;
            case 26:
                Unit unit2 = Unit.INSTANCE;
                CoroutineScope coroutineScope4 = (CoroutineScope) dataStoreKt$get$2.$defaultValue;
                CoroutineSingletons coroutineSingletons25 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z29 = dataStoreKt$get$2.label;
                if (!z29) {
                    ResultKt.throwOnFailure(obj);
                    FlowCollector flowCollector = (FlowCollector) dataStoreKt$get$2.$this_get;
                    ReceiveChannel receiveChannelProduceImpl = ((ChannelFlow) dataStoreKt$get$2.$key).produceImpl(coroutineScope4);
                    dataStoreKt$get$2.$defaultValue = null;
                    dataStoreKt$get$2.label = true;
                    Object objEmitAllImpl$FlowKt__ChannelsKt = StateFlowKt.emitAllImpl$FlowKt__ChannelsKt(flowCollector, receiveChannelProduceImpl, true, dataStoreKt$get$2);
                    if (objEmitAllImpl$FlowKt__ChannelsKt != coroutineSingletons25) {
                        objEmitAllImpl$FlowKt__ChannelsKt = unit2;
                    }
                    if (objEmitAllImpl$FlowKt__ChannelsKt == coroutineSingletons25) {
                        return coroutineSingletons25;
                    }
                } else {
                    if (!z29) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit2;
            case 27:
                CoroutineScope coroutineScope5 = (CoroutineScope) dataStoreKt$get$2.$defaultValue;
                CoroutineSingletons coroutineSingletons26 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z30 = dataStoreKt$get$2.label;
                if (!z30) {
                    ResultKt.throwOnFailure(obj);
                    FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = (FlowKt__DelayKt$debounceInternal$1) dataStoreKt$get$2.$this_get;
                    FlowCollector flowCollector2 = (FlowCollector) dataStoreKt$get$2.$key;
                    dataStoreKt$get$2.$defaultValue = null;
                    dataStoreKt$get$2.label = true;
                    if (flowKt__DelayKt$debounceInternal$1.invoke(coroutineScope5, flowCollector2, dataStoreKt$get$2) == coroutineSingletons26) {
                        return coroutineSingletons26;
                    }
                } else {
                    if (!z30) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            default:
                MutableState mutableState8 = (MutableState) dataStoreKt$get$2.$defaultValue;
                ReorderableCollectionItemScopeImpl reorderableCollectionItemScopeImpl = (ReorderableCollectionItemScopeImpl) dataStoreKt$get$2.$this_get;
                CoroutineSingletons coroutineSingletons27 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z31 = dataStoreKt$get$2.label;
                if (!z31) {
                    ResultKt.throwOnFailure(obj);
                    long jM438minusMKHz9U = Offset.m438minusMKHz9U(((Offset) ((MutableState) dataStoreKt$get$2.$key).getValue()).packedValue, ((Offset) reorderableCollectionItemScopeImpl.itemPositionProvider.invoke()).packedValue);
                    long jOffset = SizeKt.Offset((((int) (((IntSize) mutableState8.getValue()).packedValue >> 32)) / 2.0f) + Offset.m436getXimpl(jM438minusMKHz9U), (((int) (((IntSize) mutableState8.getValue()).packedValue & 4294967295L)) / 2.0f) + Offset.m437getYimpl(jM438minusMKHz9U));
                    ReorderableLazyListState reorderableLazyListState = reorderableCollectionItemScopeImpl.reorderableLazyCollectionState;
                    Object obj5 = reorderableCollectionItemScopeImpl.key;
                    dataStoreKt$get$2.label = true;
                    if (reorderableLazyListState.m1923onDragStartd4ec7I$reorderable_release(obj5, jOffset, dataStoreKt$get$2) == coroutineSingletons27) {
                        return coroutineSingletons27;
                    }
                } else {
                    if (!z31) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreKt$get$2(OnlinePlaylistViewModel onlinePlaylistViewModel, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 25;
        this.$key = onlinePlaylistViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DataStoreKt$get$2(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$this_get = obj;
        this.$key = obj2;
        this.$defaultValue = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DataStoreKt$get$2(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$this_get = obj;
        this.$key = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DataStoreKt$get$2(byte b, Object obj, Object obj2, Continuation continuation, boolean z) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$key = obj;
        this.$defaultValue = obj2;
    }
}
