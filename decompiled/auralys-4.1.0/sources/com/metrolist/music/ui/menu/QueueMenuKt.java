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
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.navigation.NavHostController;
import coil3.util.FileSystemsKt;
import com.google.common.math.IntMath;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.component.BottomSheetState;
import com.metrolist.music.ui.component.DialogKt;
import com.metrolist.music.ui.component.MenuKt;
import com.metrolist.music.utils.SyncUtils;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class QueueMenuKt {
    public static final void QueueMenu(final MediaMetadata mediaMetadata, final BottomSheetState bottomSheetState, final Function0 function0, final Function0 function02, Composer composer, int i) {
        GapComposer gapComposer;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        QueueMenuKt$$ExternalSyntheticLambda0 queueMenuKt$$ExternalSyntheticLambda0;
        Object obj;
        MediaMetadata mediaMetadata2;
        DownloadUtil downloadUtil;
        int i2;
        PlayerConnection playerConnection;
        boolean z;
        NeverEqualPolicy neverEqualPolicy;
        AnimateAsState animateAsState;
        final MutableState mutableState;
        Modifier modifier;
        boolean z2;
        GapComposer gapComposer2;
        boolean z3;
        SongEntity songEntity;
        PaddingValuesImpl paddingValuesImpl;
        GapComposer gapComposer3;
        SongEntity songEntity2;
        SongEntity songEntity3;
        Object queueMenuKt$$ExternalSyntheticLambda5;
        function0.getClass();
        function02.getClass();
        GapComposer gapComposer4 = (GapComposer) composer;
        gapComposer4.startRestartGroup(1580231390);
        int i3 = i | (gapComposer4.changed(mediaMetadata) ? 4 : 2) | (gapComposer4.changed(bottomSheetState) ? 32 : 16) | (gapComposer4.changedInstance(function0) ? 256 : 128) | (gapComposer4.changedInstance(function02) ? 2048 : 1024);
        if (gapComposer4.shouldExecute(i3 & 1, (i3 & 1171) != 1170)) {
            List list = mediaMetadata.artists;
            String str = mediaMetadata.id;
            final NavHostController navHostController = (NavHostController) gapComposer4.consume(MainActivityKt.LocalNavController);
            final Context context = (Context) gapComposer4.consume(AndroidCompositionLocals_androidKt.LocalContext);
            final MusicDatabase musicDatabase = (MusicDatabase) gapComposer4.consume(MainActivityKt.LocalDatabase);
            PlayerConnection playerConnection2 = (PlayerConnection) gapComposer4.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection2 == null) {
                recomposeScopeImplEndRestartGroup = gapComposer4.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    queueMenuKt$$ExternalSyntheticLambda0 = new QueueMenuKt$$ExternalSyntheticLambda0(mediaMetadata, bottomSheetState, function0, function02, i, (byte) 0);
                    recomposeScopeImplEndRestartGroup.block = queueMenuKt$$ExternalSyntheticLambda0;
                }
                return;
            }
            Object objRememberedValue = gapComposer4.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            Object obj2 = objRememberedValue;
            if (objRememberedValue == neverEqualPolicy2) {
                CoroutineScope coroutineScopeCreateCompositionCoroutineScope = Stack.createCompositionCoroutineScope(gapComposer4);
                gapComposer4.updateRememberedValue(coroutineScopeCreateCompositionCoroutineScope);
                obj2 = coroutineScopeCreateCompositionCoroutineScope;
            }
            final CoroutineScope coroutineScope = (CoroutineScope) obj2;
            SyncUtils syncUtils = (SyncUtils) gapComposer4.consume(MainActivityKt.LocalSyncUtils);
            DownloadUtil downloadUtil2 = (DownloadUtil) gapComposer4.consume(MainActivityKt.LocalDownloadUtil);
            final MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(musicDatabase.$$delegate_0.song(str), null, gapComposer4, 48);
            final MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(downloadUtil2.getDownload(str), null, gapComposer4, 48);
            Object objRememberedValue2 = gapComposer4.rememberedValue();
            Object objM = objRememberedValue2;
            if (objRememberedValue2 == neverEqualPolicy2) {
                objM = Format$$ExternalSyntheticOutline0.m(CropImageView.DEFAULT_ASPECT_RATIO, gapComposer4);
            }
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) objM;
            AnimateAsState animateAsStateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(parcelableSnapshotMutableFloatState.getFloatValue(), ArcSplineKt.tween$default(800, 0, null, 6), "", gapComposer4, 3120, 20);
            boolean zChanged = gapComposer4.changed(list);
            Object objRememberedValue3 = gapComposer4.rememberedValue();
            Object obj3 = objRememberedValue3;
            if (zChanged || objRememberedValue3 == neverEqualPolicy2) {
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    if (((MediaMetadata.Artist) obj4).id != null) {
                        arrayList.add(obj4);
                    }
                }
                gapComposer4.updateRememberedValue(arrayList);
                obj3 = arrayList;
            }
            final List list2 = (List) obj3;
            Object[] objArr = new Object[0];
            Object objRememberedValue4 = gapComposer4.rememberedValue();
            Object obj5 = objRememberedValue4;
            if (objRememberedValue4 == neverEqualPolicy2) {
                AlbumMenuKt$$ExternalSyntheticLambda3 albumMenuKt$$ExternalSyntheticLambda3 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 26);
                gapComposer4.updateRememberedValue(albumMenuKt$$ExternalSyntheticLambda3);
                obj5 = albumMenuKt$$ExternalSyntheticLambda3;
            }
            final MutableState mutableState2 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) obj5, gapComposer4, 48);
            boolean zBooleanValue = ((Boolean) mutableState2.getValue()).booleanValue();
            int i4 = i3 & 14;
            boolean zChangedInstance = gapComposer4.changedInstance(musicDatabase) | (i4 == 4);
            Object objRememberedValue5 = gapComposer4.rememberedValue();
            Object obj6 = objRememberedValue5;
            if (zChangedInstance || objRememberedValue5 == neverEqualPolicy2) {
                QueueMenuKt$QueueMenu$2$1 queueMenuKt$QueueMenu$2$1 = new QueueMenuKt$QueueMenu$2$1(musicDatabase, mediaMetadata, null, (byte) 0);
                gapComposer4.updateRememberedValue(queueMenuKt$QueueMenu$2$1);
                obj6 = queueMenuKt$QueueMenu$2$1;
            }
            Function1 function1 = (Function1) obj6;
            boolean z4 = i4 == 4;
            Object objRememberedValue6 = gapComposer4.rememberedValue();
            if (z4 || objRememberedValue6 == neverEqualPolicy2) {
                QueueMenuKt$QueueMenu$3$1 queueMenuKt$QueueMenu$3$1 = new QueueMenuKt$QueueMenu$3$1(mediaMetadata, null, (byte) 0);
                gapComposer4.updateRememberedValue(queueMenuKt$QueueMenu$3$1);
                obj = queueMenuKt$QueueMenu$3$1;
            } else {
                obj = objRememberedValue6;
            }
            Function1 function12 = (Function1) obj;
            boolean zChanged2 = gapComposer4.changed(mutableState2);
            Object objRememberedValue7 = gapComposer4.rememberedValue();
            Object obj7 = objRememberedValue7;
            if (zChanged2 || objRememberedValue7 == neverEqualPolicy2) {
                QueueMenuKt$$ExternalSyntheticLambda2 queueMenuKt$$ExternalSyntheticLambda2 = new QueueMenuKt$$ExternalSyntheticLambda2(mutableState2, (byte) 0);
                gapComposer4.updateRememberedValue(queueMenuKt$$ExternalSyntheticLambda2);
                obj7 = queueMenuKt$$ExternalSyntheticLambda2;
            }
            AlbumMenuKt.AddToPlaylistDialog(zBooleanValue, false, function1, function12, (Function0) obj7, null, gapComposer4, 0);
            Object[] objArr2 = new Object[0];
            Object objRememberedValue8 = gapComposer4.rememberedValue();
            Object obj8 = objRememberedValue8;
            if (objRememberedValue8 == neverEqualPolicy2) {
                AlbumMenuKt$$ExternalSyntheticLambda3 albumMenuKt$$ExternalSyntheticLambda32 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 27);
                gapComposer4.updateRememberedValue(albumMenuKt$$ExternalSyntheticLambda32);
                obj8 = albumMenuKt$$ExternalSyntheticLambda32;
            }
            MutableState mutableState3 = (MutableState) SaverKt.rememberSaveable(objArr2, (Function0) obj8, gapComposer4, 48);
            if (((Boolean) mutableState3.getValue()).booleanValue()) {
                gapComposer4.startReplaceGroup(-461460490);
                boolean zChanged3 = gapComposer4.changed(mutableState3);
                Object objRememberedValue9 = gapComposer4.rememberedValue();
                Object obj9 = objRememberedValue9;
                if (zChanged3 || objRememberedValue9 == neverEqualPolicy2) {
                    QueueMenuKt$$ExternalSyntheticLambda2 queueMenuKt$$ExternalSyntheticLambda22 = new QueueMenuKt$$ExternalSyntheticLambda2(mutableState3, (byte) 15);
                    gapComposer4.updateRememberedValue(queueMenuKt$$ExternalSyntheticLambda22);
                    obj9 = queueMenuKt$$ExternalSyntheticLambda22;
                }
                Function0 function03 = (Function0) obj9;
                boolean zChangedInstance2 = gapComposer4.changedInstance(list2) | gapComposer4.changedInstance(navHostController) | gapComposer4.changed(mutableState3) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048);
                Object objRememberedValue10 = gapComposer4.rememberedValue();
                if (zChangedInstance2 || objRememberedValue10 == neverEqualPolicy2) {
                    downloadUtil = downloadUtil2;
                    mediaMetadata2 = mediaMetadata;
                    i2 = i3;
                    playerConnection = playerConnection2;
                    z = false;
                    neverEqualPolicy = neverEqualPolicy2;
                    animateAsState = animateAsStateAnimateFloatAsState;
                    mutableState = mutableState3;
                    modifier = null;
                    queueMenuKt$$ExternalSyntheticLambda5 = new QueueMenuKt$$ExternalSyntheticLambda5(list2, navHostController, mutableState, bottomSheetState, function02, (byte) 0);
                    gapComposer4.updateRememberedValue(queueMenuKt$$ExternalSyntheticLambda5);
                } else {
                    downloadUtil = downloadUtil2;
                    i2 = i3;
                    playerConnection = playerConnection2;
                    z = false;
                    neverEqualPolicy = neverEqualPolicy2;
                    animateAsState = animateAsStateAnimateFloatAsState;
                    mutableState = mutableState3;
                    queueMenuKt$$ExternalSyntheticLambda5 = objRememberedValue10;
                    modifier = null;
                    mediaMetadata2 = mediaMetadata;
                }
                DialogKt.ListDialog(function03, modifier, (Function1) queueMenuKt$$ExternalSyntheticLambda5, gapComposer4, z ? 1 : 0);
                gapComposer4.end(z);
            } else {
                mediaMetadata2 = mediaMetadata;
                downloadUtil = downloadUtil2;
                i2 = i3;
                playerConnection = playerConnection2;
                z = false;
                neverEqualPolicy = neverEqualPolicy2;
                animateAsState = animateAsStateAnimateFloatAsState;
                mutableState = mutableState3;
                modifier = null;
                gapComposer4.startReplaceGroup(-459847932);
                gapComposer4.end(false);
            }
            Song song = (Song) mutableStateCollectAsStateWithLifecycle.getValue();
            if ((song == null || (songEntity3 = song.song) == null || !songEntity3.isEpisode) && !mediaMetadata2.isEpisode) {
                Song song2 = (Song) mutableStateCollectAsStateWithLifecycle.getValue();
                if (song2 == null || (songEntity = song2.song) == null) {
                    z2 = true;
                } else {
                    z2 = true;
                    if (songEntity.liked) {
                        gapComposer2 = gapComposer4;
                        z3 = true;
                    }
                }
                gapComposer2 = gapComposer4;
                z3 = z;
            } else {
                Song song3 = (Song) mutableStateCollectAsStateWithLifecycle.getValue();
                if (((song3 == null || (songEntity2 = song3.song) == null) ? modifier : songEntity2.inLibrary) != null) {
                    gapComposer2 = gapComposer4;
                    z2 = true;
                    z3 = true;
                } else {
                    gapComposer2 = gapComposer4;
                    z3 = z;
                    z2 = true;
                }
            }
            boolean z5 = z;
            int i5 = i2;
            final DownloadUtil downloadUtil3 = downloadUtil;
            boolean z6 = z2;
            boolean z7 = z3;
            GapComposer gapComposer5 = gapComposer2;
            final PlayerConnection playerConnection3 = playerConnection;
            MenuKt.MediaMetadataListItem(mediaMetadata2, modifier, Expect_jvmKt.rememberComposableLambda(375833098, new QueueMenuKt$$ExternalSyntheticLambda6(coroutineScope, musicDatabase, mutableStateCollectAsStateWithLifecycle, mediaMetadata2, context, syncUtils, z7), gapComposer5), gapComposer5, i4 | 196608);
            CardKt.m261HorizontalDivider9IZ8Weo(null, CropImageView.DEFAULT_ASPECT_RATIO, 0L, gapComposer5, 0, 7);
            OffsetKt.Spacer(gapComposer5, SizeKt.m145height3ABfNKs(Modifier.Companion.$$INSTANCE, 12.0f));
            int i6 = ((Configuration) gapComposer5.consume(AndroidCompositionLocals_androidKt.LocalConfiguration)).orientation;
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            PaddingValuesImpl paddingValuesImpl2 = new PaddingValuesImpl(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, OffsetKt.asPaddingValues(OffsetKt.current(gapComposer5).systemBars, gapComposer5).mo122calculateBottomPaddingD9Ej5fM() + 8.0f + CropImageView.DEFAULT_ASPECT_RATIO);
            final AnimateAsState animateAsState2 = animateAsState;
            boolean zChangedInstance3 = ((i5 & 7168) == 2048 ? z6 : z5) | gapComposer5.changedInstance(playerConnection3) | (i4 == 4 ? z6 : z5) | gapComposer5.changed(mutableState2) | gapComposer5.changedInstance(context) | gapComposer5.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer5.changed(mutableStateCollectAsStateWithLifecycle2) | gapComposer5.changedInstance(downloadUtil3) | gapComposer5.changedInstance(list2) | gapComposer5.changedInstance(navHostController) | ((i5 & 112) == 32 ? z6 : z5) | gapComposer5.changed(mutableState) | gapComposer5.changed(animateAsState2) | gapComposer5.changedInstance(coroutineScope) | gapComposer5.changedInstance(musicDatabase);
            if ((i5 & 896) == 256) {
                z5 = z6;
            }
            boolean z8 = zChangedInstance3 | z5;
            Object objRememberedValue11 = gapComposer5.rememberedValue();
            if (z8 || objRememberedValue11 == neverEqualPolicy) {
                paddingValuesImpl = paddingValuesImpl2;
                Function1 function13 = new Function1() { // from class: com.metrolist.music.ui.menu.QueueMenuKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj10) {
                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj10;
                        lazyListIntervalContent.getClass();
                        Function0 function04 = function02;
                        PlayerConnection playerConnection4 = playerConnection3;
                        MediaMetadata mediaMetadata3 = mediaMetadata;
                        MutableState mutableState4 = mutableState2;
                        Context context2 = context;
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 2002458483, new QueueMenuKt$$ExternalSyntheticLambda9((Object) function04, (Object) playerConnection4, (Object) mediaMetadata3, (Object) mutableState4, (Object) context2, (byte) 0)), 3);
                        MutableState mutableState5 = mutableStateCollectAsStateWithLifecycle;
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 1957947114, new SongMenuKt$$ExternalSyntheticLambda34(function04, mutableState5, playerConnection4, mediaMetadata3, (byte) 8)), 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$1549923499, 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 1141899884, new QueueMenuKt$$ExternalSyntheticLambda11(context2, mediaMetadata3, downloadUtil3, mutableStateCollectAsStateWithLifecycle2, (byte) 0)), 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$733876269, 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 325852654, new QueueMenuKt$$ExternalSyntheticLambda12((Object) list2, (Object) mediaMetadata3, (Object) navHostController, (Object) bottomSheetState, (Object) function04, (Object) mutableState, (byte) 0)), 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.f261lambda$82170961, 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -490194576, new AlbumMenuKt$$ExternalSyntheticLambda20(coroutineScope, mediaMetadata3, mutableState5, musicDatabase, function0, function04, animateAsState2, parcelableSnapshotMutableFloatState)), 3);
                        return Unit.INSTANCE;
                    }
                };
                gapComposer3 = gapComposer5;
                gapComposer3.updateRememberedValue(function13);
                objRememberedValue11 = function13;
            } else {
                paddingValuesImpl = paddingValuesImpl2;
                gapComposer3 = gapComposer5;
            }
            GapComposer gapComposer6 = gapComposer3;
            IntMath.LazyColumn(null, null, paddingValuesImpl, null, null, null, false, null, (Function1) objRememberedValue11, gapComposer6, 0, 507);
            gapComposer = gapComposer6;
        } else {
            gapComposer4.skipToGroupEnd();
            gapComposer = gapComposer4;
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            queueMenuKt$$ExternalSyntheticLambda0 = new QueueMenuKt$$ExternalSyntheticLambda0(mediaMetadata, bottomSheetState, function0, function02, i, (byte) 2);
            recomposeScopeImplEndRestartGroup.block = queueMenuKt$$ExternalSyntheticLambda0;
        }
    }
}
