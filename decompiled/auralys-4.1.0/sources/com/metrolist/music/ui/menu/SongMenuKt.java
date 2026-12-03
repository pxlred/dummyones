package com.metrolist.music.ui.menu;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.animation.core.AnimateAsState;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.TimePickerKt$$ExternalSyntheticLambda8;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.core.provider.CallbackWrapper;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.navigation.NavHostController;
import androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1;
import coil3.util.FileSystemsKt;
import coil3.util.UtilsKt;
import com.google.common.math.IntMath;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda59;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Event;
import com.metrolist.music.db.entities.PlaylistSong;
import com.metrolist.music.db.entities.PodcastEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.listentogether.ListenTogetherManager;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.component.BottomSheetPageKt;
import com.metrolist.music.ui.component.BottomSheetPageState;
import com.metrolist.music.ui.component.DialogKt;
import com.metrolist.music.ui.component.MenuKt;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda2;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda36;
import com.metrolist.music.utils.DataStoreKt$get$2;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.viewmodels.CachePlaylistViewModel;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class SongMenuKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v10, types: [androidx.compose.ui.Modifier, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v71, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.GapComposer] */
    public static final void SongMenu(final Song song, Event event, PlaylistSong playlistSong, String str, final Function0 function0, boolean z, Composer composer, final int i, final int i2) {
        Event event2;
        int i3;
        PlaylistSong playlistSong2;
        int i4;
        int i5;
        GapComposer gapComposer;
        final boolean z2;
        final Event event3;
        final PlaylistSong playlistSong3;
        final String str2;
        int i6;
        final Event event4;
        MutableState mutableState;
        int i7;
        CachePlaylistViewModel cachePlaylistViewModel;
        MutableState mutableState2;
        AnimateAsState animateAsState;
        MutableState mutableState3;
        Boolean bool;
        boolean z3;
        MutableState mutableState4;
        Song song2;
        NeverEqualPolicy neverEqualPolicy;
        CoroutineScope coroutineScope;
        MutableState mutableState5;
        DownloadUtil downloadUtil;
        int i8;
        PlayerConnection playerConnection;
        NavHostController navHostController;
        MutableState mutableState6;
        MutableState mutableState7;
        int i9;
        MusicDatabase musicDatabase;
        GapComposer gapComposer2;
        ?? r13;
        byte b;
        Function0 function02;
        byte b2;
        MutableState mutableState8;
        byte b3;
        Song song3;
        MutableState mutableState9;
        ?? r132;
        ?? r7;
        Song song4;
        NavHostController navHostController2;
        char c;
        GapComposer gapComposer3;
        final PlaylistSong playlistSong4;
        PaddingValuesImpl paddingValuesImpl;
        final Event event5;
        ?? r1;
        Object songMenuKt$$ExternalSyntheticLambda20;
        Song song5;
        boolean z4;
        PlayerConnection playerConnection2;
        GapComposer gapComposer4;
        boolean z5;
        MutableState mutableState10;
        AnimateAsState animateAsState2;
        MutableState mutableState11;
        song.getClass();
        SongEntity songEntity = song.song;
        function0.getClass();
        GapComposer gapComposer5 = (GapComposer) composer;
        gapComposer5.startRestartGroup(-219838509);
        int i10 = i | (gapComposer5.changed(song) ? 4 : 2);
        int i11 = i2 & 2;
        if (i11 != 0) {
            i3 = i10 | 48;
            event2 = event;
        } else {
            event2 = event;
            i3 = i10 | (gapComposer5.changed(event2) ? 32 : 16);
        }
        int i12 = i2 & 4;
        if (i12 != 0) {
            i4 = i3 | 384;
            playlistSong2 = playlistSong;
        } else {
            playlistSong2 = playlistSong;
            i4 = i3 | (gapComposer5.changed(playlistSong2) ? 256 : 128);
        }
        int i13 = i2 & 8;
        if (i13 != 0) {
            i5 = i4 | 3072;
        } else {
            i5 = i4 | (gapComposer5.changed(str) ? 2048 : 1024);
        }
        int i14 = i5 | (gapComposer5.changedInstance(function0) ? 16384 : 8192);
        int i15 = i2 & 32;
        if (i15 != 0) {
            i14 |= 196608;
        } else if ((i & 196608) == 0) {
            i14 |= gapComposer5.changed(z) ? 131072 : 65536;
        }
        if (gapComposer5.shouldExecute(i14 & 1, (i14 & 74899) != 74898)) {
            Continuation continuation = null;
            if (i11 != 0) {
                i6 = i14;
                event4 = null;
            } else {
                i6 = i14;
                event4 = event2;
            }
            int i16 = i6;
            final PlaylistSong playlistSong5 = i12 != 0 ? null : playlistSong2;
            final String str3 = i13 != 0 ? null : str;
            final boolean z6 = i15 != 0 ? false : z;
            NavHostController navHostController3 = (NavHostController) gapComposer5.consume(MainActivityKt.LocalNavController);
            final Context context = (Context) gapComposer5.consume(AndroidCompositionLocals_androidKt.LocalContext);
            MusicDatabase musicDatabase2 = (MusicDatabase) gapComposer5.consume(MainActivityKt.LocalDatabase);
            PlayerConnection playerConnection3 = (PlayerConnection) gapComposer5.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection3 == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer5.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final byte b4 = 0;
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b5 = b4;
                            Unit unit = Unit.INSTANCE;
                            int i17 = i;
                            switch (b5) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iUpdateChangedFlags = Stack.updateChangedFlags(i17 | 1);
                                    SongMenuKt.SongMenu(song, event4, playlistSong5, str3, function0, z6, (Composer) obj, iUpdateChangedFlags, i2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i17 | 1);
                                    SongMenuKt.SongMenu(song, event4, playlistSong5, str3, function0, z6, (Composer) obj, iUpdateChangedFlags2, i2);
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            Event event6 = event4;
            PlaylistSong playlistSong6 = playlistSong5;
            final String str4 = str3;
            final boolean z7 = z6;
            Song song6 = (Song) FileSystemsKt.collectAsStateWithLifecycle(musicDatabase2.$$delegate_0.song(songEntity.id), song, gapComposer5, (i16 << 3) & 112).getValue();
            Song song7 = song6 == null ? song : song6;
            DownloadUtil downloadUtil2 = (DownloadUtil) gapComposer5.consume(MainActivityKt.LocalDownloadUtil);
            MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(downloadUtil2.getDownload(songEntity.id), null, gapComposer5, 48);
            Object objRememberedValue = gapComposer5.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy2) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer5);
                gapComposer5.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue;
            final SyncUtils syncUtils = (SyncUtils) gapComposer5.consume(MainActivityKt.LocalSyncUtils);
            final ListenTogetherManager listenTogetherManager = (ListenTogetherManager) gapComposer5.consume(MainActivityKt.LocalListenTogetherManager);
            Object objRememberedValue2 = gapComposer5.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy2) {
                objRememberedValue2 = Stack.createCompositionCoroutineScope(gapComposer5);
                gapComposer5.updateRememberedValue(objRememberedValue2);
            }
            final CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue2;
            Object objRememberedValue3 = gapComposer5.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy2) {
                objRememberedValue3 = Format$$ExternalSyntheticOutline0.m(CropImageView.DEFAULT_ASPECT_RATIO, gapComposer5);
            }
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) objRememberedValue3;
            ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer5.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
            if (viewModelStoreOwner == null) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            CachePlaylistViewModel cachePlaylistViewModel2 = (CachePlaylistViewModel) UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(CachePlaylistViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer5), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer5);
            final Song song8 = song7;
            AnimateAsState animateAsStateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(parcelableSnapshotMutableFloatState.getFloatValue(), ArcSplineKt.tween$default(800, 0, null, 6), "", gapComposer5, 3120, 20);
            FlowUtil$createFlow$$inlined$map$1 flowUtil$createFlow$$inlined$map$1IsPinned = musicDatabase2.delegate.getSpeedDialDao().isPinned(song8.song.id);
            Boolean bool2 = Boolean.FALSE;
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(flowUtil$createFlow$$inlined$map$1IsPinned, bool2, gapComposer5, 48);
            boolean zChanged = gapComposer5.changed(song8) | gapComposer5.changedInstance(musicDatabase2);
            Object objRememberedValue4 = gapComposer5.rememberedValue();
            if (zChanged || objRememberedValue4 == neverEqualPolicy2) {
                objRememberedValue4 = new DataStoreKt$get$2(song8, musicDatabase2, continuation, (byte) 11);
                gapComposer5.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableStateProduceState = Stack.produceState(null, song8, (Function2) objRememberedValue4, gapComposer5);
            PodcastEntity podcastEntity = (PodcastEntity) mutableStateProduceState.getValue();
            boolean z8 = (podcastEntity != null ? podcastEntity.bookmarkedAt : null) != null;
            Object[] objArr = new Object[0];
            Object objRememberedValue5 = gapComposer5.rememberedValue();
            if (objRememberedValue5 == neverEqualPolicy2) {
                objRememberedValue5 = new QueueKt$$ExternalSyntheticLambda2((byte) 1);
                gapComposer5.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState12 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue5, gapComposer5, 48);
            Object objRememberedValue6 = gapComposer5.rememberedValue();
            if (objRememberedValue6 == neverEqualPolicy2) {
                objRememberedValue6 = new QueueKt$$ExternalSyntheticLambda36((byte) 17);
                gapComposer5.updateRememberedValue(objRememberedValue6);
            }
            Function2 function2 = (Function2) objRememberedValue6;
            Object objRememberedValue7 = gapComposer5.rememberedValue();
            if (objRememberedValue7 == neverEqualPolicy2) {
                mutableState = mutableStateCollectAsStateWithLifecycle;
                objRememberedValue7 = new SongMenuKt$$ExternalSyntheticLambda16((byte) 0);
                gapComposer5.updateRememberedValue(objRememberedValue7);
            } else {
                mutableState = mutableStateCollectAsStateWithLifecycle;
            }
            CallbackWrapper callbackWrapper = new CallbackWrapper(function2, (Function1) objRememberedValue7, (byte) 7);
            Object[] objArr2 = new Object[0];
            boolean zChanged2 = gapComposer5.changed(song8);
            Object objRememberedValue8 = gapComposer5.rememberedValue();
            if (zChanged2 || objRememberedValue8 == neverEqualPolicy2) {
                i7 = 0;
                final boolean z9 = false ? 1 : 0;
                objRememberedValue8 = new Function0() { // from class: com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b5 = z9;
                        Song song9 = song8;
                        switch (b5) {
                            case 0:
                                return Stack.mutableStateOf$default(new TextFieldValue(6, 0L, song9.song.title));
                            default:
                                return Stack.mutableStateOf$default(new TextFieldValue(6, 0L, CollectionsKt.joinToString$default(song9.getOrderedArtists(), ", ", null, null, new SongMenuKt$$ExternalSyntheticLambda16((byte) 10), 30)));
                        }
                    }
                };
                gapComposer5.updateRememberedValue(objRememberedValue8);
            } else {
                i7 = 0;
            }
            MutableState mutableStateRememberSaveable = SaverKt.rememberSaveable(objArr2, (Saver) callbackWrapper, (Function0) objRememberedValue8, (Composer) gapComposer5, i7);
            Object[] objArr3 = new Object[i7];
            boolean zChanged3 = gapComposer5.changed(song8);
            Object objRememberedValue9 = gapComposer5.rememberedValue();
            if (zChanged3 || objRememberedValue9 == neverEqualPolicy2) {
                final byte b5 = 1;
                objRememberedValue9 = new Function0() { // from class: com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b52 = b5;
                        Song song9 = song8;
                        switch (b52) {
                            case 0:
                                return Stack.mutableStateOf$default(new TextFieldValue(6, 0L, song9.song.title));
                            default:
                                return Stack.mutableStateOf$default(new TextFieldValue(6, 0L, CollectionsKt.joinToString$default(song9.getOrderedArtists(), ", ", null, null, new SongMenuKt$$ExternalSyntheticLambda16((byte) 10), 30)));
                        }
                    }
                };
                gapComposer5.updateRememberedValue(objRememberedValue9);
            }
            MutableState mutableStateRememberSaveable2 = SaverKt.rememberSaveable(objArr3, (Saver) callbackWrapper, (Function0) objRememberedValue9, (Composer) gapComposer5, 0);
            if (((Boolean) mutableState12.getValue()).booleanValue()) {
                gapComposer5.startReplaceGroup(618549691);
                ComposableLambdaImpl composableLambdaImpl = AlbumMenuKt.lambda$1979795479;
                ComposableLambdaImpl composableLambdaImpl2 = AlbumMenuKt.lambda$1847471734;
                bool = bool2;
                boolean z10 = z8;
                List listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new Pair[]{new Pair(MathKt.stringResource(R.string.song_title, gapComposer5), (TextFieldValue) mutableStateRememberSaveable.getValue()), new Pair(MathKt.stringResource(R.string.artist_name, gapComposer5), (TextFieldValue) mutableStateRememberSaveable2.getValue())});
                boolean zChanged4 = gapComposer5.changed(mutableStateRememberSaveable) | gapComposer5.changed(mutableStateRememberSaveable2);
                Object objRememberedValue10 = gapComposer5.rememberedValue();
                if (zChanged4 || objRememberedValue10 == neverEqualPolicy2) {
                    r1 = 0;
                    objRememberedValue10 = new SongMenuKt$$ExternalSyntheticLambda19(mutableStateRememberSaveable, mutableStateRememberSaveable2, r1);
                    gapComposer5.updateRememberedValue(objRememberedValue10);
                } else {
                    r1 = 0;
                }
                Function2 function22 = (Function2) objRememberedValue10;
                int i17 = (((((gapComposer5.changed(song8) ? 1 : 0) | (gapComposer5.changedInstance(coroutineScope2) ? 1 : 0) ? 1 : 0) | (gapComposer5.changedInstance(musicDatabase2) ? 1 : 0) ? 1 : 0) | (gapComposer5.changedInstance(playerConnection3) ? 1 : 0) ? 1 : 0) | (gapComposer5.changed(mutableState12) ? 1 : 0) ? 1 : 0) | ((i16 & 57344) == 16384 ? (byte) 1 : r1);
                Object objRememberedValue11 = gapComposer5.rememberedValue();
                if (i17 != 0 || objRememberedValue11 == neverEqualPolicy2) {
                    boolean z11 = r1;
                    song5 = song8;
                    mutableState3 = mutableStateRememberSaveable2;
                    z4 = 16384;
                    playerConnection2 = playerConnection3;
                    mutableState6 = mutableStateProduceState;
                    mutableState7 = mutableStateCollectAsStateWithLifecycle2;
                    z3 = z10;
                    gapComposer4 = gapComposer5;
                    z5 = z11;
                    mutableState10 = mutableState;
                    animateAsState2 = animateAsStateAnimateFloatAsState;
                    songMenuKt$$ExternalSyntheticLambda20 = new SongMenuKt$$ExternalSyntheticLambda20(song5, coroutineScope2, musicDatabase2, playerConnection2, function0, mutableState12, (byte) 0);
                    coroutineScope = coroutineScope2;
                    musicDatabase = musicDatabase2;
                    mutableState11 = mutableState12;
                    gapComposer4.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda20);
                } else {
                    mutableState3 = mutableStateRememberSaveable2;
                    songMenuKt$$ExternalSyntheticLambda20 = objRememberedValue11;
                    z4 = 16384;
                    playerConnection2 = playerConnection3;
                    mutableState6 = mutableStateProduceState;
                    mutableState7 = mutableStateCollectAsStateWithLifecycle2;
                    z3 = z10;
                    z5 = r1;
                    gapComposer4 = gapComposer5;
                    mutableState11 = mutableState12;
                    song5 = song8;
                    coroutineScope = coroutineScope2;
                    musicDatabase = musicDatabase2;
                    mutableState10 = mutableState;
                    animateAsState2 = animateAsStateAnimateFloatAsState;
                }
                Function1 function1 = (Function1) songMenuKt$$ExternalSyntheticLambda20;
                boolean zChanged5 = gapComposer4.changed(mutableState11);
                Object objRememberedValue12 = gapComposer4.rememberedValue();
                if (zChanged5 || objRememberedValue12 == neverEqualPolicy2) {
                    objRememberedValue12 = new SongMenuKt$$ExternalSyntheticLambda2(mutableState11, (byte) 1);
                    gapComposer4.updateRememberedValue(objRememberedValue12);
                }
                GapComposer gapComposer6 = gapComposer4;
                cachePlaylistViewModel = cachePlaylistViewModel2;
                downloadUtil = downloadUtil2;
                i8 = i16;
                animateAsState = animateAsState2;
                navHostController = navHostController3;
                song2 = song5;
                playerConnection = playerConnection2;
                neverEqualPolicy = neverEqualPolicy2;
                mutableState2 = mutableState10;
                mutableState5 = mutableStateRememberSaveable;
                mutableState4 = mutableState11;
                boolean z12 = z5;
                DialogKt.m1470TextFieldDialog5RwOfIE(null, composableLambdaImpl, composableLambdaImpl2, null, false, false, 0, null, 0, null, listListOf, function22, function1, (Function0) objRememberedValue12, false, null, gapComposer6, 432, 0, 100345);
                GapComposer gapComposer7 = gapComposer6;
                gapComposer7.end(z12);
                i9 = z12;
                gapComposer2 = gapComposer7;
            } else {
                cachePlaylistViewModel = cachePlaylistViewModel2;
                mutableState2 = mutableState;
                animateAsState = animateAsStateAnimateFloatAsState;
                mutableState3 = mutableStateRememberSaveable2;
                bool = bool2;
                z3 = z8;
                mutableState4 = mutableState12;
                song2 = song8;
                neverEqualPolicy = neverEqualPolicy2;
                coroutineScope = coroutineScope2;
                mutableState5 = mutableStateRememberSaveable;
                downloadUtil = downloadUtil2;
                i8 = i16;
                playerConnection = playerConnection3;
                navHostController = navHostController3;
                mutableState6 = mutableStateProduceState;
                mutableState7 = mutableStateCollectAsStateWithLifecycle2;
                i9 = 0;
                GapComposer gapComposer8 = gapComposer5;
                musicDatabase = musicDatabase2;
                gapComposer8.startReplaceGroup(620721551);
                gapComposer8.end(false);
                gapComposer2 = gapComposer8;
            }
            Object[] objArr4 = new Object[i9];
            Object objRememberedValue13 = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy3 = neverEqualPolicy;
            if (objRememberedValue13 == neverEqualPolicy3) {
                objRememberedValue13 = new QueueKt$$ExternalSyntheticLambda2((byte) 3);
                gapComposer2.updateRememberedValue(objRememberedValue13);
            }
            final MutableState mutableState13 = (MutableState) SaverKt.rememberSaveable(objArr4, (Function0) objRememberedValue13, gapComposer2, 48);
            Object[] objArr5 = new Object[i9];
            Object objRememberedValue14 = gapComposer2.rememberedValue();
            if (objRememberedValue14 == neverEqualPolicy3) {
                objRememberedValue14 = new QueueKt$$ExternalSyntheticLambda2((byte) 2);
                gapComposer2.updateRememberedValue(objRememberedValue14);
            }
            MutableState mutableState14 = (MutableState) SaverKt.rememberSaveable(objArr5, (Function0) objRememberedValue14, gapComposer2, 48);
            boolean zBooleanValue = ((Boolean) mutableState13.getValue()).booleanValue();
            Song song9 = song2;
            boolean zChanged6 = gapComposer2.changed(song9);
            Object objRememberedValue15 = gapComposer2.rememberedValue();
            if (zChanged6 || objRememberedValue15 == neverEqualPolicy3) {
                r13 = 0;
                objRememberedValue15 = new SongMenuKt$SongMenu$4$1(song9, false ? 1 : 0, i9);
                gapComposer2.updateRememberedValue(objRememberedValue15);
            } else {
                r13 = 0;
            }
            Function1 function12 = (Function1) objRememberedValue15;
            boolean zChanged7 = gapComposer2.changed(song9);
            Object objRememberedValue16 = gapComposer2.rememberedValue();
            if (zChanged7 || objRememberedValue16 == neverEqualPolicy3) {
                b = 1;
                objRememberedValue16 = new SongMenuKt$SongMenu$4$1(song9, r13, b);
                gapComposer2.updateRememberedValue(objRememberedValue16);
            } else {
                b = 1;
            }
            Function1 function13 = (Function1) objRememberedValue16;
            boolean zChanged8 = gapComposer2.changed(mutableState13);
            Object objRememberedValue17 = gapComposer2.rememberedValue();
            if (zChanged8 || objRememberedValue17 == neverEqualPolicy3) {
                objRememberedValue17 = new SongMenuKt$$ExternalSyntheticLambda2(mutableState13, i9);
                gapComposer2.updateRememberedValue(objRememberedValue17);
            }
            AlbumMenuKt.AddToPlaylistDialog(zBooleanValue, false, function12, function13, (Function0) objRememberedValue17, null, gapComposer2, 0);
            if (((Boolean) mutableState14.getValue()).booleanValue()) {
                gapComposer2.startReplaceGroup(621214854);
                int i18 = (gapComposer2.changed(mutableState14) ? 1 : 0) | ((i8 & 57344) == 16384 ? b : i9);
                Object objRememberedValue18 = gapComposer2.rememberedValue();
                if (i18 != 0 || objRememberedValue18 == neverEqualPolicy3) {
                    function02 = function0;
                    objRememberedValue18 = new SongMenuKt$$ExternalSyntheticLambda3(function02, mutableState14, i9);
                    gapComposer2.updateRememberedValue(objRememberedValue18);
                } else {
                    function02 = function0;
                }
                Function0 function03 = (Function0) objRememberedValue18;
                boolean zChanged9 = gapComposer2.changed(mutableState14) | gapComposer2.changed(song9);
                Object objRememberedValue19 = gapComposer2.rememberedValue();
                if (zChanged9 || objRememberedValue19 == neverEqualPolicy3) {
                    objRememberedValue19 = new SongMenuKt$$ExternalSyntheticLambda4(song9, mutableState14, (byte) i9);
                    gapComposer2.updateRememberedValue(objRememberedValue19);
                }
                DialogKt.ListDialog(function03, r13, (Function1) objRememberedValue19, gapComposer2, i9);
                gapComposer2.end(i9);
            } else {
                function02 = function0;
                gapComposer2.startReplaceGroup(622207567);
                gapComposer2.end(i9);
            }
            Object[] objArr6 = new Object[i9];
            Object objRememberedValue20 = gapComposer2.rememberedValue();
            if (objRememberedValue20 == neverEqualPolicy3) {
                b2 = 4;
                objRememberedValue20 = new QueueKt$$ExternalSyntheticLambda2(b2);
                gapComposer2.updateRememberedValue(objRememberedValue20);
            } else {
                b2 = 4;
            }
            MutableState mutableState15 = (MutableState) SaverKt.rememberSaveable(objArr6, (Function0) objRememberedValue20, gapComposer2, 48);
            Object[] objArr7 = new Object[i9];
            Object objRememberedValue21 = gapComposer2.rememberedValue();
            byte b6 = 5;
            if (objRememberedValue21 == neverEqualPolicy3) {
                objRememberedValue21 = new QueueKt$$ExternalSyntheticLambda2(b6);
                gapComposer2.updateRememberedValue(objRememberedValue21);
            }
            MutableState mutableState16 = (MutableState) SaverKt.rememberSaveable(objArr7, (Function0) objRememberedValue21, gapComposer2, 48);
            Object objRememberedValue22 = gapComposer2.rememberedValue();
            if (objRememberedValue22 == neverEqualPolicy3) {
                objRememberedValue22 = Stack.mutableStateOf$default(bool);
                gapComposer2.updateRememberedValue(objRememberedValue22);
            }
            MutableState mutableState17 = (MutableState) objRememberedValue22;
            if (((Boolean) mutableState16.getValue()).booleanValue()) {
                gapComposer2.startReplaceGroup(622599252);
                boolean zChanged10 = gapComposer2.changed(mutableState16);
                Object objRememberedValue23 = gapComposer2.rememberedValue();
                if (zChanged10 || objRememberedValue23 == neverEqualPolicy3) {
                    objRememberedValue23 = new TooltipKt$$ExternalSyntheticLambda2(mutableState17, mutableState16, b2);
                    gapComposer2.updateRememberedValue(objRememberedValue23);
                }
                ComposableLambdaImpl composableLambdaImpl3 = AlbumMenuKt.f131lambda$1766673118;
                ComposableLambdaImpl composableLambdaImpl4 = AlbumMenuKt.f150lambda$1898996863;
                boolean z13 = i9;
                song3 = song9;
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1025796808, new SongMenuKt$$ExternalSyntheticLambda8(context, mutableState16, mutableState17, musicDatabase, song9, function02, coroutineScope), gapComposer2);
                ComposableLambdaImpl composableLambdaImpl5 = AlbumMenuKt.lambda$1937843470;
                b3 = 5;
                GapComposer gapComposer9 = gapComposer2;
                mutableState8 = mutableState16;
                mutableState9 = mutableState15;
                boolean z14 = z13 ? 1 : 0;
                DialogKt.DefaultDialog((Function0) objRememberedValue23, null, composableLambdaImpl3, composableLambdaImpl4, composableLambdaImplRememberComposableLambda, null, composableLambdaImpl5, gapComposer9, 1600896, 34);
                GapComposer gapComposer10 = gapComposer9;
                gapComposer10.end(z14);
                r7 = gapComposer10;
                r132 = z14;
            } else {
                boolean z15 = i9;
                mutableState8 = mutableState16;
                b3 = 5;
                song3 = song9;
                GapComposer gapComposer11 = gapComposer2;
                mutableState9 = mutableState15;
                gapComposer11.startReplaceGroup(626284687);
                gapComposer11.end(z15);
                r7 = gapComposer11;
                r132 = z15;
            }
            if (((Boolean) mutableState9.getValue()).booleanValue()) {
                r7.startReplaceGroup(626376912);
                boolean zChanged11 = r7.changed(mutableState9);
                Object objRememberedValue24 = r7.rememberedValue();
                if (zChanged11 || objRememberedValue24 == neverEqualPolicy3) {
                    objRememberedValue24 = new SongMenuKt$$ExternalSyntheticLambda2(mutableState9, b3);
                    r7.updateRememberedValue(objRememberedValue24);
                }
                Function0 function04 = (Function0) objRememberedValue24;
                navHostController2 = navHostController;
                c = 16384;
                boolean zChanged12 = r7.changed(song3) | r7.changedInstance(navHostController2) | r7.changed(mutableState9) | ((i8 & 57344) == 16384 ? true : r132);
                Object objRememberedValue25 = r7.rememberedValue();
                if (zChanged12 || objRememberedValue25 == neverEqualPolicy3) {
                    song4 = song3;
                    MainActivity$$ExternalSyntheticLambda59 mainActivity$$ExternalSyntheticLambda59 = new MainActivity$$ExternalSyntheticLambda59((Object) song4, navHostController2, mutableState9, function0, (byte) 16);
                    r7.updateRememberedValue(mainActivity$$ExternalSyntheticLambda59);
                    objRememberedValue25 = mainActivity$$ExternalSyntheticLambda59;
                } else {
                    song4 = song3;
                }
                DialogKt.ListDialog(function04, null, (Function1) objRememberedValue25, r7, r132);
                r7.end(r132);
            } else {
                song4 = song3;
                navHostController2 = navHostController;
                c = 16384;
                r7.startReplaceGroup(628190319);
                r7.end(r132);
            }
            final NavHostController navHostController4 = navHostController2;
            GapComposer gapComposer12 = r7;
            final MutableState mutableState18 = mutableState9;
            boolean z16 = r132;
            MenuKt.SongListItem(song4, null, null, false, false, false, null, AlbumMenuKt.lambda$1401506645, false, false, false, Expect_jvmKt.rememberComposableLambda(-159047721, new QueueMenuKt$$ExternalSyntheticLambda9((Object) song4, musicDatabase, (Object) coroutineScope, (Object) context, (Object) syncUtils, (byte) 6), r7), null, gapComposer12, 12582912, 384, 12158);
            final Song song10 = song4;
            CardKt.m261HorizontalDivider9IZ8Weo(null, CropImageView.DEFAULT_ASPECT_RATIO, 0L, gapComposer12, 0, 7);
            OffsetKt.Spacer(gapComposer12, SizeKt.m145height3ABfNKs(Modifier.Companion.$$INSTANCE, 12.0f));
            final BottomSheetPageState bottomSheetPageState = (BottomSheetPageState) gapComposer12.consume(BottomSheetPageKt.LocalBottomSheetPageState);
            int i19 = ((Configuration) gapComposer12.consume(AndroidCompositionLocals_androidKt.LocalConfiguration)).orientation;
            boolean z17 = (listenTogetherManager == null || !listenTogetherManager.client.isInRoom() || listenTogetherManager.isHost()) ? z16 : true;
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            PaddingValuesImpl paddingValuesImpl2 = new PaddingValuesImpl(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, OffsetKt.asPaddingValues(OffsetKt.current(gapComposer12).systemBars, gapComposer12).mo122calculateBottomPaddingD9Ej5fM() + 8.0f + CropImageView.DEFAULT_ASPECT_RATIO);
            final MutableState mutableState19 = mutableState5;
            final MutableState mutableState20 = mutableState3;
            final MutableState mutableState21 = mutableState4;
            boolean zChanged13 = gapComposer12.changed(mutableState19) | gapComposer12.changed(song10) | gapComposer12.changed(mutableState20) | gapComposer12.changed(mutableState21) | gapComposer12.changed(mutableState13);
            final PlayerConnection playerConnection4 = playerConnection;
            final MutableState mutableState22 = mutableState7;
            final CoroutineScope coroutineScope4 = coroutineScope;
            boolean zChangedInstance = zChanged13 | ((i8 & 57344) == 16384 ? true : z16) | gapComposer12.changedInstance(context) | gapComposer12.changed(z17) | gapComposer12.changedInstance(listenTogetherManager) | gapComposer12.changedInstance(playerConnection4) | gapComposer12.changed(mutableState22) | gapComposer12.changedInstance(coroutineScope4) | gapComposer12.changedInstance(musicDatabase) | gapComposer12.changedInstance(syncUtils);
            final boolean z18 = z17;
            int i20 = i8;
            boolean z19 = ((i8 & 112) == 32 ? true : z16) | zChangedInstance | ((i20 & 896) != 256 ? z16 : true) | ((i20 & 7168) == 2048 ? true : z16);
            boolean z20 = (i20 & 458752) == 131072 ? true : z16;
            final CachePlaylistViewModel cachePlaylistViewModel3 = cachePlaylistViewModel;
            final MutableState mutableState23 = mutableState8;
            boolean zChangedInstance2 = z19 | z20 | gapComposer12.changedInstance(cachePlaylistViewModel3) | gapComposer12.changed(mutableState23);
            final MutableState mutableState24 = mutableState2;
            boolean zChanged14 = zChangedInstance2 | gapComposer12.changed(mutableState24) | gapComposer12.changedInstance(downloadUtil) | gapComposer12.changedInstance(navHostController4) | gapComposer12.changed(mutableState18);
            final boolean z21 = z3;
            boolean zChanged15 = zChanged14 | gapComposer12.changed(z21) | gapComposer12.changed(mutableState6);
            final AnimateAsState animateAsState3 = animateAsState;
            boolean zChanged16 = zChanged15 | gapComposer12.changed(animateAsState3) | gapComposer12.changedInstance(coroutineScope3) | gapComposer12.changed(bottomSheetPageState);
            Object objRememberedValue26 = gapComposer12.rememberedValue();
            if (zChanged16) {
                gapComposer3 = gapComposer12;
            } else {
                gapComposer3 = gapComposer12;
                if (objRememberedValue26 != neverEqualPolicy3) {
                    gapComposer = gapComposer3;
                    event5 = event6;
                    playlistSong4 = playlistSong6;
                    paddingValuesImpl = paddingValuesImpl2;
                }
                IntMath.LazyColumn(null, null, paddingValuesImpl, null, null, null, false, null, (Function1) objRememberedValue26, gapComposer, 0, 507);
                event3 = event5;
                playlistSong3 = playlistSong4;
                str2 = str4;
                z2 = z7;
            }
            playlistSong4 = playlistSong6;
            final MusicDatabase musicDatabase3 = musicDatabase;
            final MutableState mutableState25 = mutableState6;
            final DownloadUtil downloadUtil3 = downloadUtil;
            paddingValuesImpl = paddingValuesImpl2;
            event5 = event6;
            objRememberedValue26 = new Function1() { // from class: com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
                    lazyListIntervalContent.getClass();
                    boolean z22 = z18;
                    Song song11 = song10;
                    MutableState mutableState26 = mutableState19;
                    MutableState mutableState27 = mutableState20;
                    MutableState mutableState28 = mutableState21;
                    MutableState mutableState29 = mutableState13;
                    Function0 function05 = function0;
                    Context context2 = context;
                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -1071659288, new TimePickerKt$$ExternalSyntheticLambda8(z22, song11, mutableState26, mutableState27, mutableState28, mutableState29, function05, context2, (byte) 2)), 3);
                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 1228990943, new SongMenuKt$$ExternalSyntheticLambda32(listenTogetherManager, song11, function05, z22, playerConnection4)), 3);
                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$1238761504, 3);
                    CoroutineScope coroutineScope5 = coroutineScope4;
                    State state = mutableState22;
                    MusicDatabase musicDatabase4 = musicDatabase3;
                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 1248532065, new SongMenuKt$$ExternalSyntheticLambda33(coroutineScope5, state, musicDatabase4, song11, function05, syncUtils, event5, playlistSong4, str4, z7, cachePlaylistViewModel3, mutableState23)), 3);
                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$1258302626, 3);
                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 1268073187, new SongMenuKt$$ExternalSyntheticLambda34(context2, song11, downloadUtil3, mutableState24, (byte) 0)), 3);
                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$1277843748, 3);
                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 1287614309, new SongMenuKt$$ExternalSyntheticLambda33(song11, navHostController4, function05, mutableState18, coroutineScope3, musicDatabase4, bottomSheetPageState, coroutineScope5, mutableState25, z21, animateAsState3, parcelableSnapshotMutableFloatState)), 3);
                    return Unit.INSTANCE;
                }
            };
            gapComposer = gapComposer3;
            gapComposer.updateRememberedValue(objRememberedValue26);
            IntMath.LazyColumn(null, null, paddingValuesImpl, null, null, null, false, null, (Function1) objRememberedValue26, gapComposer, 0, 507);
            event3 = event5;
            playlistSong3 = playlistSong4;
            str2 = str4;
            z2 = z7;
        } else {
            gapComposer = gapComposer5;
            gapComposer.skipToGroupEnd();
            z2 = z;
            event3 = event2;
            playlistSong3 = playlistSong2;
            str2 = str;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b7 = 1;
            recomposeScopeImplEndRestartGroup2.block = new Function2() { // from class: com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b52 = b7;
                    Unit unit = Unit.INSTANCE;
                    int i172 = i;
                    switch (b52) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(i172 | 1);
                            SongMenuKt.SongMenu(song, event3, playlistSong3, str2, function0, z2, (Composer) obj, iUpdateChangedFlags, i2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iUpdateChangedFlags2 = Stack.updateChangedFlags(i172 | 1);
                            SongMenuKt.SongMenu(song, event3, playlistSong3, str2, function0, z2, (Composer) obj, iUpdateChangedFlags2, i2);
                            break;
                    }
                    return unit;
                }
            };
        }
    }
}
