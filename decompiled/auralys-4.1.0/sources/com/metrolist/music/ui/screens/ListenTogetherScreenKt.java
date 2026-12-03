package com.metrolist.music.ui.screens;

import android.content.Context;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.CrossfadeKt$$ExternalSyntheticLambda3;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.relocation.BringIntoViewRequesterImpl;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda17;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda2;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda5;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.lifecycle.SavedStateHandle;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavHostController;
import coil3.util.FileSystemsKt;
import com.google.common.math.IntMath;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda14;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda39;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda6;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.constants.DimensionsKt;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.listentogether.ConnectionState;
import com.metrolist.music.listentogether.ListenTogetherManager;
import com.metrolist.music.listentogether.proto.Listentogether;
import com.metrolist.music.ui.component.DialogKt;
import com.metrolist.music.ui.component.DialogKt$$ExternalSyntheticLambda4;
import com.metrolist.music.ui.component.GlassComponentsKt;
import com.metrolist.music.ui.component.MenuKt;
import com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda100;
import com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda105;
import com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda106;
import com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda49;
import com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda71;
import com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda72;
import com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda97;
import com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$7$1;
import com.metrolist.music.ui.menu.PlayerMenuKt$ListenTogetherDialog$8$1;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda26;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda32;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda33;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda34;
import com.metrolist.music.ui.player.MiniPlayerKt$$ExternalSyntheticLambda17;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda7;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda84;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda92;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda16;
import com.metrolist.music.ui.theme.UiStyleKt;
import com.metrolist.music.utils.DataStoreKt$rememberPreference$1$1;
import com.metrolist.music.utils.UtilsKt;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.util.StringValuesKt$$ExternalSyntheticLambda1;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticLambda1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class ListenTogetherScreenKt {
    public static final void ConnectedUsersSection(ArrayList arrayList, boolean z, String str, Function2 function2, Composer composer, int i) {
        long jColor;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1878791626);
        int i2 = i | (gapComposer.changed(arrayList) ? 4 : 2) | (gapComposer.changed(z) ? 32 : 16) | (gapComposer.changed(str) ? 256 : 128) | (gapComposer.changedInstance(function2) ? 2048 : 1024);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            if (UiStyleKt.isGlassStyle(gapComposer)) {
                gapComposer.startReplaceGroup(1632497949);
                gapComposer.end(false);
                jColor = ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.45f, Color.m483getColorSpaceimpl(-4294967296L));
            } else {
                gapComposer.startReplaceGroup(1632500440);
                jColor = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
                gapComposer.end(false);
            }
            CardKt.Card(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), GlassComponentsKt.m1480glassShapeixp7dh8(22.0f, 12.0f, gapComposer), CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer, 0L, gapComposer, 14), null, ImageKt.m38BorderStrokecXLIe8U(jColor, 1.0f), Expect_jvmKt.rememberComposableLambda(-2114585320, new HomeScreenKt$$ExternalSyntheticLambda29((List) arrayList, (Object) str, z, (Object) function2, (byte) 3), gapComposer), gapComposer, 196614, 8);
            gapComposer = gapComposer;
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new PlayerKt$$ExternalSyntheticLambda84(arrayList, z, str, function2, i, (byte) 7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ConnectionStatusCard(ConnectionState connectionState, Function0 function0, Function0 function02, Function0 function03, Composer composer, int i) {
        long jColor;
        long j;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1601419822);
        int i2 = i | (gapComposer.changed(connectionState.ordinal()) ? 4 : 2) | (gapComposer.changedInstance(function0) ? 32 : 16) | (gapComposer.changedInstance(function02) ? 256 : 128) | (gapComposer.changedInstance(function03) ? 2048 : 1024);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            if (UiStyleKt.isGlassStyle(gapComposer)) {
                gapComposer.startReplaceGroup(1366166817);
                gapComposer.end(false);
                jColor = ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.45f, Color.m483getColorSpaceimpl(-4294967296L));
            } else {
                gapComposer.startReplaceGroup(1366169308);
                jColor = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
                gapComposer.end(false);
            }
            BorderStroke borderStrokeM38BorderStrokecXLIe8U = ImageKt.m38BorderStrokecXLIe8U(jColor, 1.0f);
            Modifier modifierAnimateContentSize$default = CrossfadeKt.animateContentSize$default(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), ArcSplineKt.spring$default(0.5f, 200.0f, null, 4), 2);
            RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f);
            int iOrdinal = connectionState.ordinal();
            if (iOrdinal == 0) {
                gapComposer.startReplaceGroup(1366199710);
                j = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer;
                gapComposer.end(false);
            } else if (iOrdinal == 1) {
                gapComposer.startReplaceGroup(1366193600);
                j = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.secondaryContainer;
                gapComposer.end(false);
            } else if (iOrdinal == 2) {
                gapComposer.startReplaceGroup(1366189534);
                j = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primaryContainer;
                gapComposer.end(false);
            } else if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw Format$$ExternalSyntheticOutline0.m(gapComposer, 1366186650, false);
                }
                gapComposer.startReplaceGroup(1366196604);
                j = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.errorContainer;
                gapComposer.end(false);
            }
            CardKt.Card(modifierAnimateContentSize$default, roundedCornerShapeM185RoundedCornerShape0680j_4, CardKt.m267cardColorsro_MJ88(j, 0L, gapComposer, 14), null, borderStrokeM38BorderStrokecXLIe8U, Expect_jvmKt.rememberComposableLambda(1442876704, new SongMenuKt$$ExternalSyntheticLambda34(connectionState, function0, function02, function03, (byte) 13), gapComposer), gapComposer, 196608, 8);
            gapComposer = gapComposer;
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new CrossfadeKt$$ExternalSyntheticLambda3(connectionState, function0, function02, function03, i, (byte) 12);
        }
    }

    public static final void HeaderSection(boolean z, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1740581119);
        int i2 = (gapComposer.changed(z) ? 4 : 2) | i;
        if (!gapComposer.shouldExecute(i2 & 1, (i2 & 3) != 2)) {
            gapComposer.skipToGroupEnd();
        } else {
            if (z) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new SongMenuKt$$ExternalSyntheticLambda26(z, i, (byte) 18);
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.CenterHorizontally, gapComposer, 48);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierFillMaxWidth);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z2 = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z2) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            Modifier modifierClip = ClipKt.clip(SizeKt.m151size3ABfNKs(companion, 80.0f), RoundedCornerShapeKt.CircleShape);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(modifierClip, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primaryContainer, ColorKt.RectangleShape);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM39backgroundbw27NRU);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            IconKt.m290Iconww6aTOc(IntMath.painterResource(R.drawable.group_outlined, 0, gapComposer), (String) null, SizeKt.m151size3ABfNKs(companion, 48.0f), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onPrimaryContainer, gapComposer, 440, 0);
            gapComposer.end(true);
            OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion, 16.0f));
            TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.listen_together, gapComposer), null, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onBackground, 0L, null, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.headlineMedium, gapComposer, 1572864, 0, 131002);
            TextKt.m352TextNvy7gAk(Format$$ExternalSyntheticOutline0.m$1(companion, 4.0f, gapComposer, R.string.listen_together_description, gapComposer), null, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, 0L, null, null, null, 0L, new TextAlign(3), 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.bodyMedium, gapComposer, 0, 0, 130042);
            gapComposer = gapComposer;
            gapComposer.end(true);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            recomposeScopeImplEndRestartGroup2.block = new SongMenuKt$$ExternalSyntheticLambda26(z, i, (byte) 19);
        }
    }

    public static final void JoinCreateRoomSection(String str, Function1 function1, String str2, Function1 function12, String str3, boolean z, String str4, String str5, BringIntoViewRequesterImpl bringIntoViewRequesterImpl, Function0 function0, Function0 function02, Function0 function03, Composer composer, int i) {
        long jColor;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1277862539);
        int i2 = i | (gapComposer.changed(str) ? 4 : 2) | (gapComposer.changedInstance(function1) ? 32 : 16) | (gapComposer.changed(str2) ? 256 : 128) | (gapComposer.changedInstance(function12) ? 2048 : 1024) | (gapComposer.changed(str3) ? 16384 : 8192) | (gapComposer.changed(z) ? 131072 : 65536) | (gapComposer.changed(str4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (gapComposer.changed(str5) ? 8388608 : 4194304) | (gapComposer.changed(bringIntoViewRequesterImpl) ? 67108864 : 33554432) | (gapComposer.changedInstance(function0) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE);
        if (gapComposer.shouldExecute(i2 & 1, ((306783379 & i2) == 306783378 && (((gapComposer.changedInstance(function02) ? (char) 4 : (char) 2) | (gapComposer.changedInstance(function03) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            if (UiStyleKt.isGlassStyle(gapComposer)) {
                gapComposer.startReplaceGroup(334765480);
                gapComposer.end(false);
                jColor = ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.45f, Color.m483getColorSpaceimpl(-4294967296L));
            } else {
                gapComposer.startReplaceGroup(334767971);
                long j = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
                gapComposer.end(false);
                jColor = j;
            }
            CardKt.Card(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), GlassComponentsKt.m1480glassShapeixp7dh8(22.0f, 12.0f, gapComposer), CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer, 0L, gapComposer, 14), null, ImageKt.m38BorderStrokecXLIe8U(jColor, 1.0f), Expect_jvmKt.rememberComposableLambda(1523009091, new SongMenuKt$$ExternalSyntheticLambda33(function03, str, function1, bringIntoViewRequesterImpl, str2, function12, z, str4, str3, str5, function0, function02), gapComposer), gapComposer, 196614, 8);
            gapComposer = gapComposer;
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda14(str, function1, str2, function12, str3, z, str4, str5, bringIntoViewRequesterImpl, function0, function02, function03, i);
        }
    }

    public static final void ListenTogetherScreen(final NavHostController navHostController, boolean z, Composer composer, int i) {
        NavHostController navHostController2;
        String str;
        MutableState mutableState;
        MutableState mutableState2;
        Object playerMenuKt$ListenTogetherDialog$8$1;
        MutableState mutableState3;
        MutableState mutableState4;
        MutableState mutableState5;
        MutableState mutableState6;
        MutableState mutableState7;
        ListenTogetherManager listenTogetherManager;
        Context context;
        MutableState mutableState8;
        MutableState mutableState9;
        MutableState mutableState10;
        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1;
        boolean z2;
        GapComposer gapComposer;
        MutableState mutableState11;
        MutableState mutableState12;
        MutableState mutableState13;
        MutableState mutableState14;
        WindowInsets windowInsets;
        MutableState mutableState15;
        String str2;
        String str3;
        MutableState mutableState16;
        NeverEqualPolicy neverEqualPolicy;
        final CoroutineScope coroutineScope;
        ReadonlyStateFlow stateFlow;
        MutableState mutableStateCollectAsStateWithLifecycle;
        LazyListState lazyListState;
        PaddingValuesImpl paddingValuesImpl;
        Arrangement$SpacedAligned arrangement$SpacedAligned;
        GapComposer gapComposer2;
        SavedStateHandle savedStateHandle;
        navHostController.getClass();
        GapComposer gapComposer3 = (GapComposer) composer;
        gapComposer3.startRestartGroup(619949693);
        int i2 = (gapComposer3.changedInstance(navHostController) ? 4 : 2) | i;
        if (gapComposer3.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            Context context2 = (Context) gapComposer3.consume(AndroidCompositionLocals_androidKt.LocalContext);
            ListenTogetherManager listenTogetherManager2 = (ListenTogetherManager) gapComposer3.consume(MainActivityKt.LocalListenTogetherManager);
            WindowInsets windowInsets2 = (WindowInsets) gapComposer3.consume(MainActivityKt.LocalPlayerAwareWindowInsets);
            String strStringResource = MathKt.stringResource(R.string.joining_room, gapComposer3);
            if (listenTogetherManager2 == null) {
                gapComposer3.startReplaceGroup(562301040);
                NotConfiguredContent(0, gapComposer3);
                gapComposer3.end(false);
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer3.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new ListenTogetherScreenKt$$ExternalSyntheticLambda0(navHostController, z, i, (byte) 0);
                    return;
                }
                return;
            }
            gapComposer3.startReplaceGroup(562351973);
            gapComposer3.end(false);
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(listenTogetherManager2.connectionState, gapComposer3);
            MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle(listenTogetherManager2.roomState, gapComposer3);
            MutableState mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle(listenTogetherManager2.userId, gapComposer3);
            MutableState mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle(listenTogetherManager2.pendingJoinRequests, gapComposer3);
            MutableState mutableStateCollectAsStateWithLifecycle6 = FileSystemsKt.collectAsStateWithLifecycle(listenTogetherManager2.pendingSuggestions, gapComposer3);
            boolean z3 = z || ((Boolean) UtilsKt.rememberPreference(PreferenceKeysKt.ListenTogetherInTopBarKey, Boolean.TRUE, gapComposer3, 48).$state.getValue()).booleanValue();
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = UtilsKt.rememberPreference(PreferenceKeysKt.ListenTogetherUsernameKey, "", gapComposer3, 48);
            Object[] objArr = new Object[0];
            Object objRememberedValue = gapComposer3.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy2) {
                objRememberedValue = new LoginScreenKt$$ExternalSyntheticLambda4((byte) 4);
                gapComposer3.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState17 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue, gapComposer3, 48);
            Object[] objArr2 = new Object[0];
            boolean zChanged = gapComposer3.changed(dataStoreKt$rememberPreference$1$1RememberPreference);
            Object objRememberedValue2 = gapComposer3.rememberedValue();
            if (zChanged || objRememberedValue2 == neverEqualPolicy2) {
                objRememberedValue2 = new PlayerKt$$ExternalSyntheticLambda7(dataStoreKt$rememberPreference$1$1RememberPreference, (byte) 8);
                gapComposer3.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState18 = (MutableState) SaverKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, gapComposer3, 0);
            Object[] objArr3 = new Object[0];
            Object objRememberedValue3 = gapComposer3.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy2) {
                objRememberedValue3 = new LoginScreenKt$$ExternalSyntheticLambda4((byte) 5);
                gapComposer3.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState19 = (MutableState) SaverKt.rememberSaveable(objArr3, (Function0) objRememberedValue3, gapComposer3, 48);
            Object[] objArr4 = new Object[0];
            Object objRememberedValue4 = gapComposer3.rememberedValue();
            if (objRememberedValue4 == neverEqualPolicy2) {
                objRememberedValue4 = new LoginScreenKt$$ExternalSyntheticLambda4((byte) 6);
                gapComposer3.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState20 = (MutableState) SaverKt.rememberSaveable(objArr4, (Function0) objRememberedValue4, gapComposer3, 48);
            Object[] objArr5 = new Object[0];
            Object objRememberedValue5 = gapComposer3.rememberedValue();
            if (objRememberedValue5 == neverEqualPolicy2) {
                str = strStringResource;
                objRememberedValue5 = new LoginScreenKt$$ExternalSyntheticLambda4((byte) 1);
                gapComposer3.updateRememberedValue(objRememberedValue5);
            } else {
                str = strStringResource;
            }
            MutableState mutableState21 = (MutableState) SaverKt.rememberSaveable(objArr5, (Function0) objRememberedValue5, gapComposer3, 48);
            Object[] objArr6 = new Object[0];
            Object objRememberedValue6 = gapComposer3.rememberedValue();
            if (objRememberedValue6 == neverEqualPolicy2) {
                mutableState = mutableStateCollectAsStateWithLifecycle3;
                objRememberedValue6 = new LoginScreenKt$$ExternalSyntheticLambda4((byte) 2);
                gapComposer3.updateRememberedValue(objRememberedValue6);
            } else {
                mutableState = mutableStateCollectAsStateWithLifecycle3;
            }
            MutableState mutableState22 = (MutableState) SaverKt.rememberSaveable(objArr6, (Function0) objRememberedValue6, gapComposer3, 48);
            Object[] objArr7 = new Object[0];
            Object objRememberedValue7 = gapComposer3.rememberedValue();
            if (objRememberedValue7 == neverEqualPolicy2) {
                objRememberedValue7 = new LoginScreenKt$$ExternalSyntheticLambda4((byte) 3);
                gapComposer3.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState23 = (MutableState) SaverKt.rememberSaveable(objArr7, (Function0) objRememberedValue7, gapComposer3, 48);
            String strStringResource2 = MathKt.stringResource(R.string.waiting_for_approval, gapComposer3);
            String strStringResource3 = MathKt.stringResource(R.string.invalid_room_code, gapComposer3);
            String strStringResource4 = MathKt.stringResource(R.string.join_request_denied, gapComposer3);
            String str4 = (String) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue();
            boolean zChanged2 = gapComposer3.changed(mutableState18) | gapComposer3.changed(dataStoreKt$rememberPreference$1$1RememberPreference);
            Object objRememberedValue8 = gapComposer3.rememberedValue();
            if (zChanged2 || objRememberedValue8 == neverEqualPolicy2) {
                mutableState2 = mutableState23;
                objRememberedValue8 = new PlayerMenuKt$ListenTogetherDialog$7$1(mutableState18, dataStoreKt$rememberPreference$1$1RememberPreference, null, (byte) 1);
                gapComposer3.updateRememberedValue(objRememberedValue8);
            } else {
                mutableState2 = mutableState23;
            }
            Stack.LaunchedEffect(gapComposer3, str4, (Function2) objRememberedValue8);
            boolean zChangedInstance = gapComposer3.changedInstance(listenTogetherManager2) | gapComposer3.changed(mutableState21) | gapComposer3.changed(strStringResource4) | gapComposer3.changed(strStringResource3) | gapComposer3.changed(mutableState20) | gapComposer3.changed(mutableState19) | gapComposer3.changedInstance(context2);
            Object objRememberedValue9 = gapComposer3.rememberedValue();
            if (zChangedInstance || objRememberedValue9 == neverEqualPolicy2) {
                mutableState3 = mutableStateCollectAsStateWithLifecycle5;
                mutableState4 = mutableState20;
                mutableState5 = mutableStateCollectAsStateWithLifecycle4;
                mutableState6 = mutableState;
                mutableState7 = mutableState21;
                playerMenuKt$ListenTogetherDialog$8$1 = new PlayerMenuKt$ListenTogetherDialog$8$1(listenTogetherManager2, strStringResource4, strStringResource3, context2, mutableState7, mutableState4, mutableState19, null, (byte) 1);
                listenTogetherManager = listenTogetherManager2;
                context = context2;
                mutableState8 = mutableState19;
                gapComposer3.updateRememberedValue(playerMenuKt$ListenTogetherDialog$8$1);
            } else {
                mutableState8 = mutableState19;
                mutableState4 = mutableState20;
                playerMenuKt$ListenTogetherDialog$8$1 = objRememberedValue9;
                mutableState5 = mutableStateCollectAsStateWithLifecycle4;
                mutableState6 = mutableState;
                mutableState3 = mutableStateCollectAsStateWithLifecycle5;
                mutableState7 = mutableState21;
                listenTogetherManager = listenTogetherManager2;
                context = context2;
            }
            Stack.LaunchedEffect(gapComposer3, listenTogetherManager, (Function2) playerMenuKt$ListenTogetherDialog$8$1);
            final boolean zIsInRoom = listenTogetherManager.client.isInRoom();
            Listentogether.RoomState roomState = (Listentogether.RoomState) mutableState6.getValue();
            boolean zAreEqual = Intrinsics.areEqual(roomState != null ? roomState.getHostId() : null, (String) mutableState5.getValue());
            if (((String) mutableState22.getValue()) == null || ((String) mutableState2.getValue()) == null) {
                mutableState9 = mutableState18;
                mutableState10 = mutableState3;
                dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference;
                z2 = zAreEqual;
                gapComposer = gapComposer3;
                mutableState11 = mutableState8;
                mutableState12 = mutableState7;
                mutableState13 = mutableState4;
                mutableState14 = mutableStateCollectAsStateWithLifecycle2;
                windowInsets = windowInsets2;
                mutableState15 = mutableStateCollectAsStateWithLifecycle6;
                str2 = str;
                str3 = strStringResource2;
                mutableState16 = mutableState22;
                neverEqualPolicy = neverEqualPolicy2;
                gapComposer.startReplaceGroup(566595749);
                gapComposer.end(false);
            } else {
                gapComposer3.startReplaceGroup(565467535);
                String str5 = (String) mutableState2.getValue();
                String str6 = str5 != null ? str5 : "";
                MutableState mutableState24 = mutableState2;
                boolean zChanged3 = gapComposer3.changed(mutableState22) | gapComposer3.changedInstance(listenTogetherManager) | gapComposer3.changed(mutableState24);
                Object objRememberedValue10 = gapComposer3.rememberedValue();
                if (zChanged3 || objRememberedValue10 == neverEqualPolicy2) {
                    objRememberedValue10 = new PlayerMenuKt$$ExternalSyntheticLambda97(mutableState22, listenTogetherManager, mutableState24, (byte) 3);
                    gapComposer3.updateRememberedValue(objRememberedValue10);
                }
                Function0 function0 = (Function0) objRememberedValue10;
                boolean zChanged4 = gapComposer3.changed(mutableState22) | gapComposer3.changed(mutableState24) | gapComposer3.changedInstance(listenTogetherManager);
                Object objRememberedValue11 = gapComposer3.rememberedValue();
                if (zChanged4 || objRememberedValue11 == neverEqualPolicy2) {
                    objRememberedValue11 = new PlayerMenuKt$$ExternalSyntheticLambda97(mutableState22, mutableState24, listenTogetherManager, (byte) 4);
                    gapComposer3.updateRememberedValue(objRememberedValue11);
                }
                Function0 function02 = (Function0) objRememberedValue11;
                boolean zChanged5 = gapComposer3.changed(mutableState22) | gapComposer3.changedInstance(listenTogetherManager) | gapComposer3.changed(mutableState24);
                Object objRememberedValue12 = gapComposer3.rememberedValue();
                if (zChanged5 || objRememberedValue12 == neverEqualPolicy2) {
                    objRememberedValue12 = new PlayerMenuKt$$ExternalSyntheticLambda97(mutableState22, listenTogetherManager, mutableState24, (byte) 5);
                    gapComposer3.updateRememberedValue(objRememberedValue12);
                }
                Function0 function03 = (Function0) objRememberedValue12;
                boolean zChanged6 = gapComposer3.changed(mutableState22) | gapComposer3.changed(mutableState24);
                Object objRememberedValue13 = gapComposer3.rememberedValue();
                if (zChanged6 || objRememberedValue13 == neverEqualPolicy2) {
                    mutableState10 = mutableState3;
                    objRememberedValue13 = new TooltipKt$$ExternalSyntheticLambda2(mutableState22, mutableState24, (byte) 6);
                    gapComposer3.updateRememberedValue(objRememberedValue13);
                } else {
                    mutableState10 = mutableState3;
                }
                Function0 function04 = (Function0) objRememberedValue13;
                dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference;
                mutableState2 = mutableState24;
                mutableState12 = mutableState7;
                mutableState13 = mutableState4;
                mutableState15 = mutableStateCollectAsStateWithLifecycle6;
                str2 = str;
                str3 = strStringResource2;
                mutableState9 = mutableState18;
                z2 = zAreEqual;
                mutableState16 = mutableState22;
                windowInsets = windowInsets2;
                neverEqualPolicy = neverEqualPolicy2;
                mutableState11 = mutableState8;
                mutableState14 = mutableStateCollectAsStateWithLifecycle2;
                UserActionDialog(str6, function0, function02, function03, function04, gapComposer3, 0);
                gapComposer = gapComposer3;
                gapComposer.end(false);
            }
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer);
            Object objRememberedValue14 = gapComposer.rememberedValue();
            if (objRememberedValue14 == neverEqualPolicy) {
                objRememberedValue14 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue14);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue14;
            Object objRememberedValue15 = gapComposer.rememberedValue();
            if (objRememberedValue15 == neverEqualPolicy) {
                objRememberedValue15 = new BringIntoViewRequesterImpl();
                gapComposer.updateRememberedValue(objRememberedValue15);
            }
            final BringIntoViewRequesterImpl bringIntoViewRequesterImpl = (BringIntoViewRequesterImpl) objRememberedValue15;
            MutableState mutableStateCurrentBackStackEntryAsState = IntMath.currentBackStackEntryAsState(navHostController, gapComposer);
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) mutableStateCurrentBackStackEntryAsState.getValue();
            if (navBackStackEntry == null || (savedStateHandle = navBackStackEntry.getSavedStateHandle()) == null) {
                coroutineScope = coroutineScope2;
                stateFlow = null;
            } else {
                coroutineScope = coroutineScope2;
                stateFlow = savedStateHandle.getStateFlow(Boolean.FALSE, "scrollToTop");
            }
            if (stateFlow == null) {
                gapComposer.startReplaceGroup(566928967);
                gapComposer.end(false);
                mutableStateCollectAsStateWithLifecycle = null;
            } else {
                gapComposer.startReplaceGroup(-1228637958);
                mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(stateFlow, gapComposer);
                gapComposer.end(false);
            }
            Boolean bool = mutableStateCollectAsStateWithLifecycle != null ? (Boolean) mutableStateCollectAsStateWithLifecycle.getValue() : null;
            boolean zChanged7 = gapComposer.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer.changed(lazyListStateRememberLazyListState) | gapComposer.changed(mutableStateCurrentBackStackEntryAsState);
            Object objRememberedValue16 = gapComposer.rememberedValue();
            if (zChanged7 || objRememberedValue16 == neverEqualPolicy) {
                lazyListState = lazyListStateRememberLazyListState;
                objRememberedValue16 = new HomeScreenKt$HomeScreen$3$1(mutableStateCollectAsStateWithLifecycle, lazyListState, mutableStateCurrentBackStackEntryAsState, null, (byte) 1);
                gapComposer.updateRememberedValue(objRememberedValue16);
            } else {
                lazyListState = lazyListStateRememberLazyListState;
            }
            Stack.LaunchedEffect(gapComposer, bool, (Function2) objRememberedValue16);
            Modifier modifierWindowInsetsPadding = OffsetKt.windowInsetsPadding(ImageKt.m39backgroundbw27NRU(SizeKt.FillWholeMaxSize, ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.background, ColorKt.RectangleShape), OffsetKt.imeLambda);
            float fMo125calculateTopPaddingD9Ej5fM = OffsetKt.asPaddingValues(windowInsets, gapComposer).mo125calculateTopPaddingD9Ej5fM() + 16.0f + CropImageView.DEFAULT_ASPECT_RATIO;
            float fMo122calculateBottomPaddingD9Ej5fM = OffsetKt.asPaddingValues(windowInsets, gapComposer).mo122calculateBottomPaddingD9Ej5fM() + 16.0f + CropImageView.DEFAULT_ASPECT_RATIO;
            SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
            PaddingValuesImpl paddingValuesImpl2 = new PaddingValuesImpl(16.0f, fMo125calculateTopPaddingD9Ej5fM, 16.0f, fMo122calculateBottomPaddingD9Ej5fM + 64.0f + CropImageView.DEFAULT_ASPECT_RATIO);
            Arrangement$SpacedAligned arrangement$SpacedAligned2 = new Arrangement$SpacedAligned(16.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
            final MutableState mutableState25 = mutableState16;
            final MutableState mutableState26 = mutableState2;
            final MutableState mutableState27 = mutableState10;
            final MutableState mutableState28 = mutableState15;
            boolean zChanged8 = gapComposer.changed(zIsInRoom) | gapComposer.changed(mutableState14) | gapComposer.changedInstance(listenTogetherManager) | gapComposer.changed(mutableState6) | gapComposer.changed(z2) | gapComposer.changedInstance(context) | gapComposer.changed(mutableState5) | gapComposer.changed(mutableState25) | gapComposer.changed(mutableState26) | gapComposer.changed(mutableState27) | gapComposer.changed(mutableState28);
            final MutableState mutableState29 = mutableState9;
            boolean zChanged9 = zChanged8 | gapComposer.changed(mutableState29) | gapComposer.changed(mutableState17) | gapComposer.changed(dataStoreKt$rememberPreference$1$1);
            final MutableState mutableState30 = mutableState13;
            boolean zChanged10 = zChanged9 | gapComposer.changed(mutableState30) | gapComposer.changed(mutableState12);
            final String str7 = str3;
            boolean zChanged11 = zChanged10 | gapComposer.changed(str7) | gapComposer.changedInstance(bringIntoViewRequesterImpl);
            final MutableState mutableState31 = mutableState11;
            boolean zChanged12 = zChanged11 | gapComposer.changed(mutableState31);
            final String str8 = str2;
            boolean zChanged13 = zChanged12 | gapComposer.changed(str8) | gapComposer.changedInstance(coroutineScope) | gapComposer.changedInstance(navHostController);
            Object objRememberedValue17 = gapComposer.rememberedValue();
            if (zChanged13 || objRememberedValue17 == neverEqualPolicy) {
                final MutableState mutableState32 = mutableState6;
                GapComposer gapComposer4 = gapComposer;
                paddingValuesImpl = paddingValuesImpl2;
                final MutableState mutableState33 = mutableState5;
                final MutableState mutableState34 = mutableState14;
                arrangement$SpacedAligned = arrangement$SpacedAligned2;
                final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$12 = dataStoreKt$rememberPreference$1$1;
                final MutableState mutableState35 = mutableState12;
                final Context context3 = context;
                final boolean z4 = z2;
                final ListenTogetherManager listenTogetherManager3 = listenTogetherManager;
                objRememberedValue17 = new Function1() { // from class: com.metrolist.music.ui.screens.ListenTogetherScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String str9;
                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
                        lazyListIntervalContent.getClass();
                        byte b = 2;
                        boolean z5 = zIsInRoom;
                        byte b2 = 3;
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -231871086, new MiniPlayerKt$$ExternalSyntheticLambda17(b, z5)), 3);
                        final ListenTogetherManager listenTogetherManager4 = listenTogetherManager3;
                        State state = mutableState34;
                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 2068779145, new PlayerMenuKt$$ExternalSyntheticLambda71(listenTogetherManager4, state, (byte) 1)), 3);
                        if (((ConnectionState) state.getValue()) == ConnectionState.CONNECTED && !z5) {
                            LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumScreenKt.f311lambda$1721377875, 3);
                        }
                        final Context context4 = context3;
                        if (z5) {
                            Listentogether.RoomState roomState2 = (Listentogether.RoomState) mutableState32.getValue();
                            if (roomState2 != null) {
                                boolean z6 = z4;
                                LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 835544181, new PlayerMenuKt$$ExternalSyntheticLambda72(roomState2, z6, context4)), 3);
                                List<Listentogether.UserInfo> usersList = roomState2.getUsersList();
                                usersList.getClass();
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : usersList) {
                                    if (((Listentogether.UserInfo) obj2).getIsConnected()) {
                                        arrayList.add(obj2);
                                    }
                                }
                                String str10 = (String) mutableState33.getValue();
                                if (str10 == null) {
                                    str10 = "";
                                }
                                LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 1697577964, new SongMenuKt$$ExternalSyntheticLambda32(arrayList, z6, str10, mutableState25, mutableState26, (byte) 3)), 3);
                                if (z6) {
                                    State state2 = mutableState27;
                                    if (!((List) state2.getValue()).isEmpty()) {
                                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 1955099920, new PlayerMenuKt$$ExternalSyntheticLambda71(listenTogetherManager4, state2, b)), 3);
                                    }
                                }
                                if (z6) {
                                    State state3 = mutableState28;
                                    if (!((List) state3.getValue()).isEmpty()) {
                                        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -446148153, new PlayerMenuKt$$ExternalSyntheticLambda71(listenTogetherManager4, state3, b2)), 3);
                                    }
                                }
                                LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 860783021, new ListItemKt$$ExternalSyntheticLambda17((byte) 13, (Object) listenTogetherManager4)), 3);
                            }
                            str9 = null;
                        } else {
                            final MutableState mutableState36 = mutableState29;
                            final MutableState mutableState37 = mutableState17;
                            final String str11 = str7;
                            final BringIntoViewRequesterImpl bringIntoViewRequesterImpl2 = bringIntoViewRequesterImpl;
                            final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$13 = dataStoreKt$rememberPreference$1$12;
                            final MutableState mutableState38 = mutableState31;
                            final MutableState mutableState39 = mutableState30;
                            final MutableState mutableState40 = mutableState35;
                            final String str12 = str8;
                            final CoroutineScope coroutineScope3 = coroutineScope;
                            ComposableLambdaImpl composableLambdaImpl = new ComposableLambdaImpl(true, -1509753043, new Function3() { // from class: com.metrolist.music.ui.screens.ListenTogetherScreenKt$$ExternalSyntheticLambda22
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                    Composer composer2 = (Composer) obj4;
                                    int iIntValue = ((Integer) obj5).intValue();
                                    ((LazyItemScopeImpl) obj3).getClass();
                                    GapComposer gapComposer5 = (GapComposer) composer2;
                                    if (gapComposer5.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        MutableState mutableState41 = mutableState36;
                                        String str13 = (String) mutableState41.getValue();
                                        boolean zChanged14 = gapComposer5.changed(mutableState41);
                                        Object objRememberedValue18 = gapComposer5.rememberedValue();
                                        Object obj6 = Composer.Companion.Empty;
                                        if (zChanged14 || objRememberedValue18 == obj6) {
                                            objRememberedValue18 = new TooltipKt$$ExternalSyntheticLambda5(mutableState41, (byte) 25);
                                            gapComposer5.updateRememberedValue(objRememberedValue18);
                                        }
                                        Function1 function1 = (Function1) objRememberedValue18;
                                        MutableState mutableState42 = mutableState37;
                                        String str14 = (String) mutableState42.getValue();
                                        boolean zChanged15 = gapComposer5.changed(mutableState42);
                                        Object objRememberedValue19 = gapComposer5.rememberedValue();
                                        if (zChanged15 || objRememberedValue19 == obj6) {
                                            objRememberedValue19 = new TooltipKt$$ExternalSyntheticLambda5(mutableState42, (byte) 26);
                                            gapComposer5.updateRememberedValue(objRememberedValue19);
                                        }
                                        Function1 function12 = (Function1) objRememberedValue19;
                                        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$14 = dataStoreKt$rememberPreference$1$13;
                                        String str15 = (String) dataStoreKt$rememberPreference$1$14.$state.getValue();
                                        MutableState mutableState43 = mutableState39;
                                        boolean zBooleanValue = ((Boolean) mutableState43.getValue()).booleanValue();
                                        MutableState mutableState44 = mutableState40;
                                        String str16 = (String) mutableState44.getValue();
                                        boolean zChanged16 = gapComposer5.changed(mutableState41) | gapComposer5.changed(dataStoreKt$rememberPreference$1$14);
                                        Context context5 = context4;
                                        boolean zChangedInstance2 = zChanged16 | gapComposer5.changedInstance(context5);
                                        MutableState mutableState45 = mutableState38;
                                        boolean zChanged17 = zChangedInstance2 | gapComposer5.changed(mutableState45) | gapComposer5.changed(mutableState43) | gapComposer5.changed(mutableState44);
                                        ListenTogetherManager listenTogetherManager5 = listenTogetherManager4;
                                        boolean zChangedInstance3 = zChanged17 | gapComposer5.changedInstance(listenTogetherManager5);
                                        Object objRememberedValue20 = gapComposer5.rememberedValue();
                                        if (zChangedInstance3 || objRememberedValue20 == obj6) {
                                            Object playerMenuKt$$ExternalSyntheticLambda105 = new PlayerMenuKt$$ExternalSyntheticLambda105(context5, listenTogetherManager5, mutableState41, dataStoreKt$rememberPreference$1$14, mutableState45, mutableState43, mutableState44, (byte) 1);
                                            gapComposer5.updateRememberedValue(playerMenuKt$$ExternalSyntheticLambda105);
                                            objRememberedValue20 = playerMenuKt$$ExternalSyntheticLambda105;
                                        }
                                        Function0 function05 = (Function0) objRememberedValue20;
                                        boolean zChanged18 = gapComposer5.changed(mutableState41) | gapComposer5.changed(dataStoreKt$rememberPreference$1$14) | gapComposer5.changedInstance(context5);
                                        String str17 = str12;
                                        boolean zChanged19 = zChanged18 | gapComposer5.changed(str17) | gapComposer5.changed(mutableState42) | gapComposer5.changed(mutableState43) | gapComposer5.changed(mutableState45) | gapComposer5.changed(mutableState44) | gapComposer5.changedInstance(listenTogetherManager5);
                                        Object objRememberedValue21 = gapComposer5.rememberedValue();
                                        if (zChanged19 || objRememberedValue21 == obj6) {
                                            Object playerMenuKt$$ExternalSyntheticLambda106 = new PlayerMenuKt$$ExternalSyntheticLambda106(context5, str17, listenTogetherManager5, mutableState41, dataStoreKt$rememberPreference$1$14, mutableState42, mutableState43, mutableState45, mutableState44, (byte) 1);
                                            gapComposer5.updateRememberedValue(playerMenuKt$$ExternalSyntheticLambda106);
                                            objRememberedValue21 = playerMenuKt$$ExternalSyntheticLambda106;
                                        }
                                        Function0 function06 = (Function0) objRememberedValue21;
                                        Object obj7 = coroutineScope3;
                                        boolean zChangedInstance4 = gapComposer5.changedInstance(obj7);
                                        BringIntoViewRequesterImpl bringIntoViewRequesterImpl3 = bringIntoViewRequesterImpl2;
                                        boolean zChangedInstance5 = zChangedInstance4 | gapComposer5.changedInstance(bringIntoViewRequesterImpl3);
                                        Object objRememberedValue22 = gapComposer5.rememberedValue();
                                        if (zChangedInstance5 || objRememberedValue22 == obj6) {
                                            objRememberedValue22 = new QueueKt$$ExternalSyntheticLambda16(obj7, bringIntoViewRequesterImpl3, (byte) 7);
                                            gapComposer5.updateRememberedValue(objRememberedValue22);
                                        }
                                        ListenTogetherScreenKt.JoinCreateRoomSection(str13, function1, str14, function12, str15, zBooleanValue, str16, str11, bringIntoViewRequesterImpl3, function05, function06, (Function0) objRememberedValue22, gapComposer5, 0);
                                    } else {
                                        gapComposer5.skipToGroupEnd();
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            str9 = null;
                            LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, composableLambdaImpl, 3);
                        }
                        LazyListIntervalContent.item$default(lazyListIntervalContent, str9, str9, new ComposableLambdaImpl(true, 2078549706, new HomeScreenKt$$ExternalSyntheticLambda43(navHostController, b2)), 3);
                        return Unit.INSTANCE;
                    }
                };
                navHostController2 = navHostController;
                gapComposer2 = gapComposer4;
                gapComposer2.updateRememberedValue(objRememberedValue17);
            } else {
                navHostController2 = navHostController;
                gapComposer2 = gapComposer;
                paddingValuesImpl = paddingValuesImpl2;
                arrangement$SpacedAligned = arrangement$SpacedAligned2;
            }
            GapComposer gapComposer5 = gapComposer2;
            IntMath.LazyColumn(modifierWindowInsetsPadding, lazyListState, paddingValuesImpl, arrangement$SpacedAligned, null, null, false, null, (Function1) objRememberedValue17, gapComposer5, 24576, 488);
            gapComposer3 = gapComposer5;
            if (z3) {
                gapComposer3.startReplaceGroup(574945847);
                MenuKt.m1493TopAppBarGHTll3U(AlbumScreenKt.f298lambda$1066968564, null, Expect_jvmKt.rememberComposableLambda(-728681014, new LoginScreenKt$$ExternalSyntheticLambda3(navHostController2, (byte) 5), gapComposer3), null, CropImageView.DEFAULT_ASPECT_RATIO, null, null, null, gapComposer3, 390, 250);
                gapComposer3.end(false);
            } else {
                gapComposer3.startReplaceGroup(575420581);
                gapComposer3.end(false);
            }
        } else {
            navHostController2 = navHostController;
            gapComposer3.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer3.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            recomposeScopeImplEndRestartGroup2.block = new ListenTogetherScreenKt$$ExternalSyntheticLambda0(navHostController2, z, i, (byte) 1);
        }
    }

    public static final void NotConfiguredContent(int i, Composer composer) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(2076503833);
        if (gapComposer.shouldExecute(i & 1, i != 0)) {
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, fillElement);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(companion, 24.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, gapComposer, 48);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM135padding3ABfNKs);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            Painter painterPainterResource = IntMath.painterResource(R.drawable.group, 0, gapComposer);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            IconKt.m290Iconww6aTOc(painterPainterResource, (String) null, SizeKt.m151size3ABfNKs(companion, 64.0f), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary, gapComposer, 440, 0);
            TextKt.m352TextNvy7gAk(Format$$ExternalSyntheticOutline0.m$1(companion, 16.0f, gapComposer, R.string.listen_together, gapComposer), null, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary, 0L, null, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.headlineMedium, gapComposer, 1572864, 0, 131002);
            TextKt.m352TextNvy7gAk(Format$$ExternalSyntheticOutline0.m$1(companion, 8.0f, gapComposer, R.string.listen_together_not_configured, gapComposer), null, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, 0L, null, null, null, 0L, new TextAlign(3), 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.bodyLarge, gapComposer, 0, 0, 130042);
            gapComposer = gapComposer;
            gapComposer.end(true);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new HomeScreenKt$$ExternalSyntheticLambda97(i);
        }
    }

    public static final void PendingJoinRequestsSection(List list, Function1 function1, Function1 function12, Composer composer, int i) {
        long jColor;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-569413607);
        int i2 = (gapComposer.changed(list) ? 4 : 2) | i | (gapComposer.changedInstance(function1) ? 32 : 16) | (gapComposer.changedInstance(function12) ? 256 : 128);
        byte b = 0;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            if (UiStyleKt.isGlassStyle(gapComposer)) {
                gapComposer.startReplaceGroup(-1745620308);
                gapComposer.end(false);
                jColor = ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.45f, Color.m483getColorSpaceimpl(-4294967296L));
            } else {
                gapComposer.startReplaceGroup(-1745617817);
                jColor = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
                gapComposer.end(false);
            }
            CardKt.Card(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), GlassComponentsKt.m1480glassShapeixp7dh8(22.0f, 12.0f, gapComposer), CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer, 0L, gapComposer, 14), null, ImageKt.m38BorderStrokecXLIe8U(jColor, 1.0f), Expect_jvmKt.rememberComposableLambda(-267823257, new ListenTogetherScreenKt$$ExternalSyntheticLambda53(list, function1, function12, b), gapComposer), gapComposer, 196614, 8);
            gapComposer = gapComposer;
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ListenTogetherScreenKt$$ExternalSyntheticLambda54(list, function1, function12, i, (byte) 0);
        }
    }

    public static final void PendingSuggestionsSection(List list, Function1 function1, Function1 function12, Composer composer, int i) {
        long jColor;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-227816886);
        int i2 = (gapComposer.changed(list) ? 4 : 2) | i | (gapComposer.changedInstance(function1) ? 32 : 16) | (gapComposer.changedInstance(function12) ? 256 : 128);
        byte b = 1;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            if (UiStyleKt.isGlassStyle(gapComposer)) {
                gapComposer.startReplaceGroup(111314365);
                gapComposer.end(false);
                jColor = ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.45f, Color.m483getColorSpaceimpl(-4294967296L));
            } else {
                gapComposer.startReplaceGroup(111316856);
                jColor = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
                gapComposer.end(false);
            }
            CardKt.Card(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), GlassComponentsKt.m1480glassShapeixp7dh8(22.0f, 12.0f, gapComposer), CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer, 0L, gapComposer, 14), null, ImageKt.m38BorderStrokecXLIe8U(jColor, 1.0f), Expect_jvmKt.rememberComposableLambda(890290492, new ListenTogetherScreenKt$$ExternalSyntheticLambda53(list, function1, function12, b), gapComposer), gapComposer, 196614, 8);
            gapComposer = gapComposer;
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ListenTogetherScreenKt$$ExternalSyntheticLambda54(list, function1, function12, i, (byte) 1);
        }
    }

    public static final void RoomStatusCard(String str, boolean z, Context context, Composer composer, int i) {
        long jColor;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1989468862);
        int i2 = (gapComposer.changed(str) ? 4 : 2) | i | (gapComposer.changed(z) ? 32 : 16) | (gapComposer.changedInstance(context) ? 256 : 128);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            if (UiStyleKt.isGlassStyle(gapComposer)) {
                gapComposer.startReplaceGroup(619137425);
                gapComposer.end(false);
                jColor = ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.45f, Color.m483getColorSpaceimpl(-4294967296L));
            } else {
                gapComposer.startReplaceGroup(619139916);
                jColor = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
                gapComposer.end(false);
            }
            CardKt.Card(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), GlassComponentsKt.m1480glassShapeixp7dh8(22.0f, 12.0f, gapComposer), CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer, 0L, gapComposer, 14), null, ImageKt.m38BorderStrokecXLIe8U(jColor, 1.0f), Expect_jvmKt.rememberComposableLambda(-1389393268, new LoginScreenKt$$ExternalSyntheticLambda17((Object) str, z, (Object) context, (byte) 5), gapComposer), gapComposer, 196614, 8);
            gapComposer = gapComposer;
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new StringValuesKt$$ExternalSyntheticLambda1(str, z, context, i, (byte) 9);
        }
    }

    public static final void SettingsLinkCard(Function0 function0, Composer composer, int i) {
        long jColor;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-522446912);
        int i2 = (gapComposer.changedInstance(function0) ? 4 : 2) | i;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 3) != 2)) {
            if (UiStyleKt.isGlassStyle(gapComposer)) {
                gapComposer.startReplaceGroup(439697523);
                gapComposer.end(false);
                jColor = ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.45f, Color.m483getColorSpaceimpl(-4294967296L));
            } else {
                gapComposer.startReplaceGroup(439700014);
                jColor = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
                gapComposer.end(false);
            }
            CardKt.Card(ImageKt.m46clickableoSLSa3U$default(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), false, null, function0, 15), GlassComponentsKt.m1480glassShapeixp7dh8(22.0f, 16.0f, gapComposer), CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer, 0L, gapComposer, 14), null, ImageKt.m38BorderStrokecXLIe8U(jColor, 1.0f), AlbumScreenKt.lambda$547112114, gapComposer, 196608, 8);
            gapComposer = gapComposer;
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda39(function0, i, (byte) 10);
        }
    }

    public static final void UserActionDialog(String str, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1751973145);
        byte b = 4;
        int i2 = i | (gapComposer.changed(str) ? 4 : 2) | (gapComposer.changedInstance(function0) ? 32 : 16) | (gapComposer.changedInstance(function02) ? 256 : 128) | (gapComposer.changedInstance(function03) ? 2048 : 1024) | (gapComposer.changedInstance(function04) ? 16384 : 8192);
        byte b2 = 1;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 9363) != 9362)) {
            DialogKt.DefaultDialog(function04, null, AlbumScreenKt.lambda$904204061, Expect_jvmKt.rememberComposableLambda(1076618142, new MainActivity$$ExternalSyntheticLambda6(str, (byte) 19), gapComposer), Expect_jvmKt.rememberComposableLambda(2013784007, new PlayerMenuKt$$ExternalSyntheticLambda49(function04, b), gapComposer), null, Expect_jvmKt.rememberComposableLambda(-325597007, new DialogKt$$ExternalSyntheticLambda4(function0, function02, function03, b2), gapComposer), gapComposer, ((i2 >> 12) & 14) | 1600896, 34);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new PlayerKt$$ExternalSyntheticLambda92(str, function0, function02, function03, function04, i, (byte) 8);
        }
    }

    public static final void UserAvatar(final Listentogether.UserInfo userInfo, final boolean z, final boolean z2, final Function0 function0, Composer composer, final int i) {
        boolean z3;
        long j;
        long j2;
        Modifier.Companion companion;
        long j3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1635743032);
        int i2 = i | (gapComposer.changed(userInfo) ? 4 : 2) | (gapComposer.changed(z) ? 32 : 16) | (gapComposer.changed(z2) ? 256 : 128) | (gapComposer.changedInstance(function0) ? 2048 : 1024);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier modifierM46clickableoSLSa3U$default = ImageKt.m46clickableoSLSa3U$default(SizeKt.m155width3ABfNKs(companion2, 72.0f), z2, null, function0, 14);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, gapComposer, 48);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM46clickableoSLSa3U$default);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z4 = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z4) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, companion2);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(companion2, 56.0f);
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
            if (userInfo.getIsHost()) {
                gapComposer.startReplaceGroup(-1454865309);
                j = CardKt.getColorScheme(gapComposer).primary;
                z3 = false;
                gapComposer.end(false);
            } else {
                z3 = false;
                if (z) {
                    gapComposer.startReplaceGroup(-1454862907);
                    j = CardKt.getColorScheme(gapComposer).secondary;
                    gapComposer.end(false);
                } else {
                    gapComposer.startReplaceGroup(-1454860726);
                    j = CardKt.getColorScheme(gapComposer).surfaceVariant;
                    gapComposer.end(false);
                }
            }
            boolean z5 = z3;
            SurfaceKt.m337SurfaceT9BRK9s(modifierM151size3ABfNKs, roundedCornerShape, j, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(1120739009, new StringsKt__StringsKt$$ExternalSyntheticLambda1((Object) userInfo, z, (byte) 7), gapComposer), gapComposer, 12582918, 120);
            if (userInfo.getIsHost() || z) {
                gapComposer.startReplaceGroup(2144858705);
                Modifier modifierM151size3ABfNKs2 = SizeKt.m151size3ABfNKs(OffsetKt.m133offsetVpY3zN4(BoxScopeInstance.INSTANCE.align(companion2, Alignment.Companion.BottomEnd), 4.0f, 4.0f), 20.0f);
                if (userInfo.getIsHost()) {
                    gapComposer.startReplaceGroup(-1454821341);
                    j2 = CardKt.getColorScheme(gapComposer).primary;
                } else {
                    gapComposer.startReplaceGroup(-1454820091);
                    j2 = CardKt.getColorScheme(gapComposer).secondary;
                }
                gapComposer.end(z5);
                companion = companion2;
                SurfaceKt.m337SurfaceT9BRK9s(modifierM151size3ABfNKs2, roundedCornerShape, j2, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(784662086, new PlayerMenuKt$$ExternalSyntheticLambda100(userInfo, (byte) 1), gapComposer), gapComposer, 12582912, 120);
                gapComposer.end(z5);
            } else {
                gapComposer.startReplaceGroup(2145924454);
                gapComposer.end(z5);
                companion = companion2;
            }
            gapComposer.end(true);
            OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion, 8.0f));
            String username = userInfo.getUsername();
            username.getClass();
            TextStyle textStyle = CardKt.getTypography(gapComposer).labelMedium;
            FontWeight fontWeight = z ? FontWeight.Bold : FontWeight.Medium;
            if (userInfo.getIsHost()) {
                gapComposer.startReplaceGroup(-1286134391);
                j3 = CardKt.getColorScheme(gapComposer).primary;
            } else {
                gapComposer.startReplaceGroup(-1286133141);
                j3 = CardKt.getColorScheme(gapComposer).onSurface;
            }
            gapComposer.end(z5);
            TextKt.m352TextNvy7gAk(username, null, j3, 0L, null, fontWeight, null, 0L, new TextAlign(3), 0L, 2, false, 1, 0, textStyle, gapComposer, 0, 24960, 109498);
            gapComposer = gapComposer;
            if (userInfo.getIsHost()) {
                gapComposer.startReplaceGroup(-1215241626);
                String strStringResource = MathKt.stringResource(R.string.host_label, gapComposer);
                TextStyle textStyle2 = CardKt.getTypography(gapComposer).labelSmall;
                long j4 = CardKt.getColorScheme(gapComposer).primary;
                TextKt.m352TextNvy7gAk(strStringResource, null, ColorKt.Color(Color.m485getRedimpl(j4), Color.m484getGreenimpl(j4), Color.m482getBlueimpl(j4), 0.8f, Color.m483getColorSpaceimpl(j4)), 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle2, gapComposer, 0, 0, 131066);
                gapComposer = gapComposer;
                gapComposer.end(z5);
            } else if (z) {
                gapComposer.startReplaceGroup(-1214976731);
                String strStringResource2 = MathKt.stringResource(R.string.you_label, gapComposer);
                TextStyle textStyle3 = CardKt.getTypography(gapComposer).labelSmall;
                long j5 = CardKt.getColorScheme(gapComposer).secondary;
                TextKt.m352TextNvy7gAk(strStringResource2, null, ColorKt.Color(Color.m485getRedimpl(j5), Color.m484getGreenimpl(j5), Color.m482getBlueimpl(j5), 0.8f, Color.m483getColorSpaceimpl(j5)), 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle3, gapComposer, 0, 0, 131066);
                gapComposer = gapComposer;
                gapComposer.end(z5);
            } else {
                gapComposer.startReplaceGroup(-1214756352);
                gapComposer.end(z5);
            }
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(z, z2, function0, i) { // from class: com.metrolist.music.ui.screens.ListenTogetherScreenKt$$ExternalSyntheticLambda79
                public final /* synthetic */ boolean f$1;
                public final /* synthetic */ boolean f$2;
                public final /* synthetic */ Function0 f$3;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                    ListenTogetherScreenKt.UserAvatar(this.f$0, this.f$1, this.f$2, this.f$3, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
