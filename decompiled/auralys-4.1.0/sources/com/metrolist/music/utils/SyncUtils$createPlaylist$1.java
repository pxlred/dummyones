package com.metrolist.music.utils;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.animation.CrossfadeKt$$ExternalSyntheticLambda3;
import androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.material3.AnalogTimePickerState;
import androidx.compose.material3.TimePickerState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.node.Ref;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.compose.DialogNavigator;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.AccountInfo;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.lastfm.LastFM;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.DatabaseDao;
import com.metrolist.music.db.DatabaseDao$$ExternalSyntheticLambda0;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Album;
import com.metrolist.music.db.entities.Artist;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.db.entities.PlaylistSong;
import com.metrolist.music.db.entities.PodcastEntity;
import com.metrolist.music.db.entities.SearchHistory;
import com.metrolist.music.db.entities.SetVideoIdEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.MediaLibrarySessionCallback;
import com.metrolist.music.playback.MusicService;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.playback.queues.ListQueue;
import com.metrolist.music.ui.component.BottomSheetState;
import com.metrolist.music.ui.component.OriginalLyricsKt;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda60;
import com.metrolist.music.ui.menu.SongMenuKt$SongMenu$14$1$5$1$8$4$1$1$$ExternalSyntheticLambda0;
import com.metrolist.music.ui.screens.AuthData;
import com.metrolist.music.viewmodels.HomeViewModel;
import com.yalantis.ucrop.R;
import io.ktor.util.cio.FileChannelsKt$$ExternalSyntheticLambda1;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SyncUtils$createPlaylist$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $onCreated;
    public Object $playlist;
    public final /* synthetic */ byte $r8$classId = 1;
    public final /* synthetic */ boolean $syncWithYouTube;
    public Object L$0;
    public byte label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncUtils$createPlaylist$1(boolean z, PlaylistEntity playlistEntity, SyncUtils syncUtils, CrossfadeKt$$ExternalSyntheticLambda3 crossfadeKt$$ExternalSyntheticLambda3, Continuation continuation) {
        super(2, continuation);
        this.$syncWithYouTube = z;
        this.$playlist = playlistEntity;
        this.this$0 = syncUtils;
        this.$onCreated = crossfadeKt$$ExternalSyntheticLambda3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$onCreated;
        Object obj3 = this.this$0;
        switch (b) {
            case 0:
                SyncUtils$createPlaylist$1 syncUtils$createPlaylist$1 = new SyncUtils$createPlaylist$1(this.$syncWithYouTube, (PlaylistEntity) this.$playlist, (SyncUtils) obj3, (CrossfadeKt$$ExternalSyntheticLambda3) obj2, continuation);
                syncUtils$createPlaylist$1.L$0 = obj;
                return syncUtils$createPlaylist$1;
            default:
                return new SyncUtils$createPlaylist$1((HomeViewModel) obj3, (LocalDateTime) obj2, this.$syncWithYouTube, continuation);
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
        return ((SyncUtils$createPlaylist$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object failure;
        String str;
        HandlerContext handlerContext;
        AnonymousClass1 anonymousClass1;
        Object objCreatePlaylist;
        Object objFirst;
        List listTake;
        Object objFirst2;
        List listTake2;
        Object objFirst3;
        List list;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        boolean z = this.$syncWithYouTube;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Object obj2 = this.this$0;
        Object obj3 = this.$onCreated;
        switch (b) {
            case 0:
                PlaylistEntity playlistEntity = (PlaylistEntity) this.$playlist;
                byte b2 = this.label;
                Continuation continuation = null;
                try {
                } catch (Throwable th) {
                    failure = new Result.Failure(th);
                }
                if (b2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (z) {
                        YouTube youTube = YouTube.INSTANCE;
                        String str2 = playlistEntity.name;
                        this.L$0 = null;
                        this.label = (byte) 1;
                        objCreatePlaylist = youTube.createPlaylist(str2, this);
                        if (objCreatePlaylist == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    PlaylistEntity playlistEntityCopy$default = PlaylistEntity.copy$default(playlistEntity, null, str, null, false, null, null, null, null, null, null, (z || str == null) ? false : true, 8187);
                    MusicDatabase musicDatabase = ((SyncUtils) obj2).database;
                    musicDatabase.getClass();
                    musicDatabase.$$delegate_0.insert(playlistEntityCopy$default);
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    handlerContext = MainDispatcherLoader.dispatcher;
                    anonymousClass1 = new AnonymousClass1(obj3, (Object) playlistEntityCopy$default, (Object) str, continuation, (byte) 0);
                    this.L$0 = null;
                    this.label = (byte) 2;
                    if (AwaitKt.withContext(handlerContext, anonymousClass1, this) != coroutineSingletons) {
                        return unit;
                    }
                    return coroutineSingletons;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                objCreatePlaylist = obj;
                failure = (String) objCreatePlaylist;
                if (Result.m1866exceptionOrNullimpl(failure) != null) {
                    Timber.Forest.getClass();
                    ConnectionPool.e$1(new Object[0]);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                String str3 = (String) failure;
                str = (str3 == null || StringsKt.isBlank(str3)) ? null : str3;
                if (z) {
                    PlaylistEntity playlistEntityCopy$default2 = PlaylistEntity.copy$default(playlistEntity, null, str, null, false, null, null, null, null, null, null, (z || str == null) ? false : true, 8187);
                    MusicDatabase musicDatabase2 = ((SyncUtils) obj2).database;
                    musicDatabase2.getClass();
                    musicDatabase2.$$delegate_0.insert(playlistEntityCopy$default2);
                    DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                    handlerContext = MainDispatcherLoader.dispatcher;
                    anonymousClass1 = new AnonymousClass1(obj3, (Object) playlistEntityCopy$default2, (Object) str, continuation, (byte) 0);
                    this.L$0 = null;
                    this.label = (byte) 2;
                    if (AwaitKt.withContext(handlerContext, anonymousClass1, this) != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            default:
                LocalDateTime localDateTime = (LocalDateTime) obj3;
                HomeViewModel homeViewModel = (HomeViewModel) obj2;
                MusicDatabase musicDatabase3 = homeViewModel.database;
                byte b3 = this.label;
                if (b3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    localDateTime.getClass();
                    LocalDateTime localDateTimeNow = LocalDateTime.now();
                    musicDatabase3.getClass();
                    Flow flowMostPlayedSongs = musicDatabase3.$$delegate_0.mostPlayedSongs(localDateTime, 15, 5, localDateTimeNow);
                    this.label = (byte) 1;
                    objFirst = StateFlowKt.first(flowMostPlayedSongs, this);
                    if (objFirst != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 != 3) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        List list2 = (List) this.$playlist;
                        list = (List) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        listTake2 = list2;
                        objFirst3 = obj;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : (Iterable) objFirst3) {
                            Artist artist = (Artist) obj4;
                            if (artist.artist.isYouTubeArtist() && artist.artist.thumbnailUrl != null) {
                                arrayList.add(obj4);
                            }
                        }
                        List mutableList = CollectionsKt.toMutableList((Iterable) arrayList);
                        Collections.shuffle(mutableList);
                        List listTake3 = CollectionsKt.take(mutableList, 5);
                        StateFlowImpl stateFlowImpl = homeViewModel.keepListening;
                        List mutableList2 = CollectionsKt.toMutableList((Iterable) CollectionsKt.plus((Iterable) listTake3, (Collection) CollectionsKt.plus((Iterable) listTake2, (Collection) list)));
                        Collections.shuffle(mutableList2);
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, mutableList2);
                        return unit;
                    }
                    listTake = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objFirst2 = obj;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : (Iterable) objFirst2) {
                        if (((Album) obj5).album.thumbnailUrl != null) {
                            arrayList2.add(obj5);
                        }
                    }
                    List mutableList3 = CollectionsKt.toMutableList((Iterable) arrayList2);
                    Collections.shuffle(mutableList3);
                    listTake2 = CollectionsKt.take(mutableList3, 5);
                    localDateTime.getClass();
                    Flow flowMostPlayedArtists$default = DatabaseDao.mostPlayedArtists$default(musicDatabase3, localDateTime, 0, null, 14);
                    this.L$0 = listTake;
                    this.$playlist = listTake2;
                    this.label = (byte) 3;
                    objFirst3 = StateFlowKt.first(flowMostPlayedArtists$default, this);
                    if (objFirst3 != coroutineSingletons) {
                        list = listTake;
                        ArrayList arrayList3 = new ArrayList();
                        while (r0.hasNext()) {
                        }
                        List mutableList4 = CollectionsKt.toMutableList((Iterable) arrayList3);
                        Collections.shuffle(mutableList4);
                        List listTake32 = CollectionsKt.take(mutableList4, 5);
                        StateFlowImpl stateFlowImpl2 = homeViewModel.keepListening;
                        List mutableList22 = CollectionsKt.toMutableList((Iterable) CollectionsKt.plus((Iterable) listTake32, (Collection) CollectionsKt.plus((Iterable) listTake2, (Collection) list)));
                        Collections.shuffle(mutableList22);
                        stateFlowImpl2.getClass();
                        stateFlowImpl2.updateState(null, mutableList22);
                        return unit;
                    }
                    return coroutineSingletons;
                }
                ResultKt.throwOnFailure(obj);
                objFirst = obj;
                List mutableList5 = CollectionsKt.toMutableList((Iterable) CollectionsKt__IterablesKt.filterVideoSongs((List) objFirst, z));
                Collections.shuffle(mutableList5);
                listTake = CollectionsKt.take(mutableList5, 10);
                localDateTime.getClass();
                Flow flowMostPlayedAlbums$default = DatabaseDao.mostPlayedAlbums$default(musicDatabase3, localDateTime, 8, null, 8);
                this.L$0 = listTake;
                this.label = (byte) 2;
                objFirst2 = StateFlowKt.first(flowMostPlayedAlbums$default, this);
                if (objFirst2 != coroutineSingletons) {
                    ArrayList arrayList22 = new ArrayList();
                    while (r5.hasNext()) {
                    }
                    List mutableList32 = CollectionsKt.toMutableList((Iterable) arrayList22);
                    Collections.shuffle(mutableList32);
                    listTake2 = CollectionsKt.take(mutableList32, 5);
                    localDateTime.getClass();
                    Flow flowMostPlayedArtists$default2 = DatabaseDao.mostPlayedArtists$default(musicDatabase3, localDateTime, 0, null, 14);
                    this.L$0 = listTake;
                    this.$playlist = listTake2;
                    this.label = (byte) 3;
                    objFirst3 = StateFlowKt.first(flowMostPlayedArtists$default2, this);
                    if (objFirst3 != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.utils.SyncUtils$createPlaylist$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Object $browseId;
        public final /* synthetic */ Object $createdPlaylist;
        public /* synthetic */ Object $onCreated;
        public final /* synthetic */ byte $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Context context, String str, Object obj, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$onCreated = context;
            this.$browseId = str;
            this.$createdPlaylist = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.$browseId;
            Object obj3 = this.$createdPlaylist;
            switch (b) {
                case 0:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 0);
                case 1:
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1((PointerInputScope) obj3, (TextDragObserver) obj2, continuation, (byte) 1);
                    anonymousClass1.$onCreated = obj;
                    return anonymousClass1;
                case 2:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 2);
                case 3:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 3);
                case 4:
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1((BottomSheetState) obj3, (PlayerConnection) obj2, continuation, (byte) 4);
                    anonymousClass12.$onCreated = obj;
                    return anonymousClass12;
                case 5:
                    AnonymousClass1 anonymousClass13 = new AnonymousClass1((MusicDatabase) obj3, (String) obj2, continuation, (byte) 5);
                    anonymousClass13.$onCreated = obj;
                    return anonymousClass13;
                case 6:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 6);
                case 7:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 7);
                case 8:
                    return new AnonymousClass1((Context) this.$onCreated, (String) obj2, obj3, continuation, (byte) 8);
                case 9:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 9);
                case 10:
                    return new AnonymousClass1((Context) this.$onCreated, (String) obj2, obj3, continuation, (byte) 10);
                case 11:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 11);
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 12);
                case 13:
                    AnonymousClass1 anonymousClass14 = new AnonymousClass1((AuthData) obj3, (AccountInfo) obj2, continuation, (byte) 13);
                    anonymousClass14.$onCreated = obj;
                    return anonymousClass14;
                case 14:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 14);
                case 15:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 15);
                case 16:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 16);
                case 17:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 17);
                case 18:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 18);
                case 19:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 19);
                case 20:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 20);
                case 21:
                    AnonymousClass1 anonymousClass15 = new AnonymousClass1((Preferences$Key) obj3, obj2, continuation, (byte) 21);
                    anonymousClass15.$onCreated = obj;
                    return anonymousClass15;
                case 22:
                    return new AnonymousClass1(this.$onCreated, obj3, obj2, continuation, (byte) 22);
                default:
                    AnonymousClass1 anonymousClass16 = new AnonymousClass1((SongEntity) obj3, (SongItem) obj2, continuation, (byte) 23);
                    anonymousClass16.$onCreated = obj;
                    return anonymousClass16;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 0:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 1:
                    break;
                case 2:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 3:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 4:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 5:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 6:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 7:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 8:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 9:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 10:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 11:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 13:
                    ((AnonymousClass1) create((MutablePreferences) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 14:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 15:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 16:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 17:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 18:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 19:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 20:
                    ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 21:
                    ((AnonymousClass1) create((MutablePreferences) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 22:
                    ((AnonymousClass1) create((MusicDatabase) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass1) create((MusicDatabase) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
            }
            return unit;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:115:0x02f0  */
        /* JADX WARN: Removed duplicated region for block: B:160:0x03b2  */
        /* JADX WARN: Removed duplicated region for block: B:166:0x03ce  */
        /* JADX WARN: Removed duplicated region for block: B:289:0x0304 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:300:0x03c9 A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r5v2, types: [androidx.media3.common.MediaItem] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object playerSafe;
            Object failure;
            Object failure2;
            Iterator it;
            Object next;
            Object next2;
            Iterator it2;
            Object next3;
            Pair pair;
            SongItem songItem;
            Object next4;
            String strM;
            byte b = 2;
            boolean z = true;
            boolean z2 = true;
            boolean z3 = true;
            str = null;
            String str = null;
            int i = 0;
            boolean z4 = false;
            switch (this.$r8$classId) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ((CrossfadeKt$$ExternalSyntheticLambda3) this.$onCreated).invoke(((PlaylistEntity) this.$createdPlaylist).id, Boolean.valueOf(((String) this.$browseId) != null));
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.$onCreated;
                    CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
                    PointerInputScope pointerInputScope = (PointerInputScope) this.$createdPlaylist;
                    TextDragObserver textDragObserver = (TextDragObserver) this.$browseId;
                    AwaitKt.launch$default(coroutineScope, null, coroutineStart, new CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1(pointerInputScope, textDragObserver, continuation, z ? 1 : 0), 1);
                    return AwaitKt.launch$default(coroutineScope, null, coroutineStart, new CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1(pointerInputScope, textDragObserver, continuation, b), 1);
                case 2:
                    TimePickerState timePickerState = (TimePickerState) this.$browseId;
                    AnalogTimePickerState analogTimePickerState = (AnalogTimePickerState) this.$createdPlaylist;
                    ResultKt.throwOnFailure(obj);
                    Ref ref = (Ref) this.$onCreated;
                    Boolean bool = ref.value;
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool, bool2)) {
                        analogTimePickerState.setHour(timePickerState.getHour());
                        analogTimePickerState.setMinute(timePickerState.getMinute());
                    }
                    ref.value = bool2;
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    Set<NavBackStackEntry> set = (Set) ((MutableState) this.$onCreated).getValue();
                    DialogNavigator dialogNavigator = (DialogNavigator) this.$createdPlaylist;
                    SnapshotStateList snapshotStateList = (SnapshotStateList) this.$browseId;
                    for (NavBackStackEntry navBackStackEntry : set) {
                        if (!((List) dialogNavigator.getState().backStack.$$delegate_0.getValue()).contains(navBackStackEntry) && !snapshotStateList.contains(navBackStackEntry)) {
                            dialogNavigator.getState().markTransitionComplete(navBackStackEntry);
                        }
                    }
                    return Unit.INSTANCE;
                case 4:
                    Unit unit = Unit.INSTANCE;
                    BottomSheetState bottomSheetState = (BottomSheetState) this.$createdPlaylist;
                    ResultKt.throwOnFailure(obj);
                    PlayerConnection playerConnection = (PlayerConnection) this.$browseId;
                    if (playerConnection != null) {
                        try {
                            playerSafe = playerConnection.getPlayerSafe();
                        } catch (Throwable th) {
                            failure = new Result.Failure(th);
                        }
                    } else {
                        playerSafe = null;
                    }
                    failure = playerSafe;
                    boolean z5 = failure instanceof Result.Failure;
                    Object obj2 = failure;
                    if (z5) {
                        obj2 = null;
                    }
                    ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) obj2;
                    if ((exoPlayerImpl != null ? exoPlayerImpl.getCurrentMediaItem() : null) == null) {
                        if (!bottomSheetState.isDismissed()) {
                            bottomSheetState.dismiss();
                        }
                    } else if (bottomSheetState.isDismissed()) {
                        bottomSheetState.collapseSoft();
                    }
                    return unit;
                case 5:
                    Unit unit2 = Unit.INSTANCE;
                    ResultKt.throwOnFailure(obj);
                    MusicDatabase musicDatabase = (MusicDatabase) this.$createdPlaylist;
                    String str2 = (String) this.$browseId;
                    try {
                        musicDatabase.$$delegate_0.insert(new SearchHistory(0L, str2));
                        failure2 = unit2;
                    } catch (Throwable th2) {
                        failure2 = new Result.Failure(th2);
                    }
                    if (Result.m1866exceptionOrNullimpl(failure2) != null) {
                        Timber.Forest.tag("MainActivity");
                        ConnectionPool.w$1(str2);
                    }
                    return unit2;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    MusicService musicService = ((MediaLibrarySessionCallback) this.$onCreated).service;
                    if (musicService == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("service");
                        throw null;
                    }
                    SongEntity songEntity = ((Song) this.$createdPlaylist).song;
                    ListQueue listQueue = new ListQueue(songEntity.title, (List) this.$browseId, 0, 0L, 12, null);
                    String str3 = songEntity.title;
                    boolean z6 = MusicService.isRunning;
                    musicService.currentQueue = listQueue;
                    musicService.queueTitle = str3;
                    musicService.originalQueueSize = 0;
                    return Unit.INSTANCE;
                case 7:
                    ResultKt.throwOnFailure(obj);
                    ((MusicService) this.$onCreated).getDatabase().updateArtistThumbnail(((ArtistEntity) this.$createdPlaylist).id, (String) this.$browseId);
                    return Unit.INSTANCE;
                case 8:
                    Long l = (Long) this.$createdPlaylist;
                    String str4 = (String) this.$browseId;
                    ResultKt.throwOnFailure(obj);
                    MusicService musicService2 = (MusicService) this.$onCreated;
                    MediaItem currentMediaItem = musicService2.player.getCurrentMediaItem();
                    if (Intrinsics.areEqual(currentMediaItem != null ? currentMediaItem.mediaId : null, str4)) {
                        musicService2.player.seekToCurrentItem(l.longValue());
                        Timber.Forest.tag("MusicService");
                        ConnectionPool.d(new Object[0]);
                    }
                    return Unit.INSTANCE;
                case 9:
                    ResultKt.throwOnFailure(obj);
                    ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) this.$onCreated;
                    if (parcelableSnapshotMutableIntState.getIntValue() != -1 && ((Boolean) ((MutableState) this.$createdPlaylist).getValue()).booleanValue()) {
                        ((ParcelableSnapshotMutableIntState) this.$browseId).setIntValue(parcelableSnapshotMutableIntState.getIntValue());
                    }
                    return Unit.INSTANCE;
                case 10:
                    ResultKt.throwOnFailure(obj);
                    MutableState mutableState = (MutableState) this.$createdPlaylist;
                    int i2 = OriginalLyricsKt.$r8$clinit;
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        Toast.makeText((Context) this.$onCreated, (String) this.$browseId, 0).show();
                        mutableState.setValue(Boolean.FALSE);
                    }
                    return Unit.INSTANCE;
                case 11:
                    MusicDatabase musicDatabase2 = (MusicDatabase) this.$onCreated;
                    ResultKt.throwOnFailure(obj);
                    try {
                        musicDatabase2.insert((MediaMetadata) this.$createdPlaylist, new DatabaseDao$$ExternalSyntheticLambda0(z4 ? 1 : 0));
                        musicDatabase2.query(new SongMenuKt$$ExternalSyntheticLambda60((SongEntity) this.$browseId, z2 ? 1 : 0));
                    } catch (Exception e) {
                        Timber.Forest.tag("Exception");
                        e.toString();
                        ConnectionPool.e(new Object[0]);
                    }
                    return Unit.INSTANCE;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    ResultKt.throwOnFailure(obj);
                    Toast.makeText((Context) this.$onCreated, R.string.delete_uploaded_song_failed, 0).show();
                    MutableState mutableState2 = (MutableState) this.$createdPlaylist;
                    Boolean bool3 = Boolean.FALSE;
                    mutableState2.setValue(bool3);
                    ((MutableState) this.$browseId).setValue(bool3);
                    return Unit.INSTANCE;
                case 13:
                    MutablePreferences mutablePreferences = (MutablePreferences) this.$onCreated;
                    ResultKt.throwOnFailure(obj);
                    Preferences$Key preferences$Key = PreferenceKeysKt.InnerTubeCookieKey;
                    AuthData authData = (AuthData) this.$createdPlaylist;
                    mutablePreferences.set(preferences$Key, authData.cookie);
                    mutablePreferences.set(PreferenceKeysKt.VisitorDataKey, authData.visitorData);
                    mutablePreferences.set(PreferenceKeysKt.DataSyncIdKey, authData.dataSyncId);
                    mutablePreferences.set(PreferenceKeysKt.InnerTubeAuthUserKey, authData.authUser);
                    Preferences$Key preferences$Key2 = PreferenceKeysKt.AccountNameKey;
                    AccountInfo accountInfo = (AccountInfo) this.$browseId;
                    mutablePreferences.set(preferences$Key2, accountInfo.name);
                    Preferences$Key preferences$Key3 = PreferenceKeysKt.AccountEmailKey;
                    String str5 = accountInfo.email;
                    if (str5 == null) {
                        str5 = "";
                    }
                    mutablePreferences.set(preferences$Key3, str5);
                    Preferences$Key preferences$Key4 = PreferenceKeysKt.AccountChannelHandleKey;
                    String str6 = accountInfo.channelHandle;
                    mutablePreferences.set(preferences$Key4, str6 != null ? str6 : "");
                    return Unit.INSTANCE;
                case 14:
                    ResultKt.throwOnFailure(obj);
                    MusicDatabase musicDatabase3 = (MusicDatabase) this.$onCreated;
                    PodcastEntity podcastEntity = (PodcastEntity) this.$browseId;
                    musicDatabase3.query(new SongMenuKt$SongMenu$14$1$5$1$8$4$1$1$$ExternalSyntheticLambda0(podcastEntity, z3 ? 1 : 0));
                    ((SyncUtils) this.$createdPlaylist).savePodcast(podcastEntity.id, false);
                    return Unit.INSTANCE;
                case 15:
                    MutableState mutableState3 = (MutableState) this.$browseId;
                    ResultKt.throwOnFailure(obj);
                    SnapshotStateList snapshotStateList2 = (SnapshotStateList) this.$onCreated;
                    MutableState mutableState4 = (MutableState) this.$createdPlaylist;
                    int size = snapshotStateList2.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i3 = size - 1;
                            int iIntValue = ((Number) snapshotStateList2.get(size)).intValue();
                            Iterator it3 = ((List) mutableState4.getValue()).iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next2 = it3.next();
                                    if (((PlaylistSong) next2).map.id == iIntValue) {
                                    }
                                } else {
                                    next2 = null;
                                }
                            }
                            if (next2 == null) {
                                snapshotStateList2.remove(new Integer(iIntValue));
                            }
                            if (i3 >= 0) {
                                size = i3;
                            }
                        }
                    }
                    if (((Integer) mutableState3.getValue()) != null) {
                        List list = (List) mutableState4.getValue();
                        if (list == null || !list.isEmpty()) {
                            Iterator it4 = list.iterator();
                            while (it4.hasNext()) {
                                int i4 = ((PlaylistSong) it4.next()).map.id;
                                Integer num = (Integer) mutableState3.getValue();
                                if (num != null && i4 == num.intValue()) {
                                }
                            }
                            it = ((List) mutableState4.getValue()).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = null;
                                } else {
                                    next = it.next();
                                    if (snapshotStateList2.contains(new Integer(((PlaylistSong) next).map.id))) {
                                    }
                                }
                            }
                            PlaylistSong playlistSong = (PlaylistSong) next;
                            mutableState3.setValue(playlistSong != null ? new Integer(playlistSong.map.id) : null);
                        } else {
                            it = ((List) mutableState4.getValue()).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                }
                            }
                            PlaylistSong playlistSong2 = (PlaylistSong) next;
                            mutableState3.setValue(playlistSong2 != null ? new Integer(playlistSong2.map.id) : null);
                        }
                    }
                    return Unit.INSTANCE;
                case 16:
                    MutableState mutableState5 = (MutableState) this.$browseId;
                    ResultKt.throwOnFailure(obj);
                    SnapshotStateList snapshotStateList3 = (SnapshotStateList) this.$onCreated;
                    List list2 = (List) this.$createdPlaylist;
                    int size2 = snapshotStateList3.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i5 = size2 - 1;
                            String str7 = (String) snapshotStateList3.get(size2);
                            Iterator it5 = list2.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    next4 = it5.next();
                                    if (Intrinsics.areEqual(((SongItem) ((Pair) next4).second).id, str7)) {
                                    }
                                } else {
                                    next4 = null;
                                }
                            }
                            if (next4 == null) {
                                snapshotStateList3.remove(str7);
                            }
                            if (i5 >= 0) {
                                size2 = i5;
                            }
                        }
                    }
                    if (((String) mutableState5.getValue()) != null) {
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it6 = list2.iterator();
                            while (it6.hasNext()) {
                                if (Intrinsics.areEqual(((SongItem) ((Pair) it6.next()).second).id, (String) mutableState5.getValue())) {
                                }
                            }
                            it2 = list2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next3 = null;
                                } else {
                                    next3 = it2.next();
                                    if (snapshotStateList3.contains(((SongItem) ((Pair) next3).second).id)) {
                                    }
                                }
                            }
                            pair = (Pair) next3;
                            if (pair != null && (songItem = (SongItem) pair.second) != null) {
                                str = songItem.id;
                            }
                            mutableState5.setValue(str);
                        } else {
                            it2 = list2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                }
                            }
                            pair = (Pair) next3;
                            if (pair != null) {
                                str = songItem.id;
                            }
                            mutableState5.setValue(str);
                        }
                    }
                    return Unit.INSTANCE;
                case 17:
                    ResultKt.throwOnFailure(obj);
                    MutableState mutableState6 = (MutableState) this.$onCreated;
                    Boolean bool4 = Boolean.FALSE;
                    mutableState6.setValue(bool4);
                    ((MutableState) this.$createdPlaylist).setValue(bool4);
                    ((MutableState) this.$browseId).setValue(null);
                    return Unit.INSTANCE;
                case 18:
                    ResultKt.throwOnFailure(obj);
                    ((MutableState) this.$createdPlaylist).setValue(Boolean.FALSE);
                    MutableState mutableState7 = (MutableState) this.$browseId;
                    Throwable th3 = (Throwable) this.$onCreated;
                    if (th3 instanceof LastFM.LastFmException) {
                        LastFM.LastFmException lastFmException = (LastFM.LastFmException) th3;
                        int i6 = lastFmException.code;
                        if (i6 == 4) {
                            strM = "Invalid username or password";
                        } else if (i6 == 6) {
                            strM = "Invalid parameters";
                        } else if (i6 == 9) {
                            strM = "Invalid session key";
                        } else if (i6 != 10) {
                            switch (i6) {
                                case 13:
                                    strM = "Invalid method signature";
                                    break;
                                case 14:
                                    strM = "Unauthorized token";
                                    break;
                                case 15:
                                    strM = "Service temporarily unavailable";
                                    break;
                                default:
                                    strM = Fragment$5$$ExternalSyntheticOutline0.m("Login failed: ", lastFmException.message);
                                    break;
                            }
                        } else {
                            strM = "Invalid API key";
                        }
                    } else {
                        strM = "Network error. Please check your connection.";
                    }
                    mutableState7.setValue(strM);
                    return Unit.INSTANCE;
                case 19:
                    ResultKt.throwOnFailure(obj);
                    SongEntity songEntity2 = (SongEntity) this.$onCreated;
                    if (songEntity2 != null) {
                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = (ParcelableSnapshotMutableIntState) this.$createdPlaylist;
                        MutableState mutableState8 = (MutableState) this.$browseId;
                        parcelableSnapshotMutableIntState2.setIntValue(songEntity2.lyricsOffset);
                        mutableState8.setValue(String.valueOf(parcelableSnapshotMutableIntState2.getIntValue()));
                    }
                    return Unit.INSTANCE;
                case 20:
                    ResultKt.throwOnFailure(obj);
                    SongEntity songEntity3 = (SongEntity) ((Function0) this.$onCreated).invoke();
                    if (songEntity3 != null) {
                        ((MusicDatabase) this.$createdPlaylist).query(new FileChannelsKt$$ExternalSyntheticLambda1(songEntity3, (ParcelableSnapshotMutableIntState) this.$browseId, b));
                    }
                    return Unit.INSTANCE;
                case 21:
                    MutablePreferences mutablePreferences2 = (MutablePreferences) this.$onCreated;
                    ResultKt.throwOnFailure(obj);
                    mutablePreferences2.set((Preferences$Key) this.$createdPlaylist, this.$browseId);
                    return Unit.INSTANCE;
                case 22:
                    ResultKt.throwOnFailure(obj);
                    List<PodcastEntity> list3 = (List) this.$onCreated;
                    SyncUtils syncUtils = (SyncUtils) this.$browseId;
                    for (PodcastEntity podcastEntity2 : list3) {
                        MusicDatabase musicDatabase4 = syncUtils.database;
                        PodcastEntity podcastEntityCopy$default = PodcastEntity.copy$default(podcastEntity2, null, null, null, null, null, null, 479);
                        musicDatabase4.getClass();
                        musicDatabase4.$$delegate_0.update(podcastEntityCopy$default);
                    }
                    ArrayList arrayList = (ArrayList) this.$createdPlaylist;
                    int size3 = arrayList.size();
                    while (i < size3) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        MusicDatabase musicDatabase5 = syncUtils.database;
                        SongEntity songEntityCopy$default = SongEntity.copy$default(((Song) obj3).song, null, 0, null, null, null, false, null, null, null, null, null, 0, false, false, false, null, 134209535);
                        musicDatabase5.getClass();
                        musicDatabase5.$$delegate_0.update(songEntityCopy$default);
                    }
                    return Unit.INSTANCE;
                default:
                    SongEntity songEntity4 = (SongEntity) this.$createdPlaylist;
                    SongItem songItem2 = (SongItem) this.$browseId;
                    String str8 = songItem2.libraryAddToken;
                    String str9 = songItem2.libraryRemoveToken;
                    MusicDatabase musicDatabase6 = (MusicDatabase) this.$onCreated;
                    ResultKt.throwOnFailure(obj);
                    if (songEntity4 == null) {
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                        MediaMetadata mediaMetadata = HexFormatKt.toMediaMetadata(songItem2);
                        SongEntity songEntityCopy$default2 = SongEntity.copy$default(mediaMetadata.toSongEntity(), null, 0, null, null, null, false, null, LocalDateTime.now(), null, null, null, 0, false, false, false, null, 125820927);
                        musicDatabase6.getClass();
                        DatabaseDao databaseDao = musicDatabase6.$$delegate_0;
                        databaseDao.insert(songEntityCopy$default2);
                        for (MediaMetadata.Artist artist : mediaMetadata.artists) {
                            String str10 = artist.id;
                            if (str10 != null) {
                                databaseDao.insert(new ArtistEntity(str10, artist.name, null, null, null, false, null, 508));
                            }
                        }
                    } else if (!songEntity4.isEpisode || songEntity4.inLibrary == null) {
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                        LocalDateTime localDateTimeNow = songEntity4.inLibrary;
                        if (localDateTimeNow == null) {
                            localDateTimeNow = LocalDateTime.now();
                        }
                        LocalDateTime localDateTime = localDateTimeNow;
                        if (str8 == null) {
                            str8 = songEntity4.libraryAddToken;
                        }
                        String str11 = str8;
                        if (str9 == null) {
                            str9 = songEntity4.libraryRemoveToken;
                        }
                        SongEntity songEntityCopy$default3 = SongEntity.copy$default(songEntity4, null, 0, null, null, null, false, null, localDateTime, null, str11, str9, 0, false, false, false, null, 125624319);
                        musicDatabase6.getClass();
                        musicDatabase6.$$delegate_0.update(songEntityCopy$default3);
                    } else {
                        if (str8 != null || str9 != null) {
                            if (str8 == null) {
                                str8 = songEntity4.libraryAddToken;
                            }
                            String str12 = str8;
                            if (str9 == null) {
                                str9 = songEntity4.libraryRemoveToken;
                            }
                            SongEntity songEntityCopy$default4 = SongEntity.copy$default(songEntity4, null, 0, null, null, null, false, null, null, null, str12, str9, 0, false, false, false, null, 134021119);
                            musicDatabase6.getClass();
                            musicDatabase6.$$delegate_0.update(songEntityCopy$default4);
                        }
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                    }
                    String str13 = songItem2.setVideoId;
                    if (str13 != null) {
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                        SetVideoIdEntity setVideoIdEntity = new SetVideoIdEntity(songItem2.id, str13);
                        musicDatabase6.getClass();
                        musicDatabase6.$$delegate_0.insert(setVideoIdEntity);
                    }
                    return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$onCreated = obj;
            this.$createdPlaylist = obj2;
            this.$browseId = obj3;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$createdPlaylist = obj;
            this.$browseId = obj2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncUtils$createPlaylist$1(HomeViewModel homeViewModel, LocalDateTime localDateTime, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = homeViewModel;
        this.$onCreated = localDateTime;
        this.$syncWithYouTube = z;
    }
}
