package com.metrolist.music.viewmodels;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.GapComposer$$ExternalSyntheticLambda0;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import androidx.navigation.compose.NavHostKt$NavHost$29$1;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1;
import androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.AccountInfo;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.models.BrowseEndpoint;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.innertube.pages.AlbumPage;
import com.metrolist.innertube.pages.ArtistPage;
import com.metrolist.innertube.pages.ArtistSection;
import com.metrolist.innertube.pages.BrowseResult;
import com.metrolist.innertube.pages.HomePage;
import com.metrolist.innertube.pages.LibraryPage;
import com.metrolist.innertube.pages.NextResult;
import com.metrolist.innertube.pages.RelatedPage;
import com.metrolist.innertubex.InnerTube;
import com.metrolist.innertubex.InnerTube$feedback$2;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.constants.QuickPicks;
import com.metrolist.music.db.DatabaseDao;
import com.metrolist.music.db.InternalDatabase;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Album;
import com.metrolist.music.db.entities.Artist;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.EventWithSong;
import com.metrolist.music.db.entities.LocalItem;
import com.metrolist.music.db.entities.SetVideoIdEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.discord.DiscordRpcManager;
import com.metrolist.music.extensions.ContextExtKt$isSyncEnabled$1;
import com.metrolist.music.models.SimilarRecommendation;
import com.metrolist.music.playback.DownloadUtil$getDownload$$inlined$map$1;
import com.metrolist.music.playback.MusicService;
import com.metrolist.music.ui.component.OriginalLyricsKt;
import com.metrolist.music.ui.player.QueueKt$Queue$5$1$1;
import com.metrolist.music.ui.player.QueueKt$Queue$5$4$1$1$4$1$1$1;
import com.metrolist.music.utils.DataStoreKt$get$1;
import com.metrolist.music.utils.NetworkConnectivityObserver;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.SyncUtils$createPlaylist$1;
import com.metrolist.music.utils.SyncUtils$tryAutoSync$1;
import com.metrolist.music.utils.Updater$checkForUpdate$2;
import com.metrolist.music.utils.UtilsKt;
import com.metrolist.music.viewmodels.ArtistViewModel;
import com.metrolist.music.viewmodels.CachePlaylistViewModel;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.random.AbstractPlatformRandom;
import kotlin.random.Random;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt$runInterruptible$2;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt$invokeOnCompletion$1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedLazily;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/metrolist/music/viewmodels/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: classes.dex */
public final class HomeViewModel extends ViewModel {
    public final StateFlowImpl _isLoadingMore;
    public final StateFlowImpl accountImageUrl;
    public final StateFlowImpl accountName;
    public final StateFlowImpl accountPlaylists;
    public final StateFlowImpl allLocalItems;
    public final StateFlowImpl allYtItems;
    public final StateFlowImpl communityPlaylists;
    public final Context context;
    public final StateFlowImpl dailyDiscover;
    public final MusicDatabase database;
    public final StateFlowImpl episodesForLater;
    public final StateFlowImpl explorePage;
    public final StateFlowImpl forgottenFavorites;
    public final StateFlowImpl homePage;
    public boolean isHomeDataLoaded;
    public final StateFlowImpl isLoading;
    public final StateFlowImpl isRandomizing;
    public final StateFlowImpl isRefreshing;
    public final StateFlowImpl keepListening;
    public final NetworkConnectivityObserver networkConnectivity;
    public final ReadonlyStateFlow pinnedSpeedDialItems;
    public final StateFlowImpl previousHomePage;
    public final StateFlowImpl quickPicks;
    public final Flow quickPicksEnum;
    public final StateFlowImpl savedPodcastShows;
    public final StateFlowImpl selectedChip;
    public final StateFlowImpl similarRecommendations;
    public final ReadonlyStateFlow speedDialItems;
    public final SyncUtils syncUtils;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ HomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(HomeViewModel homeViewModel, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = homeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            HomeViewModel homeViewModel = this.this$0;
            switch (b) {
                case 0:
                    return new AnonymousClass1(homeViewModel, continuation, (byte) 0);
                case 1:
                    return new AnonymousClass1(homeViewModel, continuation, (byte) 1);
                default:
                    return new AnonymousClass1(homeViewModel, continuation, (byte) 2);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
                case 0:
                    ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                case 1:
                    ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
            }
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            byte b2 = 0;
            Unit unit = Unit.INSTANCE;
            Continuation continuation = null;
            HomeViewModel homeViewModel = this.this$0;
            switch (b) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    SyncUtils syncUtils = homeViewModel.syncUtils;
                    AwaitKt.launch$default(syncUtils.syncScope, null, null, new SyncUtils$tryAutoSync$1(syncUtils, continuation, b2), 3);
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    if (!homeViewModel.isHomeDataLoaded) {
                        CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(homeViewModel);
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        AwaitKt.launch$default(viewModelScope, DefaultIoScheduler.INSTANCE, null, new ArtistViewModel.AnonymousClass1(homeViewModel, continuation, (byte) 7), 2);
                        break;
                    }
                    break;
                default:
                    ResultKt.throwOnFailure(obj);
                    SyncUtils syncUtils2 = homeViewModel.syncUtils;
                    AwaitKt.launch$default(syncUtils2.syncScope, null, null, new SyncUtils$tryAutoSync$1(syncUtils2, continuation, b2), 3);
                    break;
            }
            return unit;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public boolean label;
        public final /* synthetic */ HomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(HomeViewModel homeViewModel, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = homeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            HomeViewModel homeViewModel = this.this$0;
            switch (b) {
                case 0:
                    return new AnonymousClass3(homeViewModel, continuation, (byte) 0);
                case 1:
                    return new AnonymousClass3(homeViewModel, continuation, (byte) 1);
                case 2:
                    return new AnonymousClass3(homeViewModel, continuation, (byte) 2);
                case 3:
                    return new AnonymousClass3(homeViewModel, continuation, (byte) 3);
                case 4:
                    return new AnonymousClass3(homeViewModel, continuation, (byte) 4);
                case 5:
                    return new AnonymousClass3(homeViewModel, continuation, (byte) 5);
                default:
                    return new AnonymousClass3(homeViewModel, continuation, (byte) 6);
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
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            final HomeViewModel homeViewModel = this.this$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            final byte b2 = 1;
            switch (b) {
                case 0:
                    boolean z = this.label;
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged = StateFlowKt.distinctUntilChanged(new HomeViewModel$special$$inlined$map$1(UtilsKt.getDataStore(homeViewModel.context).getData(), (byte) 4));
                        final byte b3 = 0;
                        FlowCollector flowCollector = new FlowCollector() { // from class: com.metrolist.music.viewmodels.HomeViewModel.3.2
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) throws IOException {
                                Object objLoadAccountPlaylists;
                                byte b4 = b3;
                                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                HomeViewModel homeViewModel2 = homeViewModel;
                                Unit unit2 = Unit.INSTANCE;
                                switch (b4) {
                                    case 0:
                                        Pair pair = (Pair) obj2;
                                        StateFlowImpl stateFlowImpl = homeViewModel2.accountName;
                                        String str = (String) pair.first;
                                        String str2 = (String) pair.second;
                                        if (str == null || str.length() == 0) {
                                            stateFlowImpl.getClass();
                                            stateFlowImpl.updateState(null, "Guest");
                                            homeViewModel2.accountImageUrl.setValue(null);
                                            homeViewModel2.accountPlaylists.setValue(null);
                                            return unit2;
                                        }
                                        YouTube youTube = YouTube.INSTANCE;
                                        YouTube.setCookie(str);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String str3 = StringsKt.isBlank(str2) ? "Guest" : str2;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, str3);
                                        Object objLoadAccountInfo = homeViewModel2.loadAccountInfo(continuation);
                                        return objLoadAccountInfo == coroutineSingletons2 ? objLoadAccountInfo : unit2;
                                    default:
                                        ((Boolean) obj2).getClass();
                                        YouTube youTube2 = YouTube.INSTANCE;
                                        return (((InnerTube.SessionSnapshot) YouTube.innerTube.innerTubeX.session.get()).cookie == null || homeViewModel2.accountPlaylists.getValue() == null || (objLoadAccountPlaylists = homeViewModel2.loadAccountPlaylists(continuation)) != coroutineSingletons2) ? unit2 : objLoadAccountPlaylists;
                                }
                            }
                        };
                        this.label = true;
                        if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 1:
                    boolean z2 = this.label;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged2 = StateFlowKt.distinctUntilChanged(new HomeViewModel$special$$inlined$map$1(UtilsKt.getDataStore(homeViewModel.context).getData(), (byte) 5));
                        FlowCollector flowCollector2 = new FlowCollector() { // from class: com.metrolist.music.viewmodels.HomeViewModel.3.2
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) throws IOException {
                                Object objLoadAccountPlaylists;
                                byte b4 = b2;
                                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                HomeViewModel homeViewModel2 = homeViewModel;
                                Unit unit2 = Unit.INSTANCE;
                                switch (b4) {
                                    case 0:
                                        Pair pair = (Pair) obj2;
                                        StateFlowImpl stateFlowImpl = homeViewModel2.accountName;
                                        String str = (String) pair.first;
                                        String str2 = (String) pair.second;
                                        if (str == null || str.length() == 0) {
                                            stateFlowImpl.getClass();
                                            stateFlowImpl.updateState(null, "Guest");
                                            homeViewModel2.accountImageUrl.setValue(null);
                                            homeViewModel2.accountPlaylists.setValue(null);
                                            return unit2;
                                        }
                                        YouTube youTube = YouTube.INSTANCE;
                                        YouTube.setCookie(str);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String str3 = StringsKt.isBlank(str2) ? "Guest" : str2;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, str3);
                                        Object objLoadAccountInfo = homeViewModel2.loadAccountInfo(continuation);
                                        return objLoadAccountInfo == coroutineSingletons2 ? objLoadAccountInfo : unit2;
                                    default:
                                        ((Boolean) obj2).getClass();
                                        YouTube youTube2 = YouTube.INSTANCE;
                                        return (((InnerTube.SessionSnapshot) YouTube.innerTube.innerTubeX.session.get()).cookie == null || homeViewModel2.accountPlaylists.getValue() == null || (objLoadAccountPlaylists = homeViewModel2.loadAccountPlaylists(continuation)) != coroutineSingletons2) ? unit2 : objLoadAccountPlaylists;
                                }
                            }
                        };
                        this.label = true;
                        if (flowDistinctUntilChanged2.collect(flowCollector2, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 2:
                    boolean z3 = this.label;
                    if (!z3) {
                        ResultKt.throwOnFailure(obj);
                        this.label = true;
                        if (homeViewModel.getQuickPicks(this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 3:
                    boolean z4 = this.label;
                    if (!z4) {
                        ResultKt.throwOnFailure(obj);
                        this.label = true;
                        if (homeViewModel.loadAccountInfo(this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 4:
                    boolean z5 = this.label;
                    if (!z5) {
                        ResultKt.throwOnFailure(obj);
                        this.label = true;
                        if (homeViewModel.loadAccountPlaylists(this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z5) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 5:
                    boolean z6 = this.label;
                    if (!z6) {
                        ResultKt.throwOnFailure(obj);
                        this.label = true;
                        if (homeViewModel.getDailyDiscover(this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z6) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                default:
                    boolean z7 = this.label;
                    if (!z7) {
                        ResultKt.throwOnFailure(obj);
                        this.label = true;
                        if (homeViewModel.getCommunityPlaylists(this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z7) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
            }
            return coroutineSingletons;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$fetchPodcastData$1, reason: invalid class name and case insensitive filesystem */
    public final class C02021 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C02021(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel.this.fetchPodcastData(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$getCommunityPlaylists$1, reason: invalid class name and case insensitive filesystem */
    public final class C02031 extends ContinuationImpl {
        public LocalDateTime L$0;
        public List L$1;
        public List L$3;
        public List L$5;
        public int label;
        public /* synthetic */ Object result;

        public C02031(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel.this.getCommunityPlaylists(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$getDailyDiscover$1, reason: invalid class name and case insensitive filesystem */
    public final class C02041 extends ContinuationImpl {
        public List L$2;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C02041(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel.this.getDailyDiscover(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$getQuickPicks$1, reason: invalid class name and case insensitive filesystem */
    public final class C02051 extends ContinuationImpl {
        public List L$0;
        public Object L$1;
        public List L$3;
        public Object L$5;
        public Iterator L$8;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C02051(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel.this.getQuickPicks(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$getRandomItem$1, reason: invalid class name and case insensitive filesystem */
    public final class C02061 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C02061(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel.this.getRandomItem(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$load$1, reason: invalid class name and case insensitive filesystem */
    public final class C02071 extends ContinuationImpl {
        public LocalDateTime L$0;
        public boolean Z$0;
        public boolean Z$1;
        public int label;
        public /* synthetic */ Object result;

        public C02071(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel.this.load(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$load$7, reason: invalid class name */
    public final class AnonymousClass7 extends SuspendLambda implements Function2 {
        public final /* synthetic */ LocalDateTime $fromTimeStamp;
        public final /* synthetic */ boolean $hideExplicit;
        public final /* synthetic */ boolean $hideVideoSongs;
        public List L$0;
        public List L$1;
        public List L$10;
        public Collection L$2;
        public Collection L$3;
        public Object L$4;
        public Iterator L$5;
        public Iterator L$6;
        public Artist L$7;
        public Object L$8;
        public Album L$9;
        public boolean Z$0;
        public boolean Z$1;
        public byte label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(LocalDateTime localDateTime, boolean z, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.$fromTimeStamp = localDateTime;
            this.$hideExplicit = z;
            this.$hideVideoSongs = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HomeViewModel.this.new AnonymousClass7(this.$fromTimeStamp, this.$hideExplicit, this.$hideVideoSongs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:100:0x0406, code lost:
        
            if (r3 == r9) goto L124;
         */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x04c9, code lost:
        
            if (r13 == r9) goto L124;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0123, code lost:
        
            if (r4 == r9) goto L124;
         */
        /* JADX WARN: Code restructure failed: missing block: B:165:0x0321, code lost:
        
            r5 = r8;
            r7 = null;
            r8 = r6;
            r6 = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x01a0, code lost:
        
            if (r6 == r9) goto L124;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0254, code lost:
        
            if (r5 == r9) goto L124;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:111:0x044b  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x048f  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x04a0  */
        /* JADX WARN: Removed duplicated region for block: B:133:0x04f9  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x0529  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x052b  */
        /* JADX WARN: Removed duplicated region for block: B:141:0x0532  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x0539  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x016a  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0220  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0297  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x02df  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0318  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x031d  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0325  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x03cb  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x03d3  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x03d9  */
        /* JADX WARN: Type inference failed for: r10v11, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r10v27, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r10v31, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r10v43, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r11v25, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r11v36, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r3v9, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r8v0 */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Collection, java.util.Iterator, java.util.List] */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x049e -> B:130:0x04e1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x04a2 -> B:130:0x04e1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x04c9 -> B:125:0x04cc). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x01a0 -> B:29:0x01a4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0313 -> B:77:0x0314). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objFirst;
            Iterator it;
            Collection collection;
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            List list;
            Object objFirst2;
            Artist artist;
            Collection arrayList;
            boolean z5;
            boolean z6;
            Object objM998artistgIAlus;
            ArrayList arrayList2;
            Iterator it2;
            boolean z7;
            boolean z8;
            boolean z9;
            List list2;
            Object objM1024next0E7RQCE;
            boolean z10;
            Song song;
            Iterator it3;
            ArrayList arrayList3;
            NextResult nextResult;
            SimilarRecommendation similarRecommendation;
            BrowseEndpoint browseEndpoint;
            Object objM1031relatedgIAlus;
            Iterator it4;
            ArrayList arrayList4;
            Object objFirst3;
            ArrayList arrayList5;
            RelatedPage relatedPage;
            ArrayList arrayList6;
            Iterator it5;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            List list3;
            Album album;
            Iterator it6;
            List list4;
            Object obj2;
            ArrayList arrayList7;
            ArrayList arrayList8;
            ArtistEntity artistEntity;
            Object objM998artistgIAlus2;
            Collection arrayList9;
            Collection arrayList10;
            ArrayList arrayList11;
            ArrayList arrayList12;
            SimilarRecommendation similarRecommendation2;
            ArrayList arrayList13;
            ArrayList arrayList14;
            HomeViewModel homeViewModel = HomeViewModel.this;
            StateFlowImpl stateFlowImpl = homeViewModel.similarRecommendations;
            MusicDatabase musicDatabase = homeViewModel.database;
            byte b = this.label;
            boolean z15 = this.$hideVideoSongs;
            boolean z16 = this.$hideExplicit;
            LocalDateTime localDateTime = this.$fromTimeStamp;
            ?? r8 = 0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            switch (b) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    localDateTime.getClass();
                    Flow flowMostPlayedArtists$default = DatabaseDao.mostPlayedArtists$default(musicDatabase, localDateTime, 15, null, 12);
                    this.label = (byte) 1;
                    objFirst = StateFlowKt.first(flowMostPlayedArtists$default, this);
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objFirst = obj;
                    ArrayList arrayList15 = new ArrayList();
                    for (Object obj3 : (Iterable) objFirst) {
                        if (((Artist) obj3).artist.isYouTubeArtist()) {
                            arrayList15.add(obj3);
                        }
                    }
                    List mutableList = CollectionsKt.toMutableList((Iterable) arrayList15);
                    Collections.shuffle(mutableList);
                    List listTake = CollectionsKt.take(mutableList, 4);
                    ArrayList arrayList16 = new ArrayList();
                    it = listTake.iterator();
                    collection = arrayList16;
                    z = z15;
                    z2 = z16;
                    if (it.hasNext()) {
                        z3 = z15;
                        z4 = z16;
                        list = (List) collection;
                        localDateTime.getClass();
                        LocalDateTime localDateTimeNow = LocalDateTime.now();
                        musicDatabase.getClass();
                        Flow flowMostPlayedSongs = musicDatabase.$$delegate_0.mostPlayedSongs(localDateTime, 15, 0, localDateTimeNow);
                        this.L$0 = list;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.label = (byte) 3;
                        objFirst2 = StateFlowKt.first(flowMostPlayedSongs, this);
                        break;
                    } else {
                        artist = (Artist) it.next();
                        arrayList = new ArrayList();
                        YouTube youTube = YouTube.INSTANCE;
                        z5 = z15;
                        String str = artist.artist.id;
                        this.L$0 = r8;
                        this.L$1 = r8;
                        z6 = z16;
                        this.L$2 = collection;
                        this.L$3 = r8;
                        this.L$4 = it;
                        this.L$5 = r8;
                        this.L$6 = r8;
                        this.L$7 = artist;
                        this.L$8 = arrayList;
                        this.Z$0 = z2;
                        this.Z$1 = z;
                        this.label = (byte) 2;
                        objM998artistgIAlus = youTube.m998artistgIAlus(str, this);
                        break;
                    }
                    return coroutineSingletons;
                case 2:
                    z = this.Z$1;
                    z2 = this.Z$0;
                    arrayList = (List) this.L$8;
                    artist = this.L$7;
                    it = (Iterator) this.L$4;
                    Collection collection2 = this.L$3;
                    collection = this.L$2;
                    ResultKt.throwOnFailure(obj);
                    objM998artistgIAlus = ((Result) obj).value;
                    z5 = z15;
                    z6 = z16;
                    if (!(objM998artistgIAlus instanceof Result.Failure)) {
                        Iterator it7 = CollectionsKt.takeLast(3, ((ArtistPage) objM998artistgIAlus).sections).iterator();
                        while (it7.hasNext()) {
                            CollectionsKt__MutableCollectionsKt.addAll(((ArtistSection) it7.next()).items, arrayList);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList17 = new ArrayList();
                    for (Object obj4 : arrayList) {
                        if (hashSet.add(((YTItem) obj4).getId())) {
                            arrayList17.add(obj4);
                        }
                    }
                    List mutableList2 = CollectionsKt.toMutableList((Iterable) HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(arrayList17, z2), z));
                    Collections.shuffle(mutableList2);
                    List listTake2 = CollectionsKt.take(mutableList2, 12);
                    SimilarRecommendation similarRecommendation3 = listTake2.isEmpty() ? null : new SimilarRecommendation(artist, listTake2);
                    if (similarRecommendation3 != null) {
                        collection.add(similarRecommendation3);
                    }
                    z15 = z5;
                    z16 = z6;
                    r8 = 0;
                    if (it.hasNext()) {
                    }
                    return coroutineSingletons;
                case 3:
                    list = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objFirst2 = obj;
                    z3 = z15;
                    z4 = z16;
                    ArrayList arrayList18 = new ArrayList();
                    for (Object obj5 : (Iterable) objFirst2) {
                        if (((Song) obj5).album != null) {
                            arrayList18.add(obj5);
                        }
                    }
                    List mutableList3 = CollectionsKt.toMutableList((Iterable) arrayList18);
                    Collections.shuffle(mutableList3);
                    List listTake3 = CollectionsKt.take(mutableList3, 3);
                    arrayList2 = new ArrayList();
                    it2 = listTake3.iterator();
                    z7 = z3;
                    z8 = z4;
                    if (it2.hasNext()) {
                        Song song2 = (Song) it2.next();
                        YouTube youTube2 = YouTube.INSTANCE;
                        ArrayList arrayList19 = arrayList2;
                        WatchEndpoint watchEndpoint = new WatchEndpoint(62, song2.song.id, null, null);
                        this.L$0 = list;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = arrayList19;
                        this.L$4 = null;
                        this.L$5 = it2;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = song2;
                        this.L$9 = null;
                        this.Z$0 = z8;
                        this.Z$1 = z7;
                        this.label = (byte) 4;
                        objM1024next0E7RQCE = youTube2.m1024next0E7RQCE(watchEndpoint, null, this);
                        if (objM1024next0E7RQCE != coroutineSingletons) {
                            z10 = z8;
                            it3 = it2;
                            song = song2;
                            list2 = list;
                            z9 = z7;
                            arrayList3 = arrayList19;
                            if (objM1024next0E7RQCE instanceof Result.Failure) {
                                objM1024next0E7RQCE = null;
                            }
                            nextResult = (NextResult) objM1024next0E7RQCE;
                            if (nextResult != null || (browseEndpoint = nextResult.relatedEndpoint) == null) {
                                it2 = it3;
                                similarRecommendation = null;
                                z8 = z10;
                                arrayList2 = arrayList3;
                                z7 = z9;
                                list = list2;
                                if (similarRecommendation != null) {
                                    arrayList2.add(similarRecommendation);
                                }
                                if (it2.hasNext()) {
                                    arrayList4 = arrayList2;
                                    localDateTime.getClass();
                                    Flow flowMostPlayedAlbums$default = DatabaseDao.mostPlayedAlbums$default(musicDatabase, localDateTime, 10, null, 12);
                                    this.L$0 = list;
                                    this.L$1 = arrayList4;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = null;
                                    this.label = (byte) 6;
                                    objFirst3 = StateFlowKt.first(flowMostPlayedAlbums$default, this);
                                    break;
                                }
                            } else {
                                YouTube youTube3 = YouTube.INSTANCE;
                                this.L$0 = list2;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = arrayList3;
                                this.L$4 = null;
                                this.L$5 = it3;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.L$8 = song;
                                this.L$9 = null;
                                this.Z$0 = z10;
                                this.Z$1 = z9;
                                this.label = (byte) 5;
                                objM1031relatedgIAlus = youTube3.m1031relatedgIAlus(browseEndpoint, this);
                                if (objM1031relatedgIAlus != coroutineSingletons) {
                                    it4 = it3;
                                    arrayList5 = arrayList3;
                                    if (objM1031relatedgIAlus instanceof Result.Failure) {
                                        objM1031relatedgIAlus = null;
                                    }
                                    relatedPage = (RelatedPage) objM1031relatedgIAlus;
                                    if (relatedPage != null) {
                                        z8 = z10;
                                        arrayList2 = arrayList5;
                                        it2 = it4;
                                        similarRecommendation = null;
                                        z7 = z9;
                                        list = list2;
                                        if (similarRecommendation != null) {
                                        }
                                        if (it2.hasNext()) {
                                        }
                                    } else {
                                        List mutableList4 = CollectionsKt.toMutableList((Iterable) relatedPage.songs);
                                        Collections.shuffle(mutableList4);
                                        List listTake4 = CollectionsKt.take(mutableList4, 10);
                                        List mutableList5 = CollectionsKt.toMutableList((Iterable) relatedPage.albums);
                                        Collections.shuffle(mutableList5);
                                        ArrayList arrayListPlus = CollectionsKt.plus((Iterable) CollectionsKt.take(mutableList5, 5), (Collection) listTake4);
                                        List mutableList6 = CollectionsKt.toMutableList((Iterable) relatedPage.artists);
                                        Collections.shuffle(mutableList6);
                                        ArrayList arrayListPlus2 = CollectionsKt.plus((Iterable) CollectionsKt.take(mutableList6, 3), (Collection) arrayListPlus);
                                        List mutableList7 = CollectionsKt.toMutableList((Iterable) relatedPage.playlists);
                                        Collections.shuffle(mutableList7);
                                        ArrayList arrayListPlus3 = CollectionsKt.plus((Iterable) CollectionsKt.take(mutableList7, 3), (Collection) arrayListPlus2);
                                        HashSet hashSet2 = new HashSet();
                                        ArrayList arrayList20 = new ArrayList();
                                        int size = arrayListPlus3.size();
                                        ArrayList arrayList21 = arrayList5;
                                        int i = 0;
                                        while (i < size) {
                                            List list5 = list2;
                                            Object obj6 = arrayListPlus3.get(i);
                                            i++;
                                            ArrayList arrayList22 = arrayListPlus3;
                                            if (hashSet2.add(((YTItem) obj6).getId())) {
                                                arrayList20.add(obj6);
                                            }
                                            list2 = list5;
                                            arrayListPlus3 = arrayList22;
                                        }
                                        List list6 = list2;
                                        List mutableList8 = CollectionsKt.toMutableList((Iterable) HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(arrayList20, z10), z9));
                                        Collections.shuffle(mutableList8);
                                        if (((ArrayList) mutableList8).isEmpty()) {
                                            z7 = z9;
                                            z8 = z10;
                                            it2 = it4;
                                            list = list6;
                                            similarRecommendation = null;
                                        } else {
                                            z7 = z9;
                                            similarRecommendation = new SimilarRecommendation(song, mutableList8);
                                            it2 = it4;
                                            list = list6;
                                            z8 = z10;
                                        }
                                        arrayList2 = arrayList21;
                                        if (similarRecommendation != null) {
                                        }
                                        if (it2.hasNext()) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 4:
                    z9 = this.Z$1;
                    boolean z17 = this.Z$0;
                    Song song3 = (Song) this.L$8;
                    Iterator it8 = this.L$5;
                    Collection collection3 = this.L$3;
                    Collection collection4 = this.L$2;
                    list2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM1024next0E7RQCE = ((Result) obj).value;
                    z10 = z17;
                    song = song3;
                    it3 = it8;
                    z3 = z15;
                    z4 = z16;
                    arrayList3 = collection3;
                    if (objM1024next0E7RQCE instanceof Result.Failure) {
                    }
                    nextResult = (NextResult) objM1024next0E7RQCE;
                    if (nextResult != null) {
                        it2 = it3;
                        similarRecommendation = null;
                        z8 = z10;
                        arrayList2 = arrayList3;
                        break;
                    }
                    z7 = z9;
                    list = list2;
                    if (similarRecommendation != null) {
                    }
                    if (it2.hasNext()) {
                    }
                    return coroutineSingletons;
                case 5:
                    z9 = this.Z$1;
                    z10 = this.Z$0;
                    song = (Song) this.L$8;
                    it4 = this.L$5;
                    Collection collection5 = this.L$3;
                    Collection collection6 = this.L$2;
                    list2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM1031relatedgIAlus = ((Result) obj).value;
                    z3 = z15;
                    z4 = z16;
                    arrayList5 = collection5;
                    if (objM1031relatedgIAlus instanceof Result.Failure) {
                    }
                    relatedPage = (RelatedPage) objM1031relatedgIAlus;
                    if (relatedPage != null) {
                    }
                    break;
                case 6:
                    ?? r3 = this.L$1;
                    list = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    arrayList4 = r3;
                    z3 = z15;
                    z4 = z16;
                    objFirst3 = obj;
                    ArrayList arrayList23 = new ArrayList();
                    for (Object obj7 : (Iterable) objFirst3) {
                        if (((Album) obj7).album.thumbnailUrl != null) {
                            arrayList23.add(obj7);
                        }
                    }
                    List mutableList9 = CollectionsKt.toMutableList((Iterable) arrayList23);
                    Collections.shuffle(mutableList9);
                    List listTake5 = CollectionsKt.take(mutableList9, 2);
                    arrayList6 = new ArrayList();
                    it5 = listTake5.iterator();
                    z11 = z3;
                    z12 = z4;
                    if (!it5.hasNext()) {
                        Album album2 = (Album) it5.next();
                        ArrayList arrayList24 = new ArrayList();
                        YouTube youTube4 = YouTube.INSTANCE;
                        String str2 = album2.album.id;
                        this.L$0 = list;
                        this.L$1 = arrayList4;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = arrayList6;
                        this.L$5 = null;
                        this.L$6 = it5;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = album2;
                        this.L$10 = arrayList24;
                        this.Z$0 = z12;
                        this.Z$1 = z11;
                        this.label = (byte) 7;
                        Object objM996album0E7RQCE = YouTube.INSTANCE.m996album0E7RQCE(str2, true, this);
                        if (objM996album0E7RQCE != coroutineSingletons) {
                            it6 = it5;
                            z13 = z11;
                            list4 = list;
                            z14 = z12;
                            obj2 = objM996album0E7RQCE;
                            arrayList8 = arrayList6;
                            album = album2;
                            arrayList7 = arrayList4;
                            list3 = arrayList24;
                            if (!(obj2 instanceof Result.Failure)) {
                                CollectionsKt__MutableCollectionsKt.addAll(((AlbumPage) obj2).otherVersions, list3);
                            }
                            artistEntity = (ArtistEntity) CollectionsKt.firstOrNull(album.artists);
                            arrayList12 = arrayList8;
                            arrayList11 = arrayList7;
                            if (artistEntity != null) {
                                String str3 = artistEntity.id;
                                arrayList12 = arrayList8;
                                arrayList11 = arrayList7;
                                if (str3 != null) {
                                    YouTube youTube5 = YouTube.INSTANCE;
                                    this.L$0 = list4;
                                    this.L$1 = arrayList7;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.L$4 = arrayList8;
                                    this.L$5 = null;
                                    this.L$6 = it6;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = album;
                                    this.L$10 = list3;
                                    this.Z$0 = z14;
                                    this.Z$1 = z13;
                                    this.label = (byte) 8;
                                    objM998artistgIAlus2 = youTube5.m998artistgIAlus(str3, this);
                                    arrayList14 = arrayList8;
                                    arrayList13 = arrayList7;
                                    break;
                                }
                            }
                            z12 = z14;
                            list = list4;
                            z11 = z13;
                            it5 = it6;
                            HashSet hashSet3 = new HashSet();
                            ArrayList arrayList25 = new ArrayList();
                            for (Object obj8 : list3) {
                                if (hashSet3.add(((YTItem) obj8).getId())) {
                                    arrayList25.add(obj8);
                                }
                            }
                            List mutableList10 = CollectionsKt.toMutableList((Iterable) HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(arrayList25, z12), z11));
                            Collections.shuffle(mutableList10);
                            List listTake6 = CollectionsKt.take(mutableList10, 10);
                            similarRecommendation2 = listTake6.isEmpty() ? null : new SimilarRecommendation(album, listTake6);
                            if (similarRecommendation2 != null) {
                                arrayList12.add(similarRecommendation2);
                            }
                            arrayList6 = arrayList12;
                            arrayList4 = arrayList11;
                            if (!it5.hasNext()) {
                                List mutableList11 = CollectionsKt.toMutableList((Iterable) CollectionsKt.plus((Iterable) arrayList6, (Collection) CollectionsKt.plus((Iterable) arrayList4, (Collection) list)));
                                Collections.shuffle(mutableList11);
                                stateFlowImpl.getClass();
                                stateFlowImpl.updateState(null, mutableList11);
                                StateFlowImpl stateFlowImpl2 = homeViewModel.allYtItems;
                                List list7 = (List) stateFlowImpl.getValue();
                                if (list7 != null) {
                                    arrayList9 = new ArrayList();
                                    Iterator it9 = list7.iterator();
                                    while (it9.hasNext()) {
                                        CollectionsKt__MutableCollectionsKt.addAll(((SimilarRecommendation) it9.next()).items, arrayList9);
                                    }
                                } else {
                                    arrayList9 = null;
                                }
                                Collection collection7 = EmptyList.INSTANCE;
                                if (arrayList9 == null) {
                                    arrayList9 = collection7;
                                }
                                HomePage homePage = (HomePage) homeViewModel.homePage.getValue();
                                if (homePage != null) {
                                    List list8 = homePage.sections;
                                    arrayList10 = new ArrayList();
                                    Iterator it10 = list8.iterator();
                                    while (it10.hasNext()) {
                                        CollectionsKt__MutableCollectionsKt.addAll(((HomePage.Section) it10.next()).items, arrayList10);
                                    }
                                } else {
                                    arrayList10 = null;
                                }
                                if (arrayList10 != null) {
                                    collection7 = arrayList10;
                                }
                                ArrayList arrayListPlus4 = CollectionsKt.plus((Iterable) collection7, arrayList9);
                                stateFlowImpl2.getClass();
                                stateFlowImpl2.updateState(null, arrayListPlus4);
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutineSingletons;
                    }
                case 7:
                    z13 = this.Z$1;
                    z14 = this.Z$0;
                    list3 = this.L$10;
                    album = this.L$9;
                    it6 = this.L$6;
                    ?? r10 = (Collection) this.L$4;
                    Collection collection8 = this.L$3;
                    Collection collection9 = this.L$2;
                    ?? r11 = this.L$1;
                    list4 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    obj2 = ((Result) obj).value;
                    arrayList8 = r10;
                    arrayList7 = r11;
                    if (!(obj2 instanceof Result.Failure)) {
                    }
                    artistEntity = (ArtistEntity) CollectionsKt.firstOrNull(album.artists);
                    arrayList12 = arrayList8;
                    arrayList11 = arrayList7;
                    if (artistEntity != null) {
                    }
                    z12 = z14;
                    list = list4;
                    z11 = z13;
                    it5 = it6;
                    HashSet hashSet32 = new HashSet();
                    ArrayList arrayList252 = new ArrayList();
                    while (r5.hasNext()) {
                    }
                    List mutableList102 = CollectionsKt.toMutableList((Iterable) HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(arrayList252, z12), z11));
                    Collections.shuffle(mutableList102);
                    List listTake62 = CollectionsKt.take(mutableList102, 10);
                    if (listTake62.isEmpty()) {
                    }
                    if (similarRecommendation2 != null) {
                    }
                    arrayList6 = arrayList12;
                    arrayList4 = arrayList11;
                    if (!it5.hasNext()) {
                    }
                    break;
                case 8:
                    z13 = this.Z$1;
                    z14 = this.Z$0;
                    list3 = this.L$10;
                    album = this.L$9;
                    it6 = this.L$6;
                    ?? r102 = (Collection) this.L$4;
                    Collection collection10 = this.L$3;
                    Collection collection11 = this.L$2;
                    ?? r112 = this.L$1;
                    list4 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM998artistgIAlus2 = ((Result) obj).value;
                    arrayList14 = r102;
                    arrayList13 = r112;
                    arrayList12 = arrayList14;
                    arrayList11 = arrayList13;
                    if (!(objM998artistgIAlus2 instanceof Result.Failure)) {
                        ArtistSection artistSection = (ArtistSection) CollectionsKt.lastOrNull(((ArtistPage) objM998artistgIAlus2).sections);
                        arrayList12 = arrayList14;
                        arrayList11 = arrayList13;
                        if (artistSection != null) {
                            CollectionsKt__MutableCollectionsKt.addAll(artistSection.items, list3);
                            arrayList12 = arrayList14;
                            arrayList11 = arrayList13;
                        }
                    }
                    z12 = z14;
                    list = list4;
                    z11 = z13;
                    it5 = it6;
                    HashSet hashSet322 = new HashSet();
                    ArrayList arrayList2522 = new ArrayList();
                    while (r5.hasNext()) {
                    }
                    List mutableList1022 = CollectionsKt.toMutableList((Iterable) HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(arrayList2522, z12), z11));
                    Collections.shuffle(mutableList1022);
                    List listTake622 = CollectionsKt.take(mutableList1022, 10);
                    if (listTake622.isEmpty()) {
                    }
                    if (similarRecommendation2 != null) {
                    }
                    arrayList6 = arrayList12;
                    arrayList4 = arrayList11;
                    if (!it5.hasNext()) {
                    }
                    break;
                default:
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$loadAccountInfo$1, reason: invalid class name and case insensitive filesystem */
    public final class C02091 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C02091(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel.this.loadAccountInfo(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$loadAccountPlaylists$1, reason: invalid class name and case insensitive filesystem */
    public final class C02101 extends ContinuationImpl {
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C02101(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel.this.loadAccountPlaylists(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$refresh$1, reason: invalid class name and case insensitive filesystem */
    public final class C02111 extends SuspendLambda implements Function2 {
        public boolean Z$0;
        public boolean Z$1;
        public boolean Z$2;
        public byte label;

        public C02111(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HomeViewModel.this.new C02111(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C02111) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00de, code lost:
        
            if (r0.load(r10) == r2) goto L36;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            boolean zBooleanValue;
            Object objM987home0E7RQCE$default;
            boolean z;
            boolean z2;
            HomePage homePage;
            HomeViewModel homeViewModel = HomeViewModel.this;
            Context context = homeViewModel.context;
            byte b = this.label;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                HomePage.Chip chip = (HomePage.Chip) homeViewModel.selectedChip.getValue();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (chip != null) {
                    DataStore dataStore = UtilsKt.getDataStore(context);
                    Preferences$Key preferences$Key = PreferenceKeysKt.HideExplicitKey;
                    Boolean bool = Boolean.FALSE;
                    boolean zBooleanValue2 = ((Boolean) UtilsKt.get(dataStore, preferences$Key, bool)).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideVideoSongsKey, bool)).booleanValue();
                    zBooleanValue = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideYoutubeShortsKey, bool)).booleanValue();
                    YouTube youTube = YouTube.INSTANCE;
                    BrowseEndpoint browseEndpoint = chip.endpoint;
                    String str = browseEndpoint != null ? browseEndpoint.params : null;
                    this.Z$0 = zBooleanValue2;
                    this.Z$1 = zBooleanValue3;
                    this.Z$2 = zBooleanValue;
                    this.label = (byte) 1;
                    objM987home0E7RQCE$default = YouTube.m987home0E7RQCE$default(null, str, this, 1);
                    if (objM987home0E7RQCE$default != coroutineSingletons) {
                        z = zBooleanValue2;
                        z2 = zBooleanValue3;
                        if (objM987home0E7RQCE$default instanceof Result.Failure) {
                        }
                        homePage = (HomePage) objM987home0E7RQCE$default;
                        if (homePage != null) {
                        }
                    }
                } else {
                    this.label = (byte) 2;
                }
                return coroutineSingletons;
            }
            if (b == 1) {
                zBooleanValue = this.Z$2;
                z2 = this.Z$1;
                z = this.Z$0;
                ResultKt.throwOnFailure(obj);
                objM987home0E7RQCE$default = ((Result) obj).value;
                if (objM987home0E7RQCE$default instanceof Result.Failure) {
                    objM987home0E7RQCE$default = null;
                }
                homePage = (HomePage) objM987home0E7RQCE$default;
                if (homePage != null) {
                    StateFlowImpl stateFlowImpl = homeViewModel.homePage;
                    HomePage homePage2 = (HomePage) stateFlowImpl.getValue();
                    List list = homePage2 != null ? homePage2.chips : null;
                    List<HomePage.Section> list2 = homePage.sections;
                    ArrayList arrayList = new ArrayList();
                    for (HomePage.Section section : list2) {
                        arrayList.add(HomePage.Section.copy$default(section, HexFormatKt.filterYoutubeShorts(HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(CollectionsKt.filterNotNull(section.items), z), z2), zBooleanValue)));
                    }
                    HomePage homePageCopy$default = HomePage.copy$default(homePage, list, arrayList, 4);
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, homePageCopy$default);
                }
            } else {
                if (b != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            StateFlowImpl stateFlowImpl2 = homeViewModel.isRefreshing;
            Boolean bool2 = Boolean.FALSE;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, bool2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$toggleChip$1, reason: invalid class name and case insensitive filesystem */
    public final class C02121 extends SuspendLambda implements Function2 {
        public final /* synthetic */ HomePage.Chip $chip;
        public boolean Z$0;
        public boolean Z$1;
        public boolean Z$2;
        public byte label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02121(HomePage.Chip chip, Continuation continuation) {
            super(2, continuation);
            this.$chip = chip;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HomeViewModel.this.new C02121(this.$chip, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C02121) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean zBooleanValue;
            boolean zBooleanValue2;
            boolean zBooleanValue3;
            Object objM987home0E7RQCE$default;
            HomeViewModel homeViewModel = HomeViewModel.this;
            Context context = homeViewModel.context;
            byte b = this.label;
            Unit unit = Unit.INSTANCE;
            HomePage.Chip chip = this.$chip;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                DataStore dataStore = UtilsKt.getDataStore(context);
                Preferences$Key preferences$Key = PreferenceKeysKt.HideExplicitKey;
                Boolean bool = Boolean.FALSE;
                zBooleanValue = ((Boolean) UtilsKt.get(dataStore, preferences$Key, bool)).booleanValue();
                zBooleanValue2 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideVideoSongsKey, bool)).booleanValue();
                zBooleanValue3 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideYoutubeShortsKey, bool)).booleanValue();
                YouTube youTube = YouTube.INSTANCE;
                BrowseEndpoint browseEndpoint = chip.endpoint;
                String str = browseEndpoint != null ? browseEndpoint.params : null;
                this.Z$0 = zBooleanValue;
                this.Z$1 = zBooleanValue2;
                this.Z$2 = zBooleanValue3;
                this.label = (byte) 1;
                objM987home0E7RQCE$default = YouTube.m987home0E7RQCE$default(null, str, this, 1);
                if (objM987home0E7RQCE$default != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (b != 1) {
                if (b == 2) {
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zBooleanValue3 = this.Z$2;
            zBooleanValue2 = this.Z$1;
            zBooleanValue = this.Z$0;
            ResultKt.throwOnFailure(obj);
            objM987home0E7RQCE$default = ((Result) obj).value;
            if (objM987home0E7RQCE$default instanceof Result.Failure) {
                objM987home0E7RQCE$default = null;
            }
            HomePage homePage = (HomePage) objM987home0E7RQCE$default;
            if (homePage != null) {
                StateFlowImpl stateFlowImpl = homeViewModel.homePage;
                HomePage homePage2 = (HomePage) stateFlowImpl.getValue();
                List list = homePage2 != null ? homePage2.chips : null;
                List<HomePage.Section> list2 = homePage.sections;
                ArrayList arrayList = new ArrayList();
                for (HomePage.Section section : list2) {
                    arrayList.add(HomePage.Section.copy$default(section, HexFormatKt.filterYoutubeShorts(HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(CollectionsKt.filterNotNull(section.items), zBooleanValue), zBooleanValue2), zBooleanValue3)));
                }
                HomePage homePageCopy$default = HomePage.copy$default(homePage, list, arrayList, 4);
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, homePageCopy$default);
                homeViewModel.selectedChip.setValue(chip);
                if (StringsKt.contains(chip.title, "Podcast", true)) {
                    this.Z$0 = zBooleanValue;
                    this.Z$1 = zBooleanValue2;
                    this.Z$2 = zBooleanValue3;
                    this.label = (byte) 2;
                    if (homeViewModel.fetchPodcastData(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return unit;
        }
    }

    public HomeViewModel(Context context, MusicDatabase musicDatabase, SyncUtils syncUtils, NetworkConnectivityObserver networkConnectivityObserver) {
        musicDatabase.getClass();
        syncUtils.getClass();
        networkConnectivityObserver.getClass();
        this.context = context;
        this.database = musicDatabase;
        this.syncUtils = syncUtils;
        this.networkConnectivity = networkConnectivityObserver;
        Boolean bool = Boolean.FALSE;
        this.isRefreshing = StateFlowKt.MutableStateFlow(bool);
        this.isLoading = StateFlowKt.MutableStateFlow(bool);
        this.isRandomizing = StateFlowKt.MutableStateFlow(bool);
        byte b = 0;
        this.quickPicksEnum = StateFlowKt.distinctUntilChanged(new HomeViewModel$special$$inlined$map$1(UtilsKt.getDataStore(context).getData(), b));
        Continuation continuation = null;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.quickPicks = stateFlowImplMutableStateFlow;
        this.dailyDiscover = StateFlowKt.MutableStateFlow(null);
        this.forgottenFavorites = StateFlowKt.MutableStateFlow(null);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.keepListening = stateFlowImplMutableStateFlow2;
        this.similarRecommendations = StateFlowKt.MutableStateFlow(null);
        this.accountPlaylists = StateFlowKt.MutableStateFlow(null);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.homePage = stateFlowImplMutableStateFlow3;
        this.explorePage = StateFlowKt.MutableStateFlow(null);
        this.communityPlaylists = StateFlowKt.MutableStateFlow(null);
        this.selectedChip = StateFlowKt.MutableStateFlow(null);
        this.previousHomePage = StateFlowKt.MutableStateFlow(null);
        EmptyList emptyList = EmptyList.INSTANCE;
        this.savedPodcastShows = StateFlowKt.MutableStateFlow(emptyList);
        this.episodesForLater = StateFlowKt.MutableStateFlow(emptyList);
        this.allLocalItems = StateFlowKt.MutableStateFlow(emptyList);
        this.allYtItems = StateFlowKt.MutableStateFlow(emptyList);
        InternalDatabase internalDatabase = musicDatabase.delegate;
        FlowUtil$createFlow$$inlined$map$1 all = internalDatabase.getSpeedDialDao().getAll();
        CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        StartedLazily startedLazily = SharingStarted.Companion.Lazily;
        this.pinnedSpeedDialItems = StateFlowKt.stateIn(all, viewModelScope, startedLazily, emptyList);
        this.speedDialItems = StateFlowKt.stateIn(new DownloadUtil$getDownload$$inlined$map$1(new Flow[]{internalDatabase.getSpeedDialDao().getAll(), stateFlowImplMutableStateFlow2, stateFlowImplMutableStateFlow, stateFlowImplMutableStateFlow3}, new HomeViewModel$speedDialItems$1(5, null), (byte) 10), ViewModelKt.getViewModelScope(this), startedLazily, emptyList);
        this.accountName = StateFlowKt.MutableStateFlow("Guest");
        this.accountImageUrl = StateFlowKt.MutableStateFlow(null);
        this._isLoadingMore = StateFlowKt.MutableStateFlow(bool);
        CloseableCoroutineScope viewModelScope2 = ViewModelKt.getViewModelScope(this);
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
        AwaitKt.launch$default(viewModelScope2, defaultIoScheduler, null, new AnonymousClass1(this, continuation, b), 2);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = !((Boolean) networkConnectivityObserver.networkStatus.$$delegate_0.getValue()).booleanValue();
        AwaitKt.launch$default(ViewModelKt.getViewModelScope(this), defaultIoScheduler, null, new DataStoreKt$get$1((Object) this, (Object) ref$BooleanRef, continuation, (byte) 23), 2);
        AwaitKt.launch$default(ViewModelKt.getViewModelScope(this), defaultIoScheduler, null, new AnonymousClass3(this, continuation, b), 2);
        AwaitKt.launch$default(ViewModelKt.getViewModelScope(this), defaultIoScheduler, null, new AnonymousClass3(this, continuation, (byte) 1), 2);
    }

    public static ArrayList filterOutNulls(List list) {
        list.getClass();
        return CollectionsKt.filterNotNull(list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r7 == r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPodcastData(ContinuationImpl continuationImpl) {
        C02021 c02021;
        Object objM1038savedPodcastShowsIoAF18A;
        Object objM1004episodesForLaterIoAF18A;
        if (continuationImpl instanceof C02021) {
            c02021 = (C02021) continuationImpl;
            int i = c02021.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02021.label = i - Integer.MIN_VALUE;
            } else {
                c02021 = new C02021(continuationImpl);
            }
        }
        Object obj = c02021.result;
        int i2 = c02021.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            YouTube youTube = YouTube.INSTANCE;
            c02021.label = 1;
            objM1038savedPodcastShowsIoAF18A = youTube.m1038savedPodcastShowsIoAF18A(c02021);
            if (objM1038savedPodcastShowsIoAF18A != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            objM1004episodesForLaterIoAF18A = ((Result) obj).value;
            if (!(objM1004episodesForLaterIoAF18A instanceof Result.Failure)) {
                ArrayList arrayListFilterOutNulls = filterOutNulls((List) objM1004episodesForLaterIoAF18A);
                StateFlowImpl stateFlowImpl = this.episodesForLater;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, arrayListFilterOutNulls);
            }
            Throwable thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM1004episodesForLaterIoAF18A);
            if (thM1866exceptionOrNullimpl != null) {
                thM1866exceptionOrNullimpl.printStackTrace();
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        objM1038savedPodcastShowsIoAF18A = ((Result) obj).value;
        if (!(objM1038savedPodcastShowsIoAF18A instanceof Result.Failure)) {
            ArrayList arrayListFilterOutNulls2 = filterOutNulls((List) objM1038savedPodcastShowsIoAF18A);
            StateFlowImpl stateFlowImpl2 = this.savedPodcastShows;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, arrayListFilterOutNulls2);
        }
        Throwable thM1866exceptionOrNullimpl2 = Result.m1866exceptionOrNullimpl(objM1038savedPodcastShowsIoAF18A);
        if (thM1866exceptionOrNullimpl2 != null) {
            thM1866exceptionOrNullimpl2.printStackTrace();
        }
        YouTube youTube2 = YouTube.INSTANCE;
        c02021.label = 2;
        objM1004episodesForLaterIoAF18A = youTube2.m1004episodesForLaterIoAF18A(c02021);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCommunityPlaylists(ContinuationImpl continuationImpl) {
        C02031 c02031;
        LocalDateTime localDateTimeMinusWeeks;
        List list;
        CoroutineSingletons coroutineSingletons;
        QueueKt$Queue$5$1$1 queueKt$Queue$5$1$1;
        List list2;
        InnerTube$feedback$2 innerTube$feedback$2;
        List list3;
        if (continuationImpl instanceof C02031) {
            c02031 = (C02031) continuationImpl;
            int i = c02031.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02031.label = i - Integer.MIN_VALUE;
            } else {
                c02031 = new C02031(continuationImpl);
            }
        }
        Object objFirst = c02031.result;
        int i2 = c02031.label;
        MusicDatabase musicDatabase = this.database;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFirst);
            localDateTimeMinusWeeks = LocalDateTime.now().minusWeeks(4L);
            localDateTimeMinusWeeks.getClass();
            Flow flowMostPlayedArtists$default = DatabaseDao.mostPlayedArtists$default(musicDatabase, localDateTimeMinusWeeks, 10, null, 12);
            c02031.L$0 = localDateTimeMinusWeeks;
            c02031.label = 1;
            objFirst = StateFlowKt.first(flowMostPlayedArtists$default, c02031);
            if (objFirst != coroutineSingletons2) {
            }
            return coroutineSingletons2;
        }
        if (i2 == 1) {
            localDateTimeMinusWeeks = c02031.L$0;
            ResultKt.throwOnFailure(objFirst);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    list3 = c02031.L$5;
                    ResultKt.throwOnFailure(objFirst);
                    list3.getClass();
                    List mutableList = CollectionsKt.toMutableList((Iterable) list3);
                    Collections.shuffle(mutableList);
                    StateFlowImpl stateFlowImpl = this.communityPlaylists;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, mutableList);
                    return Unit.INSTANCE;
                }
                list2 = c02031.L$3;
                ResultKt.throwOnFailure(objFirst);
                coroutineSingletons = coroutineSingletons2;
                list2.getClass();
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (hashSet.add(((PlaylistItem) obj).id)) {
                        arrayList.add(obj);
                    }
                }
                List mutableList2 = CollectionsKt.toMutableList((Iterable) arrayList);
                Collections.shuffle(mutableList2);
                List listTake = CollectionsKt.take(mutableList2, 5);
                List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                innerTube$feedback$2 = new InnerTube$feedback$2(listTake, listSynchronizedList, null);
                c02031.L$0 = null;
                c02031.L$1 = null;
                c02031.L$3 = null;
                c02031.L$5 = listSynchronizedList;
                c02031.label = 4;
                if (AwaitKt.coroutineScope(innerTube$feedback$2, c02031) != coroutineSingletons) {
                    return coroutineSingletons;
                }
                list3 = listSynchronizedList;
                list3.getClass();
                List mutableList3 = CollectionsKt.toMutableList((Iterable) list3);
                Collections.shuffle(mutableList3);
                StateFlowImpl stateFlowImpl2 = this.communityPlaylists;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, mutableList3);
                return Unit.INSTANCE;
            }
            List list4 = c02031.L$1;
            ResultKt.throwOnFailure(objFirst);
            list = list4;
            List listTake2 = CollectionsKt.take(CollectionsKt__IterablesKt.shuffled((Iterable) objFirst), 2);
            List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
            coroutineSingletons = coroutineSingletons2;
            queueKt$Queue$5$1$1 = new QueueKt$Queue$5$1$1((Object) list, (Object) listTake2, (Object) listSynchronizedList2, continuation, (byte) 13);
            c02031.L$0 = null;
            c02031.L$1 = null;
            c02031.L$3 = listSynchronizedList2;
            c02031.label = 3;
            if (AwaitKt.coroutineScope(queueKt$Queue$5$1$1, c02031) != coroutineSingletons) {
                return coroutineSingletons;
            }
            list2 = listSynchronizedList2;
            list2.getClass();
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            while (r3.hasNext()) {
            }
            List mutableList22 = CollectionsKt.toMutableList((Iterable) arrayList2);
            Collections.shuffle(mutableList22);
            List listTake3 = CollectionsKt.take(mutableList22, 5);
            List listSynchronizedList3 = Collections.synchronizedList(new ArrayList());
            innerTube$feedback$2 = new InnerTube$feedback$2(listTake3, listSynchronizedList3, null);
            c02031.L$0 = null;
            c02031.L$1 = null;
            c02031.L$3 = null;
            c02031.L$5 = listSynchronizedList3;
            c02031.label = 4;
            if (AwaitKt.coroutineScope(innerTube$feedback$2, c02031) != coroutineSingletons) {
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : (Iterable) objFirst) {
            if (((Artist) obj2).artist.isYouTubeArtist()) {
                arrayList3.add(obj2);
            }
        }
        List mutableList4 = CollectionsKt.toMutableList((Iterable) arrayList3);
        Collections.shuffle(mutableList4);
        List listTake4 = CollectionsKt.take(mutableList4, 3);
        localDateTimeMinusWeeks.getClass();
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        musicDatabase.getClass();
        Flow flowMostPlayedSongs = musicDatabase.$$delegate_0.mostPlayedSongs(localDateTimeMinusWeeks, 5, 0, localDateTimeNow);
        c02031.L$0 = null;
        c02031.L$1 = listTake4;
        c02031.label = 2;
        Object objFirst2 = StateFlowKt.first(flowMostPlayedSongs, c02031);
        if (objFirst2 != coroutineSingletons2) {
            list = listTake4;
            objFirst = objFirst2;
            List listTake22 = CollectionsKt.take(CollectionsKt__IterablesKt.shuffled((Iterable) objFirst), 2);
            List listSynchronizedList22 = Collections.synchronizedList(new ArrayList());
            coroutineSingletons = coroutineSingletons2;
            queueKt$Queue$5$1$1 = new QueueKt$Queue$5$1$1((Object) list, (Object) listTake22, (Object) listSynchronizedList22, continuation, (byte) 13);
            c02031.L$0 = null;
            c02031.L$1 = null;
            c02031.L$3 = listSynchronizedList22;
            c02031.label = 3;
            if (AwaitKt.coroutineScope(queueKt$Queue$5$1$1, c02031) != coroutineSingletons) {
            }
        }
        return coroutineSingletons2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getDailyDiscover(ContinuationImpl continuationImpl) {
        C02041 c02041;
        boolean zBooleanValue;
        List list;
        if (continuationImpl instanceof C02041) {
            c02041 = (C02041) continuationImpl;
            int i = c02041.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02041.label = i - Integer.MIN_VALUE;
            } else {
                c02041 = new C02041(continuationImpl);
            }
        }
        Object objFirst = c02041.result;
        int i2 = c02041.label;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFirst);
            zBooleanValue = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(this.context), PreferenceKeysKt.HideVideoSongsKey, Boolean.FALSE)).booleanValue();
            Flow flowLikedSongsByCreateDateAsc = this.database.$$delegate_0.likedSongsByCreateDateAsc();
            c02041.Z$0 = zBooleanValue;
            c02041.label = 1;
            objFirst = StateFlowKt.first(flowLikedSongsByCreateDateAsc, c02041);
            if (objFirst != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = c02041.L$2;
            ResultKt.throwOnFailure(objFirst);
            list.getClass();
            List list2 = CollectionsKt.toList(list);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (hashSet.add(((DailyDiscoverItem) obj).recommendation.id)) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt.toMutableList((Iterable) arrayList);
            Collections.shuffle(mutableList);
            StateFlowImpl stateFlowImpl = this.dailyDiscover;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, mutableList);
            return unit;
        }
        zBooleanValue = c02041.Z$0;
        ResultKt.throwOnFailure(objFirst);
        List list3 = (List) objFirst;
        if (list3.isEmpty()) {
            return unit;
        }
        List mutableList2 = CollectionsKt.toMutableList((Iterable) list3);
        Collections.shuffle(mutableList2);
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = (ArrayList) mutableList2;
        int size = arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            if (hashSet2.add(((Song) obj2).song.id)) {
                arrayList2.add(obj2);
            }
        }
        List listTake = CollectionsKt.take(arrayList2, 5);
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(listTake, listSynchronizedList, zBooleanValue, null);
        c02041.L$2 = listSynchronizedList;
        c02041.Z$0 = zBooleanValue;
        c02041.label = 2;
        if (AwaitKt.coroutineScope(anonymousClass2, c02041) != coroutineSingletons) {
            list = listSynchronizedList;
            list.getClass();
            List list22 = CollectionsKt.toList(list);
            HashSet hashSet3 = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            while (r13.hasNext()) {
            }
            List mutableList3 = CollectionsKt.toMutableList((Iterable) arrayList4);
            Collections.shuffle(mutableList3);
            StateFlowImpl stateFlowImpl2 = this.dailyDiscover;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, mutableList3);
            return unit;
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0110, code lost:
    
        if (r14 == r8) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01e2, code lost:
    
        if (r14 == r8) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0224, code lost:
    
        if (r14 == r8) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0224 -> B:84:0x0227). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getQuickPicks(ContinuationImpl continuationImpl) {
        C02051 c02051;
        boolean z;
        int iOrdinal;
        Object objFirst;
        List list;
        Object objFirst2;
        List list2;
        List list3;
        Song song;
        List arrayList;
        Object objM1024next0E7RQCE;
        List list4;
        List list5;
        List list6;
        BrowseEndpoint browseEndpoint;
        Object objM1031relatedgIAlus;
        List list7;
        Iterator it;
        List list8;
        Object obj;
        int size;
        int i;
        List listTake;
        Song song2;
        SharedFlow sharedFlow;
        if (continuationImpl instanceof C02051) {
            c02051 = (C02051) continuationImpl;
            int i2 = c02051.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02051.label = i2 - Integer.MIN_VALUE;
            } else {
                c02051 = new C02051(continuationImpl);
            }
        }
        Object objFirst3 = c02051.result;
        int i3 = c02051.label;
        StateFlowImpl stateFlowImpl = this.quickPicks;
        MusicDatabase musicDatabase = this.database;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (i3) {
            case 0:
                ResultKt.throwOnFailure(objFirst3);
                boolean zBooleanValue = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(this.context), PreferenceKeysKt.HideVideoSongsKey, Boolean.FALSE)).booleanValue();
                c02051.Z$0 = zBooleanValue;
                c02051.label = 1;
                Object objFirst4 = StateFlowKt.first(this.quickPicksEnum, c02051);
                if (objFirst4 != coroutineSingletons) {
                    objFirst3 = objFirst4;
                    z = zBooleanValue;
                    iOrdinal = ((QuickPicks) objFirst3).ordinal();
                    if (iOrdinal != 0) {
                        Flow flowQuickPicks = musicDatabase.$$delegate_0.quickPicks(System.currentTimeMillis());
                        c02051.Z$0 = z;
                        c02051.label = 2;
                        objFirst3 = StateFlowKt.first(flowQuickPicks, c02051);
                        if (objFirst3 != coroutineSingletons) {
                            List listFilterVideoSongs = CollectionsKt__IterablesKt.filterVideoSongs((List) objFirst3, z);
                            Flow flowForgottenFavorites = musicDatabase.forgottenFavorites(System.currentTimeMillis());
                            c02051.L$0 = listFilterVideoSongs;
                            c02051.Z$0 = z;
                            c02051.label = 3;
                            objFirst = StateFlowKt.first(flowForgottenFavorites, c02051);
                            if (objFirst != coroutineSingletons) {
                                list = listFilterVideoSongs;
                                objFirst3 = objFirst;
                                List listTake2 = CollectionsKt.take(CollectionsKt__IterablesKt.filterVideoSongs((List) objFirst3, z), 8);
                                Flow flowLatestEvent = musicDatabase.$$delegate_0.latestEvent();
                                c02051.L$0 = list;
                                c02051.L$1 = listTake2;
                                c02051.Z$0 = z;
                                c02051.label = 4;
                                objFirst2 = StateFlowKt.first(flowLatestEvent, c02051);
                                if (objFirst2 != coroutineSingletons) {
                                    List list9 = list;
                                    list2 = listTake2;
                                    objFirst3 = objFirst2;
                                    list3 = list9;
                                    EventWithSong eventWithSong = (EventWithSong) objFirst3;
                                    song = eventWithSong == null ? eventWithSong.song : null;
                                    arrayList = new ArrayList();
                                    if (song != null) {
                                        YouTube youTube = YouTube.INSTANCE;
                                        WatchEndpoint watchEndpoint = new WatchEndpoint(62, song.song.id, null, null);
                                        c02051.L$0 = list3;
                                        c02051.L$1 = list2;
                                        c02051.L$3 = arrayList;
                                        c02051.Z$0 = z;
                                        c02051.label = 5;
                                        objM1024next0E7RQCE = youTube.m1024next0E7RQCE(watchEndpoint, null, c02051);
                                        if (objM1024next0E7RQCE != coroutineSingletons) {
                                            List list10 = list3;
                                            list4 = list2;
                                            list5 = arrayList;
                                            list6 = list10;
                                            if (objM1024next0E7RQCE instanceof Result.Failure) {
                                                objM1024next0E7RQCE = null;
                                            }
                                            NextResult nextResult = (NextResult) objM1024next0E7RQCE;
                                            browseEndpoint = nextResult == null ? nextResult.relatedEndpoint : null;
                                            if (browseEndpoint != null) {
                                                YouTube youTube2 = YouTube.INSTANCE;
                                                c02051.L$0 = list6;
                                                c02051.L$1 = list4;
                                                c02051.L$3 = list5;
                                                c02051.Z$0 = z;
                                                c02051.label = 6;
                                                objM1031relatedgIAlus = youTube2.m1031relatedgIAlus(browseEndpoint, c02051);
                                                break;
                                            }
                                            List list11 = list6;
                                            arrayList = list5;
                                            list2 = list4;
                                            list3 = list11;
                                        }
                                    }
                                    ArrayList arrayListPlus = CollectionsKt.plus((Iterable) arrayList, (Collection) CollectionsKt.plus((Iterable) list2, (Collection) list3));
                                    HashSet hashSet = new HashSet();
                                    ArrayList arrayList2 = new ArrayList();
                                    size = arrayListPlus.size();
                                    i = 0;
                                    while (i < size) {
                                        Object obj2 = arrayListPlus.get(i);
                                        i++;
                                        if (hashSet.add(((Song) obj2).song.id)) {
                                            arrayList2.add(obj2);
                                        }
                                    }
                                    List mutableList = CollectionsKt.toMutableList((Iterable) arrayList2);
                                    Collections.shuffle(mutableList);
                                    listTake = CollectionsKt.take(mutableList, 20);
                                    if (listTake.isEmpty()) {
                                        List mutableList2 = CollectionsKt.toMutableList((Iterable) list3);
                                        Collections.shuffle(mutableList2);
                                        listTake = CollectionsKt.take(mutableList2, 20);
                                    }
                                    stateFlowImpl.getClass();
                                    stateFlowImpl.updateState(null, listTake);
                                }
                            }
                        }
                    } else if (iOrdinal != 1) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        break;
                    } else {
                        Flow flowLatestEvent2 = musicDatabase.$$delegate_0.latestEvent();
                        c02051.Z$0 = z;
                        c02051.label = 8;
                        objFirst3 = StateFlowKt.first(flowLatestEvent2, c02051);
                        if (objFirst3 != coroutineSingletons) {
                            EventWithSong eventWithSong2 = (EventWithSong) objFirst3;
                            song2 = eventWithSong2 == null ? eventWithSong2.song : null;
                            if (song2 != null) {
                                SongEntity songEntity = song2.song;
                                if (musicDatabase.hasRelatedSongs(songEntity.id)) {
                                    Flow relatedSongs = musicDatabase.getRelatedSongs(songEntity.id);
                                    c02051.L$0 = null;
                                    c02051.L$1 = stateFlowImpl;
                                    c02051.Z$0 = z;
                                    c02051.label = 9;
                                    objFirst3 = StateFlowKt.first(relatedSongs, c02051);
                                    sharedFlow = stateFlowImpl;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                }
                break;
            case 1:
                z = c02051.Z$0;
                ResultKt.throwOnFailure(objFirst3);
                iOrdinal = ((QuickPicks) objFirst3).ordinal();
                if (iOrdinal != 0) {
                }
                break;
            case 2:
                z = c02051.Z$0;
                ResultKt.throwOnFailure(objFirst3);
                List listFilterVideoSongs2 = CollectionsKt__IterablesKt.filterVideoSongs((List) objFirst3, z);
                Flow flowForgottenFavorites2 = musicDatabase.forgottenFavorites(System.currentTimeMillis());
                c02051.L$0 = listFilterVideoSongs2;
                c02051.Z$0 = z;
                c02051.label = 3;
                objFirst = StateFlowKt.first(flowForgottenFavorites2, c02051);
                if (objFirst != coroutineSingletons) {
                }
                break;
            case 3:
                z = c02051.Z$0;
                list = c02051.L$0;
                ResultKt.throwOnFailure(objFirst3);
                List listTake22 = CollectionsKt.take(CollectionsKt__IterablesKt.filterVideoSongs((List) objFirst3, z), 8);
                Flow flowLatestEvent3 = musicDatabase.$$delegate_0.latestEvent();
                c02051.L$0 = list;
                c02051.L$1 = listTake22;
                c02051.Z$0 = z;
                c02051.label = 4;
                objFirst2 = StateFlowKt.first(flowLatestEvent3, c02051);
                if (objFirst2 != coroutineSingletons) {
                }
                break;
            case 4:
                z = c02051.Z$0;
                list2 = (List) c02051.L$1;
                list3 = c02051.L$0;
                ResultKt.throwOnFailure(objFirst3);
                EventWithSong eventWithSong3 = (EventWithSong) objFirst3;
                if (eventWithSong3 == null) {
                }
                arrayList = new ArrayList();
                if (song != null) {
                }
                ArrayList arrayListPlus2 = CollectionsKt.plus((Iterable) arrayList, (Collection) CollectionsKt.plus((Iterable) list2, (Collection) list3));
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList22 = new ArrayList();
                size = arrayListPlus2.size();
                i = 0;
                while (i < size) {
                }
                List mutableList3 = CollectionsKt.toMutableList((Iterable) arrayList22);
                Collections.shuffle(mutableList3);
                listTake = CollectionsKt.take(mutableList3, 20);
                if (listTake.isEmpty()) {
                }
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, listTake);
                break;
            case 5:
                z = c02051.Z$0;
                list5 = c02051.L$3;
                list4 = (List) c02051.L$1;
                list6 = c02051.L$0;
                ResultKt.throwOnFailure(objFirst3);
                objM1024next0E7RQCE = ((Result) objFirst3).value;
                if (objM1024next0E7RQCE instanceof Result.Failure) {
                }
                NextResult nextResult2 = (NextResult) objM1024next0E7RQCE;
                if (nextResult2 == null) {
                }
                if (browseEndpoint != null) {
                }
                List list112 = list6;
                arrayList = list5;
                list2 = list4;
                list3 = list112;
                ArrayList arrayListPlus22 = CollectionsKt.plus((Iterable) arrayList, (Collection) CollectionsKt.plus((Iterable) list2, (Collection) list3));
                HashSet hashSet22 = new HashSet();
                ArrayList arrayList222 = new ArrayList();
                size = arrayListPlus22.size();
                i = 0;
                while (i < size) {
                }
                List mutableList32 = CollectionsKt.toMutableList((Iterable) arrayList222);
                Collections.shuffle(mutableList32);
                listTake = CollectionsKt.take(mutableList32, 20);
                if (listTake.isEmpty()) {
                }
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, listTake);
                break;
            case 6:
                z = c02051.Z$0;
                list5 = c02051.L$3;
                list4 = (List) c02051.L$1;
                list6 = c02051.L$0;
                ResultKt.throwOnFailure(objFirst3);
                objM1031relatedgIAlus = ((Result) objFirst3).value;
                if (!(objM1031relatedgIAlus instanceof Result.Failure)) {
                    list7 = list6;
                    arrayList = list5;
                    it = CollectionsKt.take(((RelatedPage) objM1031relatedgIAlus).songs, 10).iterator();
                    list8 = list4;
                    obj = objM1031relatedgIAlus;
                    if (!it.hasNext()) {
                        Flow flowSong = musicDatabase.$$delegate_0.song(((SongItem) it.next()).id);
                        c02051.L$0 = list7;
                        c02051.L$1 = list8;
                        c02051.L$3 = arrayList;
                        c02051.L$5 = obj;
                        c02051.L$8 = it;
                        c02051.Z$0 = z;
                        c02051.label = 7;
                        objFirst3 = StateFlowKt.first(flowSong, c02051);
                        break;
                    } else {
                        list2 = list8;
                        list3 = list7;
                        ArrayList arrayListPlus222 = CollectionsKt.plus((Iterable) arrayList, (Collection) CollectionsKt.plus((Iterable) list2, (Collection) list3));
                        HashSet hashSet222 = new HashSet();
                        ArrayList arrayList2222 = new ArrayList();
                        size = arrayListPlus222.size();
                        i = 0;
                        while (i < size) {
                        }
                        List mutableList322 = CollectionsKt.toMutableList((Iterable) arrayList2222);
                        Collections.shuffle(mutableList322);
                        listTake = CollectionsKt.take(mutableList322, 20);
                        if (listTake.isEmpty()) {
                        }
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, listTake);
                        break;
                    }
                }
                List list1122 = list6;
                arrayList = list5;
                list2 = list4;
                list3 = list1122;
                ArrayList arrayListPlus2222 = CollectionsKt.plus((Iterable) arrayList, (Collection) CollectionsKt.plus((Iterable) list2, (Collection) list3));
                HashSet hashSet2222 = new HashSet();
                ArrayList arrayList22222 = new ArrayList();
                size = arrayListPlus2222.size();
                i = 0;
                while (i < size) {
                }
                List mutableList3222 = CollectionsKt.toMutableList((Iterable) arrayList22222);
                Collections.shuffle(mutableList3222);
                listTake = CollectionsKt.take(mutableList3222, 20);
                if (listTake.isEmpty()) {
                }
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, listTake);
                break;
            case 7:
                z = c02051.Z$0;
                it = c02051.L$8;
                obj = c02051.L$5;
                arrayList = c02051.L$3;
                list8 = (List) c02051.L$1;
                list7 = c02051.L$0;
                ResultKt.throwOnFailure(objFirst3);
                Song song3 = (Song) objFirst3;
                if (song3 != null && (!z || !song3.song.isVideo)) {
                    arrayList.add(song3);
                }
                if (!it.hasNext()) {
                }
                break;
            case 8:
                z = c02051.Z$0;
                ResultKt.throwOnFailure(objFirst3);
                EventWithSong eventWithSong22 = (EventWithSong) objFirst3;
                if (eventWithSong22 == null) {
                }
                if (song2 != null) {
                }
                break;
            case 9:
                z = c02051.Z$0;
                SharedFlow sharedFlow2 = (MutableStateFlow) c02051.L$1;
                ResultKt.throwOnFailure(objFirst3);
                sharedFlow = sharedFlow2;
                List mutableList4 = CollectionsKt.toMutableList((Iterable) CollectionsKt__IterablesKt.filterVideoSongs((List) objFirst3, z));
                Collections.shuffle(mutableList4);
                List listTake3 = CollectionsKt.take(mutableList4, 20);
                StateFlowImpl stateFlowImpl2 = (StateFlowImpl) sharedFlow;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, listTake3);
                break;
            default:
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                break;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0287 A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:11:0x0028, B:22:0x004d, B:25:0x0065, B:26:0x0072, B:28:0x0078, B:29:0x0093, B:31:0x0099, B:32:0x00af, B:36:0x00ba, B:37:0x00e3, B:38:0x00e6, B:40:0x00f0, B:41:0x00f4, B:43:0x00fa, B:60:0x0121, B:61:0x0147, B:65:0x015a, B:66:0x0175, B:68:0x017b, B:69:0x018e, B:73:0x01a2, B:74:0x01b0, B:75:0x01d2, B:77:0x01d8, B:78:0x01eb, B:82:0x01f8, B:46:0x0105, B:49:0x010b, B:52:0x0111, B:83:0x0227, B:85:0x0238, B:87:0x023e, B:89:0x0251, B:91:0x0262, B:93:0x0275, B:94:0x0279, B:102:0x02be, B:104:0x02c6, B:95:0x0287, B:97:0x0298, B:99:0x02ab, B:100:0x02af, B:18:0x0038), top: B:109:0x0024 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getRandomItem(ContinuationImpl continuationImpl) {
        C02061 c02061;
        YTItem yTItem;
        if (continuationImpl instanceof C02061) {
            c02061 = (C02061) continuationImpl;
            int i = c02061.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02061.label = i - Integer.MIN_VALUE;
            } else {
                c02061 = new C02061(continuationImpl);
            }
        }
        Object obj = c02061.result;
        int i2 = c02061.label;
        StateFlowImpl stateFlowImpl = this.isRandomizing;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean bool = Boolean.TRUE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
                c02061.label = 1;
                Object objDelay = AwaitKt.delay(1000L, c02061);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objDelay == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<Song> list = (List) this.quickPicks.getValue();
            int i3 = 10;
            if (list != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (Song song : list) {
                    SongEntity songEntity = song.song;
                    String str = songEntity.id;
                    String str2 = songEntity.title;
                    List<ArtistEntity> list2 = song.artists;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, i3));
                    for (ArtistEntity artistEntity : list2) {
                        arrayList4.add(new com.metrolist.innertube.models.Artist(artistEntity.name, artistEntity.id));
                    }
                    String str3 = song.song.thumbnailUrl;
                    arrayList3.add(new SongItem(str, str2, arrayList4, null, null, null, null, null, str3 == null ? "" : str3, false, null, null, null, null, null, false, null, 130296));
                    i3 = 10;
                }
                arrayList.addAll(arrayList3);
            }
            List<LocalItem> list3 = (List) this.keepListening.getValue();
            if (list3 != null) {
                for (LocalItem localItem : list3) {
                    char c = localItem == null ? (char) 65535 : localItem instanceof Song ? (char) 0 : localItem instanceof Album ? (char) 1 : localItem instanceof Artist ? (char) 2 : (char) 65534;
                    if (c == 0) {
                        String str4 = ((Song) localItem).song.id;
                        String str5 = ((Song) localItem).song.title;
                        List<ArtistEntity> list4 = ((Song) localItem).artists;
                        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                        for (ArtistEntity artistEntity2 : list4) {
                            arrayList5.add(new com.metrolist.innertube.models.Artist(artistEntity2.name, artistEntity2.id));
                        }
                        String str6 = ((Song) localItem).song.thumbnailUrl;
                        arrayList.add(new SongItem(str4, str5, arrayList5, null, null, null, null, null, str6 == null ? "" : str6, false, null, null, null, null, null, false, null, 130296));
                    } else if (c == 1) {
                        String str7 = ((Album) localItem).album.id;
                        String str8 = ((Album) localItem).album.playlistId;
                        String str9 = str8 == null ? "" : str8;
                        String str10 = ((Album) localItem).album.title;
                        List<ArtistEntity> list5 = ((Album) localItem).artists;
                        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                        for (ArtistEntity artistEntity3 : list5) {
                            arrayList6.add(new com.metrolist.innertube.models.Artist(artistEntity3.name, artistEntity3.id));
                        }
                        Integer num = ((Album) localItem).album.year;
                        String str11 = ((Album) localItem).album.thumbnailUrl;
                        arrayList2.add(new AlbumItem(str7, str9, str10, (List) arrayList6, num, str11 == null ? "" : str11, false, 132));
                    } else if (c == 2) {
                        arrayList2.add(new ArtistItem(((Artist) localItem).artist.id, ((Artist) localItem).artist.name, ((Artist) localItem).artist.thumbnailUrl, (String) null, (WatchEndpoint) null, (WatchEndpoint) null, (WatchEndpoint) null, 152));
                    }
                }
            }
            arrayList2.addAll((Collection) this.allYtItems.getValue());
            if (arrayList.isEmpty()) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    if (hashSet.add(((YTItem) obj2).getId())) {
                        arrayList7.add(obj2);
                    }
                }
                List mutableList = CollectionsKt.toMutableList((Iterable) arrayList7);
                Collections.shuffle(mutableList);
                yTItem = (YTItem) CollectionsKt.firstOrNull(mutableList);
            } else {
                if (!arrayList2.isEmpty()) {
                    AbstractPlatformRandom abstractPlatformRandom = Random.defaultRandom;
                    if (Random.defaultRandom.getImpl().nextFloat() < 0.8f) {
                    }
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList8 = new ArrayList();
                int size2 = arrayList.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    if (hashSet2.add(((YTItem) obj3).getId())) {
                        arrayList8.add(obj3);
                    }
                }
                List mutableList2 = CollectionsKt.toMutableList((Iterable) arrayList8);
                Collections.shuffle(mutableList2);
                yTItem = (YTItem) CollectionsKt.firstOrNull(mutableList2);
            }
            if (yTItem == null && (yTItem = (YTItem) CollectionsKt.firstOrNull((List) arrayList)) == null) {
                yTItem = (YTItem) CollectionsKt.firstOrNull((List) arrayList2);
            }
            return yTItem;
        } finally {
            Boolean bool2 = Boolean.FALSE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object load(ContinuationImpl continuationImpl) {
        C02071 c02071;
        boolean z;
        LocalDateTime localDateTime;
        boolean z2;
        if (continuationImpl instanceof C02071) {
            c02071 = (C02071) continuationImpl;
            int i = c02071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02071.label = i - Integer.MIN_VALUE;
            } else {
                c02071 = new C02071(continuationImpl);
            }
        }
        C02071 c020712 = c02071;
        Object obj = c020712.result;
        int i2 = c020712.label;
        StateFlowImpl stateFlowImpl = this.isLoading;
        Continuation continuation = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Boolean bool = Boolean.TRUE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
            Context context = this.context;
            DataStore dataStore = UtilsKt.getDataStore(context);
            Preferences$Key preferences$Key = PreferenceKeysKt.HideExplicitKey;
            Boolean bool2 = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) UtilsKt.get(dataStore, preferences$Key, bool2)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideVideoSongsKey, bool2)).booleanValue();
            boolean zBooleanValue3 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideYoutubeShortsKey, bool2)).booleanValue();
            LocalDateTime localDateTimeMinusWeeks = LocalDateTime.now().minusWeeks(2L);
            C02082 c02082 = new C02082(this, zBooleanValue2, localDateTimeMinusWeeks, zBooleanValue, zBooleanValue3, (Continuation) null);
            c020712.L$0 = localDateTimeMinusWeeks;
            c020712.Z$0 = zBooleanValue;
            c020712.Z$1 = zBooleanValue2;
            c020712.label = 1;
            Object objCoroutineScope = AwaitKt.coroutineScope(c02082, c020712);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objCoroutineScope == coroutineSingletons) {
                return coroutineSingletons;
            }
            z = zBooleanValue2;
            localDateTime = localDateTimeMinusWeeks;
            z2 = zBooleanValue;
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = c020712.Z$1;
            z2 = c020712.Z$0;
            LocalDateTime localDateTime2 = c020712.L$0;
            ResultKt.throwOnFailure(obj);
            z = z3;
            localDateTime = localDateTime2;
        }
        List list = (List) this.quickPicks.getValue();
        List list2 = EmptyList.INSTANCE;
        if (list == null) {
            list = list2;
        }
        List list3 = (List) this.forgottenFavorites.getValue();
        if (list3 == null) {
            list3 = list2;
        }
        ArrayList arrayListPlus = CollectionsKt.plus((Iterable) list3, (Collection) list);
        List list4 = (List) this.keepListening.getValue();
        if (list4 != null) {
            list2 = list4;
        }
        ArrayList arrayListPlus2 = CollectionsKt.plus((Iterable) list2, (Collection) arrayListPlus);
        ArrayList arrayList = new ArrayList();
        int size = arrayListPlus2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayListPlus2.get(i3);
            i3++;
            LocalItem localItem = (LocalItem) obj2;
            if ((localItem instanceof Song) || (localItem instanceof Album)) {
                arrayList.add(obj2);
            }
        }
        StateFlowImpl stateFlowImpl2 = this.allLocalItems;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, arrayList);
        Boolean bool3 = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool3);
        CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
        AwaitKt.launch$default(viewModelScope, defaultIoScheduler, null, new AnonymousClass3(this, continuation, (byte) 5), 2);
        AwaitKt.launch$default(ViewModelKt.getViewModelScope(this), defaultIoScheduler, null, new AnonymousClass3(this, continuation, (byte) 6), 2);
        AwaitKt.launch$default(ViewModelKt.getViewModelScope(this), defaultIoScheduler, null, new Updater$checkForUpdate$2((Object) this, z2, continuation, (byte) 10), 2);
        AwaitKt.launch$default(ViewModelKt.getViewModelScope(this), defaultIoScheduler, null, new AnonymousClass7(localDateTime, z2, z, null), 2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadAccountInfo(Continuation continuation) {
        C02091 c02091;
        Object objM991accountInfoIoAF18A;
        if (continuation instanceof C02091) {
            c02091 = (C02091) continuation;
            int i = c02091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02091.label = i - Integer.MIN_VALUE;
            } else {
                c02091 = new C02091(continuation);
            }
        }
        Object obj = c02091.result;
        int i2 = c02091.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            YouTube youTube = YouTube.INSTANCE;
            c02091.label = 1;
            objM991accountInfoIoAF18A = youTube.m991accountInfoIoAF18A(c02091);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objM991accountInfoIoAF18A == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            objM991accountInfoIoAF18A = ((Result) obj).value;
        }
        if (!(objM991accountInfoIoAF18A instanceof Result.Failure)) {
            AccountInfo accountInfo = (AccountInfo) objM991accountInfoIoAF18A;
            this.accountName.setValue(accountInfo.name);
            this.accountImageUrl.setValue(accountInfo.thumbnailUrl);
        }
        Throwable thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM991accountInfoIoAF18A);
        if (thM1866exceptionOrNullimpl != null) {
            thM1866exceptionOrNullimpl.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadAccountPlaylists(Continuation continuation) {
        C02101 c02101;
        boolean z;
        Object obj;
        Object objCompletedPlaylist;
        boolean z2;
        Throwable thM1866exceptionOrNullimpl;
        if (continuation instanceof C02101) {
            c02101 = (C02101) continuation;
            int i = c02101.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02101.label = i - Integer.MIN_VALUE;
            } else {
                c02101 = new C02101(continuation);
            }
        }
        Object obj2 = c02101.result;
        int i2 = c02101.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            boolean zBooleanValue = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(this.context), PreferenceKeysKt.HideYoutubeShortsKey, Boolean.FALSE)).booleanValue();
            YouTube youTube = YouTube.INSTANCE;
            c02101.Z$0 = zBooleanValue;
            c02101.label = 1;
            Object objM1011library0E7RQCE = YouTube.INSTANCE.m1011library0E7RQCE("FEmusic_liked_playlists", 0, c02101);
            if (objM1011library0E7RQCE != coroutineSingletons) {
                z = zBooleanValue;
                obj = objM1011library0E7RQCE;
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = c02101.Z$0;
            ResultKt.throwOnFailure(obj2);
            objCompletedPlaylist = ((Result) obj2).value;
            if (!(objCompletedPlaylist instanceof Result.Failure)) {
                List list = ((LibraryPage) objCompletedPlaylist).items;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (obj3 instanceof PlaylistItem) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayListFilterNotNull = CollectionsKt.filterNotNull(arrayList);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayListFilterNotNull.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj4 = arrayListFilterNotNull.get(i3);
                    i3++;
                    if (!Intrinsics.areEqual(((PlaylistItem) obj4).id, "SE")) {
                        arrayList2.add(obj4);
                    }
                }
                List listFilterYoutubeShorts = HexFormatKt.filterYoutubeShorts(arrayList2, z2);
                StateFlowImpl stateFlowImpl = this.accountPlaylists;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, listFilterYoutubeShorts);
            }
            thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objCompletedPlaylist);
            if (thM1866exceptionOrNullimpl != null) {
                thM1866exceptionOrNullimpl.printStackTrace();
            }
            return Unit.INSTANCE;
        }
        z = c02101.Z$0;
        ResultKt.throwOnFailure(obj2);
        obj = ((Result) obj2).value;
        c02101.Z$0 = z;
        c02101.label = 2;
        objCompletedPlaylist = StringsKt__IndentKt.completedPlaylist(obj, c02101);
        if (objCompletedPlaylist != coroutineSingletons) {
            z2 = z;
            if (!(objCompletedPlaylist instanceof Result.Failure)) {
            }
            thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objCompletedPlaylist);
            if (thM1866exceptionOrNullimpl != null) {
            }
            return Unit.INSTANCE;
        }
        return coroutineSingletons;
    }

    public final void refresh() {
        StateFlowImpl stateFlowImpl = this.isRefreshing;
        if (((Boolean) stateFlowImpl.getValue()).booleanValue()) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
        AwaitKt.launch$default(viewModelScope, defaultIoScheduler, null, new C02111(null), 2);
        AwaitKt.launch$default(ViewModelKt.getViewModelScope(this), defaultIoScheduler, null, new AnonymousClass1(this, null, (byte) 2), 2);
    }

    public final void toggleChip(HomePage.Chip chip) {
        StateFlowImpl stateFlowImpl = this.homePage;
        StateFlowImpl stateFlowImpl2 = this.selectedChip;
        StateFlowImpl stateFlowImpl3 = this.previousHomePage;
        if (chip == null || (chip.equals(stateFlowImpl2.getValue()) && stateFlowImpl3.getValue() != null)) {
            stateFlowImpl.setValue(stateFlowImpl3.getValue());
            stateFlowImpl3.setValue(null);
            stateFlowImpl2.setValue(null);
        } else {
            if (stateFlowImpl2.getValue() == null) {
                stateFlowImpl3.setValue(stateFlowImpl.getValue());
            }
            CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            AwaitKt.launch$default(viewModelScope, DefaultIoScheduler.INSTANCE, null, new C02121(chip, null), 2);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$load$2, reason: invalid class name and case insensitive filesystem */
    public final class C02082 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Object $fromTimeStamp;
        public boolean $hideExplicit;
        public boolean $hideVideoSongs;
        public boolean $hideYoutubeShorts;
        public final /* synthetic */ byte $r8$classId = 3;
        public /* synthetic */ Object L$0;
        public Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02082(HomeViewModel homeViewModel, boolean z, LocalDateTime localDateTime, boolean z2, boolean z3, Continuation continuation) {
            super(2, continuation);
            this.this$0 = homeViewModel;
            this.$hideVideoSongs = z;
            this.$fromTimeStamp = localDateTime;
            this.$hideExplicit = z2;
            this.$hideYoutubeShorts = z3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.$fromTimeStamp;
            switch (b) {
                case 0:
                    C02082 c02082 = new C02082((HomeViewModel) this.this$0, this.$hideVideoSongs, (LocalDateTime) obj2, this.$hideExplicit, this.$hideYoutubeShorts, continuation);
                    c02082.L$0 = obj;
                    return c02082;
                case 1:
                    return new C02082((CoroutineContext) this.L$0, (RoomDatabase) this.this$0, this.$hideExplicit, this.$hideYoutubeShorts, (Function1) obj2, continuation);
                case 2:
                    return new C02082(this.$hideExplicit, (SongItem) this.L$0, (MusicDatabase) this.this$0, (SyncUtils) obj2, this.$hideYoutubeShorts, continuation);
                default:
                    C02082 c020822 = new C02082((CachePlaylistViewModel) obj2, continuation);
                    c020822.L$0 = obj;
                    return c020822;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 0:
                    ((C02082) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    return unit;
                case 1:
                    return ((C02082) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 2:
                    return ((C02082) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                default:
                    return ((C02082) create((CachePlaylistViewModel.Inputs) obj, (Continuation) obj2)).invokeSuspend(unit);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v2 */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r7v6 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object setVideoId;
            boolean z;
            boolean z2;
            CachedSongPartition cachedSongPartition;
            CachedSongPartition cachedSongPartition2;
            boolean z3;
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            byte b2 = 1;
            Object obj2 = this.$fromTimeStamp;
            String str = 0;
            str = 0;
            switch (b) {
                case 0:
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    HomeViewModel homeViewModel = (HomeViewModel) this.this$0;
                    AwaitKt.launch$default(coroutineScope, defaultIoScheduler, null, new AnonymousClass3(homeViewModel, str, (byte) 2), 2);
                    boolean z4 = this.$hideVideoSongs;
                    AwaitKt.launch$default(coroutineScope, defaultIoScheduler, null, new MusicService.C01701(homeViewModel, z4, null), 2);
                    AwaitKt.launch$default(coroutineScope, defaultIoScheduler, null, new SyncUtils$createPlaylist$1(homeViewModel, (LocalDateTime) obj2, z4, null), 2);
                    AwaitKt.launch$default(coroutineScope, defaultIoScheduler, null, new AnonymousClass4(homeViewModel, this.$hideExplicit, this.$hideVideoSongs, this.$hideYoutubeShorts, null), 2);
                    YouTube youTube = YouTube.INSTANCE;
                    if (((InnerTube.SessionSnapshot) YouTube.innerTube.innerTubeX.session.get()).cookie != null) {
                        AwaitKt.launch$default(coroutineScope, defaultIoScheduler, null, new AnonymousClass3(homeViewModel, str, (byte) 3), 2);
                        AwaitKt.launch$default(coroutineScope, defaultIoScheduler, null, new AnonymousClass3(homeViewModel, str, (byte) 4), 2);
                    }
                    return unit;
                case 1:
                    boolean z5 = this.$hideVideoSongs;
                    if (z5) {
                        if (z5) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    CoroutineContext coroutineContext = (CoroutineContext) this.L$0;
                    DBUtil__DBUtil_androidKt$performBlocking$1$1 dBUtil__DBUtil_androidKt$performBlocking$1$1 = new DBUtil__DBUtil_androidKt$performBlocking$1$1((RoomDatabase) this.this$0, this.$hideExplicit, this.$hideYoutubeShorts, (Function1) obj2, (Continuation) null);
                    this.$hideVideoSongs = true;
                    Object objWithContext = AwaitKt.withContext(coroutineContext, dBUtil__DBUtil_androidKt$performBlocking$1$1, this);
                    return objWithContext == coroutineSingletons ? coroutineSingletons : objWithContext;
                case 2:
                    SongItem songItem = (SongItem) this.L$0;
                    boolean z6 = this.$hideVideoSongs;
                    if (!z6) {
                        ResultKt.throwOnFailure(obj);
                        if (this.$hideExplicit) {
                            String str2 = songItem.setVideoId;
                            if (str2 == null) {
                                MusicDatabase musicDatabase = (MusicDatabase) this.this$0;
                                String str3 = songItem.id;
                                this.$hideVideoSongs = true;
                                setVideoId = musicDatabase.$$delegate_0.getSetVideoId(str3, this);
                                if (setVideoId == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                str = str2;
                            }
                        }
                        ((SyncUtils) obj2).saveEpisode(songItem.id, str, this.$hideYoutubeShorts);
                        return unit;
                    }
                    if (!z6) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    setVideoId = obj;
                    SetVideoIdEntity setVideoIdEntity = (SetVideoIdEntity) setVideoId;
                    if (setVideoIdEntity != null) {
                        str = setVideoIdEntity.setVideoId;
                    }
                    ((SyncUtils) obj2).saveEpisode(songItem.id, str, this.$hideYoutubeShorts);
                    return unit;
                default:
                    CachePlaylistViewModel cachePlaylistViewModel = (CachePlaylistViewModel) obj2;
                    CachePlaylistViewModel.Inputs inputs = (CachePlaylistViewModel.Inputs) this.L$0;
                    boolean z7 = this.$hideYoutubeShorts;
                    if (!z7) {
                        ResultKt.throwOnFailure(obj);
                        List<Song> list = inputs.flagged;
                        z = inputs.hideExplicit;
                        z2 = inputs.hideVideoSongs;
                        JobKt__JobKt$invokeOnCompletion$1 jobKt__JobKt$invokeOnCompletion$1 = new JobKt__JobKt$invokeOnCompletion$1(1, cachePlaylistViewModel, CachePlaylistViewModel.class, "cachedContentLength", "cachedContentLength(Lcom/metrolist/music/db/entities/Song;)Ljava/lang/Long;", 0, (byte) 4);
                        list.getClass();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (Song song : list) {
                            if (!song.song.isDownloaded) {
                                Long l = (Long) jobKt__JobKt$invokeOnCompletion$1.invoke(song);
                                if (l != null) {
                                    if (cachePlaylistViewModel.playerCache.isCached(0L, l.longValue(), song.song.id)) {
                                        arrayList.add(song);
                                    }
                                }
                                arrayList2.add(song);
                            }
                        }
                        cachedSongPartition = new CachedSongPartition(arrayList, arrayList2);
                        if (!arrayList2.isEmpty()) {
                            MusicDatabase musicDatabase2 = cachePlaylistViewModel.database;
                            InterruptibleKt$runInterruptible$2 interruptibleKt$runInterruptible$2 = new InterruptibleKt$runInterruptible$2(cachedSongPartition, str, (byte) 17);
                            this.L$0 = null;
                            this.this$0 = cachedSongPartition;
                            this.$hideVideoSongs = z;
                            this.$hideExplicit = z2;
                            this.$hideYoutubeShorts = true;
                            if (musicDatabase2.withTransaction(interruptibleKt$runInterruptible$2, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            cachedSongPartition2 = cachedSongPartition;
                            z3 = z;
                        }
                        return CollectionsKt__IterablesKt.filterVideoSongs(CollectionsKt__IterablesKt.filterExplicit(CollectionsKt.sortedWith(cachedSongPartition.stillCached, new LocalPlaylistViewModel$playlistSongs$2$invokeSuspend$$inlined$sortedBy$1(b2)), z), z2);
                    }
                    if (!z7) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z2 = this.$hideExplicit;
                    z3 = this.$hideVideoSongs;
                    cachedSongPartition2 = (CachedSongPartition) this.this$0;
                    ResultKt.throwOnFailure(obj);
                    z = z3;
                    cachedSongPartition = cachedSongPartition2;
                    return CollectionsKt__IterablesKt.filterVideoSongs(CollectionsKt__IterablesKt.filterExplicit(CollectionsKt.sortedWith(cachedSongPartition.stillCached, new LocalPlaylistViewModel$playlistSongs$2$invokeSuspend$$inlined$sortedBy$1(b2)), z), z2);
            }
        }

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$load$2$4, reason: invalid class name */
        public final class AnonymousClass4 extends SuspendLambda implements Function2 {
            public boolean $hideExplicit;
            public boolean $hideVideoSongs;
            public boolean $hideYoutubeShorts;
            public final /* synthetic */ byte $r8$classId = 0;
            public boolean label;
            public final /* synthetic */ ViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(HomeViewModel homeViewModel, boolean z, boolean z2, boolean z3, Continuation continuation) {
                super(2, continuation);
                this.this$0 = homeViewModel;
                this.$hideExplicit = z;
                this.$hideVideoSongs = z2;
                this.$hideYoutubeShorts = z3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                byte b = this.$r8$classId;
                ViewModel viewModel = this.this$0;
                switch (b) {
                    case 0:
                        return new AnonymousClass4((HomeViewModel) viewModel, this.$hideExplicit, this.$hideVideoSongs, this.$hideYoutubeShorts, continuation);
                    default:
                        return new AnonymousClass4((YouTubeBrowseViewModel) viewModel, continuation);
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
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(unit);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM987home0E7RQCE$default;
                boolean zBooleanValue;
                boolean zBooleanValue2;
                Object obj2;
                boolean z;
                byte b = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ViewModel viewModel = this.this$0;
                switch (b) {
                    case 0:
                        boolean z2 = this.label;
                        if (!z2) {
                            ResultKt.throwOnFailure(obj);
                            YouTube youTube = YouTube.INSTANCE;
                            this.label = true;
                            objM987home0E7RQCE$default = YouTube.m987home0E7RQCE$default(null, null, this, 3);
                            if (objM987home0E7RQCE$default == coroutineSingletons) {
                                break;
                            }
                        } else if (!z2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            break;
                        } else {
                            ResultKt.throwOnFailure(obj);
                            objM987home0E7RQCE$default = ((Result) obj).value;
                        }
                        HomeViewModel homeViewModel = (HomeViewModel) viewModel;
                        boolean z3 = this.$hideExplicit;
                        boolean z4 = this.$hideVideoSongs;
                        boolean z5 = this.$hideYoutubeShorts;
                        if (!(objM987home0E7RQCE$default instanceof Result.Failure)) {
                            HomePage homePage = (HomePage) objM987home0E7RQCE$default;
                            StateFlowImpl stateFlowImpl = homeViewModel.homePage;
                            List<HomePage.Section> list = homePage.sections;
                            ArrayList arrayList = new ArrayList();
                            for (HomePage.Section section : list) {
                                List listFilterYoutubeShorts = HexFormatKt.filterYoutubeShorts(HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(CollectionsKt.filterNotNull(section.items), z3), z4), z5);
                                HomePage.Section sectionCopy$default = listFilterYoutubeShorts.isEmpty() ? null : HomePage.Section.copy$default(section, listFilterYoutubeShorts);
                                if (sectionCopy$default != null) {
                                    arrayList.add(sectionCopy$default);
                                }
                            }
                            HomePage homePageCopy$default = HomePage.copy$default(homePage, null, arrayList, 5);
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, homePageCopy$default);
                        }
                        Throwable thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM987home0E7RQCE$default);
                        if (thM1866exceptionOrNullimpl != null) {
                            thM1866exceptionOrNullimpl.printStackTrace();
                            break;
                        }
                        break;
                    default:
                        YouTubeBrowseViewModel youTubeBrowseViewModel = (YouTubeBrowseViewModel) viewModel;
                        Context context = youTubeBrowseViewModel.context;
                        boolean z6 = this.$hideYoutubeShorts;
                        if (!z6) {
                            ResultKt.throwOnFailure(obj);
                            DataStore dataStore = UtilsKt.getDataStore(context);
                            Preferences$Key preferences$Key = PreferenceKeysKt.HideExplicitKey;
                            Boolean bool = Boolean.FALSE;
                            boolean zBooleanValue3 = ((Boolean) UtilsKt.get(dataStore, preferences$Key, bool)).booleanValue();
                            zBooleanValue = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideVideoSongsKey, bool)).booleanValue();
                            zBooleanValue2 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideYoutubeShortsKey, bool)).booleanValue();
                            YouTube youTube2 = YouTube.INSTANCE;
                            String str = youTubeBrowseViewModel.browseId;
                            String str2 = youTubeBrowseViewModel.params;
                            this.label = zBooleanValue3;
                            this.$hideExplicit = zBooleanValue;
                            this.$hideVideoSongs = zBooleanValue2;
                            this.$hideYoutubeShorts = true;
                            Object objM1001browse0E7RQCE = youTube2.m1001browse0E7RQCE(str, str2, this);
                            if (objM1001browse0E7RQCE == coroutineSingletons) {
                                break;
                            } else {
                                obj2 = objM1001browse0E7RQCE;
                                z = zBooleanValue3;
                            }
                        } else if (!z6) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            break;
                        } else {
                            zBooleanValue2 = this.$hideVideoSongs;
                            zBooleanValue = this.$hideExplicit;
                            z = this.label;
                            ResultKt.throwOnFailure(obj);
                            obj2 = ((Result) obj).value;
                        }
                        if (!(obj2 instanceof Result.Failure)) {
                            BrowseResult browseResult = (BrowseResult) obj2;
                            StateFlowImpl stateFlowImpl2 = youTubeBrowseViewModel.result;
                            if (z) {
                                List<BrowseResult.Item> list2 = browseResult.items;
                                ArrayList arrayList2 = new ArrayList();
                                for (BrowseResult.Item item : list2) {
                                    List listFilterExplicit = HexFormatKt.filterExplicit(item.items, true);
                                    BrowseResult.Item item2 = listFilterExplicit.isEmpty() ? null : new BrowseResult.Item(item.title, listFilterExplicit);
                                    if (item2 != null) {
                                        arrayList2.add(item2);
                                    }
                                }
                                browseResult = new BrowseResult(browseResult.title, arrayList2);
                            } else {
                                browseResult.getClass();
                            }
                            if (zBooleanValue) {
                                List<BrowseResult.Item> list3 = browseResult.items;
                                ArrayList arrayList3 = new ArrayList();
                                for (BrowseResult.Item item3 : list3) {
                                    List listFilterVideoSongs = HexFormatKt.filterVideoSongs(item3.items, true);
                                    BrowseResult.Item item4 = listFilterVideoSongs.isEmpty() ? null : new BrowseResult.Item(item3.title, listFilterVideoSongs);
                                    if (item4 != null) {
                                        arrayList3.add(item4);
                                    }
                                }
                                browseResult = new BrowseResult(browseResult.title, arrayList3);
                            }
                            if (zBooleanValue2) {
                                List<BrowseResult.Item> list4 = browseResult.items;
                                ArrayList arrayList4 = new ArrayList();
                                for (BrowseResult.Item item5 : list4) {
                                    List listFilterYoutubeShorts2 = HexFormatKt.filterYoutubeShorts(item5.items, true);
                                    BrowseResult.Item item6 = listFilterYoutubeShorts2.isEmpty() ? null : new BrowseResult.Item(item5.title, listFilterYoutubeShorts2);
                                    if (item6 != null) {
                                        arrayList4.add(item6);
                                    }
                                }
                                browseResult = new BrowseResult(browseResult.title, arrayList4);
                            }
                            stateFlowImpl2.getClass();
                            stateFlowImpl2.updateState(null, browseResult);
                        }
                        Throwable thM1866exceptionOrNullimpl2 = Result.m1866exceptionOrNullimpl(obj2);
                        if (thM1866exceptionOrNullimpl2 != null) {
                            thM1866exceptionOrNullimpl2.printStackTrace();
                            break;
                        }
                        break;
                }
                return unit;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(YouTubeBrowseViewModel youTubeBrowseViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = youTubeBrowseViewModel;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02082(CachePlaylistViewModel cachePlaylistViewModel, Continuation continuation) {
            super(2, continuation);
            this.$fromTimeStamp = cachePlaylistViewModel;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02082(CoroutineContext coroutineContext, RoomDatabase roomDatabase, boolean z, boolean z2, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.L$0 = coroutineContext;
            this.this$0 = roomDatabase;
            this.$hideExplicit = z;
            this.$hideYoutubeShorts = z2;
            this.$fromTimeStamp = function1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02082(boolean z, SongItem songItem, MusicDatabase musicDatabase, SyncUtils syncUtils, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.$hideExplicit = z;
            this.L$0 = songItem;
            this.this$0 = musicDatabase;
            this.$fromTimeStamp = syncUtils;
            this.$hideYoutubeShorts = z2;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.HomeViewModel$getDailyDiscover$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ boolean $hideVideoSongs;
        public final /* synthetic */ Object $items;
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ Object $seeds;
        public /* synthetic */ Object L$0;
        public Object L$2;
        public boolean label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState, LazyListState lazyListState, MutableState mutableState, List list, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 3;
            this.L$2 = parcelableSnapshotMutableIntState;
            this.L$0 = lazyListState;
            this.$items = mutableState;
            this.$seeds = list;
            this.$hideVideoSongs = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.$items;
            Object obj3 = this.$seeds;
            switch (b) {
                case 0:
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2((List) obj3, (List) obj2, this.$hideVideoSongs, continuation);
                    anonymousClass2.L$0 = obj;
                    return anonymousClass2;
                case 1:
                    return new AnonymousClass2(this.$hideVideoSongs, (Context) this.L$2, (String) this.L$0, (String) obj3, (MutableState) obj2, continuation, (byte) 1);
                case 2:
                    return new AnonymousClass2(this.$hideVideoSongs, (MutableState) this.L$2, (MutableState) this.L$0, (SnapshotStateMap) obj3, (State) obj2, continuation, (byte) 2);
                case 3:
                    return new AnonymousClass2((ParcelableSnapshotMutableIntState) this.L$2, (LazyListState) this.L$0, (MutableState) obj2, (List) obj3, this.$hideVideoSongs, continuation);
                case 4:
                    return new AnonymousClass2(this.$hideVideoSongs, (MutableState) this.L$2, (MutableState) this.L$0, (Function1) obj3, (Function1) obj2, continuation, (byte) 4);
                case 5:
                    return new AnonymousClass2(this.$hideVideoSongs, (MutableState) this.L$2, (MutableState) this.L$0, (MutableState) obj3, (MusicDatabase) obj2, continuation, (byte) 5);
                default:
                    return new AnonymousClass2(this.$hideVideoSongs, (MutableState) this.L$2, (MutableState) this.L$0, (SnapshotStateList) obj3, (MusicDatabase) obj2, continuation, (byte) 6);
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
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Iterator it;
            Object objWithContext;
            byte b = this.$r8$classId;
            EmptySet emptySet = EmptySet.INSTANCE;
            byte b2 = 2;
            boolean z = this.$hideVideoSongs;
            Object obj2 = this.$items;
            Object obj3 = this.$seeds;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            Unit unit = Unit.INSTANCE;
            Continuation continuation = null;
            switch (b) {
                case 0:
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    boolean z2 = this.label;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        List<Song> list = (List) obj3;
                        List list2 = (List) obj2;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        for (Song song : list) {
                            DefaultScheduler defaultScheduler = Dispatchers.Default;
                            arrayList.add(AwaitKt.launch$default(coroutineScope, DefaultIoScheduler.INSTANCE, null, new HomeViewModel$getDailyDiscover$2$1$1(song, list2, z, null), 2));
                        }
                        it = arrayList.iterator();
                    } else if (!z2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        it = (Iterator) this.L$2;
                        ResultKt.throwOnFailure(obj);
                    }
                    while (it.hasNext()) {
                        Job job = (Job) it.next();
                        this.L$0 = null;
                        this.L$2 = it;
                        this.label = true;
                        if (job.join(this) == coroutineSingletons) {
                            break;
                        }
                    }
                    break;
                case 1:
                    MutableState mutableState = (MutableState) obj2;
                    Context context = (Context) this.L$2;
                    boolean z3 = this.label;
                    if (!z3) {
                        ResultKt.throwOnFailure(obj);
                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                        ContextExtKt$isSyncEnabled$1 contextExtKt$isSyncEnabled$1 = new ContextExtKt$isSyncEnabled$1(context, continuation, b2);
                        this.label = true;
                        objWithContext = AwaitKt.withContext(defaultIoScheduler, contextExtKt$isSyncEnabled$1, this);
                        if (objWithContext == coroutineSingletons) {
                        }
                    } else if (!z3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        objWithContext = obj;
                    }
                    boolean zBooleanValue = ((Boolean) objWithContext).booleanValue();
                    if (!z && !((Boolean) mutableState.getValue()).booleanValue()) {
                        Toast.makeText(context, (String) this.L$0, 0).show();
                    } else if (zBooleanValue) {
                        mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                    } else {
                        Toast.makeText(context, (String) obj3, 0).show();
                    }
                    break;
                case 2:
                    MutableState mutableState2 = (MutableState) this.L$0;
                    MutableState mutableState3 = (MutableState) this.L$2;
                    boolean z4 = this.label;
                    if (!z4) {
                        ResultKt.throwOnFailure(obj);
                        if (z && !((List) mutableState3.getValue()).isEmpty()) {
                            mutableState2.setValue(Boolean.TRUE);
                            SafeFlow safeFlowSnapshotFlow = Stack.snapshotFlow(new GapComposer$$ExternalSyntheticLambda0((SnapshotStateMap) obj3, (State) obj2, mutableState3, (byte) 14));
                            DiscordRpcManager.C01441 c01441 = new DiscordRpcManager.C01441(b2, continuation, (byte) 6);
                            this.label = true;
                            if (StateFlowKt.first(safeFlowSnapshotFlow, c01441, this) == coroutineSingletons) {
                            }
                        }
                        break;
                    } else if (!z4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    mutableState2.setValue(Boolean.FALSE);
                    break;
                case 3:
                    boolean z5 = this.label;
                    if (!z5) {
                        ResultKt.throwOnFailure(obj);
                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) this.L$2;
                        int i = OriginalLyricsKt.$r8$clinit;
                        int intValue = parcelableSnapshotMutableIntState.getIntValue();
                        this.label = true;
                        if (OriginalLyricsKt.OriginalLyrics$performSmoothPageScroll((LazyListState) this.L$0, (MutableState) obj2, (List) obj3, this.$hideVideoSongs, intValue, 1500, this) == coroutineSingletons) {
                        }
                    } else if (!z5) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    break;
                case 4:
                    MutableState mutableState4 = (MutableState) this.L$0;
                    boolean z6 = this.label;
                    if (!z6) {
                        ResultKt.throwOnFailure(obj);
                        if (z && !((List) ((MutableState) this.L$2).getValue()).isEmpty() && ((List) mutableState4.getValue()) == null) {
                            DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                            DefaultIoScheduler defaultIoScheduler2 = DefaultIoScheduler.INSTANCE;
                            NavHostKt$NavHost$29$1 navHostKt$NavHost$29$1 = new NavHostKt$NavHost$29$1(obj3, obj2, (Object) mutableState4, (Continuation) null, (byte) 8);
                            this.label = true;
                            if (AwaitKt.withContext(defaultIoScheduler2, navHostKt$NavHost$29$1, this) == coroutineSingletons) {
                            }
                        }
                    } else if (!z6) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    break;
                case 5:
                    boolean z7 = this.label;
                    if (!z7) {
                        ResultKt.throwOnFailure(obj);
                        MutableState mutableState5 = (MutableState) this.L$2;
                        if (z) {
                            List list3 = (List) mutableState5.getValue();
                            if (list3 != null) {
                                DefaultScheduler defaultScheduler4 = Dispatchers.Default;
                                DefaultIoScheduler defaultIoScheduler3 = DefaultIoScheduler.INSTANCE;
                                QueueKt$Queue$5$4$1$1$4$1$1$1 queueKt$Queue$5$4$1$1$4$1$1$1 = new QueueKt$Queue$5$4$1$1$4$1$1$1((MutableState) obj3, (MusicDatabase) obj2, list3, (MutableState) this.L$0, (Continuation) null);
                                this.label = true;
                                if (AwaitKt.withContext(defaultIoScheduler3, queueKt$Queue$5$4$1$1$4$1$1$1, this) == coroutineSingletons) {
                                }
                            }
                        } else {
                            mutableState5.setValue(null);
                            ((MutableState) this.L$0).setValue(emptySet);
                        }
                    } else if (!z7) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    break;
                default:
                    MutableState mutableState6 = (MutableState) this.L$0;
                    boolean z8 = this.label;
                    if (!z8) {
                        ResultKt.throwOnFailure(obj);
                        MutableState mutableState7 = (MutableState) this.L$2;
                        if (z) {
                            mutableState7.setValue(emptySet);
                            if (!((List) mutableState6.getValue()).isEmpty()) {
                                DefaultScheduler defaultScheduler5 = Dispatchers.Default;
                                DefaultIoScheduler defaultIoScheduler4 = DefaultIoScheduler.INSTANCE;
                                QueueKt$Queue$5$4$1$1$4$1$1$1 queueKt$Queue$5$4$1$1$4$1$1$12 = new QueueKt$Queue$5$4$1$1$4$1$1$1((SnapshotStateList) obj3, mutableState6, (MusicDatabase) obj2, (MutableState) this.L$2, (Continuation) null);
                                this.label = true;
                                if (AwaitKt.withContext(defaultIoScheduler4, queueKt$Queue$5$4$1$1$4$1$1$12, this) == coroutineSingletons) {
                                }
                            }
                        } else {
                            mutableState7.setValue(emptySet);
                        }
                    } else if (!z8) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    break;
            }
            return unit;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List list, List list2, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 0;
            this.$seeds = list;
            this.$items = list2;
            this.$hideVideoSongs = z;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(boolean z, Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$hideVideoSongs = z;
            this.L$2 = obj;
            this.L$0 = obj2;
            this.$seeds = obj3;
            this.$items = obj4;
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
    }
}
