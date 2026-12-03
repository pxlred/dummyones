package com.metrolist.music.viewmodels;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import coil3.ImageLoader$Builder$$ExternalSyntheticLambda1;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.pages.AlbumPage;
import com.metrolist.innertube.pages.ArtistPage;
import com.metrolist.music.constants.ArtistSortType;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Album;
import com.metrolist.music.db.entities.Artist;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.UtilsKt;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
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
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedLazily;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/metrolist/music/viewmodels/LibraryMixViewModel;", "Landroidx/lifecycle/ViewModel;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LibraryMixViewModel extends ViewModel {
    public final StateFlowImpl _isRefreshing;
    public final StateFlowImpl _searchQuery;
    public final ReadonlyStateFlow albums;
    public final ReadonlyStateFlow artists;
    public final ReadonlyStateFlow debouncedSearchQuery;
    public final ReadonlyStateFlow isRefreshing;
    public final ReadonlyStateFlow playlists;
    public final ReadonlyStateFlow searchQuery;
    public final ReadonlyStateFlow songs;
    public final ImageLoader$Builder$$ExternalSyntheticLambda1 syncAllLibrary;
    public final SyncUtils syncUtils;
    public final Flow topValue;

    public LibraryMixViewModel(Context context, MusicDatabase musicDatabase, SyncUtils syncUtils) {
        musicDatabase.getClass();
        syncUtils.getClass();
        this.syncUtils = syncUtils;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isRefreshing = stateFlowImplMutableStateFlow;
        this.isRefreshing = StateFlowKt.asStateFlow(stateFlowImplMutableStateFlow);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow("");
        this._searchQuery = stateFlowImplMutableStateFlow2;
        this.searchQuery = StateFlowKt.asStateFlow(stateFlowImplMutableStateFlow2);
        Flow flowDebounce = StateFlowKt.debounce(stateFlowImplMutableStateFlow2, 300L);
        CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        StartedLazily startedLazily = SharingStarted.Companion.Lazily;
        this.debouncedSearchQuery = StateFlowKt.stateIn(flowDebounce, viewModelScope, startedLazily, "");
        this.syncAllLibrary = new ImageLoader$Builder$$ExternalSyntheticLambda1((byte) 19, this);
        this.topValue = StateFlowKt.distinctUntilChanged(new HomeViewModel$special$$inlined$map$1(UtilsKt.getDataStore(context).getData(), (byte) 9));
        Flow flowArtistsBookmarked = musicDatabase.$$delegate_0.artistsBookmarked(ArtistSortType.CREATE_DATE, true);
        CloseableCoroutineScope viewModelScope2 = ViewModelKt.getViewModelScope(this);
        EmptyList emptyList = EmptyList.INSTANCE;
        this.artists = StateFlowKt.stateIn(flowArtistsBookmarked, viewModelScope2, startedLazily, emptyList);
        Continuation continuation = null;
        this.albums = StateFlowKt.stateIn(FlowKt__MergeKt.transformLatest(StateFlowKt.distinctUntilChanged(new HomeViewModel$special$$inlined$map$1(UtilsKt.getDataStore(context).getData(), (byte) 10)), new PlaylistsViewModel$special$$inlined$flatMapLatest$1(continuation, musicDatabase, (byte) 3)), ViewModelKt.getViewModelScope(this), startedLazily, emptyList);
        this.songs = StateFlowKt.stateIn(FlowKt__MergeKt.transformLatest(StateFlowKt.distinctUntilChanged(new HomeViewModel$special$$inlined$map$1(UtilsKt.getDataStore(context).getData(), (byte) 11)), new PlaylistsViewModel$special$$inlined$flatMapLatest$1(continuation, musicDatabase, (byte) 4)), ViewModelKt.getViewModelScope(this), startedLazily, emptyList);
        this.playlists = StateFlowKt.stateIn(FlowKt__MergeKt.transformLatest(StateFlowKt.distinctUntilChanged(new HomeViewModel$special$$inlined$map$1(UtilsKt.getDataStore(context).getData(), (byte) 12)), new PlaylistsViewModel$special$$inlined$flatMapLatest$1(continuation, musicDatabase, (byte) 5)), ViewModelKt.getViewModelScope(this), startedLazily, emptyList);
        CloseableCoroutineScope viewModelScope3 = ViewModelKt.getViewModelScope(this);
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
        AwaitKt.launch$default(viewModelScope3, defaultIoScheduler, null, new AnonymousClass1(this, musicDatabase, continuation, (byte) 0), 2);
        AwaitKt.launch$default(ViewModelKt.getViewModelScope(this), defaultIoScheduler, null, new AnonymousClass1(this, musicDatabase, continuation, (byte) 1), 2);
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.LibraryMixViewModel$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ MusicDatabase $database;
        public final /* synthetic */ byte $r8$classId;
        public boolean label;
        public final /* synthetic */ LibraryMixViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(LibraryMixViewModel libraryMixViewModel, MusicDatabase musicDatabase, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = libraryMixViewModel;
            this.$database = musicDatabase;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            MusicDatabase musicDatabase = this.$database;
            LibraryMixViewModel libraryMixViewModel = this.this$0;
            switch (b) {
                case 0:
                    return new AnonymousClass1(libraryMixViewModel, musicDatabase, continuation, (byte) 0);
                default:
                    return new AnonymousClass1(libraryMixViewModel, musicDatabase, continuation, (byte) 1);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
                case 0:
                    ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
            }
            return coroutineSingletons;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            MusicDatabase musicDatabase = this.$database;
            LibraryMixViewModel libraryMixViewModel = this.this$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            switch (b) {
                case 0:
                    boolean z = this.label;
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = libraryMixViewModel.albums;
                        C00111 c00111 = new C00111(musicDatabase, (byte) 0);
                        this.label = true;
                        if (readonlyStateFlow.$$delegate_0.collect(c00111, this) == coroutineSingletons) {
                        }
                    } else if (!z) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                    break;
                default:
                    boolean z2 = this.label;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow2 = libraryMixViewModel.artists;
                        C00111 c001112 = new C00111(musicDatabase, (byte) 3);
                        this.label = true;
                        if (readonlyStateFlow2.$$delegate_0.collect(c001112, this) == coroutineSingletons) {
                        }
                    } else if (!z2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                    break;
            }
            return null;
        }

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        /* renamed from: com.metrolist.music.viewmodels.LibraryMixViewModel$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00111 implements FlowCollector {
            public final /* synthetic */ MusicDatabase $database;
            public final /* synthetic */ byte $r8$classId;

            public /* synthetic */ C00111(MusicDatabase musicDatabase, byte b) {
                this.$r8$classId = b;
                this.$database = musicDatabase;
            }

            /* JADX WARN: Removed duplicated region for block: B:103:0x024a  */
            /* JADX WARN: Removed duplicated region for block: B:118:0x029d  */
            /* JADX WARN: Removed duplicated region for block: B:123:0x02be  */
            /* JADX WARN: Removed duplicated region for block: B:126:0x02d0  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00d2  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0173  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0192  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01af  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x0202  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x0223  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x0234  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x02b6 -> B:121:0x02ba). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ca -> B:32:0x00ce). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x018a -> B:64:0x018e). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x021b -> B:91:0x021f). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(List list, Continuation continuation) {
                LibraryMixViewModel$1$1$emit$1 libraryMixViewModel$1$1$emit$1;
                Iterator it;
                LibraryAlbumsViewModel$1$1$emit$1 libraryAlbumsViewModel$1$1$emit$1;
                Iterator it2;
                LibraryArtistsViewModel$1$1$emit$1 libraryArtistsViewModel$1$1$emit$1;
                Iterator it3;
                LibraryMixViewModel$2$1$emit$1 libraryMixViewModel$2$1$emit$1;
                Iterator it4;
                byte b = this.$r8$classId;
                byte b2 = 2;
                int i = 0;
                Unit unit = Unit.INSTANCE;
                MusicDatabase musicDatabase = this.$database;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                switch (b) {
                    case 0:
                        if (continuation instanceof LibraryMixViewModel$1$1$emit$1) {
                            libraryMixViewModel$1$1$emit$1 = (LibraryMixViewModel$1$1$emit$1) continuation;
                            int i2 = libraryMixViewModel$1$1$emit$1.label;
                            if ((i2 & Integer.MIN_VALUE) != 0) {
                                libraryMixViewModel$1$1$emit$1.label = i2 - Integer.MIN_VALUE;
                            } else {
                                libraryMixViewModel$1$1$emit$1 = new LibraryMixViewModel$1$1$emit$1(this, continuation);
                            }
                        }
                        Object obj = libraryMixViewModel$1$1$emit$1.result;
                        int i3 = libraryMixViewModel$1$1$emit$1.label;
                        if (i3 == 0) {
                            ResultKt.throwOnFailure(obj);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : list) {
                                if (((Album) obj2).album.songCount == 0) {
                                    arrayList.add(obj2);
                                }
                            }
                            it = CollectionsKt.take(arrayList, 5).iterator();
                            if (it.hasNext()) {
                            }
                        } else if (i3 != 1) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            break;
                        } else {
                            Album album = libraryMixViewModel$1$1$emit$1.L$5;
                            it = libraryMixViewModel$1$1$emit$1.L$3;
                            MusicDatabase musicDatabase2 = libraryMixViewModel$1$1$emit$1.L$2;
                            ResultKt.throwOnFailure(obj);
                            Object objM996album0E7RQCE = ((Result) obj).value;
                            musicDatabase = musicDatabase2;
                            if (!(objM996album0E7RQCE instanceof Result.Failure)) {
                                musicDatabase.query(new AlbumViewModel$1$$ExternalSyntheticLambda0(album, (AlbumPage) objM996album0E7RQCE, (byte) 3));
                            }
                            Throwable thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM996album0E7RQCE);
                            if (thM1866exceptionOrNullimpl != null) {
                                thM1866exceptionOrNullimpl.printStackTrace();
                            }
                            if (it.hasNext()) {
                                album = (Album) it.next();
                                YouTube youTube = YouTube.INSTANCE;
                                String str = album.album.id;
                                libraryMixViewModel$1$1$emit$1.L$2 = musicDatabase;
                                libraryMixViewModel$1$1$emit$1.L$3 = it;
                                libraryMixViewModel$1$1$emit$1.L$5 = album;
                                libraryMixViewModel$1$1$emit$1.label = 1;
                                objM996album0E7RQCE = YouTube.INSTANCE.m996album0E7RQCE(str, true, libraryMixViewModel$1$1$emit$1);
                                if (objM996album0E7RQCE == coroutineSingletons) {
                                    break;
                                }
                                if (!(objM996album0E7RQCE instanceof Result.Failure)) {
                                }
                                Throwable thM1866exceptionOrNullimpl2 = Result.m1866exceptionOrNullimpl(objM996album0E7RQCE);
                                if (thM1866exceptionOrNullimpl2 != null) {
                                }
                                if (it.hasNext()) {
                                }
                            }
                        }
                        break;
                    case 1:
                        if (continuation instanceof LibraryAlbumsViewModel$1$1$emit$1) {
                            libraryAlbumsViewModel$1$1$emit$1 = (LibraryAlbumsViewModel$1$1$emit$1) continuation;
                            int i4 = libraryAlbumsViewModel$1$1$emit$1.label;
                            if ((i4 & Integer.MIN_VALUE) != 0) {
                                libraryAlbumsViewModel$1$1$emit$1.label = i4 - Integer.MIN_VALUE;
                            } else {
                                libraryAlbumsViewModel$1$1$emit$1 = new LibraryAlbumsViewModel$1$1$emit$1(this, continuation);
                            }
                        }
                        Object obj3 = libraryAlbumsViewModel$1$1$emit$1.result;
                        int i5 = libraryAlbumsViewModel$1$1$emit$1.label;
                        if (i5 == 0) {
                            ResultKt.throwOnFailure(obj3);
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj4 : list) {
                                if (((Album) obj4).album.songCount == 0) {
                                    arrayList2.add(obj4);
                                }
                            }
                            it2 = CollectionsKt.take(arrayList2, 5).iterator();
                            if (it2.hasNext()) {
                            }
                        } else if (i5 != 1) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            break;
                        } else {
                            Album album2 = libraryAlbumsViewModel$1$1$emit$1.L$5;
                            it2 = libraryAlbumsViewModel$1$1$emit$1.L$3;
                            MusicDatabase musicDatabase3 = libraryAlbumsViewModel$1$1$emit$1.L$2;
                            ResultKt.throwOnFailure(obj3);
                            Object objM996album0E7RQCE2 = ((Result) obj3).value;
                            musicDatabase = musicDatabase3;
                            if (!(objM996album0E7RQCE2 instanceof Result.Failure)) {
                                musicDatabase.query(new AlbumViewModel$1$$ExternalSyntheticLambda0(album2, (AlbumPage) objM996album0E7RQCE2, b2));
                            }
                            Throwable thM1866exceptionOrNullimpl3 = Result.m1866exceptionOrNullimpl(objM996album0E7RQCE2);
                            if (thM1866exceptionOrNullimpl3 != null) {
                                thM1866exceptionOrNullimpl3.printStackTrace();
                            }
                            if (it2.hasNext()) {
                                album2 = (Album) it2.next();
                                YouTube youTube2 = YouTube.INSTANCE;
                                String str2 = album2.album.id;
                                libraryAlbumsViewModel$1$1$emit$1.L$2 = musicDatabase;
                                libraryAlbumsViewModel$1$1$emit$1.L$3 = it2;
                                libraryAlbumsViewModel$1$1$emit$1.L$5 = album2;
                                libraryAlbumsViewModel$1$1$emit$1.label = 1;
                                objM996album0E7RQCE2 = YouTube.INSTANCE.m996album0E7RQCE(str2, true, libraryAlbumsViewModel$1$1$emit$1);
                                if (objM996album0E7RQCE2 == coroutineSingletons) {
                                    break;
                                }
                                if (!(objM996album0E7RQCE2 instanceof Result.Failure)) {
                                }
                                Throwable thM1866exceptionOrNullimpl32 = Result.m1866exceptionOrNullimpl(objM996album0E7RQCE2);
                                if (thM1866exceptionOrNullimpl32 != null) {
                                }
                                if (it2.hasNext()) {
                                }
                            }
                        }
                        break;
                    case 2:
                        if (continuation instanceof LibraryArtistsViewModel$1$1$emit$1) {
                            libraryArtistsViewModel$1$1$emit$1 = (LibraryArtistsViewModel$1$1$emit$1) continuation;
                            int i6 = libraryArtistsViewModel$1$1$emit$1.label;
                            if ((i6 & Integer.MIN_VALUE) != 0) {
                                libraryArtistsViewModel$1$1$emit$1.label = i6 - Integer.MIN_VALUE;
                            } else {
                                libraryArtistsViewModel$1$1$emit$1 = new LibraryArtistsViewModel$1$1$emit$1(this, continuation);
                            }
                        }
                        Object obj5 = libraryArtistsViewModel$1$1$emit$1.result;
                        int i7 = libraryArtistsViewModel$1$1$emit$1.label;
                        if (i7 == 0) {
                            ResultKt.throwOnFailure(obj5);
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator it5 = list.iterator();
                            while (it5.hasNext()) {
                                arrayList3.add(((Artist) it5.next()).artist);
                            }
                            ArrayList arrayList4 = new ArrayList();
                            int size = arrayList3.size();
                            while (i < size) {
                                Object obj6 = arrayList3.get(i);
                                i++;
                                ArtistEntity artistEntity = (ArtistEntity) obj6;
                                if (artistEntity.thumbnailUrl == null || Duration.between(artistEntity.lastUpdateTime, LocalDateTime.now()).compareTo(Duration.ofDays(10L)) > 0) {
                                    arrayList4.add(obj6);
                                }
                            }
                            it3 = CollectionsKt.take(arrayList4, 5).iterator();
                            if (it3.hasNext()) {
                            }
                        } else if (i7 != 1) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            break;
                        } else {
                            ArtistEntity artistEntity2 = libraryArtistsViewModel$1$1$emit$1.L$5;
                            it3 = libraryArtistsViewModel$1$1$emit$1.L$3;
                            MusicDatabase musicDatabase4 = libraryArtistsViewModel$1$1$emit$1.L$2;
                            ResultKt.throwOnFailure(obj5);
                            Object objM998artistgIAlus = ((Result) obj5).value;
                            musicDatabase = musicDatabase4;
                            if (!(objM998artistgIAlus instanceof Result.Failure)) {
                                musicDatabase.query(new StatsViewModel$1$1$$ExternalSyntheticLambda0(artistEntity2, (ArtistPage) objM998artistgIAlus, (byte) 1));
                            }
                            if (it3.hasNext()) {
                                artistEntity2 = (ArtistEntity) it3.next();
                                YouTube youTube3 = YouTube.INSTANCE;
                                String str3 = artistEntity2.id;
                                libraryArtistsViewModel$1$1$emit$1.L$2 = musicDatabase;
                                libraryArtistsViewModel$1$1$emit$1.L$3 = it3;
                                libraryArtistsViewModel$1$1$emit$1.L$5 = artistEntity2;
                                libraryArtistsViewModel$1$1$emit$1.label = 1;
                                objM998artistgIAlus = youTube3.m998artistgIAlus(str3, libraryArtistsViewModel$1$1$emit$1);
                                if (objM998artistgIAlus == coroutineSingletons) {
                                    break;
                                }
                                if (!(objM998artistgIAlus instanceof Result.Failure)) {
                                }
                                if (it3.hasNext()) {
                                }
                            }
                        }
                        break;
                    default:
                        if (continuation instanceof LibraryMixViewModel$2$1$emit$1) {
                            libraryMixViewModel$2$1$emit$1 = (LibraryMixViewModel$2$1$emit$1) continuation;
                            int i8 = libraryMixViewModel$2$1$emit$1.label;
                            if ((i8 & Integer.MIN_VALUE) != 0) {
                                libraryMixViewModel$2$1$emit$1.label = i8 - Integer.MIN_VALUE;
                            } else {
                                libraryMixViewModel$2$1$emit$1 = new LibraryMixViewModel$2$1$emit$1(this, continuation);
                            }
                        }
                        Object obj7 = libraryMixViewModel$2$1$emit$1.result;
                        int i9 = libraryMixViewModel$2$1$emit$1.label;
                        if (i9 == 0) {
                            ResultKt.throwOnFailure(obj7);
                            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator it6 = list.iterator();
                            while (it6.hasNext()) {
                                arrayList5.add(((Artist) it6.next()).artist);
                            }
                            ArrayList arrayList6 = new ArrayList();
                            int size2 = arrayList5.size();
                            while (i < size2) {
                                Object obj8 = arrayList5.get(i);
                                i++;
                                ArtistEntity artistEntity3 = (ArtistEntity) obj8;
                                if (artistEntity3.thumbnailUrl == null || Duration.between(artistEntity3.lastUpdateTime, LocalDateTime.now()).compareTo(Duration.ofDays(10L)) > 0) {
                                    arrayList6.add(obj8);
                                }
                            }
                            it4 = CollectionsKt.take(arrayList6, 5).iterator();
                            if (it4.hasNext()) {
                            }
                        } else if (i9 != 1) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            break;
                        } else {
                            ArtistEntity artistEntity4 = libraryMixViewModel$2$1$emit$1.L$5;
                            it4 = libraryMixViewModel$2$1$emit$1.L$3;
                            MusicDatabase musicDatabase5 = libraryMixViewModel$2$1$emit$1.L$2;
                            ResultKt.throwOnFailure(obj7);
                            Object objM998artistgIAlus2 = ((Result) obj7).value;
                            musicDatabase = musicDatabase5;
                            if (!(objM998artistgIAlus2 instanceof Result.Failure)) {
                                musicDatabase.query(new StatsViewModel$1$1$$ExternalSyntheticLambda0(artistEntity4, (ArtistPage) objM998artistgIAlus2, (byte) 2));
                            }
                            if (it4.hasNext()) {
                                artistEntity4 = (ArtistEntity) it4.next();
                                YouTube youTube4 = YouTube.INSTANCE;
                                String str4 = artistEntity4.id;
                                libraryMixViewModel$2$1$emit$1.L$2 = musicDatabase;
                                libraryMixViewModel$2$1$emit$1.L$3 = it4;
                                libraryMixViewModel$2$1$emit$1.L$5 = artistEntity4;
                                libraryMixViewModel$2$1$emit$1.label = 1;
                                objM998artistgIAlus2 = youTube4.m998artistgIAlus(str4, libraryMixViewModel$2$1$emit$1);
                                if (objM998artistgIAlus2 == coroutineSingletons) {
                                    break;
                                }
                                if (!(objM998artistgIAlus2 instanceof Result.Failure)) {
                                }
                                if (it4.hasNext()) {
                                }
                            }
                        }
                        break;
                }
                return null;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                }
                return emit((List) obj, continuation);
            }
        }
    }
}
