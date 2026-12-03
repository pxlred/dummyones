package androidx.navigation.compose;

import android.content.Context;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransition$run$1$1$3;
import androidx.compose.animation.core.MutatorMutex;
import androidx.compose.animation.core.SeekableTransitionState;
import androidx.compose.animation.core.SeekableTransitionState$snapTo$2;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.material3.SliderState$$ExternalSyntheticLambda0;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda5;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.SessionMutex$Session;
import androidx.compose.ui.platform.AndroidFontResourceLoader;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.SimpleActor$offer$2;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.datastore.preferences.core.PreferencesKt$edit$2;
import androidx.navigation.NavBackStackEntry;
import androidx.room.ObservedTableStates;
import androidx.room.ObservedTableVersions;
import androidx.room.TriggerBasedInvalidationTracker;
import androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2;
import coil3.ImageLoader$Builder;
import coil3.RealImageLoader$execute$result$1;
import coil3.network.HttpException;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.innertube.pages.PlaylistPage;
import com.metrolist.innertube.pages.SearchResult;
import com.metrolist.innertubex.InnerTube;
import com.metrolist.innertubex.InnerTube$feedback$2;
import com.metrolist.music.DaggerApp_HiltComponents_SingletonC$SingletonCImpl;
import com.metrolist.music.MainActivity;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda59;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda9;
import com.metrolist.music.MainActivity$handleDeepLinkIntent$5$1$1;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.metrolist.music.db.InternalDatabase_Impl;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.LyricsEntity;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.di.LyricsHelperEntryPoint;
import com.metrolist.music.lyrics.LyricsWithProvider;
import com.metrolist.music.models.ItemsPage;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$4$1;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda4;
import com.metrolist.music.ui.screens.HomeScreenKt;
import com.metrolist.music.ui.screens.HomeScreenKt$CommunityPlaylistCard$1$3$5$1$1$1;
import com.metrolist.music.utils.DataStoreKt$get$1;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.UtilsKt;
import com.metrolist.music.viewmodels.CommunityPlaylistItem;
import com.metrolist.music.viewmodels.OnlineSearchViewModel;
import com.yalantis.ucrop.view.CropImageView;
import dagger.hilt.EntryPoints;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.CharsKt;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DeferredCoroutine;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class NavHostKt$NavHost$29$1 extends SuspendLambda implements Function2 {
    public Object $backStackEntry;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object $transition;
    public Object $transitionState;
    public Object L$0;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavHostKt$NavHost$29$1(SharingStarted sharingStarted, Flow flow, StateFlowImpl stateFlowImpl, Object obj, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 15;
        this.$transitionState = sharingStarted;
        this.$backStackEntry = flow;
        this.$transition = stateFlowImpl;
        this.L$0 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object invokeSuspend$com$metrolist$music$viewmodels$OnlineSearchViewModel$loadMore$1(Object obj) {
        ItemsPage itemsPage;
        String str;
        Object objM1040searchContinuation0E7RQCE;
        SearchResult searchResult;
        ItemsPage itemsPage2;
        int size;
        int i;
        String str2 = (String) this.$transition;
        OnlineSearchViewModel onlineSearchViewModel = (OnlineSearchViewModel) this.$backStackEntry;
        SnapshotStateMap snapshotStateMap = onlineSearchViewModel.viewStateMap;
        Context context = onlineSearchViewModel.context;
        byte b = this.label;
        Continuation continuation = null;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            itemsPage = (ItemsPage) snapshotStateMap.get(str2);
            if (itemsPage != null && (str = itemsPage.continuation) != null) {
                YouTube youTube = YouTube.INSTANCE;
                boolean z = !((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.PauseSearchHistoryKey, Boolean.FALSE)).booleanValue();
                this.L$0 = itemsPage;
                this.label = (byte) 1;
                objM1040searchContinuation0E7RQCE = youTube.m1040searchContinuation0E7RQCE(str, z, this);
                if (objM1040searchContinuation0E7RQCE != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return unit;
        }
        if (b != 1) {
            if (b != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            searchResult = (SearchResult) this.$transitionState;
            itemsPage2 = (ItemsPage) this.L$0;
            ResultKt.throwOnFailure(obj);
            DataStore dataStore = UtilsKt.getDataStore(context);
            Preferences$Key preferences$Key = PreferenceKeysKt.HideExplicitKey;
            Boolean bool = Boolean.FALSE;
            ArrayList arrayListPlus = CollectionsKt.plus((Iterable) HexFormatKt.filterYoutubeShorts(HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit((List) obj, ((Boolean) UtilsKt.get(dataStore, preferences$Key, bool)).booleanValue()), ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideVideoSongsKey, bool)).booleanValue()), ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideYoutubeShortsKey, bool)).booleanValue()), (Collection) itemsPage2.items);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            size = arrayListPlus.size();
            i = 0;
            while (i < size) {
                Object obj2 = arrayListPlus.get(i);
                i++;
                if (hashSet.add(((YTItem) obj2).getId())) {
                    arrayList.add(obj2);
                }
            }
            snapshotStateMap.put(str2, new ItemsPage(arrayList, searchResult.continuation));
            return unit;
        }
        ItemsPage itemsPage3 = (ItemsPage) this.L$0;
        ResultKt.throwOnFailure(obj);
        objM1040searchContinuation0E7RQCE = ((Result) obj).value;
        itemsPage = itemsPage3;
        if (objM1040searchContinuation0E7RQCE instanceof Result.Failure) {
            objM1040searchContinuation0E7RQCE = null;
        }
        searchResult = (SearchResult) objM1040searchContinuation0E7RQCE;
        if (searchResult != null) {
            List list = searchResult.items;
            this.L$0 = itemsPage;
            this.$transitionState = searchResult;
            this.label = (byte) 2;
            Object objCoroutineScope = AwaitKt.coroutineScope(new NavHostKt$NavHost$29$1(list, continuation, (byte) 14), this);
            if (objCoroutineScope != coroutineSingletons) {
                ItemsPage itemsPage4 = itemsPage;
                obj = objCoroutineScope;
                itemsPage2 = itemsPage4;
                DataStore dataStore2 = UtilsKt.getDataStore(context);
                Preferences$Key preferences$Key2 = PreferenceKeysKt.HideExplicitKey;
                Boolean bool2 = Boolean.FALSE;
                ArrayList arrayListPlus2 = CollectionsKt.plus((Iterable) HexFormatKt.filterYoutubeShorts(HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit((List) obj, ((Boolean) UtilsKt.get(dataStore2, preferences$Key2, bool2)).booleanValue()), ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideVideoSongsKey, bool2)).booleanValue()), ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideYoutubeShortsKey, bool2)).booleanValue()), (Collection) itemsPage2.items);
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                size = arrayListPlus2.size();
                i = 0;
                while (i < size) {
                }
                snapshotStateMap.put(str2, new ItemsPage(arrayList2, searchResult.continuation));
                return unit;
            }
            return coroutineSingletons;
        }
        return unit;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0128, code lost:
    
        if (r0 == r8) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object invokeSuspend$com$metrolist$music$viewmodels$OnlineSearchViewModel$resolveSearchMetadata$2(Object obj) {
        Map map;
        Object objAwaitInternal;
        DeferredCoroutine deferredCoroutine;
        LinkedHashMap linkedHashMapPlus;
        Object objAwait;
        List list = (List) this.$transition;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        byte b = this.label;
        byte b2 = 2;
        byte b3 = 1;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof SongItem) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                SongItem songItem = (SongItem) obj3;
                Integer num = songItem.duration;
                Pair pair = num != null ? new Pair(songItem.id, new Integer(num.intValue())) : null;
                if (pair != null) {
                    arrayList2.add(pair);
                }
            }
            map = MapsKt__MapsKt.toMap(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : list) {
                if (obj4 instanceof SongItem) {
                    arrayList3.add(obj4);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj5 = arrayList3.get(i2);
                i2++;
                SongItem songItem2 = (SongItem) obj5;
                if (songItem2.duration == null && !map.containsKey(songItem2.id)) {
                    arrayList4.add(obj5);
                }
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            int size3 = arrayList4.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj6 = arrayList4.get(i3);
                i3++;
                arrayList5.add(((SongItem) obj6).id);
            }
            List list2 = CollectionsKt.toList(CollectionsKt.toMutableSet(arrayList5));
            DeferredCoroutine deferredCoroutineAsync$default = AwaitKt.async$default(coroutineScope, null, new OriginalLyricsKt$OriginalLyrics$4$1(list, continuation, b2), 3);
            DeferredCoroutine deferredCoroutineAsync$default2 = AwaitKt.async$default(coroutineScope, null, new OriginalLyricsKt$OriginalLyrics$4$1(list2, continuation, b3), 3);
            this.L$0 = null;
            this.$transitionState = deferredCoroutineAsync$default;
            this.$backStackEntry = map;
            this.label = (byte) 1;
            objAwaitInternal = deferredCoroutineAsync$default2.awaitInternal(this);
            if (objAwaitInternal != coroutineSingletons) {
                deferredCoroutine = deferredCoroutineAsync$default;
            }
            return coroutineSingletons;
        }
        if (b != 1) {
            if (b != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ?? r0 = (Map) this.$backStackEntry;
            ResultKt.throwOnFailure(obj);
            linkedHashMapPlus = r0;
            objAwait = obj;
            Iterable<Object> iterable = (Iterable) objAwait;
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            for (Object objCopy$default : iterable) {
                if (objCopy$default instanceof SongItem) {
                    SongItem songItem3 = (SongItem) objCopy$default;
                    if (songItem3.duration == null) {
                        objCopy$default = SongItem.copy$default(songItem3, null, (Integer) linkedHashMapPlus.get(songItem3.id), null, 131055);
                    }
                }
                arrayList6.add(objCopy$default);
            }
            return arrayList6;
        }
        Map map2 = (Map) this.$backStackEntry;
        deferredCoroutine = (DeferredCoroutine) this.$transitionState;
        ResultKt.throwOnFailure(obj);
        map = map2;
        objAwaitInternal = obj;
        linkedHashMapPlus = MapsKt__MapsKt.plus(map, (Map) objAwaitInternal);
        this.L$0 = null;
        this.$transitionState = null;
        this.$backStackEntry = linkedHashMapPlus;
        this.label = (byte) 2;
        objAwait = deferredCoroutine.await(this);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$transition;
        switch (b) {
            case 0:
                NavHostKt$NavHost$29$1 navHostKt$NavHost$29$1 = new NavHostKt$NavHost$29$1(this.$transitionState, this.$backStackEntry, obj2, continuation, (byte) 0);
                navHostKt$NavHost$29$1.L$0 = obj;
                return navHostKt$NavHost$29$1;
            case 1:
                NavHostKt$NavHost$29$1 navHostKt$NavHost$29$12 = new NavHostKt$NavHost$29$1((MutableState) this.$backStackEntry, (InfiniteTransition) obj2, continuation, (byte) 1);
                navHostKt$NavHost$29$12.L$0 = obj;
                return navHostKt$NavHost$29$12;
            case 2:
                NavHostKt$NavHost$29$1 navHostKt$NavHost$29$13 = new NavHostKt$NavHost$29$1((DragGestureNode) obj2, continuation, (byte) 2);
                navHostKt$NavHost$29$13.L$0 = obj;
                return navHostKt$NavHost$29$13;
            case 3:
                NavHostKt$NavHost$29$1 navHostKt$NavHost$29$14 = new NavHostKt$NavHost$29$1(this.$transitionState, this.$backStackEntry, obj2, continuation, (byte) 3);
                navHostKt$NavHost$29$14.L$0 = obj;
                return navHostKt$NavHost$29$14;
            case 4:
                return new NavHostKt$NavHost$29$1((MutexImpl) this.$backStackEntry, (SimpleActor$offer$2) obj2, continuation, (byte) 4);
            case 5:
                NavHostKt$NavHost$29$1 navHostKt$NavHost$29$15 = new NavHostKt$NavHost$29$1(this.$transitionState, this.$backStackEntry, obj2, continuation, (byte) 5);
                navHostKt$NavHost$29$15.L$0 = obj;
                return navHostKt$NavHost$29$15;
            case 6:
                return new NavHostKt$NavHost$29$1(this.$transitionState, this.$backStackEntry, obj2, continuation, (byte) 6);
            case 7:
                return new NavHostKt$NavHost$29$1(this.$transitionState, this.$backStackEntry, obj2, continuation, (byte) 7);
            case 8:
                return new NavHostKt$NavHost$29$1(this.$transitionState, this.$backStackEntry, obj2, continuation, (byte) 8);
            case 9:
                return new NavHostKt$NavHost$29$1((MusicDatabase) this.L$0, (String) this.$transitionState, (Context) this.$backStackEntry, (MediaMetadata) obj2, continuation, (byte) 9);
            case 10:
                return new NavHostKt$NavHost$29$1(this.$transitionState, this.$backStackEntry, obj2, continuation, (byte) 10);
            case 11:
                return new NavHostKt$NavHost$29$1((SyncUtils) this.L$0, (Playlist) this.$transitionState, (SnackbarHostState) this.$backStackEntry, (String) obj2, continuation, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new NavHostKt$NavHost$29$1((SyncUtils) obj2, continuation, (byte) 12);
            case 13:
                return new NavHostKt$NavHost$29$1((OnlineSearchViewModel) this.$backStackEntry, (String) obj2, continuation, (byte) 13);
            case 14:
                NavHostKt$NavHost$29$1 navHostKt$NavHost$29$16 = new NavHostKt$NavHost$29$1((List) obj2, continuation, (byte) 14);
                navHostKt$NavHost$29$16.L$0 = obj;
                return navHostKt$NavHost$29$16;
            default:
                return new NavHostKt$NavHost$29$1((SharingStarted) this.$transitionState, (Flow) this.$backStackEntry, (StateFlowImpl) obj2, this.L$0, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.$r8$classId;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case 1:
                ((NavHostKt$NavHost$29$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                break;
            case 5:
                ((NavHostKt$NavHost$29$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(unit);
                break;
        }
        return ((NavHostKt$NavHost$29$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:426|(1:525)|427|428|503|429|(4:405|516|432|(4:438|(2:440|(0))|411|(2:449|450)(0))(2:434|(1:436)(2:411|(0)(0))))) */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0214, code lost:
    
        if (kotlinx.coroutines.AwaitKt.withContext(r0, r3, r30) == r2) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02f3, code lost:
    
        if (r1 != r3) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x033f, code lost:
    
        if (r14.withTransaction(r11, r30) == r3) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        if (r12.collect(r13, r30) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03b6, code lost:
    
        if (r4 == r5) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x03fd, code lost:
    
        if (r2 == r0) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0402, code lost:
    
        if (r2 != null) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x04e5, code lost:
    
        if (kotlinx.coroutines.AwaitKt.withContext(r0, r3, r30) == r5) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r12.collect(r13, r30) != r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x04fa, code lost:
    
        if (kotlinx.coroutines.AwaitKt.withContext(r0, r3, r30) != r5) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        if (kotlinx.coroutines.flow.StateFlowKt.collectLatest(r1, r11, r30) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x06ca, code lost:
    
        if (r2 == r0) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x06dc, code lost:
    
        if (r3 == r0) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x07e2, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x07f0, code lost:
    
        if (r0.processDragCancel(r30) == r1) goto L447;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0919, code lost:
    
        if (androidx.compose.animation.core.ArcSplineKt.animate$default(r0, com.yalantis.ucrop.view.CropImageView.DEFAULT_ASPECT_RATIO, r2, r3, r30, 4) == r7) goto L491;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a6, code lost:
    
        if (kotlinx.coroutines.AwaitKt.delay(50, r30) != r2) goto L92;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:438:0x07d0, B:434:0x07bf], limit reached: 543 */
    /* JADX WARN: Path cross not found for [B:440:0x07d4, B:411:0x0764], limit reached: 543 */
    /* JADX WARN: Path cross not found for [B:459:0x0837, B:466:0x0870], limit reached: 543 */
    /* JADX WARN: Path cross not found for [B:466:0x0870, B:459:0x0837], limit reached: 543 */
    /* JADX WARN: Removed duplicated region for block: B:234:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05b4 A[PHI: r2
      0x05b4: PHI (r2v41 kotlinx.coroutines.flow.FlowCollector) = 
      (r2v39 kotlinx.coroutines.flow.FlowCollector)
      (r2v40 kotlinx.coroutines.flow.FlowCollector)
      (r2v46 kotlinx.coroutines.flow.FlowCollector)
     binds: [B:301:0x0590, B:306:0x05b0, B:281:0x053e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0736 A[PHI: r5 r6
      0x0736: PHI (r5v21 kotlin.jvm.internal.Ref$ObjectRef) = (r5v12 kotlin.jvm.internal.Ref$ObjectRef), (r5v29 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:404:0x0735, B:430:0x07b6] A[DONT_GENERATE, DONT_INLINE]
      0x0736: PHI (r6v10 kotlinx.coroutines.CoroutineScope) = (r6v8 kotlinx.coroutines.CoroutineScope), (r6v12 kotlinx.coroutines.CoroutineScope) binds: [B:404:0x0735, B:430:0x07b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x07bf A[Catch: CancellationException -> 0x07ce, TryCatch #10 {CancellationException -> 0x07ce, blocks: (B:432:0x07b9, B:434:0x07bf, B:438:0x07d0, B:440:0x07d4), top: B:516:0x07b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x07d0 A[Catch: CancellationException -> 0x07ce, TryCatch #10 {CancellationException -> 0x07ce, blocks: (B:432:0x07b9, B:434:0x07bf, B:438:0x07d0, B:440:0x07d4), top: B:516:0x07b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:448:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0127 A[Catch: Exception -> 0x01bd, TryCatch #9 {Exception -> 0x01bd, blocks: (B:71:0x014b, B:73:0x0151, B:75:0x0165, B:81:0x0172, B:91:0x01af, B:49:0x00d8, B:62:0x0116, B:63:0x0121, B:65:0x0127, B:67:0x0132, B:69:0x0136, B:70:0x013a, B:59:0x0108), top: B:501:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0151 A[Catch: Exception -> 0x01bd, TryCatch #9 {Exception -> 0x01bd, blocks: (B:71:0x014b, B:73:0x0151, B:75:0x0165, B:81:0x0172, B:91:0x01af, B:49:0x00d8, B:62:0x0116, B:63:0x0121, B:65:0x0127, B:67:0x0132, B:69:0x0136, B:70:0x013a, B:59:0x0108), top: B:501:0x00a1 }] */
    /* JADX WARN: Type inference failed for: r1v88, types: [com.metrolist.music.db.entities.PlaylistEntity, com.metrolist.music.utils.SyncUtils] */
    /* JADX WARN: Type inference failed for: r2v10, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v45, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v65, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14, types: [com.metrolist.music.utils.SyncUtils] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:435:0x07cb -> B:411:0x0764). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:439:0x07d2 -> B:411:0x0764). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:441:0x07df -> B:411:0x0764). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:446:0x07f0 -> B:410:0x0763). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:448:0x07f4 -> B:411:0x0764). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:465:0x086e -> B:459:0x0837). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:467:0x0888 -> B:459:0x0837). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x01a6 -> B:92:0x01bb). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons;
        Object objMutate$default;
        CoroutineScope coroutineScope;
        Ref$FloatRef ref$FloatRef;
        CoroutineScope coroutineScope2;
        Ref$ObjectRef ref$ObjectRef;
        CoroutineScope coroutineScope3;
        Ref$ObjectRef ref$ObjectRef2;
        Object objReceive;
        Ref$ObjectRef ref$ObjectRef3;
        CoroutineScope coroutineScope4;
        CoroutineScope coroutineScope5;
        Object obj2;
        InnerTube$feedback$2 innerTube$feedback$2;
        DragEvent dragEvent;
        Object obj3;
        SessionMutex$Session sessionMutex$Session;
        Object objInvoke;
        Mutex mutex;
        SimpleActor$offer$2 simpleActor$offer$2;
        Mutex mutex2;
        FlowCollector flowCollector;
        boolean z;
        Object coroutineContext;
        SyncUtils.AnonymousClass2 anonymousClass2;
        Object objFetchFreshVisitorDataNetwork;
        Deferred deferred;
        Object objM1029queue0E7RQCE;
        Object obj4;
        Throwable thM1866exceptionOrNullimpl;
        MutableState mutableState;
        Object objInvoke2;
        Object objInvoke3;
        MutableState mutableState2;
        List list;
        Object objFirst;
        Object lyrics;
        PlaylistEntity playlistEntity;
        List list2;
        Object objM1025playlistgIAlus;
        String str;
        Object objCompletedLibrary;
        PlaylistEntity playlistEntity2;
        SyncUtils syncUtils;
        Object objIsLoggedIn;
        Object objPlaylistEntitiesByNameAsc;
        byte b = 13;
        byte b2 = 4;
        int i = 0;
        ?? it = "call to 'resume' before 'invoke' with coroutine";
        ?? r8 = 2;
        char c = 2;
        byte b3 = 1;
        Continuation continuation = null;
        switch (this.$r8$classId) {
            case 0:
                Unit unit = Unit.INSTANCE;
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.$backStackEntry;
                SeekableTransitionState seekableTransitionState = (SeekableTransitionState) this.$transitionState;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b4 = this.label;
                if (b4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope6 = (CoroutineScope) this.L$0;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = seekableTransitionState.currentState$delegate;
                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = seekableTransitionState.fraction$delegate;
                    Continuation continuation2 = null;
                    if (Intrinsics.areEqual(parcelableSnapshotMutableState.getValue(), navBackStackEntry)) {
                        long jLongValue = ((Number) ((Transition) this.$transition).totalDurationNanos$delegate.getValue()).longValue() / 1000000;
                        float floatValue = parcelableSnapshotMutableFloatState.getFloatValue();
                        TweenSpec tweenSpecTween$default = ArcSplineKt.tween$default((int) (parcelableSnapshotMutableFloatState.getFloatValue() * jLongValue), 0, null, 6);
                        MainActivity$$ExternalSyntheticLambda9 mainActivity$$ExternalSyntheticLambda9 = new MainActivity$$ExternalSyntheticLambda9((Object) coroutineScope6, (Object) seekableTransitionState, (Object) navBackStackEntry, (byte) 14);
                        this.label = (byte) 2;
                        coroutineSingletons = coroutineSingletons2;
                        break;
                    } else {
                        this.label = (byte) 1;
                        Transition transition = seekableTransitionState.transition;
                        if (transition == null || (objMutate$default = MutatorMutex.mutate$default(seekableTransitionState.mutatorMutex, new SeekableTransitionState$snapTo$2(seekableTransitionState, navBackStackEntry, transition, continuation2, (byte) 1), this)) != coroutineSingletons2) {
                            objMutate$default = unit;
                        }
                        if (objMutate$default == coroutineSingletons2) {
                            coroutineSingletons = coroutineSingletons2;
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (b4 != 1 && b4 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
            case 1:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b5 = this.label;
                if (b5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope7 = (CoroutineScope) this.L$0;
                    Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                    ref$FloatRef2.element = 1.0f;
                    coroutineScope = coroutineScope7;
                    ref$FloatRef = ref$FloatRef2;
                } else if (b5 == 1) {
                    Ref$FloatRef ref$FloatRef3 = (Ref$FloatRef) this.$transitionState;
                    CoroutineScope coroutineScope8 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ref$FloatRef = ref$FloatRef3;
                    coroutineScope = coroutineScope8;
                    if (ref$FloatRef.element == CropImageView.DEFAULT_ASPECT_RATIO) {
                        SafeFlow safeFlowSnapshotFlow = Stack.snapshotFlow(new SliderState$$ExternalSyntheticLambda0(b2, coroutineScope));
                        InfiniteTransition$run$1$1$3 infiniteTransition$run$1$1$3 = new InfiniteTransition$run$1$1$3(2, null);
                        this.L$0 = coroutineScope;
                        this.$transitionState = ref$FloatRef;
                        this.label = (byte) 2;
                        if (StateFlowKt.first(safeFlowSnapshotFlow, infiniteTransition$run$1$1$3, this) != coroutineSingletons3) {
                        }
                        return coroutineSingletons3;
                    }
                } else {
                    if (b5 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Ref$FloatRef ref$FloatRef4 = (Ref$FloatRef) this.$transitionState;
                    CoroutineScope coroutineScope9 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ref$FloatRef = ref$FloatRef4;
                    coroutineScope = coroutineScope9;
                }
                MainActivity$$ExternalSyntheticLambda59 mainActivity$$ExternalSyntheticLambda59 = new MainActivity$$ExternalSyntheticLambda59(this.$backStackEntry, this.$transition, (Object) ref$FloatRef, (Object) coroutineScope, (byte) 3);
                this.L$0 = coroutineScope;
                this.$transitionState = ref$FloatRef;
                this.label = (byte) 1;
                if (getContext().get(AndroidFontResourceLoader.$$INSTANCE) != null) {
                    PathKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                if (Stack.getMonotonicFrameClock(getContext()).withFrameNanos(mainActivity$$ExternalSyntheticLambda59, this) != coroutineSingletons3) {
                    if (ref$FloatRef.element == CropImageView.DEFAULT_ASPECT_RATIO) {
                    }
                    MainActivity$$ExternalSyntheticLambda59 mainActivity$$ExternalSyntheticLambda592 = new MainActivity$$ExternalSyntheticLambda59(this.$backStackEntry, this.$transition, (Object) ref$FloatRef, (Object) coroutineScope, (byte) 3);
                    this.L$0 = coroutineScope;
                    this.$transitionState = ref$FloatRef;
                    this.label = (byte) 1;
                    if (getContext().get(AndroidFontResourceLoader.$$INSTANCE) != null) {
                    }
                }
                return coroutineSingletons3;
            case 2:
                DragGestureNode dragGestureNode = (DragGestureNode) this.$transition;
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        coroutineScope2 = (CoroutineScope) this.L$0;
                        coroutineScope5 = coroutineScope2;
                        if (AwaitKt.isActive(coroutineScope5)) {
                            ref$ObjectRef = new Ref$ObjectRef();
                            BufferedChannel bufferedChannel = dragGestureNode.channel;
                            if (bufferedChannel != null) {
                                this.L$0 = coroutineScope5;
                                this.$transitionState = ref$ObjectRef;
                                this.$backStackEntry = ref$ObjectRef;
                                this.label = (byte) 1;
                                objReceive = bufferedChannel.receive(this);
                                if (objReceive != coroutineSingletons4) {
                                    coroutineScope3 = coroutineScope5;
                                    ref$ObjectRef2 = ref$ObjectRef;
                                    dragEvent = (DragEvent) objReceive;
                                    ref$ObjectRef.element = dragEvent;
                                    obj3 = ref$ObjectRef2.element;
                                    if (obj3 instanceof DragEvent.DragStarted) {
                                        this.L$0 = coroutineScope3;
                                        this.$transitionState = ref$ObjectRef2;
                                        this.$backStackEntry = null;
                                        this.label = (byte) 2;
                                        if (dragGestureNode.processDragStart((DragEvent.DragStarted) obj3, this) != coroutineSingletons4) {
                                            ref$ObjectRef3 = ref$ObjectRef2;
                                            coroutineScope4 = coroutineScope3;
                                            try {
                                            } catch (CancellationException unused) {
                                                break;
                                            }
                                            innerTube$feedback$2 = new InnerTube$feedback$2(ref$ObjectRef3, dragGestureNode, continuation, b3);
                                            this.L$0 = coroutineScope4;
                                            this.$transitionState = ref$ObjectRef3;
                                            this.label = (byte) 3;
                                            if (dragGestureNode.drag$1(innerTube$feedback$2, this) != coroutineSingletons4) {
                                                coroutineScope5 = coroutineScope4;
                                                try {
                                                } catch (CancellationException unused2) {
                                                    coroutineScope2 = coroutineScope5;
                                                    this.L$0 = coroutineScope2;
                                                    this.$transitionState = null;
                                                    this.label = (byte) 6;
                                                    break;
                                                }
                                                obj2 = ref$ObjectRef3.element;
                                                if (obj2 instanceof DragEvent.DragStopped) {
                                                    this.L$0 = coroutineScope5;
                                                    this.$transitionState = null;
                                                    this.label = (byte) 4;
                                                    if (dragGestureNode.processDragStop((DragEvent.DragStopped) obj2, this) != coroutineSingletons4) {
                                                        if (AwaitKt.isActive(coroutineScope5)) {
                                                        }
                                                    }
                                                } else {
                                                    if (obj2 instanceof DragEvent.DragCancelled) {
                                                        this.L$0 = coroutineScope5;
                                                        this.$transitionState = null;
                                                        this.label = (byte) 5;
                                                        if (dragGestureNode.processDragCancel(this) != coroutineSingletons4) {
                                                        }
                                                    }
                                                    if (AwaitKt.isActive(coroutineScope5)) {
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        coroutineScope5 = coroutineScope3;
                                        if (AwaitKt.isActive(coroutineScope5)) {
                                        }
                                    }
                                }
                                return coroutineSingletons4;
                            }
                            coroutineScope3 = coroutineScope5;
                            dragEvent = null;
                            ref$ObjectRef2 = ref$ObjectRef;
                            ref$ObjectRef.element = dragEvent;
                            obj3 = ref$ObjectRef2.element;
                            if (obj3 instanceof DragEvent.DragStarted) {
                            }
                        }
                    case 1:
                        ref$ObjectRef = (Ref$ObjectRef) this.$backStackEntry;
                        Ref$ObjectRef ref$ObjectRef4 = (Ref$ObjectRef) this.$transitionState;
                        CoroutineScope coroutineScope10 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        coroutineScope3 = coroutineScope10;
                        ref$ObjectRef2 = ref$ObjectRef4;
                        objReceive = obj;
                        dragEvent = (DragEvent) objReceive;
                        ref$ObjectRef.element = dragEvent;
                        obj3 = ref$ObjectRef2.element;
                        if (obj3 instanceof DragEvent.DragStarted) {
                        }
                        break;
                    case 2:
                        ref$ObjectRef3 = (Ref$ObjectRef) this.$transitionState;
                        coroutineScope4 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        innerTube$feedback$2 = new InnerTube$feedback$2(ref$ObjectRef3, dragGestureNode, continuation, b3);
                        this.L$0 = coroutineScope4;
                        this.$transitionState = ref$ObjectRef3;
                        this.label = (byte) 3;
                        if (dragGestureNode.drag$1(innerTube$feedback$2, this) != coroutineSingletons4) {
                        }
                        return coroutineSingletons4;
                    case 3:
                        ref$ObjectRef3 = (Ref$ObjectRef) this.$transitionState;
                        coroutineScope4 = (CoroutineScope) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (CancellationException unused3) {
                            coroutineScope2 = coroutineScope4;
                            this.L$0 = coroutineScope2;
                            this.$transitionState = null;
                            this.label = (byte) 6;
                            break;
                        }
                        coroutineScope5 = coroutineScope4;
                        obj2 = ref$ObjectRef3.element;
                        if (obj2 instanceof DragEvent.DragStopped) {
                        }
                        break;
                    case 4:
                        coroutineScope2 = (CoroutineScope) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            coroutineScope5 = coroutineScope2;
                        } catch (CancellationException unused4) {
                            this.L$0 = coroutineScope2;
                            this.$transitionState = null;
                            this.label = (byte) 6;
                            break;
                        }
                        if (AwaitKt.isActive(coroutineScope5)) {
                        }
                        break;
                    case 5:
                        coroutineScope2 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        coroutineScope5 = coroutineScope2;
                        if (AwaitKt.isActive(coroutineScope5)) {
                        }
                        break;
                    case 6:
                        coroutineScope2 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        coroutineScope5 = coroutineScope2;
                        if (AwaitKt.isActive(coroutineScope5)) {
                        }
                        break;
                    default:
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            case 3:
                AtomicReference atomicReference = (AtomicReference) this.$backStackEntry;
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ?? r2 = this.label;
                try {
                    if (r2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        CoroutineScope coroutineScope11 = (CoroutineScope) this.L$0;
                        SessionMutex$Session sessionMutex$Session2 = new SessionMutex$Session(AwaitKt.getJob(coroutineScope11.getCoroutineContext()), ((Function1) this.$transitionState).invoke(coroutineScope11));
                        SessionMutex$Session sessionMutex$Session3 = (SessionMutex$Session) atomicReference.getAndSet(sessionMutex$Session2);
                        if (sessionMutex$Session3 != null) {
                            Job job = sessionMutex$Session3.job;
                            this.L$0 = sessionMutex$Session2;
                            this.label = (byte) 1;
                            job.cancel(null);
                            Object objJoin = job.join(this);
                            if (objJoin != coroutineSingletons5) {
                                objJoin = Unit.INSTANCE;
                                break;
                            }
                        }
                        sessionMutex$Session = sessionMutex$Session2;
                    } else {
                        if (r2 != 1) {
                            if (r2 != 2) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            SessionMutex$Session sessionMutex$Session4 = (SessionMutex$Session) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            objInvoke = obj;
                            r2 = sessionMutex$Session4;
                            Object obj5 = r2;
                            while (!atomicReference.compareAndSet(obj5, null) && atomicReference.get() == obj5) {
                            }
                            return objInvoke;
                        }
                        SessionMutex$Session sessionMutex$Session5 = (SessionMutex$Session) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        sessionMutex$Session = sessionMutex$Session5;
                    }
                    Function2 function2 = (Function2) this.$transition;
                    Object obj6 = sessionMutex$Session.value;
                    this.L$0 = sessionMutex$Session;
                    this.label = (byte) 2;
                    objInvoke = function2.invoke(obj6, this);
                    r2 = sessionMutex$Session;
                    break;
                } catch (Throwable th) {
                    while (!atomicReference.compareAndSet(r2, null) && atomicReference.get() == r2) {
                    }
                    throw th;
                }
                break;
            case 4:
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b6 = this.label;
                try {
                    if (b6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutexImpl mutexImpl = (MutexImpl) this.$backStackEntry;
                        SimpleActor$offer$2 simpleActor$offer$22 = (SimpleActor$offer$2) this.$transition;
                        this.L$0 = mutexImpl;
                        this.$transitionState = simpleActor$offer$22;
                        this.label = (byte) 1;
                        if (mutexImpl.lock(this) != coroutineSingletons6) {
                            mutex = mutexImpl;
                            simpleActor$offer$2 = simpleActor$offer$22;
                        }
                        return coroutineSingletons6;
                    }
                    if (b6 != 1) {
                        if (b6 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mutex2 = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            mutex2.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2.unlock(null);
                            throw th;
                        }
                    }
                    simpleActor$offer$2 = (SimpleActor$offer$2) this.$transitionState;
                    mutex = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    PreferencesKt$edit$2 preferencesKt$edit$2 = new PreferencesKt$edit$2(simpleActor$offer$2, continuation, c);
                    this.L$0 = mutex;
                    this.$transitionState = null;
                    this.label = (byte) 2;
                    if (AwaitKt.coroutineScope(preferencesKt$edit$2, this) != coroutineSingletons6) {
                        mutex2 = mutex;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    }
                    return coroutineSingletons6;
                } catch (Throwable th3) {
                    th = th3;
                    mutex2 = mutex;
                    mutex2.unlock(null);
                    throw th;
                }
            case 5:
                int[] iArr = (int[]) this.$backStackEntry;
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) this.$transitionState;
                CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b7 = this.label;
                try {
                    if (b7 == 0) {
                        ResultKt.throwOnFailure(obj);
                        flowCollector = (FlowCollector) this.L$0;
                        ObservedTableStates observedTableStates = triggerBasedInvalidationTracker.observedTableStates;
                        ReentrantLock reentrantLock = observedTableStates.lock;
                        reentrantLock.lock();
                        try {
                            int length = iArr.length;
                            int i2 = 0;
                            boolean z2 = false;
                            while (i2 < length) {
                                int i3 = iArr[i2];
                                long[] jArr = observedTableStates.tableObserversCount;
                                long j = jArr[i3];
                                jArr[i3] = j + 1;
                                if (j == 0) {
                                    observedTableStates.needsSync = true;
                                    z2 = true;
                                }
                                i2++;
                                z2 = z2;
                            }
                            if (z2 || observedTableStates.needsSync) {
                                z = true;
                                reentrantLock.unlock();
                                if (!z) {
                                    InternalDatabase_Impl internalDatabase_Impl = triggerBasedInvalidationTracker.database;
                                    this.L$0 = flowCollector;
                                    this.label = (byte) 1;
                                    coroutineContext = DatabaseDao_Impl.AnonymousClass17.getCoroutineContext(internalDatabase_Impl, false, this);
                                    if (coroutineContext != coroutineSingletons7) {
                                        anonymousClass2 = new SyncUtils.AnonymousClass2(triggerBasedInvalidationTracker, continuation, (byte) 17);
                                        this.L$0 = flowCollector;
                                        this.label = (byte) 2;
                                        if (AwaitKt.withContext((CoroutineContext) coroutineContext, anonymousClass2, this) != coroutineSingletons7) {
                                        }
                                    }
                                }
                            } else {
                                if (!observedTableStates.inProgressSync) {
                                    z = false;
                                }
                                reentrantLock.unlock();
                                if (!z) {
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    } else if (b7 == 1) {
                        flowCollector = (FlowCollector) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        coroutineContext = obj;
                        anonymousClass2 = new SyncUtils.AnonymousClass2(triggerBasedInvalidationTracker, continuation, (byte) 17);
                        this.L$0 = flowCollector;
                        this.label = (byte) 2;
                        if (AwaitKt.withContext((CoroutineContext) coroutineContext, anonymousClass2, this) != coroutineSingletons7) {
                            FlowCollector flowCollector2 = flowCollector;
                            Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
                            ObservedTableVersions observedTableVersions = triggerBasedInvalidationTracker.observedTableVersions;
                            TriggerBasedInvalidationTracker$createFlow$1$2 triggerBasedInvalidationTracker$createFlow$1$2 = new TriggerBasedInvalidationTracker$createFlow$1$2(ref$ObjectRef5, flowCollector2, (String[]) this.$transition, iArr, (byte) 0);
                            this.L$0 = null;
                            this.label = (byte) 3;
                            observedTableVersions.collect(triggerBasedInvalidationTracker$createFlow$1$2, this);
                        }
                    } else {
                        if (b7 != 2) {
                            if (b7 != 3) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new HttpException();
                        }
                        flowCollector = (FlowCollector) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        FlowCollector flowCollector22 = flowCollector;
                        Ref$ObjectRef ref$ObjectRef52 = new Ref$ObjectRef();
                        ObservedTableVersions observedTableVersions2 = triggerBasedInvalidationTracker.observedTableVersions;
                        TriggerBasedInvalidationTracker$createFlow$1$2 triggerBasedInvalidationTracker$createFlow$1$22 = new TriggerBasedInvalidationTracker$createFlow$1$2(ref$ObjectRef52, flowCollector22, (String[]) this.$transition, iArr, (byte) 0);
                        this.L$0 = null;
                        this.label = (byte) 3;
                        observedTableVersions2.collect(triggerBasedInvalidationTracker$createFlow$1$22, this);
                    }
                    return coroutineSingletons7;
                } catch (Throwable th5) {
                    ObservedTableStates observedTableStates2 = triggerBasedInvalidationTracker.observedTableStates;
                    iArr.getClass();
                    ReentrantLock reentrantLock2 = observedTableStates2.lock;
                    reentrantLock2.lock();
                    try {
                        int length2 = iArr.length;
                        boolean z3 = false;
                        while (i < length2) {
                            int i4 = iArr[i];
                            long[] jArr2 = observedTableStates2.tableObserversCount;
                            long j2 = jArr2[i4];
                            jArr2[i4] = j2 - 1;
                            if (j2 == 1) {
                                observedTableStates2.needsSync = true;
                                z3 = true;
                            }
                            i++;
                            z3 = z3;
                        }
                        if (!z3 && !observedTableStates2.needsSync) {
                            boolean z4 = observedTableStates2.inProgressSync;
                        }
                        reentrantLock2.unlock();
                        throw th5;
                    } finally {
                        reentrantLock2.unlock();
                    }
                }
            case 6:
                InnerTube innerTube = (InnerTube) this.$backStackEntry;
                CompletableDeferredImpl completableDeferredImpl = (CompletableDeferredImpl) this.$transitionState;
                CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b8 = this.label;
                try {
                } catch (Throwable th6) {
                    try {
                        completableDeferredImpl.completeExceptionally(th6);
                        NonCancellable nonCancellable = NonCancellable.INSTANCE;
                        RealImageLoader$execute$result$1 realImageLoader$execute$result$1 = new RealImageLoader$execute$result$1(innerTube, completableDeferredImpl, null);
                        this.L$0 = null;
                        this.label = (byte) 3;
                        break;
                    } catch (Throwable th7) {
                        NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
                        RealImageLoader$execute$result$1 realImageLoader$execute$result$12 = new RealImageLoader$execute$result$1(innerTube, completableDeferredImpl, null);
                        this.L$0 = th7;
                        this.label = (byte) 4;
                        if (AwaitKt.withContext(nonCancellable2, realImageLoader$execute$result$12, this) != coroutineSingletons8) {
                            throw th7;
                        }
                    }
                }
                if (b8 == 0) {
                    ResultKt.throwOnFailure(obj);
                    InnerTube.SessionSnapshot sessionSnapshot = (InnerTube.SessionSnapshot) this.$transition;
                    this.L$0 = completableDeferredImpl;
                    this.label = (byte) 1;
                    Set set = InnerTube.TRANSIENT_STATUS_CODES;
                    objFetchFreshVisitorDataNetwork = innerTube.fetchFreshVisitorDataNetwork(sessionSnapshot, this);
                    if (objFetchFreshVisitorDataNetwork == coroutineSingletons8) {
                        return coroutineSingletons8;
                    }
                    deferred = completableDeferredImpl;
                } else {
                    if (b8 != 1) {
                        if (b8 == 2 || b8 == 3) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        if (b8 != 4) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th8 = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        throw th8;
                    }
                    Deferred deferred2 = (CompletableDeferred) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    deferred = deferred2;
                    objFetchFreshVisitorDataNetwork = obj;
                }
                ((CompletableDeferredImpl) deferred).makeCompleting$kotlinx_coroutines_core(objFetchFreshVisitorDataNetwork);
                NonCancellable nonCancellable3 = NonCancellable.INSTANCE;
                RealImageLoader$execute$result$1 realImageLoader$execute$result$13 = new RealImageLoader$execute$result$1(innerTube, completableDeferredImpl, null);
                this.L$0 = null;
                this.label = (byte) 2;
                break;
            case 7:
                String str2 = (String) this.$backStackEntry;
                CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b9 = this.label;
                if (b9 == 0) {
                    ResultKt.throwOnFailure(obj);
                    YouTube youTube = YouTube.INSTANCE;
                    List listListOf = CollectionsKt__IterablesKt.listOf((String) this.$transitionState);
                    this.label = (byte) 1;
                    objM1029queue0E7RQCE = youTube.m1029queue0E7RQCE(listListOf, str2, this);
                    if (objM1029queue0E7RQCE != coroutineSingletons9) {
                    }
                    return coroutineSingletons9;
                }
                if (b9 != 1) {
                    if (b9 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj4 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM1029queue0E7RQCE = obj4;
                    thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM1029queue0E7RQCE);
                    if (thM1866exceptionOrNullimpl != null) {
                        thM1866exceptionOrNullimpl.printStackTrace();
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                objM1029queue0E7RQCE = ((Result) obj).value;
                MainActivity mainActivity = (MainActivity) this.$transition;
                if (!(objM1029queue0E7RQCE instanceof Result.Failure)) {
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                    MainActivity$handleDeepLinkIntent$5$1$1 mainActivity$handleDeepLinkIntent$5$1$1 = new MainActivity$handleDeepLinkIntent$5$1$1(mainActivity, (List) objM1029queue0E7RQCE, str2, null);
                    this.L$0 = objM1029queue0E7RQCE;
                    this.label = (byte) 2;
                    if (AwaitKt.withContext(handlerContext, mainActivity$handleDeepLinkIntent$5$1$1, this) != coroutineSingletons9) {
                        obj4 = objM1029queue0E7RQCE;
                        objM1029queue0E7RQCE = obj4;
                    }
                    return coroutineSingletons9;
                }
                thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM1029queue0E7RQCE);
                if (thM1866exceptionOrNullimpl != null) {
                }
                return Unit.INSTANCE;
            case 8:
                CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b10 = this.label;
                if (b10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutableState = (MutableState) this.$transition;
                    Function1 function1 = (Function1) this.$transitionState;
                    if (function1 != null) {
                        this.L$0 = mutableState;
                        this.label = (byte) 1;
                        objInvoke2 = function1.invoke(this);
                        break;
                    } else {
                        Function1 function12 = (Function1) this.$backStackEntry;
                        this.L$0 = mutableState;
                        this.label = (byte) 2;
                        objInvoke3 = function12.invoke(this);
                        if (objInvoke3 != coroutineSingletons10) {
                            mutableState2 = mutableState;
                            list = (List) objInvoke3;
                            mutableState = mutableState2;
                            mutableState.setValue(list);
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutineSingletons10;
                }
                if (b10 != 1) {
                    if (b10 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutableState2 = (MutableState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objInvoke3 = obj;
                    list = (List) objInvoke3;
                    mutableState = mutableState2;
                    mutableState.setValue(list);
                    return Unit.INSTANCE;
                }
                mutableState = (MutableState) this.L$0;
                ResultKt.throwOnFailure(obj);
                objInvoke2 = obj;
                list = (List) objInvoke2;
                break;
            case 9:
                Unit unit2 = Unit.INSTANCE;
                String str3 = (String) this.$transitionState;
                MusicDatabase musicDatabase = (MusicDatabase) this.L$0;
                CoroutineSingletons coroutineSingletons11 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b11 = this.label;
                if (b11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowLyrics = musicDatabase.$$delegate_0.lyrics(str3);
                    this.label = (byte) 1;
                    objFirst = StateFlowKt.first(flowLyrics, this);
                    if (objFirst == coroutineSingletons11) {
                    }
                    return coroutineSingletons11;
                }
                if (b11 != 1) {
                    if (b11 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    lyrics = obj;
                    musicDatabase.query(new SongMenuKt$$ExternalSyntheticLambda4(str3, (LyricsWithProvider) lyrics, b));
                    return unit2;
                }
                ResultKt.throwOnFailure(obj);
                objFirst = obj;
                if (((LyricsEntity) objFirst) != null) {
                    return unit2;
                }
                Context applicationContext = ((Context) this.$backStackEntry).getApplicationContext();
                applicationContext.getClass();
                ImageLoader$Builder imageLoader$BuilderLyricsHelper = ((DaggerApp_HiltComponents_SingletonC$SingletonCImpl) ((LyricsHelperEntryPoint) EntryPoints.get(CharsKt.getApplication(applicationContext.getApplicationContext()), LyricsHelperEntryPoint.class))).lyricsHelper();
                MediaMetadata mediaMetadata = (MediaMetadata) this.$transition;
                this.label = (byte) 2;
                lyrics = imageLoader$BuilderLyricsHelper.getLyrics(mediaMetadata, this);
                break;
            case 10:
                MusicDatabase musicDatabase2 = (MusicDatabase) this.$backStackEntry;
                MutableState mutableState3 = (MutableState) this.$transition;
                CommunityPlaylistItem communityPlaylistItem = (CommunityPlaylistItem) this.$transitionState;
                CoroutineSingletons coroutineSingletons12 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b12 = this.label;
                if (b12 == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list3 = HomeScreenKt.DailyDiscoverMessages;
                    Playlist playlist = (Playlist) mutableState3.getValue();
                    if ((playlist != null ? playlist.playlist : null) != null) {
                        musicDatabase2.transaction(new TooltipKt$$ExternalSyntheticLambda5(mutableState3, (byte) 24));
                        return Unit.INSTANCE;
                    }
                    PlaylistItem playlistItem = communityPlaylistItem.playlist;
                    PlaylistItem playlistItem2 = communityPlaylistItem.playlist;
                    String str4 = playlistItem.title;
                    String str5 = playlistItem.id;
                    String str6 = playlistItem.thumbnail;
                    String str7 = playlistItem.songCountText;
                    Integer intOrNull = (str7 == null || (str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(str7, new String[]{ServerSentEventKt.SPACE}, 0, 6))) == null) ? null : StringsKt__StringsJVMKt.toIntOrNull(10, str);
                    WatchEndpoint watchEndpoint = playlistItem2.playEndpoint;
                    String str8 = watchEndpoint != null ? watchEndpoint.params : null;
                    WatchEndpoint watchEndpoint2 = playlistItem2.shuffleEndpoint;
                    String str9 = watchEndpoint2 != null ? watchEndpoint2.params : null;
                    WatchEndpoint watchEndpoint3 = playlistItem2.radioEndpoint;
                    playlistEntity = new PlaylistEntity(null, str4, str5, null, false, null, intOrNull, str8, str6, str9, watchEndpoint3 != null ? watchEndpoint3.params : null, 12409).toggleLike();
                    list2 = communityPlaylistItem.songs;
                    if (list2.isEmpty()) {
                        YouTube youTube2 = YouTube.INSTANCE;
                        String str10 = playlistItem2.id;
                        this.L$0 = playlistEntity;
                        this.label = (byte) 1;
                        objM1025playlistgIAlus = youTube2.m1025playlistgIAlus(str10, this);
                        if (objM1025playlistgIAlus != coroutineSingletons12) {
                            this.L$0 = playlistEntity;
                            this.label = (byte) 2;
                            objCompletedLibrary = StringsKt__IndentKt.completedLibrary(objM1025playlistgIAlus, this);
                        }
                    }
                    return coroutineSingletons12;
                }
                if (b12 == 1) {
                    playlistEntity = (PlaylistEntity) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM1025playlistgIAlus = ((Result) obj).value;
                    this.L$0 = playlistEntity;
                    this.label = (byte) 2;
                    objCompletedLibrary = StringsKt__IndentKt.completedLibrary(objM1025playlistgIAlus, this);
                    break;
                } else {
                    if (b12 != 2) {
                        if (b12 == 3) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    playlistEntity = (PlaylistEntity) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objCompletedLibrary = ((Result) obj).value;
                    if (objCompletedLibrary instanceof Result.Failure) {
                        objCompletedLibrary = null;
                    }
                    PlaylistPage playlistPage = (PlaylistPage) objCompletedLibrary;
                    list2 = playlistPage != null ? playlistPage.songs : null;
                    if (list2 == null) {
                        list2 = EmptyList.INSTANCE;
                    }
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(HexFormatKt.toMediaMetadata((SongItem) it2.next()));
                }
                if (!arrayList.isEmpty()) {
                    HomeScreenKt$CommunityPlaylistCard$1$3$5$1$1$1 homeScreenKt$CommunityPlaylistCard$1$3$5$1$1$1 = new HomeScreenKt$CommunityPlaylistCard$1$3$5$1$1$1(playlistEntity, arrayList, musicDatabase2, null, (byte) 0);
                    this.L$0 = null;
                    this.label = (byte) 3;
                    break;
                }
                return Unit.INSTANCE;
            case 11:
                PlaylistEntity playlistEntity3 = ((Playlist) this.$transitionState).playlist;
                CoroutineSingletons coroutineSingletons13 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b13 = this.label;
                if (b13 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SyncUtils syncUtils2 = (SyncUtils) this.L$0;
                    String str11 = playlistEntity3.browseId;
                    str11.getClass();
                    String str12 = playlistEntity3.id;
                    this.label = (byte) 1;
                    if (syncUtils2.syncPlaylistSuspend(str11, str12, this) != coroutineSingletons13) {
                    }
                    return coroutineSingletons13;
                }
                if (b13 != 1) {
                    if (b13 == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher;
                DataStoreKt$get$1 dataStoreKt$get$1 = new DataStoreKt$get$1((SnackbarHostState) this.$backStackEntry, (String) this.$transition, continuation, b);
                this.label = (byte) 2;
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Unit unit3 = Unit.INSTANCE;
                ?? r1 = (SyncUtils) this.$transition;
                CoroutineSingletons coroutineSingletons14 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b14 = this.label;
                try {
                    try {
                    } catch (Exception unused5) {
                        ConnectionPool connectionPool = Timber.Forest;
                        String str13 = r1.name;
                        connectionPool.getClass();
                        ConnectionPool.e$1(new Object[0]);
                    }
                } catch (Exception unused6) {
                    Timber.Forest.getClass();
                    ConnectionPool.e$1(new Object[0]);
                }
                if (b14 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = (byte) 1;
                    int i5 = SyncUtils.$r8$clinit;
                    objIsLoggedIn = r1.isLoggedIn(this);
                    if (objIsLoggedIn != coroutineSingletons14) {
                    }
                    return coroutineSingletons14;
                }
                if (b14 == 1) {
                    ResultKt.throwOnFailure(obj);
                    objIsLoggedIn = obj;
                } else {
                    if (b14 == 2) {
                        ResultKt.throwOnFailure(obj);
                        objPlaylistEntitiesByNameAsc = obj;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj7 : (Iterable) objPlaylistEntitiesByNameAsc) {
                            PlaylistEntity playlistEntity4 = (PlaylistEntity) obj7;
                            if (playlistEntity4.isAutoSync && playlistEntity4.browseId != null) {
                                arrayList2.add(obj7);
                            }
                        }
                        ConnectionPool connectionPool2 = Timber.Forest;
                        arrayList2.size();
                        connectionPool2.getClass();
                        ConnectionPool.d(new Object[0]);
                        syncUtils = r1;
                        it = arrayList2.iterator();
                        while (it.hasNext()) {
                        }
                        return unit3;
                    }
                    if (b14 != 3) {
                        if (b14 != 4) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it = (Iterator) this.$transitionState;
                        r8 = (SyncUtils) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        syncUtils = r8;
                        it = it;
                        while (it.hasNext()) {
                            PlaylistEntity playlistEntity5 = (PlaylistEntity) it.next();
                            String str14 = playlistEntity5.id;
                            int i6 = SyncUtils.$r8$clinit;
                            AtomicInteger atomicInteger = (AtomicInteger) syncUtils.playlistsBeingModified.get(str14);
                            if (!((atomicInteger != null ? atomicInteger.get() : 0) > 0)) {
                                try {
                                } catch (Exception unused7) {
                                    r8 = syncUtils;
                                    ConnectionPool connectionPool3 = Timber.Forest;
                                    String str15 = playlistEntity5.name;
                                    connectionPool3.getClass();
                                    ConnectionPool.e$1(new Object[0]);
                                }
                                String str16 = playlistEntity5.browseId;
                                str16.getClass();
                                String str17 = playlistEntity5.id;
                                this.L$0 = syncUtils;
                                this.$transitionState = it;
                                this.$backStackEntry = playlistEntity5;
                                this.label = (byte) 3;
                                if (syncUtils.m1521executeSyncPlaylist0E7RQCE(str16, str17, this) != coroutineSingletons14) {
                                    r8 = syncUtils;
                                    playlistEntity2 = playlistEntity5;
                                    it = it;
                                    this.L$0 = r8;
                                    this.$transitionState = it;
                                    this.$backStackEntry = playlistEntity2;
                                    this.label = (byte) 4;
                                    break;
                                }
                                return coroutineSingletons14;
                            }
                            Timber.Forest.getClass();
                            ConnectionPool.d(new Object[0]);
                        }
                        return unit3;
                    }
                    playlistEntity2 = (PlaylistEntity) this.$backStackEntry;
                    Iterator it3 = (Iterator) this.$transitionState;
                    SyncUtils syncUtils3 = (SyncUtils) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    Object obj8 = ((Result) obj).value;
                    it = it3;
                    r8 = syncUtils3;
                    this.L$0 = r8;
                    this.$transitionState = it;
                    this.$backStackEntry = playlistEntity2;
                    this.label = (byte) 4;
                }
                if (!((Boolean) objIsLoggedIn).booleanValue()) {
                    Timber.Forest.getClass();
                    ConnectionPool.w(new Object[0]);
                    return unit3;
                }
                MusicDatabase musicDatabase3 = r1.database;
                this.label = (byte) 2;
                objPlaylistEntitiesByNameAsc = musicDatabase3.$$delegate_0.playlistEntitiesByNameAsc(this);
                if (objPlaylistEntitiesByNameAsc == coroutineSingletons14) {
                    return coroutineSingletons14;
                }
                ArrayList arrayList22 = new ArrayList();
                while (r7.hasNext()) {
                }
                ConnectionPool connectionPool22 = Timber.Forest;
                arrayList22.size();
                connectionPool22.getClass();
                ConnectionPool.d(new Object[0]);
                syncUtils = r1;
                it = arrayList22.iterator();
                while (it.hasNext()) {
                }
                return unit3;
            case 13:
                return invokeSuspend$com$metrolist$music$viewmodels$OnlineSearchViewModel$loadMore$1(obj);
            case 14:
                return invokeSuspend$com$metrolist$music$viewmodels$OnlineSearchViewModel$resolveSearchMetadata$2(obj);
            default:
                Flow flow = (Flow) this.$backStackEntry;
                StateFlowImpl stateFlowImpl = (StateFlowImpl) this.$transition;
                CoroutineSingletons coroutineSingletons15 = CoroutineSingletons.COROUTINE_SUSPENDED;
                byte b15 = this.label;
                if (b15 != 0) {
                    if (b15 != 1) {
                        if (b15 == 2) {
                            ResultKt.throwOnFailure(obj);
                            this.label = (byte) 3;
                            break;
                        } else if (b15 != 3 && b15 != 4) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                SharingStarted sharingStarted = (SharingStarted) this.$transitionState;
                if (sharingStarted != SharingStarted.Companion.Eagerly) {
                    Continuation continuation3 = null;
                    if (sharingStarted != SharingStarted.Companion.Lazily) {
                        Flow flowDistinctUntilChanged = StateFlowKt.distinctUntilChanged(sharingStarted.command(stateFlowImpl.getSubscriptionCount()));
                        InnerTube$feedback$2 innerTube$feedback$22 = new InnerTube$feedback$2((Object) flow, (Object) stateFlowImpl, this.L$0, continuation3, (byte) 21);
                        this.label = (byte) 4;
                        break;
                    } else {
                        SubscriptionCountStateFlow subscriptionCount = stateFlowImpl.getSubscriptionCount();
                        FlowKt__ShareKt$launchSharing$1$1 flowKt__ShareKt$launchSharing$1$1 = new FlowKt__ShareKt$launchSharing$1$1(2, null);
                        this.label = (byte) 2;
                        if (StateFlowKt.first(subscriptionCount, flowKt__ShareKt$launchSharing$1$1, this) != coroutineSingletons15) {
                            this.label = (byte) 3;
                        }
                    }
                    return coroutineSingletons15;
                }
                this.label = (byte) 1;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NavHostKt$NavHost$29$1(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$transitionState = obj;
        this.$backStackEntry = obj2;
        this.$transition = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NavHostKt$NavHost$29$1(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$backStackEntry = obj;
        this.$transition = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NavHostKt$NavHost$29$1(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$transition = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NavHostKt$NavHost$29$1(Object obj, Object obj2, Object obj3, Serializable serializable, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.L$0 = obj;
        this.$transitionState = obj2;
        this.$backStackEntry = obj3;
        this.$transition = serializable;
    }
}
