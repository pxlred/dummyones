package com.metrolist.music.ui.menu;

import android.content.Context;
import android.content.res.Configuration;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.FlowRowOverflow;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.layout.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AppBarKt$$ExternalSyntheticLambda8;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.GapComposer$$ExternalSyntheticLambda0;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater$$ExternalSyntheticLambda0;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.window.DialogProperties;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentManager;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.navigation.NavHostController;
import coil3.ComponentRegistry$Builder$$ExternalSyntheticLambda2;
import coil3.util.FileSystemsKt;
import coil3.util.LifecyclesKt;
import com.google.common.math.IntMath;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda21;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda39;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda9;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.listentogether.ConnectionState;
import com.metrolist.music.listentogether.ListenTogetherManager;
import com.metrolist.music.listentogether.RoomRole;
import com.metrolist.music.listentogether.proto.Listentogether;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.CastConnectionHandler;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.playback.MusicService;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.component.BottomSheetState;
import com.metrolist.music.ui.component.DialogKt;
import com.metrolist.music.ui.component.MenuKt;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda43;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda84;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda92;
import com.metrolist.music.utils.DataStoreKt$rememberPreference$1$1;
import com.metrolist.music.utils.UtilsKt;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.Constants;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class PlayerMenuKt {
    public static final void ListenTogetherDialog(int i, Composer composer, MediaMetadata mediaMetadata, final Function0 function0, boolean z) {
        int i2;
        GapComposer gapComposer;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        PlayerKt$$ExternalSyntheticLambda43 playerKt$$ExternalSyntheticLambda43;
        MutableState mutableState;
        MutableState mutableState2;
        MutableState mutableState3;
        String str;
        MutableState mutableState4;
        MutableState mutableState5;
        MutableState mutableState6;
        Object playerMenuKt$ListenTogetherDialog$8$1;
        MutableState mutableState7;
        MutableState mutableState8;
        final MutableState mutableState9;
        String str2;
        MutableState mutableState10;
        MutableState mutableState11;
        MutableState mutableState12;
        Function0 function02 = function0;
        function02.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-621252266);
        if ((i & 6) == 0) {
            i2 = (gapComposer2.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer2.changedInstance(function02) ? 256 : 128;
        }
        if (gapComposer2.shouldExecute(i2 & 1, (i2 & 131) != 130)) {
            if (z) {
                final Context context = (Context) gapComposer2.consume(AndroidCompositionLocals_androidKt.LocalContext);
                final ListenTogetherManager listenTogetherManager = (ListenTogetherManager) gapComposer2.consume(MainActivityKt.LocalListenTogetherManager);
                String strStringResource = MathKt.stringResource(R.string.joining_room, gapComposer2);
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (listenTogetherManager == null) {
                    gapComposer2.startReplaceGroup(-711698091);
                    boolean z2 = (i2 & 896) == 256;
                    Object objRememberedValue = gapComposer2.rememberedValue();
                    if (z2 || objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new AppBarKt$$ExternalSyntheticLambda8(function02, (byte) 9);
                        gapComposer2.updateRememberedValue(objRememberedValue);
                    }
                    DialogKt.ListDialog(function02, null, (Function1) objRememberedValue, gapComposer2, (i2 >> 6) & 14);
                    gapComposer2.end(false);
                    recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        return;
                    } else {
                        playerKt$$ExternalSyntheticLambda43 = new PlayerKt$$ExternalSyntheticLambda43(z, mediaMetadata, function02, i, (byte) 4);
                    }
                } else {
                    gapComposer2.startReplaceGroup(-709861620);
                    gapComposer2.end(false);
                    final MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(listenTogetherManager.connectionState, gapComposer2);
                    MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(listenTogetherManager.roomState, gapComposer2);
                    MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle(listenTogetherManager.userId, gapComposer2);
                    MutableState mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle(listenTogetherManager.pendingJoinRequests, gapComposer2);
                    MutableState mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle(listenTogetherManager.pendingSuggestions, gapComposer2);
                    final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = UtilsKt.rememberPreference(PreferenceKeysKt.ListenTogetherUsernameKey, "", gapComposer2, 48);
                    Object[] objArr = new Object[0];
                    Object objRememberedValue2 = gapComposer2.rememberedValue();
                    if (objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 18);
                        gapComposer2.updateRememberedValue(objRememberedValue2);
                    }
                    MutableState mutableState13 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue2, gapComposer2, 48);
                    Object[] objArr2 = new Object[0];
                    boolean zChanged = gapComposer2.changed(dataStoreKt$rememberPreference$1$1RememberPreference);
                    Object objRememberedValue3 = gapComposer2.rememberedValue();
                    if (zChanged || objRememberedValue3 == neverEqualPolicy) {
                        objRememberedValue3 = new QueueMenuKt$$ExternalSyntheticLambda2(dataStoreKt$rememberPreference$1$1RememberPreference, (byte) 1);
                        gapComposer2.updateRememberedValue(objRememberedValue3);
                    }
                    final MutableState mutableState14 = (MutableState) SaverKt.rememberSaveable(objArr2, (Function0) objRememberedValue3, gapComposer2, 0);
                    Object[] objArr3 = new Object[0];
                    Object objRememberedValue4 = gapComposer2.rememberedValue();
                    if (objRememberedValue4 == neverEqualPolicy) {
                        mutableState = mutableStateCollectAsStateWithLifecycle3;
                        objRememberedValue4 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 19);
                        gapComposer2.updateRememberedValue(objRememberedValue4);
                    } else {
                        mutableState = mutableStateCollectAsStateWithLifecycle3;
                    }
                    MutableState mutableState15 = (MutableState) SaverKt.rememberSaveable(objArr3, (Function0) objRememberedValue4, gapComposer2, 48);
                    Object[] objArr4 = new Object[0];
                    Object objRememberedValue5 = gapComposer2.rememberedValue();
                    if (objRememberedValue5 == neverEqualPolicy) {
                        mutableState2 = mutableStateCollectAsStateWithLifecycle4;
                        objRememberedValue5 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 20);
                        gapComposer2.updateRememberedValue(objRememberedValue5);
                    } else {
                        mutableState2 = mutableStateCollectAsStateWithLifecycle4;
                    }
                    MutableState mutableState16 = (MutableState) SaverKt.rememberSaveable(objArr4, (Function0) objRememberedValue5, gapComposer2, 48);
                    Object[] objArr5 = new Object[0];
                    Object objRememberedValue6 = gapComposer2.rememberedValue();
                    if (objRememberedValue6 == neverEqualPolicy) {
                        mutableState3 = mutableStateCollectAsStateWithLifecycle5;
                        objRememberedValue6 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 21);
                        gapComposer2.updateRememberedValue(objRememberedValue6);
                    } else {
                        mutableState3 = mutableStateCollectAsStateWithLifecycle5;
                    }
                    MutableState mutableState17 = (MutableState) SaverKt.rememberSaveable(objArr5, (Function0) objRememberedValue6, gapComposer2, 48);
                    Object[] objArr6 = new Object[0];
                    Object objRememberedValue7 = gapComposer2.rememberedValue();
                    if (objRememberedValue7 == neverEqualPolicy) {
                        str = strStringResource;
                        objRememberedValue7 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 22);
                        gapComposer2.updateRememberedValue(objRememberedValue7);
                    } else {
                        str = strStringResource;
                    }
                    MutableState mutableState18 = (MutableState) SaverKt.rememberSaveable(objArr6, (Function0) objRememberedValue7, gapComposer2, 48);
                    Object[] objArr7 = new Object[0];
                    Object objRememberedValue8 = gapComposer2.rememberedValue();
                    if (objRememberedValue8 == neverEqualPolicy) {
                        mutableState4 = mutableState13;
                        objRememberedValue8 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 23);
                        gapComposer2.updateRememberedValue(objRememberedValue8);
                    } else {
                        mutableState4 = mutableState13;
                    }
                    final MutableState mutableState19 = (MutableState) SaverKt.rememberSaveable(objArr7, (Function0) objRememberedValue8, gapComposer2, 48);
                    String strStringResource2 = MathKt.stringResource(R.string.waiting_for_approval, gapComposer2);
                    String strStringResource3 = MathKt.stringResource(R.string.invalid_room_code, gapComposer2);
                    String strStringResource4 = MathKt.stringResource(R.string.join_request_denied, gapComposer2);
                    if (((String) mutableState18.getValue()) == null || ((String) mutableState19.getValue()) == null) {
                        int i3 = i2;
                        gapComposer2.startReplaceGroup(-699894996);
                        gapComposer2.end(false);
                        String str3 = (String) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue();
                        boolean zChanged2 = gapComposer2.changed(mutableState14) | gapComposer2.changed(dataStoreKt$rememberPreference$1$1RememberPreference);
                        Object objRememberedValue9 = gapComposer2.rememberedValue();
                        if (zChanged2 || objRememberedValue9 == neverEqualPolicy) {
                            mutableState5 = mutableState18;
                            mutableState6 = mutableStateCollectAsStateWithLifecycle2;
                            objRememberedValue9 = new PlayerMenuKt$ListenTogetherDialog$7$1(mutableState14, dataStoreKt$rememberPreference$1$1RememberPreference, null, (byte) 0);
                            gapComposer2.updateRememberedValue(objRememberedValue9);
                        } else {
                            mutableState5 = mutableState18;
                            mutableState6 = mutableStateCollectAsStateWithLifecycle2;
                        }
                        Stack.LaunchedEffect(gapComposer2, str3, (Function2) objRememberedValue9);
                        boolean zChangedInstance = gapComposer2.changedInstance(listenTogetherManager) | gapComposer2.changed(mutableState17) | gapComposer2.changed(strStringResource4) | gapComposer2.changed(strStringResource3) | gapComposer2.changed(mutableState16) | gapComposer2.changed(mutableState15) | gapComposer2.changedInstance(context);
                        Object objRememberedValue10 = gapComposer2.rememberedValue();
                        if (zChangedInstance || objRememberedValue10 == neverEqualPolicy) {
                            mutableState7 = mutableState2;
                            mutableState8 = mutableState3;
                            mutableState9 = mutableState;
                            str2 = strStringResource2;
                            playerMenuKt$ListenTogetherDialog$8$1 = new PlayerMenuKt$ListenTogetherDialog$8$1(listenTogetherManager, strStringResource4, strStringResource3, context, mutableState17, mutableState16, mutableState15, null, (byte) 0);
                            mutableState10 = mutableState17;
                            mutableState11 = mutableState16;
                            mutableState12 = mutableState15;
                            gapComposer2.updateRememberedValue(playerMenuKt$ListenTogetherDialog$8$1);
                        } else {
                            mutableState12 = mutableState15;
                            mutableState11 = mutableState16;
                            mutableState10 = mutableState17;
                            str2 = strStringResource2;
                            mutableState9 = mutableState;
                            mutableState7 = mutableState2;
                            playerMenuKt$ListenTogetherDialog$8$1 = objRememberedValue10;
                            mutableState8 = mutableState3;
                        }
                        Stack.LaunchedEffect(gapComposer2, listenTogetherManager, (Function2) playerMenuKt$ListenTogetherDialog$8$1);
                        final boolean zIsInRoom = listenTogetherManager.client.isInRoom();
                        Listentogether.RoomState roomState = (Listentogether.RoomState) mutableState6.getValue();
                        final boolean zAreEqual = Intrinsics.areEqual(roomState != null ? roomState.getHostId() : null, (String) mutableState9.getValue());
                        final MutableState mutableState20 = mutableState7;
                        final MutableState mutableState21 = mutableState4;
                        final String str4 = str;
                        boolean zChanged3 = gapComposer2.changed(zIsInRoom) | gapComposer2.changed(zAreEqual) | gapComposer2.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer2.changedInstance(listenTogetherManager) | gapComposer2.changed(mutableState6) | gapComposer2.changedInstance(context) | gapComposer2.changed(mutableState9) | gapComposer2.changed(mutableState5) | gapComposer2.changed(mutableState19) | gapComposer2.changed(mutableState7) | gapComposer2.changed(mutableState8) | ((i3 & 896) == 256) | gapComposer2.changed(mutableState14) | gapComposer2.changed(mutableState21) | gapComposer2.changed(mutableState11) | gapComposer2.changed(str2) | gapComposer2.changed(mutableState10) | gapComposer2.changed(dataStoreKt$rememberPreference$1$1RememberPreference) | gapComposer2.changed(mutableState12) | gapComposer2.changed(str4);
                        Object objRememberedValue11 = gapComposer2.rememberedValue();
                        if (zChanged3 || objRememberedValue11 == neverEqualPolicy) {
                            final String str5 = str2;
                            final MutableState mutableState22 = mutableState12;
                            final MutableState mutableState23 = mutableState11;
                            final MutableState mutableState24 = mutableState6;
                            final MutableState mutableState25 = mutableState10;
                            final MutableState mutableState26 = mutableState8;
                            final MutableState mutableState27 = mutableState5;
                            objRememberedValue11 = new Function1() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
                                    lazyListIntervalContent.getClass();
                                    final boolean z3 = zIsInRoom;
                                    final boolean z4 = zAreEqual;
                                    final byte b = 1;
                                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 444915052, new Function3() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda70
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                            String strM;
                                            int i4;
                                            int i5;
                                            Composer composer2 = (Composer) obj3;
                                            int iIntValue = ((Integer) obj4).intValue();
                                            ((LazyItemScopeImpl) obj2).getClass();
                                            GapComposer gapComposer3 = (GapComposer) composer2;
                                            if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), 24.0f, 16.0f);
                                                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, Alignment.Companion.CenterVertically, gapComposer3, 54);
                                                int iHashCode = Long.hashCode(gapComposer3.compositeKeyHashCode);
                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer3.currentCompositionLocalScope();
                                                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer3, modifierM136paddingVpY3zN4);
                                                ComposeUiNode.Companion.getClass();
                                                gapComposer3.startReusableNode();
                                                if (gapComposer3.inserting) {
                                                    gapComposer3.createNode(LayoutNode.Constructor);
                                                } else {
                                                    gapComposer3.useNode();
                                                }
                                                Stack.m390setimpl(gapComposer3, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                Stack.m390setimpl(gapComposer3, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                Stack.m389reconcileimpl(gapComposer3);
                                                Stack.m390setimpl(gapComposer3, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                                                Painter painterPainterResource = IntMath.painterResource(R.drawable.group, 0, gapComposer3);
                                                StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                                                IconKt.m290Iconww6aTOc(painterPainterResource, (String) null, SizeKt.m151size3ABfNKs(companion, 40.0f), ((MaterialTheme$Values) gapComposer3.consume(staticProvidableCompositionLocal)).colorScheme.primary, gapComposer3, 440, 0);
                                                OffsetKt.Spacer(gapComposer3, SizeKt.m155width3ABfNKs(companion, 16.0f));
                                                if (z3) {
                                                    gapComposer3.startReplaceGroup(1535938859);
                                                    if (z4) {
                                                        i4 = 326642317;
                                                        i5 = R.string.hosting_room;
                                                    } else {
                                                        i4 = 326643688;
                                                        i5 = R.string.in_room;
                                                    }
                                                    strM = Format$$ExternalSyntheticOutline0.m(gapComposer3, i4, i5, gapComposer3, false);
                                                    gapComposer3.end(false);
                                                } else {
                                                    strM = Format$$ExternalSyntheticOutline0.m(gapComposer3, 1536085210, R.string.listen_together, gapComposer3, false);
                                                }
                                                String str6 = strM;
                                                TextKt.m352TextNvy7gAk(str6, null, ((MaterialTheme$Values) gapComposer3.consume(staticProvidableCompositionLocal)).colorScheme.primary, 0L, null, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer3.consume(staticProvidableCompositionLocal)).typography.headlineSmall, gapComposer3, 1572864, 0, 131002);
                                                gapComposer3.end(true);
                                            } else {
                                                gapComposer3.skipToGroupEnd();
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }), 3);
                                    State state = mutableStateCollectAsStateWithLifecycle;
                                    final ListenTogetherManager listenTogetherManager2 = listenTogetherManager;
                                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 223114709, new PlayerMenuKt$$ExternalSyntheticLambda71(state, listenTogetherManager2)), 3);
                                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.f207lambda$461115596, 3);
                                    if (((ConnectionState) state.getValue()) == ConnectionState.CONNECTED && !z3) {
                                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$841620785, 3);
                                    }
                                    final Context context2 = context;
                                    final Function0 function03 = function0;
                                    if (z3) {
                                        Listentogether.RoomState roomState2 = (Listentogether.RoomState) mutableState24.getValue();
                                        if (roomState2 != null) {
                                            LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 112494953, new PlayerMenuKt$$ExternalSyntheticLambda72(z4, roomState2, context2)), 3);
                                            LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.f187lambda$308019886, 3);
                                            List<Listentogether.UserInfo> usersList = roomState2.getUsersList();
                                            usersList.getClass();
                                            ArrayList arrayList = new ArrayList();
                                            for (Object obj2 : usersList) {
                                                if (((Listentogether.UserInfo) obj2).getIsConnected()) {
                                                    arrayList.add(obj2);
                                                }
                                            }
                                            LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 863188785, new SongMenuKt$$ExternalSyntheticLambda32(arrayList, z4, mutableState27, mutableState19, mutableState9, (byte) 2)), 3);
                                            if (z4) {
                                                State state2 = mutableState20;
                                                if (!((List) state2.getValue()).isEmpty()) {
                                                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.f217lambda$504514898, 3);
                                                    final List list = (List) state2.getValue();
                                                    final byte b2 = 0;
                                                    lazyListIntervalContent.items(list.size(), null, new SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3(list, (byte) 8), new ComposableLambdaImpl(true, 802480018, new Function4() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$lambda$36$0$2$$inlined$items$default$4
                                                        @Override // kotlin.jvm.functions.Function4
                                                        public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                                                            int i4;
                                                            int i5;
                                                            byte b3 = b2;
                                                            Unit unit = Unit.INSTANCE;
                                                            final ListenTogetherManager listenTogetherManager3 = listenTogetherManager2;
                                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                            List list2 = list;
                                                            switch (b3) {
                                                                case 0:
                                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj3;
                                                                    int iIntValue = ((Number) obj4).intValue();
                                                                    Composer composer2 = (Composer) obj5;
                                                                    int iIntValue2 = ((Number) obj6).intValue();
                                                                    if ((iIntValue2 & 6) == 0) {
                                                                        i4 = iIntValue2 | (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2);
                                                                    } else {
                                                                        i4 = iIntValue2;
                                                                    }
                                                                    if ((iIntValue2 & 48) == 0) {
                                                                        i4 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                                                    }
                                                                    GapComposer gapComposer3 = (GapComposer) composer2;
                                                                    if (!gapComposer3.shouldExecute(i4 & 1, (i4 & 147) != 146)) {
                                                                        gapComposer3.skipToGroupEnd();
                                                                        break;
                                                                    } else {
                                                                        final Listentogether.JoinRequestPayload joinRequestPayload = (Listentogether.JoinRequestPayload) list2.get(iIntValue);
                                                                        gapComposer3.startReplaceGroup(-111941755);
                                                                        Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), 16.0f, 4.0f);
                                                                        RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f);
                                                                        long j = ((MaterialTheme$Values) gapComposer3.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.secondary;
                                                                        SurfaceKt.m337SurfaceT9BRK9s(modifierM136paddingVpY3zN4, roundedCornerShapeM185RoundedCornerShape0680j_4, ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), 0.15f, Color.m483getColorSpaceimpl(j)), 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(-1817480882, new Function2() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$3$1
                                                                            @Override // kotlin.jvm.functions.Function2
                                                                            public final Object invoke(Object obj7, Object obj8) {
                                                                                Composer composer3 = (Composer) obj7;
                                                                                int iIntValue3 = ((Number) obj8).intValue();
                                                                                GapComposer gapComposer4 = (GapComposer) composer3;
                                                                                if (gapComposer4.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                                                                                    FlowRowOverflow flowRowOverflow = OffsetKt.SpaceBetween;
                                                                                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                                                    Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(companion2, 12.0f);
                                                                                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(flowRowOverflow, vertical, gapComposer4, 54);
                                                                                    int iHashCode = Long.hashCode(gapComposer4.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer4.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer4, modifierM135padding3ABfNKs);
                                                                                    ComposeUiNode.Companion.getClass();
                                                                                    gapComposer4.startReusableNode();
                                                                                    boolean z5 = gapComposer4.inserting;
                                                                                    Function0 function04 = LayoutNode.Constructor;
                                                                                    if (z5) {
                                                                                        gapComposer4.createNode(function04);
                                                                                    } else {
                                                                                        gapComposer4.useNode();
                                                                                    }
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
                                                                                    Stack.m390setimpl(gapComposer4, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                                                                    Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
                                                                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                                    Stack.m390setimpl(gapComposer4, numValueOf, updater$$ExternalSyntheticLambda03);
                                                                                    Stack.m389reconcileimpl(gapComposer4);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
                                                                                    Stack.m390setimpl(gapComposer4, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
                                                                                    Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(12.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                                                                                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned, vertical, gapComposer4, 54);
                                                                                    int iHashCode2 = Long.hashCode(gapComposer4.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer4.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer4, layoutWeightElement);
                                                                                    gapComposer4.startReusableNode();
                                                                                    if (gapComposer4.inserting) {
                                                                                        gapComposer4.createNode(function04);
                                                                                    } else {
                                                                                        gapComposer4.useNode();
                                                                                    }
                                                                                    Stack.m390setimpl(gapComposer4, rowMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                                                                                    Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                                                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer4, updater$$ExternalSyntheticLambda03, gapComposer4);
                                                                                    Stack.m390setimpl(gapComposer4, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                                                                                    Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(companion2, 36.0f);
                                                                                    RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f);
                                                                                    ProvidableCompositionLocal providableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                                                                                    long j2 = ((MaterialTheme$Values) gapComposer4.consume(providableCompositionLocal)).colorScheme.secondary;
                                                                                    final Listentogether.JoinRequestPayload joinRequestPayload2 = joinRequestPayload;
                                                                                    SurfaceKt.m337SurfaceT9BRK9s(modifierM151size3ABfNKs, roundedCornerShapeM185RoundedCornerShape0680j_42, j2, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(1861292683, new Function2() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$3$1$1$1$1
                                                                                        @Override // kotlin.jvm.functions.Function2
                                                                                        public final Object invoke(Object obj9, Object obj10) {
                                                                                            Composer composer4 = (Composer) obj9;
                                                                                            int iIntValue4 = ((Number) obj10).intValue();
                                                                                            GapComposer gapComposer5 = (GapComposer) composer4;
                                                                                            if (gapComposer5.shouldExecute(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                                                                                BiasAlignment biasAlignment = Alignment.Companion.Center;
                                                                                                FillElement fillElement = SizeKt.FillWholeMaxSize;
                                                                                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                                                                                int iHashCode3 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer5.currentCompositionLocalScope();
                                                                                                Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer5, fillElement);
                                                                                                ComposeUiNode.Companion.getClass();
                                                                                                gapComposer5.startReusableNode();
                                                                                                if (gapComposer5.inserting) {
                                                                                                    gapComposer5.createNode(LayoutNode.Constructor);
                                                                                                } else {
                                                                                                    gapComposer5.useNode();
                                                                                                }
                                                                                                Stack.m390setimpl(gapComposer5, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                                                Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                                                Stack.m390setimpl(gapComposer5, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                                                                Stack.m389reconcileimpl(gapComposer5);
                                                                                                Stack.m390setimpl(gapComposer5, modifierMaterializeModifier3, ComposeUiNode.Companion.SetModifier);
                                                                                                String username = joinRequestPayload2.getUsername();
                                                                                                username.getClass();
                                                                                                String upperCase = StringsKt.take(1, username).toUpperCase(Locale.ROOT);
                                                                                                upperCase.getClass();
                                                                                                StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                                                                                                TextKt.m352TextNvy7gAk(upperCase, null, ((MaterialTheme$Values) gapComposer5.consume(staticProvidableCompositionLocal)).colorScheme.onSecondary, 0L, null, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer5.consume(staticProvidableCompositionLocal)).typography.titleMedium, gapComposer5, 1572864, 0, 131002);
                                                                                                gapComposer5.end(true);
                                                                                            } else {
                                                                                                gapComposer5.skipToGroupEnd();
                                                                                            }
                                                                                            return Unit.INSTANCE;
                                                                                        }
                                                                                    }, gapComposer4), gapComposer4, 12582918, 120);
                                                                                    String username = joinRequestPayload2.getUsername();
                                                                                    username.getClass();
                                                                                    TextKt.m352TextNvy7gAk(username, null, ((MaterialTheme$Values) gapComposer4.consume(providableCompositionLocal)).colorScheme.onSurface, 0L, null, FontWeight.Medium, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer4.consume(providableCompositionLocal)).typography.bodyLarge, gapComposer4, 1572864, 0, 131002);
                                                                                    gapComposer4.end(true);
                                                                                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(4.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.Top, gapComposer4, 6);
                                                                                    int iHashCode3 = Long.hashCode(gapComposer4.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer4.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer4, companion2);
                                                                                    gapComposer4.startReusableNode();
                                                                                    if (gapComposer4.inserting) {
                                                                                        gapComposer4.createNode(function04);
                                                                                    } else {
                                                                                        gapComposer4.useNode();
                                                                                    }
                                                                                    Stack.m390setimpl(gapComposer4, rowMeasurePolicy3, updater$$ExternalSyntheticLambda0);
                                                                                    Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
                                                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer4, updater$$ExternalSyntheticLambda03, gapComposer4);
                                                                                    Stack.m390setimpl(gapComposer4, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
                                                                                    final ListenTogetherManager listenTogetherManager4 = listenTogetherManager3;
                                                                                    boolean zChangedInstance2 = gapComposer4.changedInstance(listenTogetherManager4) | gapComposer4.changed(joinRequestPayload2);
                                                                                    Object objRememberedValue12 = gapComposer4.rememberedValue();
                                                                                    Object obj9 = Composer.Companion.Empty;
                                                                                    if (zChangedInstance2 || objRememberedValue12 == obj9) {
                                                                                        objRememberedValue12 = new Function0() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$3$1$1$2$1$1
                                                                                            @Override // kotlin.jvm.functions.Function0
                                                                                            public final Object invoke() {
                                                                                                String userId = joinRequestPayload2.getUserId();
                                                                                                userId.getClass();
                                                                                                listenTogetherManager4.client.approveJoin(userId);
                                                                                                return Unit.INSTANCE;
                                                                                            }
                                                                                        };
                                                                                        gapComposer4.updateRememberedValue(objRememberedValue12);
                                                                                    }
                                                                                    CardKt.IconButton((Function0) objRememberedValue12, null, false, null, null, AlbumMenuKt.lambda$1906328273, gapComposer4, 1572864, 62);
                                                                                    boolean zChangedInstance3 = gapComposer4.changedInstance(listenTogetherManager4) | gapComposer4.changed(joinRequestPayload2);
                                                                                    Object objRememberedValue13 = gapComposer4.rememberedValue();
                                                                                    if (zChangedInstance3 || objRememberedValue13 == obj9) {
                                                                                        objRememberedValue13 = new Function0() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$3$1$1$2$2$1
                                                                                            @Override // kotlin.jvm.functions.Function0
                                                                                            public final Object invoke() {
                                                                                                String userId = joinRequestPayload2.getUserId();
                                                                                                userId.getClass();
                                                                                                listenTogetherManager4.client.rejectJoin(userId, "Rejected by host");
                                                                                                return Unit.INSTANCE;
                                                                                            }
                                                                                        };
                                                                                        gapComposer4.updateRememberedValue(objRememberedValue13);
                                                                                    }
                                                                                    CardKt.IconButton((Function0) objRememberedValue13, null, false, null, null, AlbumMenuKt.lambda$47671034, gapComposer4, 1572864, 62);
                                                                                    gapComposer4.end(true);
                                                                                    gapComposer4.end(true);
                                                                                } else {
                                                                                    gapComposer4.skipToGroupEnd();
                                                                                }
                                                                                return Unit.INSTANCE;
                                                                            }
                                                                        }, gapComposer3), gapComposer3, 12582918, 120);
                                                                        gapComposer3.end(false);
                                                                        break;
                                                                    }
                                                                default:
                                                                    LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj3;
                                                                    int iIntValue3 = ((Number) obj4).intValue();
                                                                    Composer composer3 = (Composer) obj5;
                                                                    int iIntValue4 = ((Number) obj6).intValue();
                                                                    if ((iIntValue4 & 6) == 0) {
                                                                        i5 = iIntValue4 | (((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2);
                                                                    } else {
                                                                        i5 = iIntValue4;
                                                                    }
                                                                    if ((iIntValue4 & 48) == 0) {
                                                                        i5 |= ((GapComposer) composer3).changed(iIntValue3) ? 32 : 16;
                                                                    }
                                                                    GapComposer gapComposer4 = (GapComposer) composer3;
                                                                    if (!gapComposer4.shouldExecute(i5 & 1, (i5 & 147) != 146)) {
                                                                        gapComposer4.skipToGroupEnd();
                                                                        break;
                                                                    } else {
                                                                        final Listentogether.SuggestionReceivedPayload suggestionReceivedPayload = (Listentogether.SuggestionReceivedPayload) list2.get(iIntValue3);
                                                                        gapComposer4.startReplaceGroup(280397609);
                                                                        Modifier modifierM136paddingVpY3zN42 = OffsetKt.m136paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), 16.0f, 4.0f);
                                                                        RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f);
                                                                        long j2 = ((MaterialTheme$Values) gapComposer4.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.secondary;
                                                                        SurfaceKt.m337SurfaceT9BRK9s(modifierM136paddingVpY3zN42, roundedCornerShapeM185RoundedCornerShape0680j_42, ColorKt.Color(Color.m485getRedimpl(j2), Color.m484getGreenimpl(j2), Color.m482getBlueimpl(j2), 0.15f, Color.m483getColorSpaceimpl(j2)), 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(-1968128679, new Function2() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$4$1
                                                                            @Override // kotlin.jvm.functions.Function2
                                                                            public final Object invoke(Object obj7, Object obj8) {
                                                                                Function0 function04;
                                                                                Composer composer4 = (Composer) obj7;
                                                                                int iIntValue5 = ((Number) obj8).intValue();
                                                                                GapComposer gapComposer5 = (GapComposer) composer4;
                                                                                if (gapComposer5.shouldExecute(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                                                                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                                                                                    FlowRowOverflow flowRowOverflow = OffsetKt.SpaceBetween;
                                                                                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                                                    Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(companion2, 12.0f);
                                                                                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(flowRowOverflow, vertical, gapComposer5, 54);
                                                                                    int iHashCode = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer5.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer5, modifierM135padding3ABfNKs);
                                                                                    ComposeUiNode.Companion.getClass();
                                                                                    gapComposer5.startReusableNode();
                                                                                    boolean z5 = gapComposer5.inserting;
                                                                                    Function0 function05 = LayoutNode.Constructor;
                                                                                    if (z5) {
                                                                                        gapComposer5.createNode(function05);
                                                                                    } else {
                                                                                        gapComposer5.useNode();
                                                                                    }
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
                                                                                    Stack.m390setimpl(gapComposer5, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                                                                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
                                                                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                                    Stack.m390setimpl(gapComposer5, numValueOf, updater$$ExternalSyntheticLambda03);
                                                                                    Stack.m389reconcileimpl(gapComposer5);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
                                                                                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
                                                                                    Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(12.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                    if (1.0f <= 0.0d) {
                                                                                        InlineClassHelperKt.throwIllegalArgumentException("invalid weight; must be greater than zero");
                                                                                    }
                                                                                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                                                                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned, vertical, gapComposer5, 54);
                                                                                    int iHashCode2 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer5.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer5, layoutWeightElement);
                                                                                    gapComposer5.startReusableNode();
                                                                                    if (gapComposer5.inserting) {
                                                                                        function04 = function05;
                                                                                        gapComposer5.createNode(function04);
                                                                                    } else {
                                                                                        function04 = function05;
                                                                                        gapComposer5.useNode();
                                                                                    }
                                                                                    Stack.m390setimpl(gapComposer5, rowMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                                                                                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                                                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer5, updater$$ExternalSyntheticLambda03, gapComposer5);
                                                                                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                                                                                    Painter painterPainterResource = IntMath.painterResource(R.drawable.queue_music, 0, gapComposer5);
                                                                                    ProvidableCompositionLocal providableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                                                                                    Function0 function06 = function04;
                                                                                    IconKt.m290Iconww6aTOc(painterPainterResource, (String) null, SizeKt.m151size3ABfNKs(companion2, 24.0f), ((MaterialTheme$Values) gapComposer5.consume(providableCompositionLocal)).colorScheme.primary, gapComposer5, 440, 0);
                                                                                    if (1.0f <= 0.0d) {
                                                                                        InlineClassHelperKt.throwIllegalArgumentException("invalid weight; must be greater than zero");
                                                                                    }
                                                                                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                                                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer5, 0);
                                                                                    int iHashCode3 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer5.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer5, layoutWeightElement2);
                                                                                    gapComposer5.startReusableNode();
                                                                                    if (gapComposer5.inserting) {
                                                                                        gapComposer5.createNode(function06);
                                                                                    } else {
                                                                                        gapComposer5.useNode();
                                                                                    }
                                                                                    Stack.m390setimpl(gapComposer5, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                                                                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
                                                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer5, updater$$ExternalSyntheticLambda03, gapComposer5);
                                                                                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
                                                                                    final Listentogether.SuggestionReceivedPayload suggestionReceivedPayload2 = suggestionReceivedPayload;
                                                                                    String title = suggestionReceivedPayload2.getTrackInfo().getTitle();
                                                                                    title.getClass();
                                                                                    TextKt.m352TextNvy7gAk(title, null, ((MaterialTheme$Values) gapComposer5.consume(providableCompositionLocal)).colorScheme.onSurface, 0L, null, FontWeight.Medium, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer5.consume(providableCompositionLocal)).typography.bodyMedium, gapComposer5, 1572864, 24960, 110522);
                                                                                    String fromUsername = suggestionReceivedPayload2.getFromUsername();
                                                                                    fromUsername.getClass();
                                                                                    TextKt.m352TextNvy7gAk(fromUsername, null, ((MaterialTheme$Values) gapComposer5.consume(providableCompositionLocal)).colorScheme.onSurfaceVariant, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer5.consume(providableCompositionLocal)).typography.bodySmall, gapComposer5, 0, 24960, 110586);
                                                                                    gapComposer5.end(true);
                                                                                    gapComposer5.end(true);
                                                                                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(4.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.Top, gapComposer5, 6);
                                                                                    int iHashCode4 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer5.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer5, companion2);
                                                                                    gapComposer5.startReusableNode();
                                                                                    if (gapComposer5.inserting) {
                                                                                        gapComposer5.createNode(function06);
                                                                                    } else {
                                                                                        gapComposer5.useNode();
                                                                                    }
                                                                                    Stack.m390setimpl(gapComposer5, rowMeasurePolicy3, updater$$ExternalSyntheticLambda0);
                                                                                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda02);
                                                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer5, updater$$ExternalSyntheticLambda03, gapComposer5);
                                                                                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda04);
                                                                                    final ListenTogetherManager listenTogetherManager4 = listenTogetherManager3;
                                                                                    boolean zChangedInstance2 = gapComposer5.changedInstance(listenTogetherManager4) | gapComposer5.changed(suggestionReceivedPayload2);
                                                                                    Object objRememberedValue12 = gapComposer5.rememberedValue();
                                                                                    Object obj9 = Composer.Companion.Empty;
                                                                                    if (zChangedInstance2 || objRememberedValue12 == obj9) {
                                                                                        objRememberedValue12 = new Function0() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$4$1$1$2$1$1
                                                                                            @Override // kotlin.jvm.functions.Function0
                                                                                            public final Object invoke() {
                                                                                                String suggestionId = suggestionReceivedPayload2.getSuggestionId();
                                                                                                suggestionId.getClass();
                                                                                                ListenTogetherManager listenTogetherManager5 = listenTogetherManager4;
                                                                                                if (listenTogetherManager5.isHost()) {
                                                                                                    listenTogetherManager5.client.approveSuggestion(suggestionId);
                                                                                                }
                                                                                                return Unit.INSTANCE;
                                                                                            }
                                                                                        };
                                                                                        gapComposer5.updateRememberedValue(objRememberedValue12);
                                                                                    }
                                                                                    CardKt.IconButton((Function0) objRememberedValue12, null, false, null, null, AlbumMenuKt.lambda$371978038, gapComposer5, 1572864, 62);
                                                                                    boolean zChangedInstance3 = gapComposer5.changedInstance(listenTogetherManager4) | gapComposer5.changed(suggestionReceivedPayload2);
                                                                                    Object objRememberedValue13 = gapComposer5.rememberedValue();
                                                                                    if (zChangedInstance3 || objRememberedValue13 == obj9) {
                                                                                        objRememberedValue13 = new Function0() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$4$1$1$2$2$1
                                                                                            @Override // kotlin.jvm.functions.Function0
                                                                                            public final Object invoke() {
                                                                                                String suggestionId = suggestionReceivedPayload2.getSuggestionId();
                                                                                                suggestionId.getClass();
                                                                                                listenTogetherManager4.client.rejectSuggestion(suggestionId, "Rejected by host");
                                                                                                return Unit.INSTANCE;
                                                                                            }
                                                                                        };
                                                                                        gapComposer5.updateRememberedValue(objRememberedValue13);
                                                                                    }
                                                                                    CardKt.IconButton((Function0) objRememberedValue13, null, false, null, null, AlbumMenuKt.lambda$1719691565, gapComposer5, 1572864, 62);
                                                                                    gapComposer5.end(true);
                                                                                    gapComposer5.end(true);
                                                                                } else {
                                                                                    gapComposer5.skipToGroupEnd();
                                                                                }
                                                                                return Unit.INSTANCE;
                                                                            }
                                                                        }, gapComposer4), gapComposer4, 12582918, 120);
                                                                        gapComposer4.end(false);
                                                                        break;
                                                                    }
                                                            }
                                                            return unit;
                                                        }
                                                    }));
                                                }
                                            }
                                            if (z4) {
                                                State state3 = mutableState26;
                                                if (!((List) state3.getValue()).isEmpty()) {
                                                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.f228lambda$548999849, 3);
                                                    final List list2 = (List) state3.getValue();
                                                    lazyListIntervalContent.items(list2.size(), null, new SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3(list2, (byte) 9), new ComposableLambdaImpl(true, 802480018, new Function4() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$lambda$36$0$2$$inlined$items$default$4
                                                        @Override // kotlin.jvm.functions.Function4
                                                        public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                                                            int i4;
                                                            int i5;
                                                            byte b3 = b;
                                                            Unit unit = Unit.INSTANCE;
                                                            final ListenTogetherManager listenTogetherManager3 = listenTogetherManager2;
                                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                            List list22 = list2;
                                                            switch (b3) {
                                                                case 0:
                                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj3;
                                                                    int iIntValue = ((Number) obj4).intValue();
                                                                    Composer composer2 = (Composer) obj5;
                                                                    int iIntValue2 = ((Number) obj6).intValue();
                                                                    if ((iIntValue2 & 6) == 0) {
                                                                        i4 = iIntValue2 | (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2);
                                                                    } else {
                                                                        i4 = iIntValue2;
                                                                    }
                                                                    if ((iIntValue2 & 48) == 0) {
                                                                        i4 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                                                    }
                                                                    GapComposer gapComposer3 = (GapComposer) composer2;
                                                                    if (!gapComposer3.shouldExecute(i4 & 1, (i4 & 147) != 146)) {
                                                                        gapComposer3.skipToGroupEnd();
                                                                        break;
                                                                    } else {
                                                                        final Listentogether.JoinRequestPayload joinRequestPayload = (Listentogether.JoinRequestPayload) list22.get(iIntValue);
                                                                        gapComposer3.startReplaceGroup(-111941755);
                                                                        Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), 16.0f, 4.0f);
                                                                        RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f);
                                                                        long j = ((MaterialTheme$Values) gapComposer3.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.secondary;
                                                                        SurfaceKt.m337SurfaceT9BRK9s(modifierM136paddingVpY3zN4, roundedCornerShapeM185RoundedCornerShape0680j_4, ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), 0.15f, Color.m483getColorSpaceimpl(j)), 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(-1817480882, new Function2() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$3$1
                                                                            @Override // kotlin.jvm.functions.Function2
                                                                            public final Object invoke(Object obj7, Object obj8) {
                                                                                Composer composer3 = (Composer) obj7;
                                                                                int iIntValue3 = ((Number) obj8).intValue();
                                                                                GapComposer gapComposer4 = (GapComposer) composer3;
                                                                                if (gapComposer4.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                                                                                    FlowRowOverflow flowRowOverflow = OffsetKt.SpaceBetween;
                                                                                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                                                    Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(companion2, 12.0f);
                                                                                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(flowRowOverflow, vertical, gapComposer4, 54);
                                                                                    int iHashCode = Long.hashCode(gapComposer4.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer4.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer4, modifierM135padding3ABfNKs);
                                                                                    ComposeUiNode.Companion.getClass();
                                                                                    gapComposer4.startReusableNode();
                                                                                    boolean z5 = gapComposer4.inserting;
                                                                                    Function0 function04 = LayoutNode.Constructor;
                                                                                    if (z5) {
                                                                                        gapComposer4.createNode(function04);
                                                                                    } else {
                                                                                        gapComposer4.useNode();
                                                                                    }
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
                                                                                    Stack.m390setimpl(gapComposer4, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                                                                    Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
                                                                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                                    Stack.m390setimpl(gapComposer4, numValueOf, updater$$ExternalSyntheticLambda03);
                                                                                    Stack.m389reconcileimpl(gapComposer4);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
                                                                                    Stack.m390setimpl(gapComposer4, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
                                                                                    Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(12.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                                                                                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned, vertical, gapComposer4, 54);
                                                                                    int iHashCode2 = Long.hashCode(gapComposer4.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer4.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer4, layoutWeightElement);
                                                                                    gapComposer4.startReusableNode();
                                                                                    if (gapComposer4.inserting) {
                                                                                        gapComposer4.createNode(function04);
                                                                                    } else {
                                                                                        gapComposer4.useNode();
                                                                                    }
                                                                                    Stack.m390setimpl(gapComposer4, rowMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                                                                                    Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                                                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer4, updater$$ExternalSyntheticLambda03, gapComposer4);
                                                                                    Stack.m390setimpl(gapComposer4, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                                                                                    Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(companion2, 36.0f);
                                                                                    RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f);
                                                                                    ProvidableCompositionLocal providableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                                                                                    long j2 = ((MaterialTheme$Values) gapComposer4.consume(providableCompositionLocal)).colorScheme.secondary;
                                                                                    final Listentogether.JoinRequestPayload joinRequestPayload2 = joinRequestPayload;
                                                                                    SurfaceKt.m337SurfaceT9BRK9s(modifierM151size3ABfNKs, roundedCornerShapeM185RoundedCornerShape0680j_42, j2, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(1861292683, new Function2() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$3$1$1$1$1
                                                                                        @Override // kotlin.jvm.functions.Function2
                                                                                        public final Object invoke(Object obj9, Object obj10) {
                                                                                            Composer composer4 = (Composer) obj9;
                                                                                            int iIntValue4 = ((Number) obj10).intValue();
                                                                                            GapComposer gapComposer5 = (GapComposer) composer4;
                                                                                            if (gapComposer5.shouldExecute(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                                                                                BiasAlignment biasAlignment = Alignment.Companion.Center;
                                                                                                FillElement fillElement = SizeKt.FillWholeMaxSize;
                                                                                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                                                                                int iHashCode3 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer5.currentCompositionLocalScope();
                                                                                                Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer5, fillElement);
                                                                                                ComposeUiNode.Companion.getClass();
                                                                                                gapComposer5.startReusableNode();
                                                                                                if (gapComposer5.inserting) {
                                                                                                    gapComposer5.createNode(LayoutNode.Constructor);
                                                                                                } else {
                                                                                                    gapComposer5.useNode();
                                                                                                }
                                                                                                Stack.m390setimpl(gapComposer5, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                                                Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                                                Stack.m390setimpl(gapComposer5, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                                                                Stack.m389reconcileimpl(gapComposer5);
                                                                                                Stack.m390setimpl(gapComposer5, modifierMaterializeModifier3, ComposeUiNode.Companion.SetModifier);
                                                                                                String username = joinRequestPayload2.getUsername();
                                                                                                username.getClass();
                                                                                                String upperCase = StringsKt.take(1, username).toUpperCase(Locale.ROOT);
                                                                                                upperCase.getClass();
                                                                                                StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                                                                                                TextKt.m352TextNvy7gAk(upperCase, null, ((MaterialTheme$Values) gapComposer5.consume(staticProvidableCompositionLocal)).colorScheme.onSecondary, 0L, null, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer5.consume(staticProvidableCompositionLocal)).typography.titleMedium, gapComposer5, 1572864, 0, 131002);
                                                                                                gapComposer5.end(true);
                                                                                            } else {
                                                                                                gapComposer5.skipToGroupEnd();
                                                                                            }
                                                                                            return Unit.INSTANCE;
                                                                                        }
                                                                                    }, gapComposer4), gapComposer4, 12582918, 120);
                                                                                    String username = joinRequestPayload2.getUsername();
                                                                                    username.getClass();
                                                                                    TextKt.m352TextNvy7gAk(username, null, ((MaterialTheme$Values) gapComposer4.consume(providableCompositionLocal)).colorScheme.onSurface, 0L, null, FontWeight.Medium, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer4.consume(providableCompositionLocal)).typography.bodyLarge, gapComposer4, 1572864, 0, 131002);
                                                                                    gapComposer4.end(true);
                                                                                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(4.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.Top, gapComposer4, 6);
                                                                                    int iHashCode3 = Long.hashCode(gapComposer4.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer4.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer4, companion2);
                                                                                    gapComposer4.startReusableNode();
                                                                                    if (gapComposer4.inserting) {
                                                                                        gapComposer4.createNode(function04);
                                                                                    } else {
                                                                                        gapComposer4.useNode();
                                                                                    }
                                                                                    Stack.m390setimpl(gapComposer4, rowMeasurePolicy3, updater$$ExternalSyntheticLambda0);
                                                                                    Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
                                                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer4, updater$$ExternalSyntheticLambda03, gapComposer4);
                                                                                    Stack.m390setimpl(gapComposer4, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
                                                                                    final ListenTogetherManager listenTogetherManager4 = listenTogetherManager3;
                                                                                    boolean zChangedInstance2 = gapComposer4.changedInstance(listenTogetherManager4) | gapComposer4.changed(joinRequestPayload2);
                                                                                    Object objRememberedValue12 = gapComposer4.rememberedValue();
                                                                                    Object obj9 = Composer.Companion.Empty;
                                                                                    if (zChangedInstance2 || objRememberedValue12 == obj9) {
                                                                                        objRememberedValue12 = new Function0() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$3$1$1$2$1$1
                                                                                            @Override // kotlin.jvm.functions.Function0
                                                                                            public final Object invoke() {
                                                                                                String userId = joinRequestPayload2.getUserId();
                                                                                                userId.getClass();
                                                                                                listenTogetherManager4.client.approveJoin(userId);
                                                                                                return Unit.INSTANCE;
                                                                                            }
                                                                                        };
                                                                                        gapComposer4.updateRememberedValue(objRememberedValue12);
                                                                                    }
                                                                                    CardKt.IconButton((Function0) objRememberedValue12, null, false, null, null, AlbumMenuKt.lambda$1906328273, gapComposer4, 1572864, 62);
                                                                                    boolean zChangedInstance3 = gapComposer4.changedInstance(listenTogetherManager4) | gapComposer4.changed(joinRequestPayload2);
                                                                                    Object objRememberedValue13 = gapComposer4.rememberedValue();
                                                                                    if (zChangedInstance3 || objRememberedValue13 == obj9) {
                                                                                        objRememberedValue13 = new Function0() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$3$1$1$2$2$1
                                                                                            @Override // kotlin.jvm.functions.Function0
                                                                                            public final Object invoke() {
                                                                                                String userId = joinRequestPayload2.getUserId();
                                                                                                userId.getClass();
                                                                                                listenTogetherManager4.client.rejectJoin(userId, "Rejected by host");
                                                                                                return Unit.INSTANCE;
                                                                                            }
                                                                                        };
                                                                                        gapComposer4.updateRememberedValue(objRememberedValue13);
                                                                                    }
                                                                                    CardKt.IconButton((Function0) objRememberedValue13, null, false, null, null, AlbumMenuKt.lambda$47671034, gapComposer4, 1572864, 62);
                                                                                    gapComposer4.end(true);
                                                                                    gapComposer4.end(true);
                                                                                } else {
                                                                                    gapComposer4.skipToGroupEnd();
                                                                                }
                                                                                return Unit.INSTANCE;
                                                                            }
                                                                        }, gapComposer3), gapComposer3, 12582918, 120);
                                                                        gapComposer3.end(false);
                                                                        break;
                                                                    }
                                                                default:
                                                                    LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj3;
                                                                    int iIntValue3 = ((Number) obj4).intValue();
                                                                    Composer composer3 = (Composer) obj5;
                                                                    int iIntValue4 = ((Number) obj6).intValue();
                                                                    if ((iIntValue4 & 6) == 0) {
                                                                        i5 = iIntValue4 | (((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2);
                                                                    } else {
                                                                        i5 = iIntValue4;
                                                                    }
                                                                    if ((iIntValue4 & 48) == 0) {
                                                                        i5 |= ((GapComposer) composer3).changed(iIntValue3) ? 32 : 16;
                                                                    }
                                                                    GapComposer gapComposer4 = (GapComposer) composer3;
                                                                    if (!gapComposer4.shouldExecute(i5 & 1, (i5 & 147) != 146)) {
                                                                        gapComposer4.skipToGroupEnd();
                                                                        break;
                                                                    } else {
                                                                        final Listentogether.SuggestionReceivedPayload suggestionReceivedPayload = (Listentogether.SuggestionReceivedPayload) list22.get(iIntValue3);
                                                                        gapComposer4.startReplaceGroup(280397609);
                                                                        Modifier modifierM136paddingVpY3zN42 = OffsetKt.m136paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), 16.0f, 4.0f);
                                                                        RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f);
                                                                        long j2 = ((MaterialTheme$Values) gapComposer4.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.secondary;
                                                                        SurfaceKt.m337SurfaceT9BRK9s(modifierM136paddingVpY3zN42, roundedCornerShapeM185RoundedCornerShape0680j_42, ColorKt.Color(Color.m485getRedimpl(j2), Color.m484getGreenimpl(j2), Color.m482getBlueimpl(j2), 0.15f, Color.m483getColorSpaceimpl(j2)), 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(-1968128679, new Function2() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$4$1
                                                                            @Override // kotlin.jvm.functions.Function2
                                                                            public final Object invoke(Object obj7, Object obj8) {
                                                                                Function0 function04;
                                                                                Composer composer4 = (Composer) obj7;
                                                                                int iIntValue5 = ((Number) obj8).intValue();
                                                                                GapComposer gapComposer5 = (GapComposer) composer4;
                                                                                if (gapComposer5.shouldExecute(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                                                                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                                                                                    FlowRowOverflow flowRowOverflow = OffsetKt.SpaceBetween;
                                                                                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                                                    Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(companion2, 12.0f);
                                                                                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(flowRowOverflow, vertical, gapComposer5, 54);
                                                                                    int iHashCode = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer5.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer5, modifierM135padding3ABfNKs);
                                                                                    ComposeUiNode.Companion.getClass();
                                                                                    gapComposer5.startReusableNode();
                                                                                    boolean z5 = gapComposer5.inserting;
                                                                                    Function0 function05 = LayoutNode.Constructor;
                                                                                    if (z5) {
                                                                                        gapComposer5.createNode(function05);
                                                                                    } else {
                                                                                        gapComposer5.useNode();
                                                                                    }
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
                                                                                    Stack.m390setimpl(gapComposer5, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                                                                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
                                                                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                                    Stack.m390setimpl(gapComposer5, numValueOf, updater$$ExternalSyntheticLambda03);
                                                                                    Stack.m389reconcileimpl(gapComposer5);
                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
                                                                                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
                                                                                    Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(12.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                    if (1.0f <= 0.0d) {
                                                                                        InlineClassHelperKt.throwIllegalArgumentException("invalid weight; must be greater than zero");
                                                                                    }
                                                                                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                                                                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned, vertical, gapComposer5, 54);
                                                                                    int iHashCode2 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer5.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer5, layoutWeightElement);
                                                                                    gapComposer5.startReusableNode();
                                                                                    if (gapComposer5.inserting) {
                                                                                        function04 = function05;
                                                                                        gapComposer5.createNode(function04);
                                                                                    } else {
                                                                                        function04 = function05;
                                                                                        gapComposer5.useNode();
                                                                                    }
                                                                                    Stack.m390setimpl(gapComposer5, rowMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                                                                                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                                                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer5, updater$$ExternalSyntheticLambda03, gapComposer5);
                                                                                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                                                                                    Painter painterPainterResource = IntMath.painterResource(R.drawable.queue_music, 0, gapComposer5);
                                                                                    ProvidableCompositionLocal providableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                                                                                    Function0 function06 = function04;
                                                                                    IconKt.m290Iconww6aTOc(painterPainterResource, (String) null, SizeKt.m151size3ABfNKs(companion2, 24.0f), ((MaterialTheme$Values) gapComposer5.consume(providableCompositionLocal)).colorScheme.primary, gapComposer5, 440, 0);
                                                                                    if (1.0f <= 0.0d) {
                                                                                        InlineClassHelperKt.throwIllegalArgumentException("invalid weight; must be greater than zero");
                                                                                    }
                                                                                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                                                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer5, 0);
                                                                                    int iHashCode3 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer5.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer5, layoutWeightElement2);
                                                                                    gapComposer5.startReusableNode();
                                                                                    if (gapComposer5.inserting) {
                                                                                        gapComposer5.createNode(function06);
                                                                                    } else {
                                                                                        gapComposer5.useNode();
                                                                                    }
                                                                                    Stack.m390setimpl(gapComposer5, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                                                                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
                                                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer5, updater$$ExternalSyntheticLambda03, gapComposer5);
                                                                                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
                                                                                    final Listentogether.SuggestionReceivedPayload suggestionReceivedPayload2 = suggestionReceivedPayload;
                                                                                    String title = suggestionReceivedPayload2.getTrackInfo().getTitle();
                                                                                    title.getClass();
                                                                                    TextKt.m352TextNvy7gAk(title, null, ((MaterialTheme$Values) gapComposer5.consume(providableCompositionLocal)).colorScheme.onSurface, 0L, null, FontWeight.Medium, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer5.consume(providableCompositionLocal)).typography.bodyMedium, gapComposer5, 1572864, 24960, 110522);
                                                                                    String fromUsername = suggestionReceivedPayload2.getFromUsername();
                                                                                    fromUsername.getClass();
                                                                                    TextKt.m352TextNvy7gAk(fromUsername, null, ((MaterialTheme$Values) gapComposer5.consume(providableCompositionLocal)).colorScheme.onSurfaceVariant, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer5.consume(providableCompositionLocal)).typography.bodySmall, gapComposer5, 0, 24960, 110586);
                                                                                    gapComposer5.end(true);
                                                                                    gapComposer5.end(true);
                                                                                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(4.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.Top, gapComposer5, 6);
                                                                                    int iHashCode4 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer5.currentCompositionLocalScope();
                                                                                    Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer5, companion2);
                                                                                    gapComposer5.startReusableNode();
                                                                                    if (gapComposer5.inserting) {
                                                                                        gapComposer5.createNode(function06);
                                                                                    } else {
                                                                                        gapComposer5.useNode();
                                                                                    }
                                                                                    Stack.m390setimpl(gapComposer5, rowMeasurePolicy3, updater$$ExternalSyntheticLambda0);
                                                                                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda02);
                                                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer5, updater$$ExternalSyntheticLambda03, gapComposer5);
                                                                                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda04);
                                                                                    final ListenTogetherManager listenTogetherManager4 = listenTogetherManager3;
                                                                                    boolean zChangedInstance2 = gapComposer5.changedInstance(listenTogetherManager4) | gapComposer5.changed(suggestionReceivedPayload2);
                                                                                    Object objRememberedValue12 = gapComposer5.rememberedValue();
                                                                                    Object obj9 = Composer.Companion.Empty;
                                                                                    if (zChangedInstance2 || objRememberedValue12 == obj9) {
                                                                                        objRememberedValue12 = new Function0() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$4$1$1$2$1$1
                                                                                            @Override // kotlin.jvm.functions.Function0
                                                                                            public final Object invoke() {
                                                                                                String suggestionId = suggestionReceivedPayload2.getSuggestionId();
                                                                                                suggestionId.getClass();
                                                                                                ListenTogetherManager listenTogetherManager5 = listenTogetherManager4;
                                                                                                if (listenTogetherManager5.isHost()) {
                                                                                                    listenTogetherManager5.client.approveSuggestion(suggestionId);
                                                                                                }
                                                                                                return Unit.INSTANCE;
                                                                                            }
                                                                                        };
                                                                                        gapComposer5.updateRememberedValue(objRememberedValue12);
                                                                                    }
                                                                                    CardKt.IconButton((Function0) objRememberedValue12, null, false, null, null, AlbumMenuKt.lambda$371978038, gapComposer5, 1572864, 62);
                                                                                    boolean zChangedInstance3 = gapComposer5.changedInstance(listenTogetherManager4) | gapComposer5.changed(suggestionReceivedPayload2);
                                                                                    Object objRememberedValue13 = gapComposer5.rememberedValue();
                                                                                    if (zChangedInstance3 || objRememberedValue13 == obj9) {
                                                                                        objRememberedValue13 = new Function0() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$9$1$3$4$1$1$2$2$1
                                                                                            @Override // kotlin.jvm.functions.Function0
                                                                                            public final Object invoke() {
                                                                                                String suggestionId = suggestionReceivedPayload2.getSuggestionId();
                                                                                                suggestionId.getClass();
                                                                                                listenTogetherManager4.client.rejectSuggestion(suggestionId, "Rejected by host");
                                                                                                return Unit.INSTANCE;
                                                                                            }
                                                                                        };
                                                                                        gapComposer5.updateRememberedValue(objRememberedValue13);
                                                                                    }
                                                                                    CardKt.IconButton((Function0) objRememberedValue13, null, false, null, null, AlbumMenuKt.lambda$1719691565, gapComposer5, 1572864, 62);
                                                                                    gapComposer5.end(true);
                                                                                    gapComposer5.end(true);
                                                                                } else {
                                                                                    gapComposer5.skipToGroupEnd();
                                                                                }
                                                                                return Unit.INSTANCE;
                                                                            }
                                                                        }, gapComposer4), gapComposer4, 12582918, 120);
                                                                        gapComposer4.end(false);
                                                                        break;
                                                                    }
                                                            }
                                                            return unit;
                                                        }
                                                    }));
                                                }
                                            }
                                            LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 2034397456, new AlbumMenuKt$$ExternalSyntheticLambda11(function03, listenTogetherManager2, (byte) 13)), 3);
                                        }
                                    } else {
                                        final MutableState mutableState28 = mutableState14;
                                        final MutableState mutableState29 = mutableState21;
                                        final MutableState mutableState30 = mutableState23;
                                        String str6 = str5;
                                        final MutableState mutableState31 = mutableState25;
                                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -1244943951, new QueueMenuKt$$ExternalSyntheticLambda9(mutableState28, (Object) mutableState29, mutableState30, (Object) str6, (Object) mutableState31, (byte) 4)), 3);
                                        final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference;
                                        final MutableState mutableState32 = mutableState22;
                                        final String str7 = str4;
                                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -138243366, new Function3() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda76
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                                Modifier.Companion companion;
                                                float f;
                                                float f2;
                                                State state4;
                                                StaticProvidableCompositionLocal staticProvidableCompositionLocal;
                                                DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$12 = dataStoreKt$rememberPreference$1$1;
                                                State state5 = dataStoreKt$rememberPreference$1$12.$state;
                                                Composer composer2 = (Composer) obj4;
                                                int iIntValue = ((Integer) obj5).intValue();
                                                ((LazyItemScopeImpl) obj3).getClass();
                                                GapComposer gapComposer3 = (GapComposer) composer2;
                                                if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                    OffsetKt.Spacer(gapComposer3, SizeKt.m145height3ABfNKs(companion2, 20.0f));
                                                    Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(SizeKt.fillMaxWidth(companion2, 1.0f), 16.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.Start, gapComposer3, 6);
                                                    int iHashCode = Long.hashCode(gapComposer3.compositeKeyHashCode);
                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer3.currentCompositionLocalScope();
                                                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer3, modifierM137paddingVpY3zN4$default);
                                                    ComposeUiNode.Companion.getClass();
                                                    gapComposer3.startReusableNode();
                                                    boolean z5 = gapComposer3.inserting;
                                                    TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
                                                    if (z5) {
                                                        gapComposer3.createNode(textKt$$ExternalSyntheticLambda3);
                                                    } else {
                                                        gapComposer3.useNode();
                                                    }
                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
                                                    Stack.m390setimpl(gapComposer3, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                                    Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
                                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                    Stack.m390setimpl(gapComposer3, numValueOf, updater$$ExternalSyntheticLambda03);
                                                    Stack.m389reconcileimpl(gapComposer3);
                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
                                                    Stack.m390setimpl(gapComposer3, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
                                                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 1.0f);
                                                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(12.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.Top, gapComposer3, 6);
                                                    int iHashCode2 = Long.hashCode(gapComposer3.compositeKeyHashCode);
                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer3.currentCompositionLocalScope();
                                                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer3, modifierFillMaxWidth);
                                                    gapComposer3.startReusableNode();
                                                    if (gapComposer3.inserting) {
                                                        gapComposer3.createNode(textKt$$ExternalSyntheticLambda3);
                                                    } else {
                                                        gapComposer3.useNode();
                                                    }
                                                    Stack.m390setimpl(gapComposer3, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                                    Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer3, updater$$ExternalSyntheticLambda03, gapComposer3);
                                                    Stack.m390setimpl(gapComposer3, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                                                    MutableState mutableState33 = mutableState28;
                                                    boolean zChanged4 = gapComposer3.changed(mutableState33) | gapComposer3.changed(dataStoreKt$rememberPreference$1$12);
                                                    Context context3 = context2;
                                                    boolean zChangedInstance2 = zChanged4 | gapComposer3.changedInstance(context3);
                                                    MutableState mutableState34 = mutableState32;
                                                    boolean zChanged5 = zChangedInstance2 | gapComposer3.changed(mutableState34);
                                                    MutableState mutableState35 = mutableState30;
                                                    boolean zChanged6 = zChanged5 | gapComposer3.changed(mutableState35);
                                                    MutableState mutableState36 = mutableState31;
                                                    boolean zChanged7 = zChanged6 | gapComposer3.changed(mutableState36);
                                                    ListenTogetherManager listenTogetherManager3 = listenTogetherManager2;
                                                    boolean zChangedInstance3 = zChanged7 | gapComposer3.changedInstance(listenTogetherManager3);
                                                    Object objRememberedValue12 = gapComposer3.rememberedValue();
                                                    NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
                                                    if (zChangedInstance3 || objRememberedValue12 == neverEqualPolicy2) {
                                                        PlayerMenuKt$$ExternalSyntheticLambda105 playerMenuKt$$ExternalSyntheticLambda105 = new PlayerMenuKt$$ExternalSyntheticLambda105(context3, listenTogetherManager3, mutableState33, dataStoreKt$rememberPreference$1$12, mutableState34, mutableState35, mutableState36, (byte) 0);
                                                        gapComposer3.updateRememberedValue(playerMenuKt$$ExternalSyntheticLambda105);
                                                        objRememberedValue12 = playerMenuKt$$ExternalSyntheticLambda105;
                                                    }
                                                    Function0 function04 = (Function0) objRememberedValue12;
                                                    if (1.0f <= 0.0d) {
                                                        InlineClassHelperKt.throwIllegalArgumentException("invalid weight; must be greater than zero");
                                                    }
                                                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                                    boolean z6 = (StringsKt.isBlank(StringsKt.trim((String) mutableState33.getValue()).toString()) && StringsKt.isBlank((String) state5.getValue())) ? false : true;
                                                    PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
                                                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
                                                    CardKt.Button(function04, layoutWeightElement, z6, null, ButtonDefaults.m247buttonColorsro_MJ88(((MaterialTheme$Values) gapComposer3.consume(staticProvidableCompositionLocal2)).colorScheme.primary, 0L, 0L, gapComposer3, 14), null, null, null, null, AlbumMenuKt.f46lambda$1060238256, gapComposer3, 805306368, 488);
                                                    GapComposer gapComposer4 = gapComposer3;
                                                    MutableState mutableState37 = mutableState29;
                                                    if (((String) mutableState37.getValue()).length() == 8) {
                                                        gapComposer4.startReplaceGroup(-1667149980);
                                                        boolean zChanged8 = gapComposer4.changed(mutableState33) | gapComposer4.changed(dataStoreKt$rememberPreference$1$12) | gapComposer4.changedInstance(context3);
                                                        String str8 = str7;
                                                        boolean zChanged9 = zChanged8 | gapComposer4.changed(str8) | gapComposer4.changed(mutableState37) | gapComposer4.changed(mutableState35) | gapComposer4.changed(mutableState34) | gapComposer4.changed(mutableState36) | gapComposer4.changedInstance(listenTogetherManager3);
                                                        Object objRememberedValue13 = gapComposer4.rememberedValue();
                                                        if (zChanged9 || objRememberedValue13 == neverEqualPolicy2) {
                                                            state4 = state5;
                                                            companion = companion2;
                                                            staticProvidableCompositionLocal = staticProvidableCompositionLocal2;
                                                            f2 = 16.0f;
                                                            objRememberedValue13 = new PlayerMenuKt$$ExternalSyntheticLambda106(context3, str8, listenTogetherManager3, mutableState33, dataStoreKt$rememberPreference$1$12, mutableState37, mutableState35, mutableState34, mutableState36, (byte) 0);
                                                            mutableState33 = mutableState33;
                                                            gapComposer4.updateRememberedValue(objRememberedValue13);
                                                        } else {
                                                            staticProvidableCompositionLocal = staticProvidableCompositionLocal2;
                                                            state4 = state5;
                                                            f2 = 16.0f;
                                                            companion = companion2;
                                                        }
                                                        Function0 function05 = (Function0) objRememberedValue13;
                                                        f = 1.0f;
                                                        if (1.0f <= 0.0d) {
                                                            InlineClassHelperKt.throwIllegalArgumentException("invalid weight; must be greater than zero");
                                                        }
                                                        CardKt.Button(function05, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), (StringsKt.isBlank(StringsKt.trim((String) mutableState33.getValue()).toString()) && StringsKt.isBlank((String) state4.getValue())) ? false : true, null, ButtonDefaults.m247buttonColorsro_MJ88(((MaterialTheme$Values) gapComposer4.consume(staticProvidableCompositionLocal)).colorScheme.secondary, 0L, 0L, gapComposer4, 14), null, null, null, null, AlbumMenuKt.f80lambda$130946667, gapComposer4, 805306368, 488);
                                                        gapComposer4 = gapComposer4;
                                                        gapComposer4.end(false);
                                                    } else {
                                                        companion = companion2;
                                                        f = 1.0f;
                                                        f2 = 16.0f;
                                                        gapComposer4.startReplaceGroup(-1664907006);
                                                        gapComposer4.end(false);
                                                    }
                                                    gapComposer4.end(true);
                                                    GapComposer gapComposer5 = gapComposer4;
                                                    CardKt.TextButton(function03, SizeKt.fillMaxWidth(companion, f), false, null, null, null, AlbumMenuKt.lambda$1258865543, gapComposer5, 805306416, 508);
                                                    gapComposer5.end(true);
                                                    OffsetKt.Spacer(gapComposer5, SizeKt.m145height3ABfNKs(companion, f2));
                                                } else {
                                                    gapComposer3.skipToGroupEnd();
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }), 3);
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            function02 = function0;
                            gapComposer = gapComposer2;
                            gapComposer.updateRememberedValue(objRememberedValue11);
                        } else {
                            gapComposer = gapComposer2;
                            function02 = function0;
                        }
                        DialogKt.ListDialog(function02, null, (Function1) objRememberedValue11, gapComposer, (i3 >> 6) & 14);
                    } else {
                        gapComposer2.startReplaceGroup(-708061574);
                        boolean zChanged4 = gapComposer2.changed(mutableState18) | gapComposer2.changed(mutableState19);
                        Object objRememberedValue12 = gapComposer2.rememberedValue();
                        if (zChanged4 || objRememberedValue12 == neverEqualPolicy) {
                            objRememberedValue12 = new TooltipKt$$ExternalSyntheticLambda2(mutableState18, mutableState19, (byte) 2);
                            gapComposer2.updateRememberedValue(objRememberedValue12);
                        }
                        Function0 function03 = (Function0) objRememberedValue12;
                        boolean zChanged5 = gapComposer2.changed(mutableState19) | gapComposer2.changed(mutableState18) | gapComposer2.changedInstance(listenTogetherManager);
                        Object objRememberedValue13 = gapComposer2.rememberedValue();
                        if (zChanged5 || objRememberedValue13 == neverEqualPolicy) {
                            objRememberedValue13 = new MainActivity$$ExternalSyntheticLambda21((Object) mutableState19, (Object) mutableState18, (Object) listenTogetherManager, (byte) 15);
                            gapComposer2.updateRememberedValue(objRememberedValue13);
                        }
                        DialogKt.ListDialog(function03, null, (Function1) objRememberedValue13, gapComposer2, 0);
                        gapComposer2.end(false);
                        recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup == null) {
                            return;
                        } else {
                            playerKt$$ExternalSyntheticLambda43 = new PlayerKt$$ExternalSyntheticLambda43(z, mediaMetadata, function0, i, (byte) 2);
                        }
                    }
                }
            } else {
                recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                    return;
                } else {
                    playerKt$$ExternalSyntheticLambda43 = new PlayerKt$$ExternalSyntheticLambda43(z, mediaMetadata, function02, i, (byte) 1);
                }
            }
            recomposeScopeImplEndRestartGroup.block = playerKt$$ExternalSyntheticLambda43;
        }
        gapComposer = gapComposer2;
        gapComposer.skipToGroupEnd();
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            playerKt$$ExternalSyntheticLambda43 = new PlayerKt$$ExternalSyntheticLambda43(z, mediaMetadata, function02, i, (byte) 3);
            recomposeScopeImplEndRestartGroup.block = playerKt$$ExternalSyntheticLambda43;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v60 */
    public static final void PlayerMenu(final MediaMetadata mediaMetadata, final BottomSheetState bottomSheetState, Boolean bool, final Function0 function0, final Function0 function02, Composer composer, int i) {
        Boolean bool2;
        GapComposer gapComposer;
        MutableState mutableStateCollectAsStateWithLifecycle;
        MutableState mutableStateCollectAsStateWithLifecycle2;
        MutableState mutableStateCollectAsStateWithLifecycle3;
        MutableState mutableState;
        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1;
        MutableState mutableStateCollectAsStateWithLifecycle4;
        ListenTogetherManager listenTogetherManager;
        MutableState mutableStateCollectAsStateWithLifecycle5;
        boolean z;
        boolean z2;
        boolean z3;
        Function1 function1;
        MutableState mutableState2;
        MutableState mutableState3;
        NavHostController navHostController;
        List list;
        MutableState mutableState4;
        int i2;
        Context context;
        MutableState mutableState5;
        MutableState mutableState6;
        Context context2;
        Modifier.Companion companion;
        Boolean bool3;
        MutableState mutableState7;
        List list2;
        NavHostController navHostController2;
        MutableState mutableState8;
        int i3;
        int i4;
        MutableState mutableState9;
        DownloadUtil downloadUtil;
        boolean z4;
        PlayerConnection playerConnection;
        NeverEqualPolicy neverEqualPolicy;
        boolean z5;
        GapComposer gapComposer2;
        PaddingValuesImpl paddingValuesImpl;
        GapComposer gapComposer3;
        PlayerConnection playerConnection2;
        NeverEqualPolicy neverEqualPolicy2;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03;
        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04;
        GapComposer gapComposer4;
        Object queueMenuKt$$ExternalSyntheticLambda5;
        ?? r2;
        BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
        function0.getClass();
        function02.getClass();
        GapComposer gapComposer5 = (GapComposer) composer;
        gapComposer5.startRestartGroup(-149388496);
        int i5 = i | (gapComposer5.changed(mediaMetadata) ? 4 : 2) | (gapComposer5.changed(bottomSheetState) ? 32 : 16) | 384 | (gapComposer5.changedInstance(function0) ? 2048 : 1024) | (gapComposer5.changedInstance(function02) ? 16384 : 8192);
        if (gapComposer5.shouldExecute(i5 & 1, (i5 & 9363) != 9362)) {
            Boolean bool4 = Boolean.FALSE;
            List list3 = mediaMetadata.artists;
            String str = mediaMetadata.id;
            NavHostController navHostController3 = (NavHostController) gapComposer5.consume(MainActivityKt.LocalNavController);
            Context context3 = (Context) gapComposer5.consume(AndroidCompositionLocals_androidKt.LocalContext);
            final MusicDatabase musicDatabase = (MusicDatabase) gapComposer5.consume(MainActivityKt.LocalDatabase);
            PlayerConnection playerConnection3 = (PlayerConnection) gapComposer5.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection3 == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer5.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new QueueMenuKt$$ExternalSyntheticLambda0(mediaMetadata, bottomSheetState, function0, function02, i, (byte) 1);
                    return;
                }
                return;
            }
            MusicService musicService = playerConnection3.service;
            MutableState mutableStateCollectAsStateWithLifecycle6 = FileSystemsKt.collectAsStateWithLifecycle(musicService.getPlayerVolume(), gapComposer5);
            boolean zChanged = gapComposer5.changed(playerConnection3);
            Object objRememberedValue = gapComposer5.rememberedValue();
            NeverEqualPolicy neverEqualPolicy3 = Composer.Companion.Empty;
            if (zChanged || objRememberedValue == neverEqualPolicy3) {
                try {
                    objRememberedValue = musicService.castConnectionHandler;
                } catch (Exception unused) {
                    objRememberedValue = null;
                }
                gapComposer5.updateRememberedValue(objRememberedValue);
            }
            CastConnectionHandler castConnectionHandler = (CastConnectionHandler) objRememberedValue;
            StateFlowImpl stateFlowImpl = castConnectionHandler != null ? castConnectionHandler.isCasting : null;
            if (stateFlowImpl == null) {
                gapComposer5.startReplaceGroup(-845689836);
                gapComposer5.end(false);
                mutableStateCollectAsStateWithLifecycle = null;
            } else {
                gapComposer5.startReplaceGroup(-1828395635);
                mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(stateFlowImpl, gapComposer5);
                gapComposer5.end(false);
            }
            if (mutableStateCollectAsStateWithLifecycle == null) {
                gapComposer5.startReplaceGroup(-845656944);
                Object objRememberedValue2 = gapComposer5.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy3) {
                    objRememberedValue2 = Stack.mutableStateOf$default(Boolean.FALSE);
                    gapComposer5.updateRememberedValue(objRememberedValue2);
                }
                mutableStateCollectAsStateWithLifecycle = (MutableState) objRememberedValue2;
            } else {
                gapComposer5.startReplaceGroup(-1828396341);
            }
            gapComposer5.end(false);
            StateFlowImpl stateFlowImpl2 = castConnectionHandler != null ? castConnectionHandler.castVolume : null;
            if (stateFlowImpl2 == null) {
                gapComposer5.startReplaceGroup(-845575756);
                gapComposer5.end(false);
                mutableStateCollectAsStateWithLifecycle2 = null;
            } else {
                gapComposer5.startReplaceGroup(-1828391955);
                mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(stateFlowImpl2, gapComposer5);
                gapComposer5.end(false);
            }
            if (mutableStateCollectAsStateWithLifecycle2 == null) {
                gapComposer5.startReplaceGroup(-845542802);
                Object objRememberedValue3 = gapComposer5.rememberedValue();
                if (objRememberedValue3 == neverEqualPolicy3) {
                    objRememberedValue3 = Format$$ExternalSyntheticOutline0.m(1.0f, gapComposer5);
                }
                mutableStateCollectAsStateWithLifecycle2 = (ParcelableSnapshotMutableFloatState) objRememberedValue3;
            } else {
                gapComposer5.startReplaceGroup(-1828392690);
            }
            gapComposer5.end(false);
            MutableState mutableState10 = mutableStateCollectAsStateWithLifecycle2;
            StateFlowImpl stateFlowImpl3 = castConnectionHandler != null ? castConnectionHandler.castDeviceName : null;
            if (stateFlowImpl3 == null) {
                gapComposer5.startReplaceGroup(-845451756);
                gapComposer5.end(false);
                mutableStateCollectAsStateWithLifecycle3 = null;
            } else {
                gapComposer5.startReplaceGroup(-1828387955);
                mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle(stateFlowImpl3, gapComposer5);
                gapComposer5.end(false);
            }
            if (mutableStateCollectAsStateWithLifecycle3 == null) {
                gapComposer5.startReplaceGroup(-845418616);
                Object objRememberedValue4 = gapComposer5.rememberedValue();
                if (objRememberedValue4 == neverEqualPolicy3) {
                    objRememberedValue4 = Stack.mutableStateOf$default(null);
                    gapComposer5.updateRememberedValue(objRememberedValue4);
                }
                mutableStateCollectAsStateWithLifecycle3 = (MutableState) objRememberedValue4;
            } else {
                gapComposer5.startReplaceGroup(-1828388808);
            }
            gapComposer5.end(false);
            MutableState mutableState11 = mutableStateCollectAsStateWithLifecycle3;
            Preferences$Key preferences$Key = PreferenceKeysKt.VarispeedKey;
            Boolean bool5 = Boolean.FALSE;
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = UtilsKt.rememberPreference(preferences$Key, bool5, gapComposer5, 48);
            final MutableState mutableStateCollectAsStateWithLifecycle7 = FileSystemsKt.collectAsStateWithLifecycle(musicDatabase.$$delegate_0.song(str), null, gapComposer5, 48);
            Object objRememberedValue5 = gapComposer5.rememberedValue();
            if (objRememberedValue5 == neverEqualPolicy3) {
                objRememberedValue5 = Stack.createCompositionCoroutineScope(gapComposer5);
                gapComposer5.updateRememberedValue(objRememberedValue5);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue5;
            DownloadUtil downloadUtil2 = (DownloadUtil) gapComposer5.consume(MainActivityKt.LocalDownloadUtil);
            MutableState mutableState12 = mutableStateCollectAsStateWithLifecycle;
            final MutableState mutableStateCollectAsStateWithLifecycle8 = FileSystemsKt.collectAsStateWithLifecycle(downloadUtil2.getDownload(str), null, gapComposer5, 48);
            MutableState mutableStateCollectAsStateWithLifecycle9 = FileSystemsKt.collectAsStateWithLifecycle(musicDatabase.delegate.getSpeedDialDao().isPinned(str), bool5, gapComposer5, 48);
            boolean zChanged2 = gapComposer5.changed(list3);
            Object objRememberedValue6 = gapComposer5.rememberedValue();
            Object obj = objRememberedValue6;
            if (zChanged2 || objRememberedValue6 == neverEqualPolicy3) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list3) {
                    if (((MediaMetadata.Artist) obj2).id != null) {
                        arrayList.add(obj2);
                    }
                }
                gapComposer5.updateRememberedValue(arrayList);
                obj = arrayList;
            }
            List list4 = (List) obj;
            Object[] objArr = new Object[0];
            Object objRememberedValue7 = gapComposer5.rememberedValue();
            if (objRememberedValue7 == neverEqualPolicy3) {
                objRememberedValue7 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 24);
                gapComposer5.updateRememberedValue(objRememberedValue7);
            }
            final MutableState mutableState13 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue7, gapComposer5, 48);
            Object[] objArr2 = new Object[0];
            Object objRememberedValue8 = gapComposer5.rememberedValue();
            if (objRememberedValue8 == neverEqualPolicy3) {
                objRememberedValue8 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 25);
                gapComposer5.updateRememberedValue(objRememberedValue8);
            }
            MutableState mutableState14 = (MutableState) SaverKt.rememberSaveable(objArr2, (Function0) objRememberedValue8, gapComposer5, 48);
            ListenTogetherManager listenTogetherManager2 = (ListenTogetherManager) gapComposer5.consume(MainActivityKt.LocalListenTogetherManager);
            ReadonlyStateFlow readonlyStateFlow = listenTogetherManager2 != null ? listenTogetherManager2.role : null;
            if (readonlyStateFlow == null) {
                gapComposer5.startReplaceGroup(-844401259);
                gapComposer5.end(false);
                mutableState = mutableState14;
                dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference;
                mutableStateCollectAsStateWithLifecycle4 = null;
            } else {
                mutableState = mutableState14;
                gapComposer5.startReplaceGroup(-1828354068);
                dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference;
                mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle(readonlyStateFlow, RoomRole.NONE, gapComposer5, 48);
                gapComposer5.end(false);
            }
            boolean z6 = (mutableStateCollectAsStateWithLifecycle4 != null ? (RoomRole) mutableStateCollectAsStateWithLifecycle4.getValue() : null) == RoomRole.GUEST;
            ReadonlyStateFlow readonlyStateFlow2 = listenTogetherManager2 != null ? listenTogetherManager2.pendingSuggestions : null;
            EmptyList emptyList = EmptyList.INSTANCE;
            if (readonlyStateFlow2 == null) {
                gapComposer5.startReplaceGroup(-844122662);
                gapComposer5.end(false);
                listenTogetherManager = listenTogetherManager2;
                mutableStateCollectAsStateWithLifecycle5 = null;
            } else {
                listenTogetherManager = listenTogetherManager2;
                gapComposer5.startReplaceGroup(-1828345081);
                mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle(readonlyStateFlow2, emptyList, gapComposer5, 48);
                gapComposer5.end(false);
            }
            if (mutableStateCollectAsStateWithLifecycle5 == null) {
                gapComposer5.startReplaceGroup(-844056662);
                Object objRememberedValue9 = gapComposer5.rememberedValue();
                if (objRememberedValue9 == neverEqualPolicy3) {
                    objRememberedValue9 = Stack.mutableStateOf$default(emptyList);
                    gapComposer5.updateRememberedValue(objRememberedValue9);
                }
                mutableStateCollectAsStateWithLifecycle5 = (MutableState) objRememberedValue9;
                z = false;
            } else {
                z = false;
                gapComposer5.startReplaceGroup(-1828346362);
            }
            gapComposer5.end(z);
            FragmentManager.FragmentIntentSenderContract fragmentIntentSenderContract = new FragmentManager.FragmentIntentSenderContract((byte) 8);
            Object objRememberedValue10 = gapComposer5.rememberedValue();
            if (objRememberedValue10 == neverEqualPolicy3) {
                z2 = z6;
                objRememberedValue10 = new SongMenuKt$$ExternalSyntheticLambda16((byte) 2);
                gapComposer5.updateRememberedValue(objRememberedValue10);
            } else {
                z2 = z6;
            }
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = LifecyclesKt.rememberLauncherForActivityResult(fragmentIntentSenderContract, (Function1) objRememberedValue10, gapComposer5, 48);
            boolean zBooleanValue = ((Boolean) mutableState13.getValue()).booleanValue();
            int i6 = i5 & 14;
            boolean zChangedInstance = (i6 == 4) | gapComposer5.changedInstance(musicDatabase);
            Object objRememberedValue11 = gapComposer5.rememberedValue();
            if (zChangedInstance || objRememberedValue11 == neverEqualPolicy3) {
                z3 = zBooleanValue;
                objRememberedValue11 = new QueueMenuKt$QueueMenu$2$1(musicDatabase, mediaMetadata, null, (byte) 1);
                gapComposer5.updateRememberedValue(objRememberedValue11);
            } else {
                z3 = zBooleanValue;
            }
            Function1 function12 = (Function1) objRememberedValue11;
            boolean z7 = i6 == 4;
            Object objRememberedValue12 = gapComposer5.rememberedValue();
            if (z7 || objRememberedValue12 == neverEqualPolicy3) {
                function1 = function12;
                objRememberedValue12 = new QueueMenuKt$QueueMenu$3$1(mediaMetadata, null, (byte) 1);
                gapComposer5.updateRememberedValue(objRememberedValue12);
            } else {
                function1 = function12;
            }
            Function1 function13 = (Function1) objRememberedValue12;
            boolean zChanged3 = gapComposer5.changed(mutableState13);
            Object objRememberedValue13 = gapComposer5.rememberedValue();
            if (zChanged3 || objRememberedValue13 == neverEqualPolicy3) {
                objRememberedValue13 = new AlbumMenuKt$$ExternalSyntheticLambda6(mutableState13, (byte) 25);
                gapComposer5.updateRememberedValue(objRememberedValue13);
            }
            final MutableState mutableState15 = mutableStateCollectAsStateWithLifecycle5;
            final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$12 = dataStoreKt$rememberPreference$1$1;
            final ListenTogetherManager listenTogetherManager3 = listenTogetherManager;
            final boolean z8 = z2;
            BiasAlignment.Vertical vertical2 = vertical;
            AlbumMenuKt.AddToPlaylistDialog(z3, false, function1, function13, (Function0) objRememberedValue13, null, gapComposer5, 0);
            boolean zBooleanValue2 = ((Boolean) mutableState.getValue()).booleanValue();
            MutableState mutableState16 = mutableState;
            boolean zChanged4 = gapComposer5.changed(mutableState16);
            Object objRememberedValue14 = gapComposer5.rememberedValue();
            if (zChanged4 || objRememberedValue14 == neverEqualPolicy3) {
                objRememberedValue14 = new AlbumMenuKt$$ExternalSyntheticLambda6(mutableState16, (byte) 27);
                gapComposer5.updateRememberedValue(objRememberedValue14);
            }
            ListenTogetherDialog((i5 << 3) & 112, gapComposer5, mediaMetadata, (Function0) objRememberedValue14, zBooleanValue2);
            Object[] objArr3 = new Object[0];
            Object objRememberedValue15 = gapComposer5.rememberedValue();
            if (objRememberedValue15 == neverEqualPolicy3) {
                objRememberedValue15 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 16);
                gapComposer5.updateRememberedValue(objRememberedValue15);
            }
            MutableState mutableState17 = (MutableState) SaverKt.rememberSaveable(objArr3, (Function0) objRememberedValue15, gapComposer5, 48);
            if (((Boolean) mutableState17.getValue()).booleanValue()) {
                gapComposer5.startReplaceGroup(-843192878);
                boolean zChanged5 = gapComposer5.changed(mutableState17);
                Object objRememberedValue16 = gapComposer5.rememberedValue();
                if (zChanged5 || objRememberedValue16 == neverEqualPolicy3) {
                    objRememberedValue16 = new AlbumMenuKt$$ExternalSyntheticLambda6(mutableState17, (byte) 28);
                    gapComposer5.updateRememberedValue(objRememberedValue16);
                }
                Function0 function03 = (Function0) objRememberedValue16;
                boolean zChangedInstance2 = gapComposer5.changedInstance(list4) | gapComposer5.changedInstance(navHostController3) | gapComposer5.changed(mutableState17) | ((i5 & 112) == 32) | ((i5 & 57344) == 16384);
                Object objRememberedValue17 = gapComposer5.rememberedValue();
                if (zChangedInstance2 || objRememberedValue17 == neverEqualPolicy3) {
                    context = context3;
                    mutableState2 = mutableState17;
                    mutableState3 = mutableStateCollectAsStateWithLifecycle9;
                    navHostController = navHostController3;
                    list = list4;
                    mutableState4 = mutableState16;
                    r2 = 0;
                    queueMenuKt$$ExternalSyntheticLambda5 = new QueueMenuKt$$ExternalSyntheticLambda5(list, navHostController, mutableState2, bottomSheetState, function02, (byte) 1);
                    gapComposer5.updateRememberedValue(queueMenuKt$$ExternalSyntheticLambda5);
                } else {
                    mutableState2 = mutableState17;
                    mutableState3 = mutableStateCollectAsStateWithLifecycle9;
                    navHostController = navHostController3;
                    list = list4;
                    mutableState4 = mutableState16;
                    context = context3;
                    r2 = 0;
                    queueMenuKt$$ExternalSyntheticLambda5 = objRememberedValue17;
                }
                DialogKt.ListDialog(function03, null, (Function1) queueMenuKt$$ExternalSyntheticLambda5, gapComposer5, r2);
                gapComposer5.end(r2);
                i2 = r2;
            } else {
                mutableState2 = mutableState17;
                mutableState3 = mutableStateCollectAsStateWithLifecycle9;
                navHostController = navHostController3;
                list = list4;
                mutableState4 = mutableState16;
                i2 = 0;
                context = context3;
                gapComposer5.startReplaceGroup(-842147310);
                gapComposer5.end(false);
            }
            Object[] objArr4 = new Object[i2];
            Object objRememberedValue18 = gapComposer5.rememberedValue();
            if (objRememberedValue18 == neverEqualPolicy3) {
                objRememberedValue18 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 15);
                gapComposer5.updateRememberedValue(objRememberedValue18);
            }
            MutableState mutableState18 = (MutableState) SaverKt.rememberSaveable(objArr4, (Function0) objRememberedValue18, gapComposer5, 48);
            if (((Boolean) mutableState18.getValue()).booleanValue()) {
                gapComposer5.startReplaceGroup(-842025139);
                boolean zChanged6 = gapComposer5.changed(mutableState18);
                Object objRememberedValue19 = gapComposer5.rememberedValue();
                if (zChanged6 || objRememberedValue19 == neverEqualPolicy3) {
                    objRememberedValue19 = new AlbumMenuKt$$ExternalSyntheticLambda6(mutableState18, (byte) 29);
                    gapComposer5.updateRememberedValue(objRememberedValue19);
                }
                TempoPitchDialog((Function0) objRememberedValue19, gapComposer5, i2);
                gapComposer5.end(i2);
            } else {
                gapComposer5.startReplaceGroup(-841928078);
                gapComposer5.end(i2);
            }
            Object[] objArr5 = new Object[i2];
            Object objRememberedValue20 = gapComposer5.rememberedValue();
            if (objRememberedValue20 == neverEqualPolicy3) {
                objRememberedValue20 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 17);
                gapComposer5.updateRememberedValue(objRememberedValue20);
            }
            MutableState mutableState19 = (MutableState) SaverKt.rememberSaveable(objArr5, (Function0) objRememberedValue20, gapComposer5, 48);
            if (((Boolean) mutableState19.getValue()).booleanValue()) {
                gapComposer5.startReplaceGroup(-841816137);
                boolean zChanged7 = gapComposer5.changed(mutableState19);
                Object objRememberedValue21 = gapComposer5.rememberedValue();
                if (zChanged7 || objRememberedValue21 == neverEqualPolicy3) {
                    objRememberedValue21 = new QueueMenuKt$$ExternalSyntheticLambda2(mutableState19, (byte) 2);
                    gapComposer5.updateRememberedValue(objRememberedValue21);
                }
                SpeedDialog((Function0) objRememberedValue21, gapComposer5, i2);
                gapComposer5.end(i2);
            } else {
                gapComposer5.startReplaceGroup(-841728686);
                gapComposer5.end(i2);
            }
            boolean zAreEqual = Intrinsics.areEqual(bool4, Boolean.TRUE);
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            if (zAreEqual) {
                mutableState5 = mutableState18;
                mutableState6 = mutableState3;
                context2 = context;
                companion = companion2;
                bool3 = bool4;
                mutableState7 = mutableState19;
                list2 = list;
                navHostController2 = navHostController;
                mutableState8 = mutableState2;
                i3 = i6;
                i4 = i5;
                mutableState9 = mutableState4;
                downloadUtil = downloadUtil2;
                z4 = true;
                playerConnection = playerConnection3;
                neverEqualPolicy = neverEqualPolicy3;
                z5 = i2;
                gapComposer5.startReplaceGroup(-839657390);
                gapComposer5.end(z5);
                gapComposer2 = gapComposer5;
            } else {
                gapComposer5.startReplaceGroup(-841631284);
                Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(OffsetKt.m137paddingVpY3zN4$default(SizeKt.fillMaxWidth(companion2, 1.0f), 24.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2), CropImageView.DEFAULT_ASPECT_RATIO, 24.0f, CropImageView.DEFAULT_ASPECT_RATIO, 6.0f, 5);
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer5, i2);
                Context context4 = context;
                int iHashCode = Long.hashCode(gapComposer5.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer5.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer5, modifierM139paddingqDBjuR0$default);
                ComposeUiNode.Companion.getClass();
                gapComposer5.startReusableNode();
                boolean z9 = gapComposer5.inserting;
                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
                if (z9) {
                    gapComposer5.createNode(textKt$$ExternalSyntheticLambda32);
                } else {
                    gapComposer5.useNode();
                }
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = ComposeUiNode.Companion.SetMeasurePolicy;
                Stack.m390setimpl(gapComposer5, columnMeasurePolicy, updater$$ExternalSyntheticLambda05);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda06);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda07 = ComposeUiNode.Companion.SetCompositeKeyHash;
                Stack.m390setimpl(gapComposer5, numValueOf, updater$$ExternalSyntheticLambda07);
                Stack.m389reconcileimpl(gapComposer5);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda08 = ComposeUiNode.Companion.SetModifier;
                Stack.m390setimpl(gapComposer5, modifierMaterializeModifier, updater$$ExternalSyntheticLambda08);
                if (!((Boolean) mutableState12.getValue()).booleanValue() || ((String) mutableState11.getValue()) == null) {
                    playerConnection2 = playerConnection3;
                    neverEqualPolicy2 = neverEqualPolicy3;
                    mutableState5 = mutableState18;
                    mutableState6 = mutableState3;
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda08;
                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda07;
                    companion = companion2;
                    updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda06;
                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                    bool3 = bool4;
                    mutableState7 = mutableState19;
                    list2 = list;
                    navHostController2 = navHostController;
                    mutableState8 = mutableState2;
                    updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda05;
                    i3 = i6;
                    i4 = i5;
                    context2 = context4;
                    mutableState9 = mutableState4;
                    downloadUtil = downloadUtil2;
                    z4 = true;
                    z5 = false;
                    gapComposer5.startReplaceGroup(-1736645432);
                    gapComposer5.end(false);
                    gapComposer4 = gapComposer5;
                } else {
                    gapComposer5.startReplaceGroup(-1737582841);
                    FlowRowOverflow flowRowOverflow = OffsetKt.Center;
                    Modifier modifierM139paddingqDBjuR0$default2 = OffsetKt.m139paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion2, 1.0f), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 16.0f, 7);
                    MutableState mutableState20 = mutableState3;
                    bool3 = bool4;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(flowRowOverflow, vertical2, gapComposer5, 54);
                    int iHashCode2 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer5, modifierM139paddingqDBjuR0$default2);
                    gapComposer5.startReusableNode();
                    if (gapComposer5.inserting) {
                        gapComposer5.createNode(textKt$$ExternalSyntheticLambda32);
                    } else {
                        gapComposer5.useNode();
                    }
                    Stack.m390setimpl(gapComposer5, rowMeasurePolicy, updater$$ExternalSyntheticLambda05);
                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda06);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer5, updater$$ExternalSyntheticLambda07, gapComposer5);
                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda08);
                    Painter painterPainterResource = IntMath.painterResource(R.drawable.cast, 0, gapComposer5);
                    Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(companion2, 24.0f);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda07;
                    updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda06;
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda08;
                    IconKt.m290Iconww6aTOc(painterPainterResource, (String) null, modifierM151size3ABfNKs, ((MaterialTheme$Values) gapComposer5.consume(staticProvidableCompositionLocal)).colorScheme.primary, gapComposer5, 440, 0);
                    OffsetKt.Spacer(gapComposer5, SizeKt.m155width3ABfNKs(companion2, 10.0f));
                    String str2 = (String) mutableState11.getValue();
                    if (str2 == null) {
                        str2 = "";
                    }
                    playerConnection2 = playerConnection3;
                    neverEqualPolicy2 = neverEqualPolicy3;
                    mutableState5 = mutableState18;
                    companion = companion2;
                    mutableState7 = mutableState19;
                    context2 = context4;
                    mutableState6 = mutableState20;
                    vertical2 = vertical2;
                    mutableState9 = mutableState4;
                    list2 = list;
                    navHostController2 = navHostController;
                    downloadUtil = downloadUtil2;
                    mutableState8 = mutableState2;
                    updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda05;
                    i3 = i6;
                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                    i4 = i5;
                    TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.casting_to, new Object[]{str2}, gapComposer5), null, ((MaterialTheme$Values) gapComposer5.consume(staticProvidableCompositionLocal)).colorScheme.primary, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer5.consume(staticProvidableCompositionLocal)).typography.bodyMedium, gapComposer5, 0, 0, 131066);
                    GapComposer gapComposer6 = gapComposer5;
                    z4 = true;
                    gapComposer6.end(true);
                    z5 = false;
                    gapComposer6.end(false);
                    gapComposer4 = gapComposer6;
                }
                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.Start, vertical2, gapComposer4, 48);
                int iHashCode3 = Long.hashCode(gapComposer4.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer4.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer4, modifierFillMaxWidth);
                gapComposer4.startReusableNode();
                if (gapComposer4.inserting) {
                    gapComposer4.createNode(textKt$$ExternalSyntheticLambda3);
                } else {
                    gapComposer4.useNode();
                }
                Stack.m390setimpl(gapComposer4, rowMeasurePolicy2, updater$$ExternalSyntheticLambda04);
                Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda03);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer4, updater$$ExternalSyntheticLambda02, gapComposer4);
                Stack.m390setimpl(gapComposer4, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda0);
                float fFloatValue = ((Boolean) mutableState12.getValue()).booleanValue() ? ((Number) mutableState10.getValue()).floatValue() : ((Number) mutableStateCollectAsStateWithLifecycle6.getValue()).floatValue();
                playerConnection = playerConnection2;
                boolean zChanged8 = gapComposer4.changed(mutableState12) | gapComposer4.changedInstance(castConnectionHandler) | gapComposer4.changedInstance(playerConnection);
                Object objRememberedValue22 = gapComposer4.rememberedValue();
                neverEqualPolicy = neverEqualPolicy2;
                if (zChanged8 || objRememberedValue22 == neverEqualPolicy) {
                    objRememberedValue22 = new SongMenuKt$$ExternalSyntheticLambda4(castConnectionHandler, playerConnection, mutableState12);
                    gapComposer4.updateRememberedValue(objRememberedValue22);
                }
                MenuKt.m1495VolumeSliderV9fs2A(fFloatValue, (Function1) objRememberedValue22, new LayoutWeightElement(1.0f, z4), false, ((MaterialTheme$Values) gapComposer4.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary, gapComposer4, 0);
                Fragment$5$$ExternalSyntheticOutline0.m(gapComposer4, z4, z4, z5);
                gapComposer2 = gapComposer4;
            }
            OffsetKt.Spacer(gapComposer2, SizeKt.m145height3ABfNKs(companion, 20.0f));
            GapComposer gapComposer7 = gapComposer2;
            CardKt.m261HorizontalDivider9IZ8Weo(null, CropImageView.DEFAULT_ASPECT_RATIO, 0L, gapComposer7, 0, 7);
            OffsetKt.Spacer(gapComposer7, SizeKt.m145height3ABfNKs(companion, 12.0f));
            int i7 = ((Configuration) gapComposer7.consume(AndroidCompositionLocals_androidKt.LocalConfiguration)).orientation;
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            PaddingValuesImpl paddingValuesImpl2 = new PaddingValuesImpl(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, OffsetKt.asPaddingValues(OffsetKt.current(gapComposer7).systemBars, gapComposer7).mo122calculateBottomPaddingD9Ej5fM() + 8.0f + CropImageView.DEFAULT_ASPECT_RATIO);
            final Context context5 = context2;
            int i8 = i4;
            final List list5 = list2;
            final NavHostController navHostController4 = navHostController2;
            final MutableState mutableState21 = mutableState8;
            final MutableState mutableState22 = mutableState6;
            final DownloadUtil downloadUtil3 = downloadUtil;
            boolean zChanged9 = gapComposer7.changed(z8) | gapComposer7.changedInstance(context5) | gapComposer7.changedInstance(playerConnection) | ((i8 & 57344) == 16384 ? z4 : z5) | gapComposer7.changed(mutableState13) | (i3 == 4 ? z4 : z5) | gapComposer7.changedInstance(list5) | gapComposer7.changedInstance(navHostController4) | ((i8 & 112) == 32 ? z4 : z5) | gapComposer7.changed(mutableState21) | gapComposer7.changed(mutableStateCollectAsStateWithLifecycle7) | gapComposer7.changed(mutableState22) | gapComposer7.changedInstance(coroutineScope) | gapComposer7.changedInstance(musicDatabase) | gapComposer7.changed(mutableStateCollectAsStateWithLifecycle8) | gapComposer7.changedInstance(downloadUtil3) | gapComposer7.changed(mutableState15);
            final MutableState mutableState23 = mutableState9;
            final MutableState mutableState24 = mutableState7;
            boolean zChanged10 = zChanged9 | gapComposer7.changed(mutableState23) | gapComposer7.changedInstance(listenTogetherManager3) | ((i8 & 7168) == 2048) | gapComposer7.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult) | gapComposer7.changed(dataStoreKt$rememberPreference$1$12) | gapComposer7.changed(mutableState5) | gapComposer7.changed(mutableState24);
            Object objRememberedValue23 = gapComposer7.rememberedValue();
            if (zChanged10 || objRememberedValue23 == neverEqualPolicy) {
                paddingValuesImpl = paddingValuesImpl2;
                final PlayerConnection playerConnection4 = playerConnection;
                final MutableState mutableState25 = mutableState5;
                objRememberedValue23 = new Function1() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj3;
                        lazyListIntervalContent.getClass();
                        boolean z10 = z8;
                        Context context6 = context5;
                        PlayerConnection playerConnection5 = playerConnection4;
                        Function0 function04 = function02;
                        MutableState mutableState26 = mutableState13;
                        MediaMetadata mediaMetadata2 = mediaMetadata;
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 1962424709, new AlbumMenuKt$$ExternalSyntheticLambda16(z10, context6, playerConnection5, function04, mutableState26, mediaMetadata2)), 3);
                        List list6 = list5;
                        NavHostController navHostController5 = navHostController4;
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -953589700, new PlayerMenuKt$$ExternalSyntheticLambda17(mediaMetadata2, list6, navHostController5, bottomSheetState, function04, mutableState21, playerConnection5, coroutineScope, mutableState22, musicDatabase, mutableStateCollectAsStateWithLifecycle7)), 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$1255534781, 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -830308034, new QueueMenuKt$$ExternalSyntheticLambda11(context6, mediaMetadata2, downloadUtil3, mutableStateCollectAsStateWithLifecycle8, (byte) 1)), 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$1378816447, 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -707026368, new SongMenuKt$$ExternalSyntheticLambda32(mutableState23, z10, listenTogetherManager3, function04, mutableState15)), 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$1502098113, 3);
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -583744702, new LyricsMenuKt$$ExternalSyntheticLambda0(function0, function04, navHostController5, playerConnection5, context6, managedActivityResultLauncherRememberLauncherForActivityResult, dataStoreKt$rememberPreference$1$12, mutableState25, mutableState24)), 3);
                        return Unit.INSTANCE;
                    }
                };
                gapComposer3 = gapComposer7;
                gapComposer3.updateRememberedValue(objRememberedValue23);
            } else {
                gapComposer3 = gapComposer7;
                paddingValuesImpl = paddingValuesImpl2;
            }
            GapComposer gapComposer8 = gapComposer3;
            IntMath.LazyColumn(null, null, paddingValuesImpl, null, null, null, false, null, (Function1) objRememberedValue23, gapComposer8, 0, 507);
            gapComposer = gapComposer8;
            bool2 = bool3;
        } else {
            gapComposer5.skipToGroupEnd();
            bool2 = bool;
            gapComposer = gapComposer5;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            recomposeScopeImplEndRestartGroup2.block = new PlayerKt$$ExternalSyntheticLambda92(mediaMetadata, bottomSheetState, bool2, function0, function02, i, (byte) 5);
        }
    }

    public static final void SpeedDialog(Function0 function0, Composer composer, int i) {
        GapComposer gapComposer;
        function0.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-799805027);
        int i2 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (gapComposer2.shouldExecute(i2 & 1, (i2 & 3) != 2)) {
            PlayerConnection playerConnection = (PlayerConnection) gapComposer2.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda39(function0, i, (byte) 5);
                    return;
                }
                return;
            }
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Format$$ExternalSyntheticOutline0.m(playerConnection.getPlayerSafe().getPlaybackParameters().speed, gapComposer2);
            }
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) objRememberedValue;
            boolean zChangedInstance = gapComposer2.changedInstance(playerConnection);
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = new ComponentRegistry$Builder$$ExternalSyntheticLambda2(playerConnection, parcelableSnapshotMutableFloatState, (byte) 17);
                gapComposer2.updateRememberedValue(objRememberedValue2);
            }
            final Function0 function02 = (Function0) objRememberedValue2;
            gapComposer = gapComposer2;
            CardKt.m251AlertDialogOix01E0(function0, Expect_jvmKt.rememberComposableLambda(-45212075, new MainActivity$$ExternalSyntheticLambda39(function0, (byte) 6), gapComposer2), null, Expect_jvmKt.rememberComposableLambda(1852284691, new Function2() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b;
                    Unit unit = Unit.INSTANCE;
                    NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState;
                    Function0 function03 = function02;
                    switch (b3) {
                        case 0:
                            Composer composer2 = (Composer) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            GapComposer gapComposer3 = (GapComposer) composer2;
                            if (!gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                gapComposer3.skipToGroupEnd();
                                break;
                            } else {
                                boolean zChanged = gapComposer3.changed(function03);
                                Object objRememberedValue3 = gapComposer3.rememberedValue();
                                if (zChanged || objRememberedValue3 == neverEqualPolicy2) {
                                    objRememberedValue3 = new ComponentRegistry$Builder$$ExternalSyntheticLambda2(function03, parcelableSnapshotMutableFloatState2, (byte) 18);
                                    gapComposer3.updateRememberedValue(objRememberedValue3);
                                }
                                CardKt.TextButton((Function0) objRememberedValue3, null, false, null, null, null, AlbumMenuKt.lambda$166730358, gapComposer3, 805306368, 510);
                                break;
                            }
                        default:
                            Composer composer3 = (Composer) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            GapComposer gapComposer4 = (GapComposer) composer3;
                            if (!gapComposer4.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                gapComposer4.skipToGroupEnd();
                                break;
                            } else {
                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer4, 0);
                                int iHashCode = Long.hashCode(gapComposer4.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer4.currentCompositionLocalScope();
                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer4, companion);
                                ComposeUiNode.Companion.getClass();
                                gapComposer4.startReusableNode();
                                if (gapComposer4.inserting) {
                                    gapComposer4.createNode(LayoutNode.Constructor);
                                } else {
                                    gapComposer4.useNode();
                                }
                                Stack.m390setimpl(gapComposer4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                Stack.m390setimpl(gapComposer4, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                                Stack.m389reconcileimpl(gapComposer4);
                                Stack.m390setimpl(gapComposer4, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                                Float fValueOf = Float.valueOf(parcelableSnapshotMutableFloatState2.getFloatValue());
                                IntRange intRange = new IntRange(0, 35, 1);
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
                                Iterator it = intRange.iterator();
                                while (((IntProgressionIterator) it).hasNext) {
                                    arrayList.add(Float.valueOf(((float) Math.rint(((((IntIterator) it).nextInt() * 0.05f) + 0.25f) * 100.0f)) / 100.0f));
                                }
                                boolean zChanged2 = gapComposer4.changed(function03);
                                Object objRememberedValue4 = gapComposer4.rememberedValue();
                                if (zChanged2 || objRememberedValue4 == neverEqualPolicy2) {
                                    objRememberedValue4 = new PlayerMenuKt$$ExternalSyntheticLambda78(function03, parcelableSnapshotMutableFloatState2, (byte) 0);
                                    gapComposer4.updateRememberedValue(objRememberedValue4);
                                }
                                Function1 function1 = (Function1) objRememberedValue4;
                                Object objRememberedValue5 = gapComposer4.rememberedValue();
                                if (objRememberedValue5 == neverEqualPolicy2) {
                                    objRememberedValue5 = new SongMenuKt$$ExternalSyntheticLambda16((byte) 4);
                                    gapComposer4.updateRememberedValue(objRememberedValue5);
                                }
                                PlayerMenuKt.ValueAdjuster(R.drawable.speed, fValueOf, arrayList, function1, (Function1) objRememberedValue5, OffsetKt.m139paddingqDBjuR0$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 12.0f, 7), gapComposer4, 221184, 0);
                                gapComposer4.end(true);
                                break;
                            }
                    }
                    return unit;
                }
            }, gapComposer2), null, AlbumMenuKt.f227lambda$545185839, Expect_jvmKt.rememberComposableLambda(-1743921104, new Function2() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b2;
                    Unit unit = Unit.INSTANCE;
                    NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState;
                    Function0 function03 = function02;
                    switch (b3) {
                        case 0:
                            Composer composer2 = (Composer) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            GapComposer gapComposer3 = (GapComposer) composer2;
                            if (!gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                gapComposer3.skipToGroupEnd();
                                break;
                            } else {
                                boolean zChanged = gapComposer3.changed(function03);
                                Object objRememberedValue3 = gapComposer3.rememberedValue();
                                if (zChanged || objRememberedValue3 == neverEqualPolicy2) {
                                    objRememberedValue3 = new ComponentRegistry$Builder$$ExternalSyntheticLambda2(function03, parcelableSnapshotMutableFloatState2, (byte) 18);
                                    gapComposer3.updateRememberedValue(objRememberedValue3);
                                }
                                CardKt.TextButton((Function0) objRememberedValue3, null, false, null, null, null, AlbumMenuKt.lambda$166730358, gapComposer3, 805306368, 510);
                                break;
                            }
                        default:
                            Composer composer3 = (Composer) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            GapComposer gapComposer4 = (GapComposer) composer3;
                            if (!gapComposer4.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                gapComposer4.skipToGroupEnd();
                                break;
                            } else {
                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer4, 0);
                                int iHashCode = Long.hashCode(gapComposer4.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer4.currentCompositionLocalScope();
                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer4, companion);
                                ComposeUiNode.Companion.getClass();
                                gapComposer4.startReusableNode();
                                if (gapComposer4.inserting) {
                                    gapComposer4.createNode(LayoutNode.Constructor);
                                } else {
                                    gapComposer4.useNode();
                                }
                                Stack.m390setimpl(gapComposer4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                Stack.m390setimpl(gapComposer4, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                                Stack.m389reconcileimpl(gapComposer4);
                                Stack.m390setimpl(gapComposer4, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                                Float fValueOf = Float.valueOf(parcelableSnapshotMutableFloatState2.getFloatValue());
                                IntRange intRange = new IntRange(0, 35, 1);
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
                                Iterator it = intRange.iterator();
                                while (((IntProgressionIterator) it).hasNext) {
                                    arrayList.add(Float.valueOf(((float) Math.rint(((((IntIterator) it).nextInt() * 0.05f) + 0.25f) * 100.0f)) / 100.0f));
                                }
                                boolean zChanged2 = gapComposer4.changed(function03);
                                Object objRememberedValue4 = gapComposer4.rememberedValue();
                                if (zChanged2 || objRememberedValue4 == neverEqualPolicy2) {
                                    objRememberedValue4 = new PlayerMenuKt$$ExternalSyntheticLambda78(function03, parcelableSnapshotMutableFloatState2, (byte) 0);
                                    gapComposer4.updateRememberedValue(objRememberedValue4);
                                }
                                Function1 function1 = (Function1) objRememberedValue4;
                                Object objRememberedValue5 = gapComposer4.rememberedValue();
                                if (objRememberedValue5 == neverEqualPolicy2) {
                                    objRememberedValue5 = new SongMenuKt$$ExternalSyntheticLambda16((byte) 4);
                                    gapComposer4.updateRememberedValue(objRememberedValue5);
                                }
                                PlayerMenuKt.ValueAdjuster(R.drawable.speed, fValueOf, arrayList, function1, (Function1) objRememberedValue5, OffsetKt.m139paddingqDBjuR0$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 12.0f, 7), gapComposer4, 221184, 0);
                                gapComposer4.end(true);
                                break;
                            }
                    }
                    return unit;
                }
            }, gapComposer2), null, 0L, 0L, 0L, 0L, new DialogProperties(3), gapComposer, (i2 & 14) | 1772592, 3072, 8084);
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            recomposeScopeImplEndRestartGroup2.block = new MainActivity$$ExternalSyntheticLambda39(function0, i, (byte) 7);
        }
    }

    public static final void TempoPitchDialog(Function0 function0, Composer composer, int i) {
        GapComposer gapComposer;
        function0.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(509733719);
        byte b = 2;
        int i2 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i;
        if (gapComposer2.shouldExecute(i2 & 1, (i2 & 3) != 2)) {
            PlayerConnection playerConnection = (PlayerConnection) gapComposer2.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda39(function0, i, b);
                    return;
                }
                return;
            }
            Object objRememberedValue = gapComposer2.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (objRememberedValue == obj) {
                objRememberedValue = Format$$ExternalSyntheticOutline0.m(playerConnection.getPlayerSafe().getPlaybackParameters().speed, gapComposer2);
            }
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) objRememberedValue;
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (objRememberedValue2 == obj) {
                objRememberedValue2 = Fragment$5$$ExternalSyntheticOutline0.m((int) Math.rint(((float) (Math.log(playerConnection.getPlayerSafe().getPlaybackParameters().pitch) / Constants.LN2)) * 12.0f), gapComposer2);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) objRememberedValue2;
            boolean zChangedInstance = gapComposer2.changedInstance(playerConnection);
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == obj) {
                objRememberedValue3 = new GapComposer$$ExternalSyntheticLambda0(playerConnection, parcelableSnapshotMutableFloatState, parcelableSnapshotMutableIntState, (byte) 17);
                gapComposer2.updateRememberedValue(objRememberedValue3);
            }
            Function0 function02 = (Function0) objRememberedValue3;
            ListenTogetherManager listenTogetherManager = (ListenTogetherManager) gapComposer2.consume(MainActivityKt.LocalListenTogetherManager);
            gapComposer = gapComposer2;
            CardKt.m251AlertDialogOix01E0(function0, Expect_jvmKt.rememberComposableLambda(1289679263, new MainActivity$$ExternalSyntheticLambda39(function0, (byte) 3), gapComposer2), null, Expect_jvmKt.rememberComposableLambda(1408120737, new MainActivity$$ExternalSyntheticLambda9(function02, parcelableSnapshotMutableFloatState, parcelableSnapshotMutableIntState, (byte) 24), gapComposer2), null, AlbumMenuKt.lambda$1526562211, Expect_jvmKt.rememberComposableLambda(1585782948, new PlayerKt$$ExternalSyntheticLambda84((byte) 5, (Object) function02, (Object) parcelableSnapshotMutableFloatState, (Object) parcelableSnapshotMutableIntState, listenTogetherManager != null ? listenTogetherManager.client.isInRoom() : false), gapComposer2), null, 0L, 0L, 0L, 0L, new DialogProperties(3), gapComposer, (i2 & 14) | 1772592, 3072, 8084);
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            recomposeScopeImplEndRestartGroup2.block = new MainActivity$$ExternalSyntheticLambda39(function0, i, (byte) 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ValueAdjuster(final int i, final Number number, final List list, final Function1 function1, final Function1 function12, Modifier modifier, Composer composer, final int i2, final int i3) {
        final Modifier modifier2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        final byte b;
        function1.getClass();
        function12.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1866995609);
        int i4 = i2 | (gapComposer.changed(i) ? 4 : 2) | (gapComposer.changed(number) ? 32 : 16) | (gapComposer.changed(list) ? 256 : 128) | (gapComposer.changedInstance(function1) ? 2048 : 1024);
        int i5 = i3 & 32;
        if (i5 == 0) {
            if ((i2 & 196608) == 0) {
                modifier2 = modifier;
                i4 |= gapComposer.changed(modifier2) ? 131072 : 65536;
            }
            if (gapComposer.shouldExecute(i4 & 1, (74899 & i4) == 74898)) {
                gapComposer.skipToGroupEnd();
            } else {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier modifier3 = i5 != 0 ? companion : modifier2;
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(24.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.CenterVertically, gapComposer, 54);
                int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifier3);
                ComposeUiNode.Companion.getClass();
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                    gapComposer.createNode(LayoutNode.Constructor);
                } else {
                    gapComposer.useNode();
                }
                Stack.m390setimpl(gapComposer, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                Stack.m389reconcileimpl(gapComposer);
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                Modifier modifier4 = modifier3;
                final byte b2 = 1;
                IconKt.m290Iconww6aTOc(IntMath.painterResource(i, i4 & 14, gapComposer), (String) null, SizeKt.m151size3ABfNKs(companion, 28.0f), 0L, gapComposer, 440, 8);
                boolean z = !number.equals(CollectionsKt.first(list));
                int i6 = i4 & 7168;
                int i7 = i4 & 896;
                int i8 = i4 & 112;
                boolean z2 = (i7 == 256) | (i6 == 2048) | (i8 == 32);
                Object objRememberedValue = gapComposer.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (z2 || objRememberedValue == neverEqualPolicy) {
                    b = 0;
                    objRememberedValue = new Function0() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda94
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b3 = b;
                            Unit unit = Unit.INSTANCE;
                            Number number2 = number;
                            List list2 = list;
                            Function1 function13 = function1;
                            switch (b3) {
                                case 0:
                                    function13.invoke(list2.get(list2.indexOf(number2) - 1));
                                    break;
                                default:
                                    function13.invoke(list2.get(list2.indexOf(number2) + 1));
                                    break;
                            }
                            return unit;
                        }
                    };
                    gapComposer.updateRememberedValue(objRememberedValue);
                } else {
                    b = 0;
                }
                byte b3 = b;
                CardKt.IconButton((Function0) objRememberedValue, null, z, null, null, AlbumMenuKt.lambda$612623771, gapComposer, 1572864, 58);
                TextKt.m352TextNvy7gAk((String) function12.invoke(number), SizeKt.m155width3ABfNKs(companion, 80.0f), 0L, 0L, null, null, null, 0L, new TextAlign(3), 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer, 48, 0, 130044);
                gapComposer = gapComposer;
                boolean z3 = !number.equals(CollectionsKt.last(list));
                int i9 = (i7 != 256 ? b3 : (byte) 1) | (i6 == 2048 ? (byte) 1 : b3) | (i8 != 32 ? b3 : (byte) 1);
                Object objRememberedValue2 = gapComposer.rememberedValue();
                if (i9 != 0 || objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = new Function0() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda94
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b32 = b2;
                            Unit unit = Unit.INSTANCE;
                            Number number2 = number;
                            List list2 = list;
                            Function1 function13 = function1;
                            switch (b32) {
                                case 0:
                                    function13.invoke(list2.get(list2.indexOf(number2) - 1));
                                    break;
                                default:
                                    function13.invoke(list2.get(list2.indexOf(number2) + 1));
                                    break;
                            }
                            return unit;
                        }
                    };
                    gapComposer.updateRememberedValue(objRememberedValue2);
                }
                CardKt.IconButton((Function0) objRememberedValue2, null, z3, null, null, AlbumMenuKt.lambda$1551083922, gapComposer, 1572864, 58);
                gapComposer.end(true);
                modifier2 = modifier4;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda96
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        PlayerMenuKt.ValueAdjuster(i, number, list, function1, function12, modifier2, (Composer) obj, Stack.updateChangedFlags(i2 | 1), i3);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 196608;
        modifier2 = modifier;
        if (gapComposer.shouldExecute(i4 & 1, (74899 & i4) == 74898)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }
}
