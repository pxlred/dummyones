package com.metrolist.music.ui.menu;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda17;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.navigation.NavHostController;
import androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1;
import coil3.util.FileSystemsKt;
import com.dokar.quickjs.QuickJs;
import com.google.common.math.IntMath;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda21;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.AlbumWithSongs;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.listentogether.ListenTogetherManager;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.component.DialogKt;
import com.metrolist.music.ui.component.MenuKt;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda2;
import com.metrolist.music.ui.screens.AlbumScreenKt$$ExternalSyntheticLambda7;
import com.metrolist.music.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda14;
import com.metrolist.music.ui.screens.LoginScreenKt$$ExternalSyntheticLambda0;
import com.metrolist.music.utils.DataStoreKt$get$1;
import com.metrolist.music.utils.SyncUtils;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlin.text.HexFormatKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class YouTubeAlbumMenuKt {
    public static final void SelectionMediaMetadataMenu(List list, List list2, Function0 function0, Function0 function02, Composer composer, int i) {
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        SelectionSongsMenuKt$$ExternalSyntheticLambda0 selectionSongsMenuKt$$ExternalSyntheticLambda0;
        boolean z;
        boolean z2;
        Object youTubePlaylistMenuKt$YouTubePlaylistMenu$6$1;
        List list3;
        DownloadUtil downloadUtil;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState;
        MutableState mutableState;
        DownloadUtil downloadUtil2;
        GapComposer gapComposer;
        boolean z3;
        Object obj;
        boolean z4;
        PaddingValuesImpl paddingValuesImpl;
        GapComposer gapComposer2;
        list.getClass();
        list2.getClass();
        function0.getClass();
        function02.getClass();
        GapComposer gapComposer3 = (GapComposer) composer;
        gapComposer3.startRestartGroup(780116171);
        byte b = 2;
        int i2 = i | (gapComposer3.changed(list) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= gapComposer3.changed(list2) ? 32 : 16;
        }
        int i3 = i2 | (gapComposer3.changedInstance(function0) ? 256 : 128) | (gapComposer3.changedInstance(function02) ? 2048 : 1024);
        if (gapComposer3.shouldExecute(i3 & 1, (i3 & 1171) != 1170)) {
            Context context = (Context) gapComposer3.consume(AndroidCompositionLocals_androidKt.LocalContext);
            MusicDatabase musicDatabase = (MusicDatabase) gapComposer3.consume(MainActivityKt.LocalDatabase);
            DownloadUtil downloadUtil3 = (DownloadUtil) gapComposer3.consume(MainActivityKt.LocalDownloadUtil);
            Object objRememberedValue = gapComposer3.rememberedValue();
            Object obj2 = Composer.Companion.Empty;
            if (objRememberedValue == obj2) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(objRememberedValue);
            }
            PlayerConnection playerConnection = (PlayerConnection) gapComposer3.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection == null) {
                recomposeScopeImplEndRestartGroup = gapComposer3.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    selectionSongsMenuKt$$ExternalSyntheticLambda0 = new SelectionSongsMenuKt$$ExternalSyntheticLambda0(list, list2, function0, function02, i, (byte) 0);
                    recomposeScopeImplEndRestartGroup.block = selectionSongsMenuKt$$ExternalSyntheticLambda0;
                }
                return;
            }
            ListenTogetherManager listenTogetherManager = (ListenTogetherManager) gapComposer3.consume(MainActivityKt.LocalListenTogetherManager);
            boolean z5 = (listenTogetherManager == null || !listenTogetherManager.client.isInRoom() || listenTogetherManager.isHost()) ? false : true;
            int i4 = i3 & 14;
            boolean z6 = i4 == 4;
            Object objRememberedValue2 = gapComposer3.rememberedValue();
            if (z6 || objRememberedValue2 == obj2) {
                if (list.isEmpty()) {
                    z = false;
                    objRememberedValue2 = Stack.mutableStateOf$default(Boolean.valueOf(z));
                    gapComposer3.updateRememberedValue(objRememberedValue2);
                } else {
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            ((MediaMetadata) it.next()).getClass();
                            z = false;
                            objRememberedValue2 = Stack.mutableStateOf$default(Boolean.valueOf(z));
                            gapComposer3.updateRememberedValue(objRememberedValue2);
                        }
                    }
                    z = true;
                    objRememberedValue2 = Stack.mutableStateOf$default(Boolean.valueOf(z));
                    gapComposer3.updateRememberedValue(objRememberedValue2);
                }
                recomposeScopeImplEndRestartGroup.block = selectionSongsMenuKt$$ExternalSyntheticLambda0;
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            Object[] objArr = new Object[0];
            Object objRememberedValue3 = gapComposer3.rememberedValue();
            if (objRememberedValue3 == obj2) {
                objRememberedValue3 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 28);
                gapComposer3.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue3, gapComposer3, 48);
            Object objRememberedValue4 = gapComposer3.rememberedValue();
            if (objRememberedValue4 == obj2) {
                objRememberedValue4 = Stack.mutableStateOf$default(new ArrayList());
                gapComposer3.updateRememberedValue(objRememberedValue4);
            }
            boolean zBooleanValue = ((Boolean) mutableState3.getValue()).booleanValue();
            boolean zChangedInstance = (i4 == 4) | gapComposer3.changedInstance(musicDatabase);
            Object objRememberedValue5 = gapComposer3.rememberedValue();
            Continuation continuation = null;
            if (zChangedInstance || objRememberedValue5 == obj2) {
                objRememberedValue5 = new QuickJs.AnonymousClass2(list, musicDatabase, continuation, b);
                gapComposer3.updateRememberedValue(objRememberedValue5);
            }
            Function1 function1 = (Function1) objRememberedValue5;
            boolean z7 = i4 == 4;
            Object objRememberedValue6 = gapComposer3.rememberedValue();
            if (z7 || objRememberedValue6 == obj2) {
                objRememberedValue6 = new YouTubePlaylistMenuKt$YouTubePlaylistMenu$3$1(list, continuation, (byte) 1);
                gapComposer3.updateRememberedValue(objRememberedValue6);
            }
            Function1 function12 = (Function1) objRememberedValue6;
            boolean zChanged = gapComposer3.changed(mutableState3);
            Object objRememberedValue7 = gapComposer3.rememberedValue();
            if (zChanged || objRememberedValue7 == obj2) {
                objRememberedValue7 = new QueueMenuKt$$ExternalSyntheticLambda2(mutableState3, (byte) 21);
                gapComposer3.updateRememberedValue(objRememberedValue7);
            }
            boolean z8 = z5;
            Continuation continuation2 = null;
            AlbumMenuKt.AddToPlaylistDialog(zBooleanValue, false, function1, function12, (Function0) objRememberedValue7, null, gapComposer3, 0);
            Object objRememberedValue8 = gapComposer3.rememberedValue();
            if (objRememberedValue8 == obj2) {
                z2 = true;
                objRememberedValue8 = Fragment$5$$ExternalSyntheticOutline0.m(1, gapComposer3);
            } else {
                z2 = true;
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = (ParcelableSnapshotMutableIntState) objRememberedValue8;
            boolean zChangedInstance2 = (i4 != 4 ? false : z2) | gapComposer3.changedInstance(downloadUtil3);
            Object objRememberedValue9 = gapComposer3.rememberedValue();
            if (zChangedInstance2 || objRememberedValue9 == obj2) {
                list3 = list;
                downloadUtil = downloadUtil3;
                youTubePlaylistMenuKt$YouTubePlaylistMenu$6$1 = new YouTubePlaylistMenuKt$YouTubePlaylistMenu$6$1(list3, downloadUtil, parcelableSnapshotMutableIntState2, continuation2, (byte) 1);
                parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState2;
                gapComposer3.updateRememberedValue(youTubePlaylistMenuKt$YouTubePlaylistMenu$6$1);
            } else {
                youTubePlaylistMenuKt$YouTubePlaylistMenu$6$1 = objRememberedValue9;
                parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState2;
                downloadUtil = downloadUtil3;
                list3 = list;
            }
            Stack.LaunchedEffect(gapComposer3, list3, (Function2) youTubePlaylistMenuKt$YouTubePlaylistMenu$6$1);
            Object objRememberedValue10 = gapComposer3.rememberedValue();
            if (objRememberedValue10 == obj2) {
                objRememberedValue10 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer3.updateRememberedValue(objRememberedValue10);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue10;
            if (((Boolean) mutableState4.getValue()).booleanValue()) {
                gapComposer3.startReplaceGroup(375198359);
                Object objRememberedValue11 = gapComposer3.rememberedValue();
                if (objRememberedValue11 == obj2) {
                    objRememberedValue11 = new QueueMenuKt$$ExternalSyntheticLambda2(mutableState4, (byte) 25);
                    gapComposer3.updateRememberedValue(objRememberedValue11);
                }
                z3 = z2;
                mutableState = mutableState4;
                obj = obj2;
                z4 = false;
                downloadUtil2 = downloadUtil;
                DialogKt.DefaultDialog((Function0) objRememberedValue11, null, null, null, Expect_jvmKt.rememberComposableLambda(908833342, new SelectionSongsMenuKt$$ExternalSyntheticLambda4((byte) 0, context, mutableState4, list3), gapComposer3), null, AlbumMenuKt.lambda$271762856, gapComposer3, 1597446, 46);
                gapComposer = gapComposer3;
                gapComposer.end(false);
            } else {
                mutableState = mutableState4;
                downloadUtil2 = downloadUtil;
                gapComposer = gapComposer3;
                z3 = z2;
                obj = obj2;
                z4 = false;
                gapComposer.startReplaceGroup(376459191);
                gapComposer.end(false);
            }
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            PaddingValuesImpl paddingValuesImpl2 = new PaddingValuesImpl(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, OffsetKt.asPaddingValues(OffsetKt.current(gapComposer).systemBars, gapComposer).mo122calculateBottomPaddingD9Ej5fM() + 8.0f + CropImageView.DEFAULT_ASPECT_RATIO);
            boolean zChanged2 = gapComposer.changed(z8) | ((i3 & 112) != 32 ? z4 : z3) | ((i3 & 896) == 256 ? z3 : z4) | gapComposer.changedInstance(playerConnection) | ((i3 & 7168) == 2048 ? z3 : z4);
            if (i4 == 4) {
                z4 = z3;
            }
            DownloadUtil downloadUtil4 = downloadUtil2;
            boolean zChanged3 = zChanged2 | z4 | gapComposer.changed(mutableState3) | gapComposer.changed(mutableState2) | gapComposer.changedInstance(musicDatabase) | gapComposer.changedInstance(downloadUtil4);
            Object objRememberedValue12 = gapComposer.rememberedValue();
            if (zChanged3 || objRememberedValue12 == obj) {
                paddingValuesImpl = paddingValuesImpl2;
                gapComposer2 = gapComposer;
                HistoryScreenKt$$ExternalSyntheticLambda14 historyScreenKt$$ExternalSyntheticLambda14 = new HistoryScreenKt$$ExternalSyntheticLambda14(list2, z8, function0, playerConnection, function02, list, mutableState3, musicDatabase, mutableState2, downloadUtil4, parcelableSnapshotMutableIntState, mutableState);
                gapComposer2.updateRememberedValue(historyScreenKt$$ExternalSyntheticLambda14);
                objRememberedValue12 = historyScreenKt$$ExternalSyntheticLambda14;
            } else {
                gapComposer2 = gapComposer;
                paddingValuesImpl = paddingValuesImpl2;
            }
            GapComposer gapComposer4 = gapComposer2;
            IntMath.LazyColumn(null, null, paddingValuesImpl, null, null, null, false, null, (Function1) objRememberedValue12, gapComposer4, 0, 507);
            gapComposer3 = gapComposer4;
        } else {
            gapComposer3.skipToGroupEnd();
        }
        recomposeScopeImplEndRestartGroup = gapComposer3.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            selectionSongsMenuKt$$ExternalSyntheticLambda0 = new SelectionSongsMenuKt$$ExternalSyntheticLambda0(list, list2, function0, function02, i, (byte) 1);
            recomposeScopeImplEndRestartGroup.block = selectionSongsMenuKt$$ExternalSyntheticLambda0;
        }
    }

    public static final void SelectionSongMenu(final ArrayList arrayList, final Function0 function0, final Function0 function02, List list, boolean z, Function0 function03, Composer composer, final int i, final int i2) {
        final Function0 function04;
        List list2;
        int i3;
        boolean z2;
        int i4;
        Function0 function05;
        int i5;
        GapComposer gapComposer;
        final List list3;
        final Function0 function06;
        final boolean z3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Function2 function2;
        boolean z4;
        Object selectionSongsMenuKt$SelectionSongMenu$1$1;
        int i6;
        List list4;
        boolean z5;
        DownloadUtil downloadUtil;
        MusicDatabase musicDatabase;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState;
        DownloadUtil downloadUtil2;
        int i7;
        int i8;
        int i9;
        MutableState mutableState;
        MutableState mutableState2;
        MutableState mutableState3;
        GapComposer gapComposer2;
        Context context;
        SyncUtils syncUtils;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2;
        boolean z6;
        boolean z7;
        MutableState mutableState4;
        NeverEqualPolicy neverEqualPolicy;
        NeverEqualPolicy neverEqualPolicy2;
        CoroutineScope coroutineScope;
        SyncUtils syncUtils2;
        MusicDatabase musicDatabase2;
        final MutableState mutableState5;
        int i10;
        final List list5;
        PaddingValuesImpl paddingValuesImpl;
        final boolean z8;
        GapComposer gapComposer3;
        MutableState mutableState6;
        boolean z9;
        function0.getClass();
        function02.getClass();
        GapComposer gapComposer4 = (GapComposer) composer;
        gapComposer4.startRestartGroup(135370017);
        int i11 = (gapComposer4.changed(arrayList) ? 4 : 2) | i | (gapComposer4.changedInstance(function0) ? 32 : 16);
        if ((i & 384) == 0) {
            function04 = function02;
            i11 |= gapComposer4.changedInstance(function04) ? 256 : 128;
        } else {
            function04 = function02;
        }
        int i12 = i2 & 8;
        if (i12 != 0) {
            i3 = i11 | 3072;
            list2 = list;
        } else {
            list2 = list;
            i3 = i11 | (gapComposer4.changed(list2) ? 2048 : 1024);
        }
        int i13 = i2 & 16;
        if (i13 != 0) {
            i4 = i3 | 24576;
            z2 = z;
        } else {
            z2 = z;
            i4 = i3 | (gapComposer4.changed(z2) ? 16384 : 8192);
        }
        int i14 = i2 & 32;
        if (i14 != 0) {
            i5 = i4 | 196608;
            function05 = function03;
        } else {
            function05 = function03;
            i5 = i4 | (gapComposer4.changedInstance(function05) ? 131072 : 65536);
        }
        if (gapComposer4.shouldExecute(i5 & 1, (i5 & 74899) != 74898)) {
            List list6 = i12 != 0 ? EmptyList.INSTANCE : list2;
            boolean z10 = i13 != 0 ? false : z2;
            final List list7 = list6;
            Function0 function07 = i14 != 0 ? null : function05;
            Context context2 = (Context) gapComposer4.consume(AndroidCompositionLocals_androidKt.LocalContext);
            MusicDatabase musicDatabase3 = (MusicDatabase) gapComposer4.consume(MainActivityKt.LocalDatabase);
            DownloadUtil downloadUtil3 = (DownloadUtil) gapComposer4.consume(MainActivityKt.LocalDownloadUtil);
            Object objRememberedValue = gapComposer4.rememberedValue();
            NeverEqualPolicy neverEqualPolicy3 = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy3) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer4);
                gapComposer4.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue;
            final PlayerConnection playerConnection = (PlayerConnection) gapComposer4.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection == null) {
                recomposeScopeImplEndRestartGroup = gapComposer4.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final byte b = 0;
                    final Function0 function08 = function07;
                    final boolean z11 = z10;
                    function2 = new Function2() { // from class: com.metrolist.music.ui.menu.SelectionSongsMenuKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b2 = b;
                            Unit unit = Unit.INSTANCE;
                            short s = i;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iUpdateChangedFlags = Stack.updateChangedFlags(s | 1);
                                    YouTubeAlbumMenuKt.SelectionSongMenu(arrayList, function0, function04, list7, z11, function08, (Composer) obj, iUpdateChangedFlags, i2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(s | 1);
                                    YouTubeAlbumMenuKt.SelectionSongMenu(arrayList, function0, function04, list7, z11, function08, (Composer) obj, iUpdateChangedFlags2, i2);
                                    break;
                            }
                            return unit;
                        }
                    };
                    recomposeScopeImplEndRestartGroup.block = function2;
                }
                return;
            }
            final Function0 function09 = function07;
            boolean z12 = z10;
            SyncUtils syncUtils3 = (SyncUtils) gapComposer4.consume(MainActivityKt.LocalSyncUtils);
            String strStringResource = MathKt.stringResource(R.string.deleted_n_songs, gapComposer4);
            ListenTogetherManager listenTogetherManager = (ListenTogetherManager) gapComposer4.consume(MainActivityKt.LocalListenTogetherManager);
            boolean z13 = (listenTogetherManager == null || !listenTogetherManager.client.isInRoom() || listenTogetherManager.isHost()) ? false : true;
            Object objRememberedValue2 = gapComposer4.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy3) {
                if (arrayList.isEmpty()) {
                    z9 = true;
                    objRememberedValue2 = Stack.mutableStateOf$default(Boolean.valueOf(z9));
                    gapComposer4.updateRememberedValue(objRememberedValue2);
                } else {
                    int size = arrayList.size();
                    int i15 = 0;
                    while (i15 < size) {
                        Object obj = arrayList.get(i15);
                        i15++;
                        if (((Song) obj).song.inLibrary == null) {
                            z9 = false;
                            break;
                        }
                    }
                    z9 = true;
                    objRememberedValue2 = Stack.mutableStateOf$default(Boolean.valueOf(z9));
                    gapComposer4.updateRememberedValue(objRememberedValue2);
                }
                recomposeScopeImplEndRestartGroup.block = function2;
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue2;
            int i16 = i5 & 14;
            boolean z14 = i16 == 4;
            Object objRememberedValue3 = gapComposer4.rememberedValue();
            if (z14 || objRememberedValue3 == neverEqualPolicy3) {
                if (arrayList.isEmpty()) {
                    z4 = false;
                    objRememberedValue3 = Stack.mutableStateOf$default(Boolean.valueOf(z4));
                    gapComposer4.updateRememberedValue(objRememberedValue3);
                } else {
                    if (!arrayList.isEmpty()) {
                        int size2 = arrayList.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj2 = arrayList.get(i17);
                            i17++;
                            if (!((Song) obj2).song.liked) {
                                z4 = false;
                                break;
                            }
                        }
                    }
                    z4 = true;
                    objRememberedValue3 = Stack.mutableStateOf$default(Boolean.valueOf(z4));
                    gapComposer4.updateRememberedValue(objRememberedValue3);
                }
                recomposeScopeImplEndRestartGroup.block = function2;
            }
            MutableState mutableState8 = (MutableState) objRememberedValue3;
            Object objRememberedValue4 = gapComposer4.rememberedValue();
            if (objRememberedValue4 == neverEqualPolicy3) {
                objRememberedValue4 = Fragment$5$$ExternalSyntheticOutline0.m(1, gapComposer4);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState3 = (ParcelableSnapshotMutableIntState) objRememberedValue4;
            boolean zChangedInstance = (i16 == 4) | gapComposer4.changedInstance(downloadUtil3);
            Object objRememberedValue5 = gapComposer4.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == neverEqualPolicy3) {
                i6 = i5;
                list4 = list7;
                z5 = z13;
                downloadUtil = downloadUtil3;
                selectionSongsMenuKt$SelectionSongMenu$1$1 = new SelectionSongsMenuKt$SelectionSongMenu$1$1(arrayList, downloadUtil, parcelableSnapshotMutableIntState3, null, (byte) 0);
                musicDatabase = musicDatabase3;
                parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState3;
                gapComposer4.updateRememberedValue(selectionSongsMenuKt$SelectionSongMenu$1$1);
            } else {
                i6 = i5;
                selectionSongsMenuKt$SelectionSongMenu$1$1 = objRememberedValue5;
                list4 = list7;
                musicDatabase = musicDatabase3;
                z5 = z13;
                parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState3;
                downloadUtil = downloadUtil3;
            }
            Stack.LaunchedEffect(gapComposer4, arrayList, (Function2) selectionSongsMenuKt$SelectionSongMenu$1$1);
            Object[] objArr = new Object[0];
            Object objRememberedValue6 = gapComposer4.rememberedValue();
            if (objRememberedValue6 == neverEqualPolicy3) {
                objRememberedValue6 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 29);
                gapComposer4.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState9 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue6, gapComposer4, 48);
            Object objRememberedValue7 = gapComposer4.rememberedValue();
            if (objRememberedValue7 == neverEqualPolicy3) {
                objRememberedValue7 = Stack.mutableStateOf$default(new ArrayList());
                gapComposer4.updateRememberedValue(objRememberedValue7);
            }
            boolean zBooleanValue = ((Boolean) mutableState9.getValue()).booleanValue();
            boolean z15 = i16 == 4;
            Object objRememberedValue8 = gapComposer4.rememberedValue();
            if (z15 || objRememberedValue8 == neverEqualPolicy3) {
                downloadUtil2 = downloadUtil;
                objRememberedValue8 = new SelectionSongsMenuKt$SelectionSongMenu$2$1(arrayList, null, (byte) 0);
                gapComposer4.updateRememberedValue(objRememberedValue8);
            } else {
                downloadUtil2 = downloadUtil;
            }
            Function1 function1 = (Function1) objRememberedValue8;
            boolean z16 = i16 == 4;
            Object objRememberedValue9 = gapComposer4.rememberedValue();
            if (z16 || objRememberedValue9 == neverEqualPolicy3) {
                i7 = i16;
                objRememberedValue9 = new SelectionSongsMenuKt$SelectionSongMenu$2$1(arrayList, null, (byte) 1);
                gapComposer4.updateRememberedValue(objRememberedValue9);
            } else {
                i7 = i16;
            }
            Function1 function12 = (Function1) objRememberedValue9;
            boolean zChanged = gapComposer4.changed(mutableState9);
            Object objRememberedValue10 = gapComposer4.rememberedValue();
            if (zChanged || objRememberedValue10 == neverEqualPolicy3) {
                objRememberedValue10 = new QueueMenuKt$$ExternalSyntheticLambda2(mutableState9, (byte) 16);
                gapComposer4.updateRememberedValue(objRememberedValue10);
            }
            AlbumMenuKt.AddToPlaylistDialog(zBooleanValue, false, function1, function12, (Function0) objRememberedValue10, null, gapComposer4, 0);
            Object objRememberedValue11 = gapComposer4.rememberedValue();
            if (objRememberedValue11 == neverEqualPolicy3) {
                objRememberedValue11 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer4.updateRememberedValue(objRememberedValue11);
            }
            MutableState mutableState10 = (MutableState) objRememberedValue11;
            Object objRememberedValue12 = gapComposer4.rememberedValue();
            if (objRememberedValue12 == neverEqualPolicy3) {
                objRememberedValue12 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer4.updateRememberedValue(objRememberedValue12);
            }
            MutableState mutableState11 = (MutableState) objRememberedValue12;
            Object objRememberedValue13 = gapComposer4.rememberedValue();
            if (objRememberedValue13 == neverEqualPolicy3) {
                objRememberedValue13 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer4.updateRememberedValue(objRememberedValue13);
            }
            MutableState mutableState12 = (MutableState) objRememberedValue13;
            Object objRememberedValue14 = gapComposer4.rememberedValue();
            if (objRememberedValue14 == neverEqualPolicy3) {
                i8 = 0;
                objRememberedValue14 = Fragment$5$$ExternalSyntheticOutline0.m(0, gapComposer4);
            } else {
                i8 = 0;
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState4 = (ParcelableSnapshotMutableIntState) objRememberedValue14;
            Object objRememberedValue15 = gapComposer4.rememberedValue();
            if (objRememberedValue15 == neverEqualPolicy3) {
                objRememberedValue15 = Fragment$5$$ExternalSyntheticOutline0.m(i8, gapComposer4);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState5 = (ParcelableSnapshotMutableIntState) objRememberedValue15;
            byte b2 = 17;
            if (((Boolean) mutableState10.getValue()).booleanValue()) {
                gapComposer4.startReplaceGroup(-163193892);
                Object objRememberedValue16 = gapComposer4.rememberedValue();
                if (objRememberedValue16 == neverEqualPolicy3) {
                    objRememberedValue16 = new QueueMenuKt$$ExternalSyntheticLambda2(mutableState10, b2);
                    gapComposer4.updateRememberedValue(objRememberedValue16);
                }
                mutableState2 = mutableState10;
                mutableState3 = mutableState11;
                i9 = i7;
                mutableState = mutableState8;
                context = context2;
                syncUtils = syncUtils3;
                parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                neverEqualPolicy = neverEqualPolicy3;
                mutableState4 = mutableState12;
                z6 = false;
                z7 = true;
                DialogKt.DefaultDialog((Function0) objRememberedValue16, null, null, null, Expect_jvmKt.rememberComposableLambda(2137421070, new SelectionSongsMenuKt$$ExternalSyntheticLambda12((byte) 0, context2, mutableState10, arrayList), gapComposer4), null, AlbumMenuKt.f129lambda$1760716572, gapComposer4, 1597446, 46);
                gapComposer2 = gapComposer4;
                gapComposer2.end(false);
            } else {
                i9 = i7;
                mutableState = mutableState8;
                mutableState2 = mutableState10;
                mutableState3 = mutableState11;
                gapComposer2 = gapComposer4;
                context = context2;
                syncUtils = syncUtils3;
                parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                z6 = false;
                z7 = true;
                mutableState4 = mutableState12;
                neverEqualPolicy = neverEqualPolicy3;
                gapComposer2.startReplaceGroup(-161928255);
                gapComposer2.end(false);
            }
            if (((Boolean) mutableState3.getValue()).booleanValue()) {
                gapComposer2.startReplaceGroup(-161776696);
                Object objRememberedValue17 = gapComposer2.rememberedValue();
                if (objRememberedValue17 == neverEqualPolicy) {
                    mutableState6 = mutableState3;
                    objRememberedValue17 = new TooltipKt$$ExternalSyntheticLambda2(mutableState4, mutableState6, (byte) 3);
                    gapComposer2.updateRememberedValue(objRememberedValue17);
                } else {
                    mutableState6 = mutableState3;
                }
                ComposableLambdaImpl composableLambdaImpl = AlbumMenuKt.f171lambda$206536337;
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(47853070, new SongMenuKt$$ExternalSyntheticLambda37(mutableState4, (byte) 17), gapComposer2);
                GapComposer gapComposer5 = gapComposer2;
                MutableState mutableState13 = mutableState4;
                neverEqualPolicy2 = neverEqualPolicy;
                coroutineScope = coroutineScope2;
                syncUtils2 = syncUtils;
                MusicDatabase musicDatabase4 = musicDatabase;
                PlayerMenuKt$$ExternalSyntheticLambda17 playerMenuKt$$ExternalSyntheticLambda17 = new PlayerMenuKt$$ExternalSyntheticLambda17(context, mutableState13, mutableState6, parcelableSnapshotMutableIntState5, parcelableSnapshotMutableIntState4, musicDatabase4, strStringResource, arrayList, function0, function02, coroutineScope);
                mutableState5 = mutableState6;
                musicDatabase2 = musicDatabase4;
                i10 = 256;
                DialogKt.DefaultDialog((Function0) objRememberedValue17, null, composableLambdaImpl, composableLambdaImplRememberComposableLambda, Expect_jvmKt.rememberComposableLambda(671467525, playerMenuKt$$ExternalSyntheticLambda17, gapComposer5), null, Expect_jvmKt.rememberComposableLambda(-227324325, new SongMenuKt$$ExternalSyntheticLambda34(arrayList, mutableState13, parcelableSnapshotMutableIntState4, parcelableSnapshotMutableIntState5, (byte) 9), gapComposer5), gapComposer5, 1600902, 34);
                gapComposer2 = gapComposer5;
                z6 = false;
                gapComposer2.end(false);
            } else {
                neverEqualPolicy2 = neverEqualPolicy;
                coroutineScope = coroutineScope2;
                syncUtils2 = syncUtils;
                musicDatabase2 = musicDatabase;
                mutableState5 = mutableState3;
                i10 = 256;
                gapComposer2.startReplaceGroup(-158185439);
                gapComposer2.end(z6);
            }
            int i18 = ((Configuration) gapComposer2.consume(AndroidCompositionLocals_androidKt.LocalConfiguration)).orientation;
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            PaddingValuesImpl paddingValuesImpl2 = new PaddingValuesImpl(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, OffsetKt.asPaddingValues(OffsetKt.current(gapComposer2).systemBars, gapComposer2).mo122calculateBottomPaddingD9Ej5fM() + 8.0f + CropImageView.DEFAULT_ASPECT_RATIO);
            final DownloadUtil downloadUtil4 = downloadUtil2;
            boolean zChanged2 = gapComposer2.changed(z5) | ((i6 & 112) == 32 ? z7 : z6) | gapComposer2.changedInstance(playerConnection) | (i9 != 4 ? z6 : z7) | ((i6 & 896) == i10 ? z7 : z6) | gapComposer2.changed(mutableState9) | gapComposer2.changedInstance(musicDatabase2) | gapComposer2.changedInstance(coroutineScope) | gapComposer2.changedInstance(downloadUtil4);
            final MutableState mutableState14 = mutableState;
            final SyncUtils syncUtils4 = syncUtils2;
            boolean zChanged3 = zChanged2 | ((458752 & i6) == 131072 ? z7 : z6) | gapComposer2.changed(mutableState14) | gapComposer2.changedInstance(syncUtils4) | ((i6 & 7168) != 2048 ? z6 : z7) | ((57344 & i6) == 16384 ? z7 : z6);
            Object objRememberedValue18 = gapComposer2.rememberedValue();
            if (zChanged3 || objRememberedValue18 == neverEqualPolicy2) {
                GapComposer gapComposer6 = gapComposer2;
                list5 = list4;
                paddingValuesImpl = paddingValuesImpl2;
                final MusicDatabase musicDatabase5 = musicDatabase2;
                final CoroutineScope coroutineScope3 = coroutineScope;
                final boolean z17 = z5;
                z8 = z12;
                final MutableState mutableState15 = mutableState2;
                final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState6 = parcelableSnapshotMutableIntState2;
                Function1 function13 = new Function1() { // from class: com.metrolist.music.ui.menu.SelectionSongsMenuKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj3;
                        lazyListIntervalContent.getClass();
                        boolean z18 = z17;
                        Function0 function010 = function0;
                        PlayerConnection playerConnection2 = playerConnection;
                        ArrayList arrayList2 = arrayList;
                        Function0 function011 = function02;
                        MutableState mutableState16 = mutableState9;
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -2016143114, new AlbumMenuKt$$ExternalSyntheticLambda16(z18, function010, playerConnection2, arrayList2, function011, mutableState16)), 3);
                        MusicDatabase musicDatabase6 = musicDatabase5;
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 2064976941, new AlbumMenuKt$$ExternalSyntheticLambda17(z18, function010, playerConnection2, arrayList2, function011, mutableState16, musicDatabase6, coroutineScope3, mutableState7)), 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$1024685102, 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -15606737, new SelectionSongsMenuKt$$ExternalSyntheticLambda22(arrayList2, downloadUtil4, function09, function010, musicDatabase6, syncUtils4, list5, function011, z8, parcelableSnapshotMutableIntState6, mutableState15, mutableState14, mutableState5)), 3);
                        return Unit.INSTANCE;
                    }
                };
                gapComposer3 = gapComposer6;
                gapComposer3.updateRememberedValue(function13);
                objRememberedValue18 = function13;
            } else {
                list5 = list4;
                gapComposer3 = gapComposer2;
                paddingValuesImpl = paddingValuesImpl2;
                z8 = z12;
            }
            GapComposer gapComposer7 = gapComposer3;
            IntMath.LazyColumn(null, null, paddingValuesImpl, null, null, null, false, null, (Function1) objRememberedValue18, gapComposer7, 0, 507);
            gapComposer = gapComposer7;
            list3 = list5;
            z3 = z8;
            function06 = function09;
        } else {
            gapComposer = gapComposer4;
            gapComposer.skipToGroupEnd();
            list3 = list2;
            function06 = function05;
            z3 = z2;
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            final byte b3 = 1;
            function2 = new Function2() { // from class: com.metrolist.music.ui.menu.SelectionSongsMenuKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj22) {
                    byte b22 = b3;
                    Unit unit = Unit.INSTANCE;
                    short s = i;
                    switch (b22) {
                        case 0:
                            ((Integer) obj22).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(s | 1);
                            YouTubeAlbumMenuKt.SelectionSongMenu(arrayList, function0, function02, list3, z3, function06, (Composer) obj3, iUpdateChangedFlags, i2);
                            break;
                        default:
                            ((Integer) obj22).getClass();
                            int iUpdateChangedFlags2 = Stack.updateChangedFlags(s | 1);
                            YouTubeAlbumMenuKt.SelectionSongMenu(arrayList, function0, function02, list3, z3, function06, (Composer) obj3, iUpdateChangedFlags2, i2);
                            break;
                    }
                    return unit;
                }
            };
            recomposeScopeImplEndRestartGroup.block = function2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void YouTubeAlbumMenu(final AlbumItem albumItem, final Function0 function0, Composer composer, final int i) {
        final AlbumItem albumItem2;
        final Function0 function02;
        GapComposer gapComposer;
        MutableState mutableState;
        DownloadUtil downloadUtil;
        Context context;
        Map map;
        Function1 function1;
        int i2;
        Map map2;
        MutableState mutableState2;
        byte b;
        NavHostController navHostController;
        PaddingValuesImpl paddingValuesImpl;
        GapComposer gapComposer2;
        albumItem.getClass();
        String str = albumItem.id;
        function0.getClass();
        GapComposer gapComposer3 = (GapComposer) composer;
        gapComposer3.startRestartGroup(2123434976);
        int i3 = (gapComposer3.changedInstance(albumItem) ? 4 : 2) | i | (gapComposer3.changedInstance(function0) ? 32 : 16);
        final byte b2 = 0;
        if (gapComposer3.shouldExecute(i3 & 1, (i3 & 19) != 18)) {
            NavHostController navHostController2 = (NavHostController) gapComposer3.consume(MainActivityKt.LocalNavController);
            Context context2 = (Context) gapComposer3.consume(AndroidCompositionLocals_androidKt.LocalContext);
            MusicDatabase musicDatabase = (MusicDatabase) gapComposer3.consume(MainActivityKt.LocalDatabase);
            DownloadUtil downloadUtil2 = (DownloadUtil) gapComposer3.consume(MainActivityKt.LocalDownloadUtil);
            PlayerConnection playerConnection = (PlayerConnection) gapComposer3.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer3.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2(albumItem, function0, i, b2) { // from class: com.metrolist.music.ui.menu.YouTubeAlbumMenuKt$$ExternalSyntheticLambda0
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ AlbumItem f$0;
                        public final /* synthetic */ Function0 f$1;

                        {
                            this.$r8$classId = b2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            Function0 function03 = this.f$1;
                            AlbumItem albumItem3 = this.f$0;
                            Composer composer2 = (Composer) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    YouTubeAlbumMenuKt.YouTubeAlbumMenu(albumItem3, function03, composer2, Stack.updateChangedFlags(1));
                                    break;
                                default:
                                    YouTubeAlbumMenuKt.YouTubeAlbumMenu(albumItem3, function03, composer2, Stack.updateChangedFlags(1));
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            ListenTogetherManager listenTogetherManager = (ListenTogetherManager) gapComposer3.consume(MainActivityKt.LocalListenTogetherManager);
            boolean z = (listenTogetherManager == null || !listenTogetherManager.client.isInRoom() || listenTogetherManager.isHost()) ? false : true;
            Continuation continuation = null;
            MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(musicDatabase.albumWithSongs(str), null, gapComposer3, 48);
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(musicDatabase.delegate.getSpeedDialDao().isPinned(str), Boolean.FALSE, gapComposer3, 48);
            Map map3 = (Map) gapComposer3.consume(MainActivityKt.LocalArtistNameAliases);
            Object objRememberedValue = gapComposer3.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (objRememberedValue == obj) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            boolean zChangedInstance = gapComposer3.changedInstance(musicDatabase) | gapComposer3.changedInstance(albumItem);
            Object objRememberedValue2 = gapComposer3.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == obj) {
                mutableState = mutableStateCollectAsStateWithLifecycle2;
                objRememberedValue2 = new DataStoreKt$get$1((Object) musicDatabase, (Object) albumItem, continuation, (byte) 2);
                gapComposer3.updateRememberedValue(objRememberedValue2);
            } else {
                mutableState = mutableStateCollectAsStateWithLifecycle2;
            }
            Stack.LaunchedEffect(gapComposer3, Unit.INSTANCE, (Function2) objRememberedValue2);
            Object objRememberedValue3 = gapComposer3.rememberedValue();
            if (objRememberedValue3 == obj) {
                objRememberedValue3 = Fragment$5$$ExternalSyntheticOutline0.m(1, gapComposer3);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) objRememberedValue3;
            AlbumWithSongs albumWithSongs = (AlbumWithSongs) mutableStateCollectAsStateWithLifecycle.getValue();
            boolean zChanged = gapComposer3.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer3.changedInstance(downloadUtil2);
            Object objRememberedValue4 = gapComposer3.rememberedValue();
            if (zChanged || objRememberedValue4 == obj) {
                objRememberedValue4 = new AlbumMenuKt$AlbumMenu$2$1(downloadUtil2, mutableStateCollectAsStateWithLifecycle, parcelableSnapshotMutableIntState, continuation, (byte) 2);
                downloadUtil = downloadUtil2;
                gapComposer3.updateRememberedValue(objRememberedValue4);
            } else {
                downloadUtil = downloadUtil2;
            }
            Stack.LaunchedEffect(gapComposer3, albumWithSongs, (Function2) objRememberedValue4);
            Object[] objArr = new Object[0];
            Object objRememberedValue5 = gapComposer3.rememberedValue();
            if (objRememberedValue5 == obj) {
                objRememberedValue5 = new QueueKt$$ExternalSyntheticLambda2((byte) 6);
                gapComposer3.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState3 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue5, gapComposer3, 48);
            Object[] objArr2 = new Object[0];
            Object objRememberedValue6 = gapComposer3.rememberedValue();
            if (objRememberedValue6 == obj) {
                objRememberedValue6 = new QueueKt$$ExternalSyntheticLambda2((byte) 7);
                gapComposer3.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState4 = (MutableState) SaverKt.rememberSaveable(objArr2, (Function0) objRememberedValue6, gapComposer3, 48);
            Object objRememberedValue7 = gapComposer3.rememberedValue();
            if (objRememberedValue7 == obj) {
                objRememberedValue7 = Stack.mutableStateOf$default(new ArrayList());
                gapComposer3.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue7;
            boolean zBooleanValue = ((Boolean) mutableState3.getValue()).booleanValue();
            boolean zChanged2 = gapComposer3.changed(mutableStateCollectAsStateWithLifecycle);
            Object objRememberedValue8 = gapComposer3.rememberedValue();
            if (zChanged2 || objRememberedValue8 == obj) {
                context = context2;
                map = map3;
                objRememberedValue8 = new AlbumMenuKt$AlbumMenu$3$1(mutableStateCollectAsStateWithLifecycle, null, (byte) 2);
                gapComposer3.updateRememberedValue(objRememberedValue8);
            } else {
                context = context2;
                map = map3;
            }
            Function1 function12 = (Function1) objRememberedValue8;
            boolean zChanged3 = gapComposer3.changed(mutableStateCollectAsStateWithLifecycle);
            Object objRememberedValue9 = gapComposer3.rememberedValue();
            if (zChanged3 || objRememberedValue9 == obj) {
                function1 = function12;
                objRememberedValue9 = new AlbumMenuKt$AlbumMenu$3$1(mutableStateCollectAsStateWithLifecycle, null, (byte) 3);
                gapComposer3.updateRememberedValue(objRememberedValue9);
            } else {
                function1 = function12;
            }
            Function1 function13 = (Function1) objRememberedValue9;
            boolean zChanged4 = gapComposer3.changed(mutableState3);
            Object objRememberedValue10 = gapComposer3.rememberedValue();
            if (zChanged4 || objRememberedValue10 == obj) {
                objRememberedValue10 = new SongMenuKt$$ExternalSyntheticLambda2(mutableState3, (byte) 8);
                gapComposer3.updateRememberedValue(objRememberedValue10);
            }
            Map map4 = map;
            boolean z2 = z;
            DownloadUtil downloadUtil3 = downloadUtil;
            AlbumMenuKt.AddToPlaylistDialog(zBooleanValue, false, function1, function13, (Function0) objRememberedValue10, null, gapComposer3, 0);
            if (((Boolean) mutableState4.getValue()).booleanValue()) {
                gapComposer3.startReplaceGroup(-1319188615);
                boolean zChanged5 = gapComposer3.changed(mutableState4) | ((i3 & 112) == 32);
                Object objRememberedValue11 = gapComposer3.rememberedValue();
                if (zChanged5 || objRememberedValue11 == obj) {
                    objRememberedValue11 = new SongMenuKt$$ExternalSyntheticLambda3(function0, mutableState4, (byte) 4);
                    gapComposer3.updateRememberedValue(objRememberedValue11);
                }
                Function0 function03 = (Function0) objRememberedValue11;
                boolean zChanged6 = gapComposer3.changed(mutableState4);
                Object objRememberedValue12 = gapComposer3.rememberedValue();
                if (zChanged6 || objRememberedValue12 == obj) {
                    objRememberedValue12 = new AlbumMenuKt$$ExternalSyntheticLambda8(mutableState4, mutableState5, (byte) 2);
                    gapComposer3.updateRememberedValue(objRememberedValue12);
                }
                i2 = 0;
                DialogKt.ListDialog(function03, null, (Function1) objRememberedValue12, gapComposer3, 0);
                gapComposer3.end(false);
            } else {
                i2 = 0;
                gapComposer3.startReplaceGroup(-1318195902);
                gapComposer3.end(false);
            }
            Object[] objArr3 = new Object[i2];
            Object objRememberedValue13 = gapComposer3.rememberedValue();
            if (objRememberedValue13 == obj) {
                objRememberedValue13 = new QueueKt$$ExternalSyntheticLambda2((byte) 8);
                gapComposer3.updateRememberedValue(objRememberedValue13);
            }
            MutableState mutableState6 = (MutableState) SaverKt.rememberSaveable(objArr3, (Function0) objRememberedValue13, gapComposer3, 48);
            if (((Boolean) mutableState6.getValue()).booleanValue()) {
                gapComposer3.startReplaceGroup(-1318016505);
                boolean zChanged7 = gapComposer3.changed(mutableState6);
                Object objRememberedValue14 = gapComposer3.rememberedValue();
                if (zChanged7 || objRememberedValue14 == obj) {
                    objRememberedValue14 = new SongMenuKt$$ExternalSyntheticLambda2(mutableState6, (byte) 9);
                    gapComposer3.updateRememberedValue(objRememberedValue14);
                }
                Function0 function04 = (Function0) objRememberedValue14;
                boolean zChanged8 = gapComposer3.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer3.changedInstance(navHostController2) | gapComposer3.changed(mutableState6) | ((i3 & 112) == 32) | gapComposer3.changedInstance(map4);
                Object objRememberedValue15 = gapComposer3.rememberedValue();
                if (zChanged8 || objRememberedValue15 == obj) {
                    map2 = map4;
                    mutableState2 = mutableState;
                    Object albumMenuKt$$ExternalSyntheticLambda40 = new AlbumMenuKt$$ExternalSyntheticLambda40(mutableStateCollectAsStateWithLifecycle, navHostController2, mutableState6, function0, map2);
                    navHostController = navHostController2;
                    gapComposer3.updateRememberedValue(albumMenuKt$$ExternalSyntheticLambda40);
                    objRememberedValue15 = albumMenuKt$$ExternalSyntheticLambda40;
                } else {
                    map2 = map4;
                    mutableState2 = mutableState;
                    navHostController = navHostController2;
                }
                b = 0;
                DialogKt.ListDialog(function04, null, (Function1) objRememberedValue15, gapComposer3, 0);
                gapComposer3.end(false);
            } else {
                map2 = map4;
                mutableState2 = mutableState;
                b = 0;
                navHostController = navHostController2;
                gapComposer3.startReplaceGroup(-1316268446);
                gapComposer3.end(false);
            }
            byte b3 = b;
            Map map5 = map2;
            Context context3 = context;
            NavHostController navHostController3 = navHostController;
            MenuKt.YouTubeListItem(albumItem, null, false, false, false, false, null, Expect_jvmKt.rememberComposableLambda(836253031, new YouTubeAlbumMenuKt$$ExternalSyntheticLambda11(musicDatabase, mutableStateCollectAsStateWithLifecycle, b), gapComposer3), AlbumMenuKt.f121lambda$1664528920, gapComposer3, (i3 & 14) | 905969664, 254);
            CardKt.m261HorizontalDivider9IZ8Weo(null, CropImageView.DEFAULT_ASPECT_RATIO, 0L, gapComposer3, 0, 7);
            OffsetKt.Spacer(gapComposer3, SizeKt.m145height3ABfNKs(Modifier.Companion.$$INSTANCE, 12.0f));
            int i4 = ((Configuration) gapComposer3.consume(AndroidCompositionLocals_androidKt.LocalConfiguration)).orientation;
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            PaddingValuesImpl paddingValuesImpl2 = new PaddingValuesImpl(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, OffsetKt.asPaddingValues(OffsetKt.current(gapComposer3).systemBars, gapComposer3).mo122calculateBottomPaddingD9Ej5fM() + 8.0f + CropImageView.DEFAULT_ASPECT_RATIO);
            boolean z3 = (gapComposer3.changed(z2) ? 1 : 0) | ((i3 & 112) == 32 ? (byte) 1 : b3) | (gapComposer3.changed(mutableStateCollectAsStateWithLifecycle) ? 1 : 0) | (gapComposer3.changedInstance(playerConnection) ? 1 : 0) | (gapComposer3.changedInstance(albumItem) ? 1 : 0) | (gapComposer3.changedInstance(context3) ? 1 : 0) | (gapComposer3.changed(mutableState3) ? 1 : 0) | (gapComposer3.changed(mutableState2) ? 1 : 0) | (gapComposer3.changedInstance(coroutineScope) ? 1 : 0) | (gapComposer3.changedInstance(musicDatabase) ? 1 : 0) | (gapComposer3.changedInstance(downloadUtil3) ? 1 : 0) | (gapComposer3.changedInstance(map5) ? 1 : 0) | (gapComposer3.changedInstance(navHostController3) ? 1 : 0) | (gapComposer3.changed(mutableState6) ? 1 : 0);
            Object objRememberedValue16 = gapComposer3.rememberedValue();
            if (z3 != 0 || objRememberedValue16 == obj) {
                paddingValuesImpl = paddingValuesImpl2;
                albumItem2 = albumItem;
                objRememberedValue16 = new AlbumScreenKt$$ExternalSyntheticLambda7(albumItem2, z2, function0, mutableStateCollectAsStateWithLifecycle, playerConnection, context3, mutableState3, coroutineScope, mutableState2, musicDatabase, downloadUtil3, parcelableSnapshotMutableIntState, navHostController3, mutableState6, map5);
                function02 = function0;
                gapComposer2 = gapComposer3;
                gapComposer2.updateRememberedValue(objRememberedValue16);
            } else {
                function02 = function0;
                gapComposer2 = gapComposer3;
                paddingValuesImpl = paddingValuesImpl2;
                albumItem2 = albumItem;
            }
            GapComposer gapComposer4 = gapComposer2;
            IntMath.LazyColumn(null, null, paddingValuesImpl, null, null, null, false, null, (Function1) objRememberedValue16, gapComposer4, 0, 507);
            gapComposer = gapComposer4;
        } else {
            albumItem2 = albumItem;
            function02 = function0;
            gapComposer = gapComposer3;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b4 = 1;
            recomposeScopeImplEndRestartGroup2.block = new Function2(albumItem2, function02, i, b4) { // from class: com.metrolist.music.ui.menu.YouTubeAlbumMenuKt$$ExternalSyntheticLambda0
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ AlbumItem f$0;
                public final /* synthetic */ Function0 f$1;

                {
                    this.$r8$classId = b4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj22) {
                    byte b32 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    Function0 function032 = this.f$1;
                    AlbumItem albumItem3 = this.f$0;
                    Composer composer2 = (Composer) obj2;
                    ((Integer) obj22).getClass();
                    switch (b32) {
                        case 0:
                            YouTubeAlbumMenuKt.YouTubeAlbumMenu(albumItem3, function032, composer2, Stack.updateChangedFlags(1));
                            break;
                        default:
                            YouTubeAlbumMenuKt.YouTubeAlbumMenu(albumItem3, function032, composer2, Stack.updateChangedFlags(1));
                            break;
                    }
                    return unit;
                }
            };
        }
    }

    public static final void YouTubeArtistMenu(final ArtistItem artistItem, Function0 function0, Composer composer, final int i) {
        final ArtistItem artistItem2;
        GapComposer gapComposer;
        Object loginScreenKt$$ExternalSyntheticLambda0;
        final Function0 function02 = function0;
        artistItem.getClass();
        String str = artistItem.id;
        function02.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1568036806);
        int i2 = (gapComposer2.changedInstance(artistItem) ? 4 : 2) | i | (gapComposer2.changedInstance(function02) ? 32 : 16);
        final byte b = 0;
        if (gapComposer2.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) gapComposer2.consume(AndroidCompositionLocals_androidKt.LocalContext);
            MusicDatabase musicDatabase = (MusicDatabase) gapComposer2.consume(MainActivityKt.LocalDatabase);
            PlayerConnection playerConnection = (PlayerConnection) gapComposer2.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2(artistItem, function02, i, b) { // from class: com.metrolist.music.ui.menu.YouTubeArtistMenuKt$$ExternalSyntheticLambda0
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ ArtistItem f$0;
                        public final /* synthetic */ Function0 f$1;

                        {
                            this.$r8$classId = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b2 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            Function0 function03 = this.f$1;
                            ArtistItem artistItem3 = this.f$0;
                            Composer composer2 = (Composer) obj;
                            ((Integer) obj2).getClass();
                            switch (b2) {
                                case 0:
                                    YouTubeAlbumMenuKt.YouTubeArtistMenu(artistItem3, function03, composer2, Stack.updateChangedFlags(1));
                                    break;
                                default:
                                    YouTubeAlbumMenuKt.YouTubeArtistMenu(artistItem3, function03, composer2, Stack.updateChangedFlags(1));
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(musicDatabase.artist(str), null, gapComposer2, 48);
            ListenTogetherManager listenTogetherManager = (ListenTogetherManager) gapComposer2.consume(MainActivityKt.LocalListenTogetherManager);
            boolean z = (listenTogetherManager == null || !listenTogetherManager.client.isInRoom() || listenTogetherManager.isHost()) ? false : true;
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(musicDatabase.delegate.getSpeedDialDao().isPinned(str), Boolean.FALSE, gapComposer2, 48);
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer2);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            boolean z2 = z;
            MenuKt.YouTubeListItem(artistItem, null, false, false, false, false, null, AlbumMenuKt.lambda$598731999, null, gapComposer2, (i2 & 14) | 100663296, 766);
            CardKt.m261HorizontalDivider9IZ8Weo(null, CropImageView.DEFAULT_ASPECT_RATIO, 0L, gapComposer2, 0, 7);
            OffsetKt.Spacer(gapComposer2, SizeKt.m145height3ABfNKs(Modifier.Companion.$$INSTANCE, 12.0f));
            int i3 = ((Configuration) gapComposer2.consume(AndroidCompositionLocals_androidKt.LocalConfiguration)).orientation;
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, OffsetKt.asPaddingValues(OffsetKt.current(gapComposer2).systemBars, gapComposer2).mo122calculateBottomPaddingD9Ej5fM() + 8.0f + CropImageView.DEFAULT_ASPECT_RATIO);
            boolean zChanged = gapComposer2.changed(z2) | gapComposer2.changedInstance(artistItem) | gapComposer2.changedInstance(playerConnection) | ((i2 & 112) == 32) | gapComposer2.changed(mutableStateCollectAsStateWithLifecycle2) | gapComposer2.changedInstance(coroutineScope) | gapComposer2.changedInstance(musicDatabase) | gapComposer2.changedInstance(context) | gapComposer2.changed(mutableStateCollectAsStateWithLifecycle);
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                artistItem2 = artistItem;
                loginScreenKt$$ExternalSyntheticLambda0 = new LoginScreenKt$$ExternalSyntheticLambda0(z2, artistItem2, playerConnection, function0, mutableStateCollectAsStateWithLifecycle2, coroutineScope, musicDatabase, context, mutableStateCollectAsStateWithLifecycle);
                function02 = function0;
                gapComposer2.updateRememberedValue(loginScreenKt$$ExternalSyntheticLambda0);
            } else {
                artistItem2 = artistItem;
                loginScreenKt$$ExternalSyntheticLambda0 = objRememberedValue2;
                function02 = function0;
            }
            IntMath.LazyColumn(null, null, paddingValuesImpl, null, null, null, false, null, (Function1) loginScreenKt$$ExternalSyntheticLambda0, gapComposer2, 0, 507);
            gapComposer = gapComposer2;
        } else {
            artistItem2 = artistItem;
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b2 = 1;
            recomposeScopeImplEndRestartGroup2.block = new Function2(artistItem2, function02, i, b2) { // from class: com.metrolist.music.ui.menu.YouTubeArtistMenuKt$$ExternalSyntheticLambda0
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ ArtistItem f$0;
                public final /* synthetic */ Function0 f$1;

                {
                    this.$r8$classId = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b22 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    Function0 function03 = this.f$1;
                    ArtistItem artistItem3 = this.f$0;
                    Composer composer2 = (Composer) obj;
                    ((Integer) obj2).getClass();
                    switch (b22) {
                        case 0:
                            YouTubeAlbumMenuKt.YouTubeArtistMenu(artistItem3, function03, composer2, Stack.updateChangedFlags(1));
                            break;
                        default:
                            YouTubeAlbumMenuKt.YouTubeArtistMenu(artistItem3, function03, composer2, Stack.updateChangedFlags(1));
                            break;
                    }
                    return unit;
                }
            };
        }
    }

    public static final void YouTubePlaylistMenu(final PlaylistItem playlistItem, List list, final CoroutineScope coroutineScope, final Function0 function0, Function0 function02, Composer composer, final int i, final int i2) {
        List list2;
        int i3;
        GapComposer gapComposer;
        final List list3;
        final Function0 function03;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Function2 function2;
        int i4;
        List list4;
        Boolean bool;
        MutableState mutableState;
        MutableState mutableState2;
        byte b;
        MusicDatabase musicDatabase;
        Continuation continuation;
        List list5;
        DownloadUtil downloadUtil;
        int i5;
        MutableState mutableState3;
        GapComposer gapComposer2;
        List list6;
        DownloadUtil downloadUtil2;
        MusicDatabase musicDatabase2;
        PlaylistItem playlistItem2;
        Function0 function04;
        int i6;
        boolean z;
        int i7;
        int i8;
        Object obj;
        int i9;
        boolean z2;
        PaddingValuesImpl paddingValuesImpl;
        PlaylistItem playlistItem3;
        Context context;
        MutableState mutableState4;
        List list7;
        GapComposer gapComposer3;
        GapComposer gapComposer4;
        List list8;
        Object obj2;
        final Context context2;
        int i10;
        int i11;
        int i12;
        List list9;
        PlaylistItem playlistItem4;
        playlistItem.getClass();
        String str = playlistItem.id;
        coroutineScope.getClass();
        function0.getClass();
        GapComposer gapComposer5 = (GapComposer) composer;
        gapComposer5.startRestartGroup(595416917);
        int i13 = i | (gapComposer5.changedInstance(playlistItem) ? 4 : 2);
        int i14 = i2 & 2;
        if (i14 != 0) {
            i3 = i13 | 48;
            list2 = list;
        } else {
            list2 = list;
            i3 = i13 | (gapComposer5.changed(list2) ? 32 : 16);
        }
        int i15 = 221184 | i3 | (gapComposer5.changed(coroutineScope) ? 256 : 128) | (gapComposer5.changedInstance(function0) ? 2048 : 1024);
        if (gapComposer5.shouldExecute(i15 & 1, (74899 & i15) != 74898)) {
            final List list10 = i14 != 0 ? EmptyList.INSTANCE : list2;
            Object objRememberedValue = gapComposer5.rememberedValue();
            byte b2 = 9;
            Object obj3 = Composer.Companion.Empty;
            if (objRememberedValue == obj3) {
                objRememberedValue = new QueueKt$$ExternalSyntheticLambda2(b2);
                gapComposer5.updateRememberedValue(objRememberedValue);
            }
            final Function0 function05 = (Function0) objRememberedValue;
            Context context3 = (Context) gapComposer5.consume(AndroidCompositionLocals_androidKt.LocalContext);
            MusicDatabase musicDatabase3 = (MusicDatabase) gapComposer5.consume(MainActivityKt.LocalDatabase);
            DownloadUtil downloadUtil3 = (DownloadUtil) gapComposer5.consume(MainActivityKt.LocalDownloadUtil);
            PlayerConnection playerConnection = (PlayerConnection) gapComposer5.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection == null) {
                recomposeScopeImplEndRestartGroup = gapComposer5.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final byte b3 = 1;
                    function2 = new Function2(playlistItem, list10, coroutineScope, function0, function05, i, i2, b3) { // from class: com.metrolist.music.ui.menu.YouTubePlaylistMenuKt$$ExternalSyntheticLambda8
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ PlaylistItem f$0;
                        public final /* synthetic */ List f$1;
                        public final /* synthetic */ CoroutineScope f$2;
                        public final /* synthetic */ Function0 f$3;
                        public final /* synthetic */ Function0 f$4;
                        public final /* synthetic */ byte f$7;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.$r8$classId = b3;
                            this.f$7 = i2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            byte b4 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                                    YouTubeAlbumMenuKt.YouTubePlaylistMenu(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj4, iUpdateChangedFlags, this.f$7);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(1);
                                    YouTubeAlbumMenuKt.YouTubePlaylistMenu(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj4, iUpdateChangedFlags2, this.f$7);
                                    break;
                            }
                            return unit;
                        }
                    };
                    recomposeScopeImplEndRestartGroup.block = function2;
                }
                return;
            }
            ListenTogetherManager listenTogetherManager = (ListenTogetherManager) gapComposer5.consume(MainActivityKt.LocalListenTogetherManager);
            boolean z3 = (listenTogetherManager == null || !listenTogetherManager.client.isInRoom() || listenTogetherManager.isHost()) ? false : true;
            MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(musicDatabase3.playlistByBrowseId(str), null, gapComposer5, 48);
            FlowUtil$createFlow$$inlined$map$1 flowUtil$createFlow$$inlined$map$1IsPinned = musicDatabase3.delegate.getSpeedDialDao().isPinned(str);
            Boolean bool2 = Boolean.FALSE;
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(flowUtil$createFlow$$inlined$map$1IsPinned, bool2, gapComposer5, 48);
            Object obj4 = (Map) gapComposer5.consume(MainActivityKt.LocalArtistNameAliases);
            Object[] objArr = new Object[0];
            Object objRememberedValue2 = gapComposer5.rememberedValue();
            byte b4 = 10;
            if (objRememberedValue2 == obj3) {
                objRememberedValue2 = new QueueKt$$ExternalSyntheticLambda2(b4);
                gapComposer5.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState5 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue2, gapComposer5, 48);
            Object[] objArr2 = new Object[0];
            Object objRememberedValue3 = gapComposer5.rememberedValue();
            boolean z4 = z3;
            byte b5 = 11;
            if (objRememberedValue3 == obj3) {
                objRememberedValue3 = new QueueKt$$ExternalSyntheticLambda2(b5);
                gapComposer5.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState6 = (MutableState) SaverKt.rememberSaveable(objArr2, (Function0) objRememberedValue3, gapComposer5, 48);
            Object[] objArr3 = new Object[0];
            Object objRememberedValue4 = gapComposer5.rememberedValue();
            byte b6 = 12;
            if (objRememberedValue4 == obj3) {
                objRememberedValue4 = new QueueKt$$ExternalSyntheticLambda2(b6);
                gapComposer5.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState7 = (MutableState) SaverKt.rememberSaveable(objArr3, (Function0) objRememberedValue4, gapComposer5, 48);
            Object objRememberedValue5 = gapComposer5.rememberedValue();
            if (objRememberedValue5 == obj3) {
                objRememberedValue5 = Stack.mutableStateOf$default(new ArrayList());
                gapComposer5.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue5;
            boolean zBooleanValue = ((Boolean) mutableState5.getValue()).booleanValue();
            int i16 = i15 & 112;
            boolean zChangedInstance = (i16 == 32) | gapComposer5.changedInstance(playlistItem) | gapComposer5.changedInstance(musicDatabase3);
            Object objRememberedValue6 = gapComposer5.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == obj3) {
                i4 = i16;
                list4 = list10;
                bool = bool2;
                mutableState = mutableState8;
                mutableState2 = mutableState7;
                b = 10;
                objRememberedValue6 = new YouTubePlaylistMenuKt$YouTubePlaylistMenu$2$1(list4, musicDatabase3, playlistItem, null, (byte) 0);
                musicDatabase = musicDatabase3;
                continuation = null;
                gapComposer5.updateRememberedValue(objRememberedValue6);
            } else {
                list4 = list10;
                mutableState = mutableState8;
                i4 = i16;
                mutableState2 = mutableState7;
                musicDatabase = musicDatabase3;
                continuation = null;
                b = 10;
                bool = bool2;
            }
            Function1 function1 = (Function1) objRememberedValue6;
            boolean z5 = i4 == 32;
            Object objRememberedValue7 = gapComposer5.rememberedValue();
            if (z5 || objRememberedValue7 == obj3) {
                objRememberedValue7 = new YouTubePlaylistMenuKt$YouTubePlaylistMenu$3$1(list4, continuation, (byte) 0);
                gapComposer5.updateRememberedValue(objRememberedValue7);
            }
            Function1 function12 = (Function1) objRememberedValue7;
            boolean zChanged = gapComposer5.changed(mutableState5);
            Object objRememberedValue8 = gapComposer5.rememberedValue();
            if (zChanged || objRememberedValue8 == obj3) {
                objRememberedValue8 = new SongMenuKt$$ExternalSyntheticLambda2(mutableState5, b);
                gapComposer5.updateRememberedValue(objRememberedValue8);
            }
            Continuation continuation2 = continuation;
            List list11 = list4;
            MutableState mutableState9 = mutableState2;
            AlbumMenuKt.AddToPlaylistDialog(zBooleanValue, false, function1, function12, (Function0) objRememberedValue8, null, gapComposer5, 0);
            MusicDatabase musicDatabase4 = musicDatabase;
            byte b7 = 1;
            int i17 = i4;
            Boolean bool3 = bool;
            MenuKt.YouTubeListItem(playlistItem, null, false, false, false, false, null, Expect_jvmKt.rememberComposableLambda(-484545810, new QueueMenuKt$$ExternalSyntheticLambda12(playlistItem, list11, mutableStateCollectAsStateWithLifecycle, musicDatabase4, coroutineScope, context3), gapComposer5), null, gapComposer5, (i15 & 14) | 100663296, 766);
            CardKt.m261HorizontalDivider9IZ8Weo(null, CropImageView.DEFAULT_ASPECT_RATIO, 0L, gapComposer5, 0, 7);
            Object objRememberedValue9 = gapComposer5.rememberedValue();
            if (objRememberedValue9 == obj3) {
                objRememberedValue9 = Fragment$5$$ExternalSyntheticOutline0.m(1, gapComposer5);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) objRememberedValue9;
            boolean zChangedInstance2 = (i17 == 32) | gapComposer5.changedInstance(downloadUtil3);
            Object objRememberedValue10 = gapComposer5.rememberedValue();
            if (zChangedInstance2 || objRememberedValue10 == obj3) {
                objRememberedValue10 = new YouTubePlaylistMenuKt$YouTubePlaylistMenu$6$1(list11, downloadUtil3, parcelableSnapshotMutableIntState, continuation2, (byte) 0);
                list5 = list11;
                downloadUtil = downloadUtil3;
                gapComposer5.updateRememberedValue(objRememberedValue10);
            } else {
                downloadUtil = downloadUtil3;
                list5 = list11;
            }
            Stack.LaunchedEffect(gapComposer5, list5, (Function2) objRememberedValue10);
            Object objRememberedValue11 = gapComposer5.rememberedValue();
            if (objRememberedValue11 == obj3) {
                objRememberedValue11 = Stack.mutableStateOf$default(bool3);
                gapComposer5.updateRememberedValue(objRememberedValue11);
            }
            MutableState mutableState10 = (MutableState) objRememberedValue11;
            Object objRememberedValue12 = gapComposer5.rememberedValue();
            if (objRememberedValue12 == obj3) {
                objRememberedValue12 = Stack.mutableStateOf$default(bool3);
                gapComposer5.updateRememberedValue(objRememberedValue12);
            }
            MutableState mutableState11 = (MutableState) objRememberedValue12;
            if (((Boolean) mutableState10.getValue()).booleanValue()) {
                gapComposer5.startReplaceGroup(-141364428);
                Object objRememberedValue13 = gapComposer5.rememberedValue();
                if (objRememberedValue13 == obj3) {
                    objRememberedValue13 = new SongMenuKt$$ExternalSyntheticLambda2(mutableState10, (byte) 11);
                    gapComposer5.updateRememberedValue(objRememberedValue13);
                }
                list6 = list5;
                downloadUtil2 = downloadUtil;
                mutableState3 = mutableState10;
                i5 = i17;
                DialogKt.DefaultDialog((Function0) objRememberedValue13, null, null, null, Expect_jvmKt.rememberComposableLambda(410434882, new SelectionSongsMenuKt$$ExternalSyntheticLambda4(b7, context3, mutableState10, list5), gapComposer5), null, Expect_jvmKt.rememberComposableLambda(-1451789032, new ListItemKt$$ExternalSyntheticLambda17((byte) 9, (Object) playlistItem), gapComposer5), gapComposer5, 1597446, 46);
                gapComposer2 = gapComposer5;
                gapComposer2.end(false);
            } else {
                i5 = i17;
                mutableState3 = mutableState10;
                gapComposer2 = gapComposer5;
                list6 = list5;
                downloadUtil2 = downloadUtil;
                gapComposer2.startReplaceGroup(-140048819);
                gapComposer2.end(false);
            }
            boolean zBooleanValue2 = ((Boolean) mutableState6.getValue()).booleanValue();
            boolean zChangedInstance3 = (i5 == 32) | gapComposer2.changedInstance(playlistItem) | gapComposer2.changedInstance(musicDatabase4);
            Object objRememberedValue14 = gapComposer2.rememberedValue();
            if (zChangedInstance3 || objRememberedValue14 == obj3) {
                Object youTubePlaylistMenuKt$YouTubePlaylistMenu$2$1 = new YouTubePlaylistMenuKt$YouTubePlaylistMenu$2$1(list6, musicDatabase4, playlistItem, continuation2, (byte) 1);
                musicDatabase2 = musicDatabase4;
                playlistItem2 = playlistItem;
                gapComposer2.updateRememberedValue(youTubePlaylistMenuKt$YouTubePlaylistMenu$2$1);
                objRememberedValue14 = youTubePlaylistMenuKt$YouTubePlaylistMenu$2$1;
            } else {
                playlistItem2 = playlistItem;
                musicDatabase2 = musicDatabase4;
            }
            Function1 function13 = (Function1) objRememberedValue14;
            String str2 = playlistItem2.title;
            boolean zChanged2 = gapComposer2.changed(mutableState6);
            Object objRememberedValue15 = gapComposer2.rememberedValue();
            if (zChanged2 || objRememberedValue15 == obj3) {
                objRememberedValue15 = new SongMenuKt$$ExternalSyntheticLambda2(mutableState6, (byte) 12);
                gapComposer2.updateRememberedValue(objRememberedValue15);
            }
            GapComposer gapComposer6 = gapComposer2;
            AlbumMenuKt.ImportPlaylistDialog(zBooleanValue2, function13, str2, (Function0) objRememberedValue15, gapComposer6, 0);
            if (((Boolean) mutableState9.getValue()).booleanValue()) {
                gapComposer6.startReplaceGroup(-139186244);
                i6 = i15;
                boolean zChanged3 = gapComposer6.changed(mutableState9) | ((i6 & 7168) == 2048);
                Object objRememberedValue16 = gapComposer6.rememberedValue();
                if (zChanged3 || objRememberedValue16 == obj3) {
                    function04 = function0;
                    objRememberedValue16 = new SongMenuKt$$ExternalSyntheticLambda3(function04, mutableState9, (byte) 5);
                    gapComposer6.updateRememberedValue(objRememberedValue16);
                } else {
                    function04 = function0;
                }
                Function0 function06 = (Function0) objRememberedValue16;
                boolean zChanged4 = gapComposer6.changed(mutableState9) | gapComposer6.changedInstance(obj4);
                Object objRememberedValue17 = gapComposer6.rememberedValue();
                if (zChanged4 || objRememberedValue17 == obj3) {
                    objRememberedValue17 = new MainActivity$$ExternalSyntheticLambda21((Object) mutableState9, (Object) mutableState, obj4, (byte) 16);
                    gapComposer6.updateRememberedValue(objRememberedValue17);
                }
                z = false;
                DialogKt.ListDialog(function06, null, (Function1) objRememberedValue17, gapComposer6, 0);
                gapComposer6.end(false);
            } else {
                function04 = function0;
                i6 = i15;
                z = false;
                gapComposer6.startReplaceGroup(-136863507);
                gapComposer6.end(false);
            }
            int i18 = ((Configuration) gapComposer6.consume(AndroidCompositionLocals_androidKt.LocalConfiguration)).orientation;
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            PaddingValuesImpl paddingValuesImpl2 = new PaddingValuesImpl(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, OffsetKt.asPaddingValues(OffsetKt.current(gapComposer6).systemBars, gapComposer6).mo122calculateBottomPaddingD9Ej5fM() + 8.0f + CropImageView.DEFAULT_ASPECT_RATIO);
            int i19 = i6 & 7168;
            int i20 = i6 & 896;
            boolean zChanged5 = gapComposer6.changed(z4) | gapComposer6.changedInstance(playlistItem2) | gapComposer6.changedInstance(playerConnection) | (i19 == 2048 ? true : z) | (i20 == 256) | (i5 == 32) | gapComposer6.changed(mutableState5) | gapComposer6.changed(mutableStateCollectAsStateWithLifecycle2) | gapComposer6.changedInstance(musicDatabase2) | gapComposer6.changedInstance(downloadUtil2) | gapComposer6.changedInstance(context3);
            Object objRememberedValue18 = gapComposer6.rememberedValue();
            if (zChanged5 || objRememberedValue18 == obj3) {
                i7 = i20;
                Function0 function07 = function04;
                i8 = i19;
                PlaylistItem playlistItem5 = playlistItem2;
                obj = obj3;
                i9 = i5;
                List list12 = list6;
                z2 = true;
                paddingValuesImpl = paddingValuesImpl2;
                objRememberedValue18 = new AlbumScreenKt$$ExternalSyntheticLambda7(z4, playlistItem5, playerConnection, function07, list12, coroutineScope, mutableState5, mutableStateCollectAsStateWithLifecycle2, musicDatabase2, downloadUtil2, context3, function05, parcelableSnapshotMutableIntState, mutableState3, mutableState11);
                playlistItem3 = playlistItem5;
                context = context3;
                mutableState4 = mutableState11;
                list7 = list12;
                gapComposer3 = gapComposer6;
                gapComposer3.updateRememberedValue(objRememberedValue18);
            } else {
                i7 = i20;
                i8 = i19;
                playlistItem3 = playlistItem2;
                context = context3;
                obj = obj3;
                i9 = i5;
                mutableState4 = mutableState11;
                list7 = list6;
                gapComposer3 = gapComposer6;
                z2 = true;
                paddingValuesImpl = paddingValuesImpl2;
            }
            Function1 function14 = (Function1) objRememberedValue18;
            GapComposer gapComposer7 = gapComposer3;
            MutableState mutableState12 = mutableState4;
            IntMath.LazyColumn(null, null, paddingValuesImpl, null, null, null, false, null, function14, gapComposer7, 0, 507);
            if (((Boolean) mutableState12.getValue()).booleanValue()) {
                gapComposer7.startReplaceGroup(-120563397);
                Object objRememberedValue19 = gapComposer7.rememberedValue();
                Object obj5 = obj;
                if (objRememberedValue19 == obj5) {
                    objRememberedValue19 = new SongMenuKt$$ExternalSyntheticLambda2(mutableState12, (byte) 19);
                    gapComposer7.updateRememberedValue(objRememberedValue19);
                }
                Function0 function08 = (Function0) objRememberedValue19;
                int i21 = i7;
                int i22 = i9;
                int i23 = i8;
                boolean zChangedInstance4 = (i21 != 256 ? false : z2) | (i22 != 32 ? false : z2) | gapComposer7.changedInstance(playlistItem3) | gapComposer7.changedInstance(context) | (i23 == 2048 ? z2 : false);
                Object objRememberedValue20 = gapComposer7.rememberedValue();
                if (zChangedInstance4 || objRememberedValue20 == obj5) {
                    final byte b8 = 0;
                    final PlaylistItem playlistItem6 = playlistItem3;
                    context2 = context;
                    i10 = i23;
                    i11 = 2048;
                    final List list13 = list7;
                    i12 = 32;
                    obj2 = new Function1() { // from class: com.metrolist.music.ui.menu.YouTubePlaylistMenuKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            byte b9 = b8;
                            Unit unit = Unit.INSTANCE;
                            Function0 function09 = function0;
                            CoroutineScope coroutineScope2 = coroutineScope;
                            switch (b9) {
                                case 0:
                                    String str3 = (String) obj6;
                                    str3.getClass();
                                    AwaitKt.launch$default(coroutineScope2, null, null, new YouTubePlaylistMenuKt$YouTubePlaylistMenu$16$1$1(list13, str3, context2, playlistItem6, null, (byte) 0), 3);
                                    function09.invoke();
                                    break;
                                default:
                                    String str4 = (String) obj6;
                                    str4.getClass();
                                    AwaitKt.launch$default(coroutineScope2, null, null, new YouTubePlaylistMenuKt$YouTubePlaylistMenu$16$1$1(list13, str4, context2, playlistItem6, null, (byte) 1), 3);
                                    function09.invoke();
                                    break;
                            }
                            return unit;
                        }
                    };
                    list9 = list13;
                    playlistItem4 = playlistItem6;
                    gapComposer7.updateRememberedValue(obj2);
                } else {
                    List list14 = list7;
                    i12 = 32;
                    playlistItem4 = playlistItem3;
                    i10 = i23;
                    list9 = list14;
                    obj2 = objRememberedValue20;
                    context2 = context;
                    i11 = 2048;
                }
                Function1 function15 = (Function1) obj2;
                boolean zChangedInstance5 = (i21 != 256 ? false : z2) | (i22 != i12 ? false : z2) | gapComposer7.changedInstance(playlistItem4) | gapComposer7.changedInstance(context2);
                if (i10 != i11) {
                    z2 = false;
                }
                boolean z6 = zChangedInstance5 | z2;
                Object objRememberedValue21 = gapComposer7.rememberedValue();
                if (z6 || objRememberedValue21 == obj5) {
                    final byte b9 = 1;
                    final PlaylistItem playlistItem7 = playlistItem4;
                    final List list15 = list9;
                    Object obj6 = new Function1() { // from class: com.metrolist.music.ui.menu.YouTubePlaylistMenuKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj62) {
                            byte b92 = b9;
                            Unit unit = Unit.INSTANCE;
                            Function0 function09 = function0;
                            CoroutineScope coroutineScope2 = coroutineScope;
                            switch (b92) {
                                case 0:
                                    String str3 = (String) obj62;
                                    str3.getClass();
                                    AwaitKt.launch$default(coroutineScope2, null, null, new YouTubePlaylistMenuKt$YouTubePlaylistMenu$16$1$1(list15, str3, context2, playlistItem7, null, (byte) 0), 3);
                                    function09.invoke();
                                    break;
                                default:
                                    String str4 = (String) obj62;
                                    str4.getClass();
                                    AwaitKt.launch$default(coroutineScope2, null, null, new YouTubePlaylistMenuKt$YouTubePlaylistMenu$16$1$1(list15, str4, context2, playlistItem7, null, (byte) 1), 3);
                                    function09.invoke();
                                    break;
                            }
                            return unit;
                        }
                    };
                    list8 = list15;
                    gapComposer7.updateRememberedValue(obj6);
                    objRememberedValue21 = obj6;
                } else {
                    list8 = list9;
                }
                gapComposer4 = gapComposer7;
                AlbumMenuKt.ExportDialog(function08, null, function15, (Function1) objRememberedValue21, gapComposer4, 6);
                gapComposer4.end(false);
            } else {
                gapComposer4 = gapComposer7;
                list8 = list7;
                gapComposer4.startReplaceGroup(-117347891);
                gapComposer4.end(false);
            }
            gapComposer = gapComposer4;
            list3 = list8;
            function03 = function05;
        } else {
            gapComposer5.skipToGroupEnd();
            gapComposer = gapComposer5;
            list3 = list2;
            function03 = function02;
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            final byte b10 = 0;
            function2 = new Function2(playlistItem, list3, coroutineScope, function0, function03, i, i2, b10) { // from class: com.metrolist.music.ui.menu.YouTubePlaylistMenuKt$$ExternalSyntheticLambda8
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ PlaylistItem f$0;
                public final /* synthetic */ List f$1;
                public final /* synthetic */ CoroutineScope f$2;
                public final /* synthetic */ Function0 f$3;
                public final /* synthetic */ Function0 f$4;
                public final /* synthetic */ byte f$7;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$r8$classId = b10;
                    this.f$7 = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj42, Object obj52) {
                    byte b42 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    switch (b42) {
                        case 0:
                            ((Integer) obj52).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                            YouTubeAlbumMenuKt.YouTubePlaylistMenu(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj42, iUpdateChangedFlags, this.f$7);
                            break;
                        default:
                            ((Integer) obj52).getClass();
                            int iUpdateChangedFlags2 = Stack.updateChangedFlags(1);
                            YouTubeAlbumMenuKt.YouTubePlaylistMenu(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj42, iUpdateChangedFlags2, this.f$7);
                            break;
                    }
                    return unit;
                }
            };
            recomposeScopeImplEndRestartGroup.block = function2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void YouTubeSelectionSongMenu(final ArrayList arrayList, final Function0 function0, final Function0 function02, Composer composer, final int i) {
        GapComposer gapComposer;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Function2 function2;
        boolean z;
        boolean z2;
        MutableState mutableState;
        SyncUtils syncUtils;
        DownloadUtil downloadUtil;
        boolean z3;
        Context context;
        NeverEqualPolicy neverEqualPolicy;
        ArrayList arrayList2;
        int i2;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState;
        Object obj;
        boolean z4;
        DownloadUtil downloadUtil2;
        MutableState mutableState2;
        MusicDatabase musicDatabase;
        Object obj2;
        GapComposer gapComposer2;
        MutableState mutableState3;
        byte b;
        byte b2;
        PaddingValuesImpl paddingValuesImpl;
        GapComposer gapComposer3;
        Object obj3;
        function0.getClass();
        function02.getClass();
        GapComposer gapComposer4 = (GapComposer) composer;
        gapComposer4.startRestartGroup(-243030846);
        int i3 = i | (gapComposer4.changed(arrayList) ? 4 : 2) | (gapComposer4.changedInstance(function0) ? 32 : 16);
        if (gapComposer4.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
            Context context2 = (Context) gapComposer4.consume(AndroidCompositionLocals_androidKt.LocalContext);
            MusicDatabase musicDatabase2 = (MusicDatabase) gapComposer4.consume(MainActivityKt.LocalDatabase);
            DownloadUtil downloadUtil3 = (DownloadUtil) gapComposer4.consume(MainActivityKt.LocalDownloadUtil);
            PlayerConnection playerConnection = (PlayerConnection) gapComposer4.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection == null) {
                recomposeScopeImplEndRestartGroup = gapComposer4.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final byte b3 = 0;
                    function2 = new Function2(arrayList, function0, function02, i, b3) { // from class: com.metrolist.music.ui.menu.YouTubeSelectionSongMenuKt$$ExternalSyntheticLambda0
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ ArrayList f$0;
                        public final /* synthetic */ Function0 f$1;
                        public final /* synthetic */ Function0 f$2;

                        {
                            this.$r8$classId = b3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            byte b4 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            Function0 function03 = this.f$2;
                            Function0 function04 = this.f$1;
                            ArrayList arrayList3 = this.f$0;
                            Composer composer2 = (Composer) obj4;
                            ((Integer) obj5).getClass();
                            switch (b4) {
                                case 0:
                                    YouTubeAlbumMenuKt.YouTubeSelectionSongMenu(arrayList3, function04, function03, composer2, Stack.updateChangedFlags(385));
                                    break;
                                default:
                                    YouTubeAlbumMenuKt.YouTubeSelectionSongMenu(arrayList3, function04, function03, composer2, Stack.updateChangedFlags(385));
                                    break;
                            }
                            return unit;
                        }
                    };
                    recomposeScopeImplEndRestartGroup.block = function2;
                }
                return;
            }
            Object objRememberedValue = gapComposer4.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            Object obj4 = objRememberedValue;
            if (objRememberedValue == neverEqualPolicy2) {
                CoroutineScope coroutineScopeCreateCompositionCoroutineScope = Stack.createCompositionCoroutineScope(gapComposer4);
                gapComposer4.updateRememberedValue(coroutineScopeCreateCompositionCoroutineScope);
                obj4 = coroutineScopeCreateCompositionCoroutineScope;
            }
            CoroutineScope coroutineScope = (CoroutineScope) obj4;
            SyncUtils syncUtils2 = (SyncUtils) gapComposer4.consume(MainActivityKt.LocalSyncUtils);
            Object[] objArr = new Object[0];
            Object objRememberedValue2 = gapComposer4.rememberedValue();
            Object obj5 = objRememberedValue2;
            if (objRememberedValue2 == neverEqualPolicy2) {
                QueueKt$$ExternalSyntheticLambda2 queueKt$$ExternalSyntheticLambda2 = new QueueKt$$ExternalSyntheticLambda2((byte) 13);
                gapComposer4.updateRememberedValue(queueKt$$ExternalSyntheticLambda2);
                obj5 = queueKt$$ExternalSyntheticLambda2;
            }
            MutableState mutableState4 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) obj5, gapComposer4, 48);
            ListenTogetherManager listenTogetherManager = (ListenTogetherManager) gapComposer4.consume(MainActivityKt.LocalListenTogetherManager);
            boolean z5 = (listenTogetherManager == null || !listenTogetherManager.client.isInRoom() || listenTogetherManager.isHost()) ? false : true;
            Object objRememberedValue3 = gapComposer4.rememberedValue();
            Object objM = objRememberedValue3;
            if (objRememberedValue3 == neverEqualPolicy2) {
                objM = Fragment$5$$ExternalSyntheticOutline0.m(1, gapComposer4);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = (ParcelableSnapshotMutableIntState) objM;
            Object objRememberedValue4 = gapComposer4.rememberedValue();
            Object obj6 = objRememberedValue4;
            if (objRememberedValue4 == neverEqualPolicy2) {
                ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer4.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default);
                obj6 = parcelableSnapshotMutableStateMutableStateOf$default;
            }
            MutableState mutableState5 = (MutableState) obj6;
            int i4 = i3 & 14;
            boolean z6 = i4 == 4;
            Object objRememberedValue5 = gapComposer4.rememberedValue();
            Object obj7 = objRememberedValue5;
            if (z6 || objRememberedValue5 == neverEqualPolicy2) {
                if (arrayList.isEmpty()) {
                    z = false;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default2 = Stack.mutableStateOf$default(Boolean.valueOf(z));
                    gapComposer4.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default2);
                    obj7 = parcelableSnapshotMutableStateMutableStateOf$default2;
                } else {
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        if (it.hasNext()) {
                            HexFormatKt.toMediaMetadata((SongItem) it.next());
                            z = false;
                            ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default22 = Stack.mutableStateOf$default(Boolean.valueOf(z));
                            gapComposer4.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default22);
                            obj7 = parcelableSnapshotMutableStateMutableStateOf$default22;
                        }
                    }
                    z = true;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default222 = Stack.mutableStateOf$default(Boolean.valueOf(z));
                    gapComposer4.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default222);
                    obj7 = parcelableSnapshotMutableStateMutableStateOf$default222;
                }
                recomposeScopeImplEndRestartGroup.block = function2;
            }
            MutableState mutableState6 = (MutableState) obj7;
            boolean z7 = i4 == 4;
            Object objRememberedValue6 = gapComposer4.rememberedValue();
            Object obj8 = objRememberedValue6;
            if (z7 || objRememberedValue6 == neverEqualPolicy2) {
                if (arrayList.isEmpty()) {
                    z2 = true;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default3 = Stack.mutableStateOf$default(Boolean.valueOf(z2));
                    gapComposer4.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default3);
                    obj8 = parcelableSnapshotMutableStateMutableStateOf$default3;
                } else {
                    Iterator it2 = arrayList.iterator();
                    if (it2.hasNext()) {
                        HexFormatKt.toMediaMetadata((SongItem) it2.next());
                        z2 = false;
                    }
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default32 = Stack.mutableStateOf$default(Boolean.valueOf(z2));
                    gapComposer4.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default32);
                    obj8 = parcelableSnapshotMutableStateMutableStateOf$default32;
                }
                recomposeScopeImplEndRestartGroup.block = function2;
            }
            MutableState mutableState7 = (MutableState) obj8;
            boolean zChangedInstance = (i4 == 4) | gapComposer4.changedInstance(downloadUtil3);
            Object objRememberedValue7 = gapComposer4.rememberedValue();
            boolean z8 = z5;
            Continuation continuation = null;
            if (zChangedInstance || objRememberedValue7 == neverEqualPolicy2) {
                mutableState = mutableState4;
                syncUtils = syncUtils2;
                downloadUtil = downloadUtil3;
                z3 = z8;
                context = context2;
                neverEqualPolicy = neverEqualPolicy2;
                arrayList2 = arrayList;
                SelectionSongsMenuKt$SelectionSongMenu$1$1 selectionSongsMenuKt$SelectionSongMenu$1$1 = new SelectionSongsMenuKt$SelectionSongMenu$1$1(arrayList2, downloadUtil, parcelableSnapshotMutableIntState2, continuation, (byte) 1);
                i2 = i3;
                parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState2;
                gapComposer4.updateRememberedValue(selectionSongsMenuKt$SelectionSongMenu$1$1);
                obj = selectionSongsMenuKt$SelectionSongMenu$1$1;
            } else {
                syncUtils = syncUtils2;
                downloadUtil = downloadUtil3;
                mutableState = mutableState4;
                i2 = i3;
                z3 = z8;
                parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState2;
                context = context2;
                neverEqualPolicy = neverEqualPolicy2;
                arrayList2 = arrayList;
                obj = objRememberedValue7;
            }
            Stack.LaunchedEffect(gapComposer4, arrayList2, (Function2) obj);
            boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            Object objRememberedValue8 = gapComposer4.rememberedValue();
            if (objRememberedValue8 == neverEqualPolicy) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                int size = arrayList2.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj9 = arrayList2.get(i5);
                    int i6 = i5 + 1;
                    boolean z9 = zBooleanValue;
                    MediaMetadata mediaMetadata = HexFormatKt.toMediaMetadata((SongItem) obj9);
                    MediaMetadata.Album album = mediaMetadata.album;
                    DownloadUtil downloadUtil4 = downloadUtil;
                    SongEntity songEntity = new SongEntity(mediaMetadata.id, mediaMetadata.title, mediaMetadata.duration, mediaMetadata.thumbnailUrl, album != null ? album.id : null, album != null ? album.title : null, false, false, mediaMetadata.libraryAddToken, mediaMetadata.libraryRemoveToken, false, false, null, 133974976);
                    int i7 = size;
                    List<MediaMetadata.Artist> list = mediaMetadata.artists;
                    MutableState mutableState8 = mutableState5;
                    MusicDatabase musicDatabase3 = musicDatabase2;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (MediaMetadata.Artist artist : list) {
                        String str = artist.id;
                        if (str == null) {
                            str = "";
                        }
                        arrayList4.add(new ArtistEntity(str, artist.name, null, null, null, false, null, 508));
                    }
                    arrayList3.add(new Song(songEntity, arrayList4, album != null ? new AlbumEntity(album.id, null, album.title, null, mediaMetadata.thumbnailUrl, 0, 0, false, 32554) : null, 20));
                    arrayList2 = arrayList;
                    musicDatabase2 = musicDatabase3;
                    downloadUtil = downloadUtil4;
                    zBooleanValue = z9;
                    size = i7;
                    i5 = i6;
                    mutableState5 = mutableState8;
                }
                z4 = zBooleanValue;
                downloadUtil2 = downloadUtil;
                mutableState2 = mutableState5;
                musicDatabase = musicDatabase2;
                SnapshotStateList mutableStateList = Stack.toMutableStateList(arrayList3);
                gapComposer4.updateRememberedValue(mutableStateList);
                obj2 = mutableStateList;
            } else {
                z4 = zBooleanValue;
                downloadUtil2 = downloadUtil;
                mutableState2 = mutableState5;
                musicDatabase = musicDatabase2;
                obj2 = objRememberedValue8;
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
            MutableState mutableState9 = mutableState;
            boolean zChanged = gapComposer4.changed(mutableState9);
            Object objRememberedValue9 = gapComposer4.rememberedValue();
            Object obj10 = objRememberedValue9;
            if (zChanged || objRememberedValue9 == neverEqualPolicy) {
                SongMenuKt$$ExternalSyntheticLambda2 songMenuKt$$ExternalSyntheticLambda2 = new SongMenuKt$$ExternalSyntheticLambda2(mutableState9, (byte) 23);
                gapComposer4.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda2);
                obj10 = songMenuKt$$ExternalSyntheticLambda2;
            }
            Function0 function03 = (Function0) obj10;
            Object objRememberedValue10 = gapComposer4.rememberedValue();
            Object obj11 = objRememberedValue10;
            if (objRememberedValue10 == neverEqualPolicy) {
                SongMenuKt$$ExternalSyntheticLambda16 songMenuKt$$ExternalSyntheticLambda16 = new SongMenuKt$$ExternalSyntheticLambda16((byte) 17);
                gapComposer4.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda16);
                obj11 = songMenuKt$$ExternalSyntheticLambda16;
            }
            Function1 function1 = (Function1) obj11;
            Object objRememberedValue11 = gapComposer4.rememberedValue();
            Object obj12 = objRememberedValue11;
            if (objRememberedValue11 == neverEqualPolicy) {
                SongMenuKt$$ExternalSyntheticLambda16 songMenuKt$$ExternalSyntheticLambda162 = new SongMenuKt$$ExternalSyntheticLambda16((byte) 18);
                gapComposer4.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda162);
                obj12 = songMenuKt$$ExternalSyntheticLambda162;
            }
            Function1 function12 = (Function1) obj12;
            SyncUtils syncUtils3 = syncUtils;
            NeverEqualPolicy neverEqualPolicy3 = neverEqualPolicy;
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState3 = parcelableSnapshotMutableIntState;
            MusicDatabase musicDatabase4 = musicDatabase;
            DownloadUtil downloadUtil5 = downloadUtil2;
            Context context3 = context;
            AlbumMenuKt.AddToPlaylistDialogOnline(z4, false, null, snapshotStateList, function03, function1, function12, null, null, gapComposer4, 1772544, 390);
            if (((Boolean) mutableState2.getValue()).booleanValue()) {
                gapComposer4.startReplaceGroup(1187824384);
                Object objRememberedValue12 = gapComposer4.rememberedValue();
                if (objRememberedValue12 == neverEqualPolicy3) {
                    mutableState3 = mutableState2;
                    SongMenuKt$$ExternalSyntheticLambda2 songMenuKt$$ExternalSyntheticLambda22 = new SongMenuKt$$ExternalSyntheticLambda2(mutableState3, (byte) 24);
                    gapComposer4.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda22);
                    obj3 = songMenuKt$$ExternalSyntheticLambda22;
                } else {
                    mutableState3 = mutableState2;
                    obj3 = objRememberedValue12;
                }
                b2 = 1;
                DialogKt.DefaultDialog((Function0) obj3, null, null, null, Expect_jvmKt.rememberComposableLambda(2116425967, new SelectionSongsMenuKt$$ExternalSyntheticLambda12(b2, context3, mutableState3, arrayList), gapComposer4), null, AlbumMenuKt.lambda$848949317, gapComposer4, 1597446, 46);
                gapComposer2 = gapComposer4;
                b = 0;
                gapComposer2.end(false);
            } else {
                gapComposer2 = gapComposer4;
                mutableState3 = mutableState2;
                b = 0;
                b2 = 1;
                gapComposer2.startReplaceGroup(1189085216);
                gapComposer2.end(false);
            }
            String strStringResource = MathKt.stringResource(R.string.queue_all_songs, gapComposer2);
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            PaddingValuesImpl paddingValuesImpl2 = new PaddingValuesImpl(8.0f, 8.0f, 8.0f, OffsetKt.asPaddingValues(OffsetKt.current(gapComposer2).systemBars, gapComposer2).mo122calculateBottomPaddingD9Ej5fM() + 8.0f + CropImageView.DEFAULT_ASPECT_RATIO);
            boolean z10 = z3;
            int i8 = (gapComposer2.changed(z10) ? 1 : 0) | (gapComposer2.changedInstance(playerConnection) ? 1 : 0) | (gapComposer2.changed(strStringResource) ? 1 : 0) | (i4 != 4 ? b : b2);
            if ((i2 & 112) != 32) {
                b2 = b;
            }
            int i9 = i8 | b2 | (gapComposer2.changed(mutableState9) ? 1 : 0) | (gapComposer2.changed(mutableState7) ? 1 : 0) | (gapComposer2.changedInstance(musicDatabase4) ? 1 : 0) | (gapComposer2.changedInstance(coroutineScope) ? 1 : 0) | (gapComposer2.changedInstance(downloadUtil5) ? 1 : 0) | (gapComposer2.changed(mutableState6) ? 1 : 0) | (gapComposer2.changedInstance(syncUtils3) ? 1 : 0);
            GapComposer gapComposer5 = gapComposer2;
            Object objRememberedValue13 = gapComposer5.rememberedValue();
            if (i9 != 0 || objRememberedValue13 == neverEqualPolicy3) {
                paddingValuesImpl = paddingValuesImpl2;
                objRememberedValue13 = new AlbumScreenKt$$ExternalSyntheticLambda7(z10, playerConnection, strStringResource, arrayList, function02, function0, mutableState9, mutableState7, musicDatabase4, coroutineScope, downloadUtil5, mutableState6, syncUtils3, parcelableSnapshotMutableIntState3, mutableState3);
                GapComposer gapComposer6 = gapComposer5;
                gapComposer6.updateRememberedValue(objRememberedValue13);
                gapComposer3 = gapComposer6;
            } else {
                gapComposer3 = gapComposer5;
                paddingValuesImpl = paddingValuesImpl2;
            }
            IntMath.LazyColumn(null, null, paddingValuesImpl, null, null, null, false, null, (Function1) objRememberedValue13, gapComposer3, 0, 507);
            gapComposer = gapComposer3;
        } else {
            gapComposer4.skipToGroupEnd();
            gapComposer = gapComposer4;
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            final byte b4 = 1;
            function2 = new Function2(arrayList, function0, function02, i, b4) { // from class: com.metrolist.music.ui.menu.YouTubeSelectionSongMenuKt$$ExternalSyntheticLambda0
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ ArrayList f$0;
                public final /* synthetic */ Function0 f$1;
                public final /* synthetic */ Function0 f$2;

                {
                    this.$r8$classId = b4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj42, Object obj52) {
                    byte b42 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    Function0 function032 = this.f$2;
                    Function0 function04 = this.f$1;
                    ArrayList arrayList32 = this.f$0;
                    Composer composer2 = (Composer) obj42;
                    ((Integer) obj52).getClass();
                    switch (b42) {
                        case 0:
                            YouTubeAlbumMenuKt.YouTubeSelectionSongMenu(arrayList32, function04, function032, composer2, Stack.updateChangedFlags(385));
                            break;
                        default:
                            YouTubeAlbumMenuKt.YouTubeSelectionSongMenu(arrayList32, function04, function032, composer2, Stack.updateChangedFlags(385));
                            break;
                    }
                    return unit;
                }
            };
            recomposeScopeImplEndRestartGroup.block = function2;
        }
    }
}
