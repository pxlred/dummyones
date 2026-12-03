package com.metrolist.music.ui.screens.equalizer;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda6;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt$$ExternalSyntheticLambda0;
import androidx.compose.material3.ListItemColors;
import androidx.compose.material3.ListItemKt;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.ScrimKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.emoji2.text.EmojiProcessor;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.navigation.NavHostController;
import coil3.compose.AsyncImagePainter;
import coil3.util.FileSystemsKt;
import coil3.util.LifecyclesKt;
import coil3.util.UtilsKt;
import com.google.common.math.IntMath;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda2;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda21;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.eq.data.FilterType;
import com.metrolist.music.eq.data.ParametricEQBand;
import com.metrolist.music.eq.data.SavedEQProfile;
import com.metrolist.music.ui.component.GlassComponentsKt;
import com.metrolist.music.ui.menu.QueueMenuKt$$ExternalSyntheticLambda12;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda26;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda45;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda7;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda84;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda39;
import com.metrolist.music.ui.screens.ComposableSingletons$LoginScreenKt$$ExternalSyntheticLambda1;
import com.metrolist.music.ui.screens.StatsScreenKt$$ExternalSyntheticLambda37;
import com.metrolist.music.utils.DataStoreKt$get$1;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticLambda1;
import kotlinx.coroutines.AwaitKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class EqScreenKt {
    public static final ComposableLambdaImpl lambda$39252988 = new ComposableLambdaImpl(false, 39252988, new ComposableSingletons$LoginScreenKt$$ExternalSyntheticLambda1(27));

    /* renamed from: lambda$-1686998123, reason: not valid java name */
    public static final ComposableLambdaImpl f353lambda$1686998123 = new ComposableLambdaImpl(false, -1686998123, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(10));
    public static final ComposableLambdaImpl lambda$1480777075 = new ComposableLambdaImpl(false, 1480777075, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda5(1));
    public static final ComposableLambdaImpl lambda$410835660 = new ComposableLambdaImpl(false, 410835660, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(11));
    public static final ComposableLambdaImpl lambda$1932578738 = new ComposableLambdaImpl(false, 1932578738, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(2));

    /* renamed from: lambda$-1687735534, reason: not valid java name */
    public static final ComposableLambdaImpl f354lambda$1687735534 = new ComposableLambdaImpl(false, -1687735534, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(3));
    public static final ComposableLambdaImpl lambda$1219249419 = new ComposableLambdaImpl(false, 1219249419, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(4));

    /* renamed from: lambda$-551780734, reason: not valid java name */
    public static final ComposableLambdaImpl f359lambda$551780734 = new ComposableLambdaImpl(false, -551780734, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(5));

    /* renamed from: lambda$-2059267745, reason: not valid java name */
    public static final ComposableLambdaImpl f356lambda$2059267745 = new ComposableLambdaImpl(false, -2059267745, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(6));

    /* renamed from: lambda$-1903345877, reason: not valid java name */
    public static final ComposableLambdaImpl f355lambda$1903345877 = new ComposableLambdaImpl(false, -1903345877, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(7));
    public static final ComposableLambdaImpl lambda$1100582600 = new ComposableLambdaImpl(false, 1100582600, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(0));

    /* renamed from: lambda$-783560626, reason: not valid java name */
    public static final ComposableLambdaImpl f360lambda$783560626 = new ComposableLambdaImpl(false, -783560626, new ComposableSingletons$LoginScreenKt$$ExternalSyntheticLambda1(28));
    public static final ComposableLambdaImpl lambda$293440587 = new ComposableLambdaImpl(false, 293440587, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(8));

    /* renamed from: lambda$-2131017022, reason: not valid java name */
    public static final ComposableLambdaImpl f357lambda$2131017022 = new ComposableLambdaImpl(false, -2131017022, new ComposableSingletons$LoginScreenKt$$ExternalSyntheticLambda1(29));

    /* renamed from: lambda$-1150062208, reason: not valid java name */
    public static final ComposableLambdaImpl f352lambda$1150062208 = new ComposableLambdaImpl(false, -1150062208, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda5(0));

    /* renamed from: lambda$-372200997, reason: not valid java name */
    public static final ComposableLambdaImpl f358lambda$372200997 = new ComposableLambdaImpl(false, -372200997, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(9));

    public static final void EQProfileItem(final SavedEQProfile savedEQProfile, boolean z, Function0 function0, Function0 function02, Composer composer, int i) {
        GapComposer gapComposer;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(485719308);
        int i2 = i | (gapComposer2.changedInstance(savedEQProfile) ? 4 : 2) | (gapComposer2.changed(z) ? 32 : 16) | (gapComposer2.changedInstance(function0) ? 256 : 128) | (gapComposer2.changedInstance(function02) ? 2048 : 1024);
        final byte b = 0;
        byte b2 = 1;
        if (gapComposer2.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            ListItemColors listItemColorsGlassListItemColors = GlassComponentsKt.glassListItemColors(gapComposer2);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            ListItemKt.ListItem(OffsetKt.m137paddingVpY3zN4$default(ImageKt.m46clickableoSLSa3U$default(companion, false, null, function0, 15), 8.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2), false, Expect_jvmKt.rememberComposableLambda(-953258516, new PlayerKt$$ExternalSyntheticLambda45(b2, function0, z), gapComposer2), Expect_jvmKt.rememberComposableLambda(1407502381, new QueueKt$$ExternalSyntheticLambda39(mutableState, (byte) 5), gapComposer2), Expect_jvmKt.rememberComposableLambda(1834056879, new Function2() { // from class: com.metrolist.music.ui.screens.equalizer.EqScreenKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b;
                    Unit unit = Unit.INSTANCE;
                    SavedEQProfile savedEQProfile2 = savedEQProfile;
                    switch (b3) {
                        case 0:
                            List list = savedEQProfile2.bands;
                            Composer composer2 = (Composer) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            GapComposer gapComposer3 = (GapComposer) composer2;
                            if (!gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                gapComposer3.skipToGroupEnd();
                                break;
                            } else {
                                TextKt.m352TextNvy7gAk(MathKt.pluralStringResource(R.plurals.band_count, list.size(), new Object[]{Integer.valueOf(list.size())}, gapComposer3), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer3, 0, 0, 262142);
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
                                TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.delete_profile_confirmation, new Object[]{savedEQProfile2.name}, gapComposer4), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer4, 0, 0, 262142);
                                break;
                            }
                    }
                    return unit;
                }
            }, gapComposer2), null, null, listItemColorsGlassListItemColors, null, null, Expect_jvmKt.rememberComposableLambda(2061090754, new StringsKt__StringsKt$$ExternalSyntheticLambda1((Object) savedEQProfile, z, (byte) 8), gapComposer2), gapComposer2, 200064, 1746);
            gapComposer = gapComposer2;
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                gapComposer.startReplaceGroup(320558053);
                Modifier modifierM1479glassOverlay6a0pyJM = GlassComponentsKt.m1479glassOverlay6a0pyJM(companion, GlassComponentsKt.m1480glassShapeixp7dh8(32.0f, 16.0f, gapComposer), gapComposer);
                RoundedCornerShape roundedCornerShapeM1480glassShapeixp7dh8 = GlassComponentsKt.m1480glassShapeixp7dh8(32.0f, 16.0f, gapComposer);
                Object objRememberedValue2 = gapComposer.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = new PlayerKt$$ExternalSyntheticLambda7(mutableState, (byte) 16);
                    gapComposer.updateRememberedValue(objRememberedValue2);
                }
                final byte b3 = 1;
                CardKt.m251AlertDialogOix01E0((Function0) objRememberedValue2, Expect_jvmKt.rememberComposableLambda(1960856671, new EqScreenKt$$ExternalSyntheticLambda35(function02, mutableState, (byte) 0), gapComposer), modifierM1479glassOverlay6a0pyJM, Expect_jvmKt.rememberComposableLambda(-1353155811, new QueueKt$$ExternalSyntheticLambda39(mutableState, (byte) 6), gapComposer), null, f358lambda$372200997, Expect_jvmKt.rememberComposableLambda(-2029207238, new Function2() { // from class: com.metrolist.music.ui.screens.equalizer.EqScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b32 = b3;
                        Unit unit = Unit.INSTANCE;
                        SavedEQProfile savedEQProfile2 = savedEQProfile;
                        switch (b32) {
                            case 0:
                                List list = savedEQProfile2.bands;
                                Composer composer2 = (Composer) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                GapComposer gapComposer3 = (GapComposer) composer2;
                                if (!gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    gapComposer3.skipToGroupEnd();
                                    break;
                                } else {
                                    TextKt.m352TextNvy7gAk(MathKt.pluralStringResource(R.plurals.band_count, list.size(), new Object[]{Integer.valueOf(list.size())}, gapComposer3), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer3, 0, 0, 262142);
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
                                    TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.delete_profile_confirmation, new Object[]{savedEQProfile2.name}, gapComposer4), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer4, 0, 0, 262142);
                                    break;
                                }
                        }
                        return unit;
                    }
                }, gapComposer), roundedCornerShapeM1480glassShapeixp7dh8, 0L, 0L, 0L, 0L, null, gapComposer, 102435894, 384, 11792);
                gapComposer = gapComposer;
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(321625910);
                gapComposer.end(false);
            }
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new PlayerKt$$ExternalSyntheticLambda84(savedEQProfile, z, function0, function02, i, (byte) 8);
        }
    }

    public static final void EqFrequencyResponseGraph(final List list, final double d, Modifier modifier, Composer composer, final int i) {
        final Modifier modifier2;
        long j;
        long j2;
        int i2;
        double dLog10;
        long j3;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1512398518);
        int i3 = i | (gapComposer.changed(list) ? 4 : 2) | (gapComposer.changed(d) ? 32 : 16) | 384;
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
            final TextMeasurer textMeasurerRememberTextMeasurer = TextRangeKt.rememberTextMeasurer(gapComposer);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            long j4 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surfaceContainer;
            long j5 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.outlineVariant;
            final long jColor = ColorKt.Color(Color.m485getRedimpl(j5), Color.m484getGreenimpl(j5), Color.m482getBlueimpl(j5), 0.4f, Color.m483getColorSpaceimpl(j5));
            long j6 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant;
            long jColor2 = ColorKt.Color(Color.m485getRedimpl(j6), Color.m484getGreenimpl(j6), Color.m482getBlueimpl(j6), 0.7f, Color.m483getColorSpaceimpl(j6));
            final long j7 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary;
            long j8 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary;
            final long jColor3 = ColorKt.Color(Color.m485getRedimpl(j8), Color.m484getGreenimpl(j8), Color.m482getBlueimpl(j8), 0.15f, Color.m483getColorSpaceimpl(j8));
            long j9 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary;
            long jColor4 = ColorKt.Color(Color.m485getRedimpl(j9), Color.m484getGreenimpl(j9), Color.m482getBlueimpl(j9), 0.5f, Color.m483getColorSpaceimpl(j9));
            final TextStyle textStyle = new TextStyle(jColor2, IntMath.getSp(10), null, null, null, 0L, 0, 0L, null, null, 16777212);
            boolean z = ((i3 & 112) == 32) | ((i3 & 14) == 4);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.Empty) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((ParametricEQBand) obj).enabled) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                int size = arrayList.size();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = arrayList2;
                    if (i4 < size) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        ParametricEQBand parametricEQBand = (ParametricEQBand) obj2;
                        double d9 = parametricEQBand.frequency;
                        ArrayList arrayList4 = arrayList;
                        double d10 = parametricEQBand.gain;
                        double d11 = parametricEQBand.q;
                        FilterType filterType = parametricEQBand.filterType;
                        double d12 = (6.283185307179586d * d9) / 48000.0d;
                        double dSin = Math.sin(d12);
                        double dCos = Math.cos(d12);
                        int iOrdinal = filterType.ordinal();
                        if (iOrdinal == 0) {
                            j3 = j4;
                            double dPow = Math.pow(10.0d, d10 / 40.0d);
                            double d13 = dSin / (d11 * 2.0d);
                            double d14 = d13 * dPow;
                            d2 = d14 + 1.0d;
                            d3 = dCos * (-2.0d);
                            d4 = 1.0d - d14;
                            double d15 = d13 / dPow;
                            d5 = d15 + 1.0d;
                            d6 = 1.0d - d15;
                            d7 = d3;
                        } else if (iOrdinal == 1) {
                            j3 = j4;
                            double dSqrt = Math.sqrt(Math.pow(10.0d, d10 / 20.0d));
                            double d16 = dSqrt + 1.0d;
                            double d17 = dSqrt - 1.0d;
                            double dSqrt2 = Math.sqrt(dSqrt) * 2.0d * Math.sqrt((((1.0d / dSqrt) + dSqrt) * 0.0d) + 2.0d) * (dSin / 2.0d);
                            double d18 = d17 * dCos;
                            double d19 = d16 - d18;
                            double d20 = (d19 + dSqrt2) * dSqrt;
                            double d21 = dCos * d16;
                            double d22 = 2.0d * dSqrt * (d17 - d21);
                            double d23 = d16 + d18;
                            d3 = (d17 + d21) * (-2.0d);
                            d6 = d23 - dSqrt2;
                            d4 = dSqrt * (d19 - dSqrt2);
                            d7 = d22;
                            d5 = d23 + dSqrt2;
                            d2 = d20;
                        } else if (iOrdinal != 2) {
                            if (iOrdinal == 3) {
                                d8 = dSin / (d11 * 2.0d);
                                d7 = 1.0d - dCos;
                                d2 = d7 / 2.0d;
                            } else {
                                if (iOrdinal != 4) {
                                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                                    return;
                                }
                                d8 = dSin / (d11 * 2.0d);
                                double d24 = dCos + 1.0d;
                                d2 = d24 / 2.0d;
                                d7 = -d24;
                            }
                            d5 = d8 + 1.0d;
                            d3 = dCos * (-2.0d);
                            d6 = 1.0d - d8;
                            j3 = j4;
                            d4 = d2;
                        } else {
                            j3 = j4;
                            double dSqrt3 = Math.sqrt(Math.pow(10.0d, d10 / 20.0d));
                            double d25 = dSqrt3 + 1.0d;
                            double d26 = dSqrt3 - 1.0d;
                            double dSqrt4 = Math.sqrt(dSqrt3) * 2.0d * Math.sqrt((((1.0d / dSqrt3) + dSqrt3) * 0.0d) + 2.0d) * (dSin / 2.0d);
                            double d27 = d26 * dCos;
                            double d28 = d25 + d27;
                            double d29 = dCos * d25;
                            double d30 = (-2.0d) * dSqrt3 * (d26 + d29);
                            double d31 = d25 - d27;
                            d3 = (d26 - d29) * 2.0d;
                            d6 = d31 - dSqrt4;
                            d5 = d31 + dSqrt4;
                            d2 = (d28 + dSqrt4) * dSqrt3;
                            d4 = dSqrt3 * (d28 - dSqrt4);
                            d7 = d30;
                        }
                        arrayList3.add(new BiquadCoeffs(d2 / d5, d7 / d5, d4 / d5, d3 / d5, d6 / d5));
                        arrayList2 = arrayList3;
                        arrayList = arrayList4;
                        j4 = j3;
                    } else {
                        ArrayList arrayList5 = arrayList3;
                        j = j4;
                        double dLog102 = Math.log10(20.0d);
                        double dLog103 = Math.log10(20000.0d);
                        ArrayList arrayList6 = new ArrayList();
                        double d32 = 0.0d;
                        double d33 = 0.0d;
                        int i5 = 0;
                        while (i5 < 200) {
                            double d34 = dLog102;
                            long j10 = jColor4;
                            double dPow2 = Math.pow(10.0d, (((dLog103 - dLog102) * i5) / 199.0d) + d34);
                            int size2 = arrayList5.size();
                            double d35 = 0.0d;
                            int i6 = 0;
                            while (i6 < size2) {
                                Object obj3 = arrayList5.get(i6);
                                i6++;
                                BiquadCoeffs biquadCoeffs = (BiquadCoeffs) obj3;
                                double d36 = (dPow2 * 6.283185307179586d) / 48000.0d;
                                double dCos2 = Math.cos(d36);
                                double d37 = d36 * 2.0d;
                                double dCos3 = Math.cos(d37);
                                double dSin2 = Math.sin(d36);
                                double dSin3 = Math.sin(d37);
                                ArrayList arrayList7 = arrayList5;
                                double d38 = dPow2;
                                double d39 = biquadCoeffs.b0;
                                double d40 = biquadCoeffs.b1;
                                double d41 = (d40 * dCos2) + d39;
                                double d42 = biquadCoeffs.b2;
                                double d43 = (d42 * dCos3) + d41;
                                double d44 = (d42 * dSin3) + (d40 * dSin2);
                                double d45 = biquadCoeffs.a1;
                                double d46 = (dCos2 * d45) + 1.0d;
                                double d47 = biquadCoeffs.a2;
                                double d48 = (dCos3 * d47) + d46;
                                double d49 = (d47 * dSin3) + (dSin2 * d45);
                                double d50 = (d44 * d44) + (d43 * d43);
                                double d51 = (d49 * d49) + (d48 * d48);
                                if (d51 > 0.0d) {
                                    i2 = size2;
                                    dLog10 = Math.log10(Math.max(d50 / d51, 1.0E-10d)) * 10.0d;
                                } else {
                                    i2 = size2;
                                    dLog10 = 0.0d;
                                }
                                d35 += dLog10;
                                arrayList5 = arrayList7;
                                size2 = i2;
                                dPow2 = d38;
                            }
                            ArrayList arrayList8 = arrayList5;
                            arrayList6.add(new Pair(Double.valueOf(dPow2), Double.valueOf(d35)));
                            if (d35 < d32) {
                                d32 = d35;
                            }
                            if (d35 > d33) {
                                d33 = d35;
                            }
                            i5++;
                            arrayList5 = arrayList8;
                            jColor4 = j10;
                            dLog102 = d34;
                        }
                        j2 = jColor4;
                        double dMax = Math.max(Math.ceil((Math.max(Math.abs(d32), Math.abs(d33)) + 1.0d) / 2.5d) * 2.5d, 2.5d);
                        objRememberedValue = new GraphData(arrayList6, dMax, -dMax, dMax * 2.0d);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                }
            } else {
                j2 = jColor4;
                j = j4;
            }
            final GraphData graphData = (GraphData) objRememberedValue;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            final long j11 = j2;
            SurfaceKt.m337SurfaceT9BRK9s(OffsetKt.m136paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), 16.0f, 8.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f), j, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(1683559099, new Function2() { // from class: com.metrolist.music.ui.screens.equalizer.EqFrequencyResponseGraphKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    Composer composer2 = (Composer) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    GapComposer gapComposer2 = (GapComposer) composer2;
                    if (gapComposer2.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), 200.0f), 4.0f);
                        final GraphData graphData2 = graphData;
                        boolean zChangedInstance = gapComposer2.changedInstance(graphData2);
                        final long j12 = j11;
                        boolean zChanged = zChangedInstance | gapComposer2.changed(j12);
                        final long j13 = jColor;
                        boolean zChanged2 = zChanged | gapComposer2.changed(j13);
                        final TextMeasurer textMeasurer = textMeasurerRememberTextMeasurer;
                        boolean zChanged3 = zChanged2 | gapComposer2.changed(textMeasurer);
                        final TextStyle textStyle2 = textStyle;
                        boolean zChanged4 = zChanged3 | gapComposer2.changed(textStyle2);
                        final long j14 = jColor3;
                        boolean zChanged5 = zChanged4 | gapComposer2.changed(j14);
                        final long j15 = j7;
                        boolean zChanged6 = gapComposer2.changed(j15) | zChanged5;
                        Object objRememberedValue2 = gapComposer2.rememberedValue();
                        if (zChanged6 || objRememberedValue2 == Composer.Companion.Empty) {
                            objRememberedValue2 = new Function1() { // from class: com.metrolist.music.ui.screens.equalizer.EqFrequencyResponseGraphKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) throws Throwable {
                                    EmojiProcessor emojiProcessor;
                                    long j16;
                                    EmojiProcessor emojiProcessor2;
                                    long j17;
                                    TextMeasurer textMeasurer2;
                                    TextStyle textStyle3;
                                    long j18;
                                    float f;
                                    float f2;
                                    long j19;
                                    String strValueOf;
                                    long j20 = j14;
                                    long j21 = j15;
                                    DrawScope drawScope = (DrawScope) obj6;
                                    drawScope.getClass();
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() >> 32)) - 8.0f;
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() & 4294967295L)) - 24.0f;
                                    float f3 = fIntBitsToFloat - 40.0f;
                                    float f4 = fIntBitsToFloat2 - 8.0f;
                                    GraphData graphData3 = graphData2;
                                    double d52 = graphData3.dbTop;
                                    ArrayList arrayList9 = graphData3.points;
                                    double d53 = graphData3.dbBottom;
                                    double d54 = graphData3.dbRange;
                                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() >> 32));
                                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() & 4294967295L));
                                    EmojiProcessor drawContext = drawScope.getDrawContext();
                                    long jM831getSizeNHjbRc = drawContext.m831getSizeNHjbRc();
                                    drawContext.getCanvas().save();
                                    try {
                                        ((DrawResult) drawContext.mSpanFactory).m401clipRectN_I0leg(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, fIntBitsToFloat3, fIntBitsToFloat4, 1);
                                    } catch (Throwable th) {
                                        th = th;
                                        emojiProcessor = drawContext;
                                        j16 = jM831getSizeNHjbRc;
                                    }
                                    while (true) {
                                        emojiProcessor2 = drawContext;
                                        j17 = jM831getSizeNHjbRc;
                                        long j22 = j13;
                                        textMeasurer2 = textMeasurer;
                                        textStyle3 = textStyle2;
                                        j18 = j22;
                                        if (d53 > d52) {
                                            break;
                                        }
                                        float f5 = 8.0f + ((float) (f4 * ((d52 - d53) / d54)));
                                        try {
                                            boolean z2 = Math.abs(d53) < 0.01d;
                                            long j23 = j21;
                                            if (z2) {
                                                f = f3;
                                                f2 = f4;
                                                j19 = j12;
                                            } else {
                                                f = f3;
                                                f2 = f4;
                                                j19 = j18;
                                            }
                                            long jFloatToRawIntBits = (Float.floatToRawIntBits(40.0f) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L);
                                            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L);
                                            double d55 = d52;
                                            ArrayList arrayList10 = arrayList9;
                                            drawScope.mo535drawLineNGM6Ib0(j19, jFloatToRawIntBits, jFloatToRawIntBits2, z2 ? 1.5f : 0.5f, (496 & 16) != 0 ? 0 : 0, 3);
                                            if (d53 == 0.0d) {
                                                strValueOf = "0";
                                            } else {
                                                long j24 = (long) d53;
                                                strValueOf = d53 == ((double) j24) ? String.valueOf(j24) : String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d53)}, 1));
                                            }
                                            TextLayoutResult textLayoutResultM737measurewNUYSr0$default = TextMeasurer.m737measurewNUYSr0$default(textMeasurer2, strValueOf, textStyle3, 0L, 1020);
                                            long j25 = textLayoutResultM737measurewNUYSr0$default.size;
                                            TextRangeKt.m748drawTextd8rzKo$default(drawScope, textLayoutResultM737measurewNUYSr0$default, 0L, (Float.floatToRawIntBits(f5 - (((int) (j25 & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits((40.0f - ((int) (j25 >> 32))) - 4.0f) << 32), 250);
                                            d53 += 2.5d;
                                            d52 = d55;
                                            arrayList9 = arrayList10;
                                            f3 = f;
                                            f4 = f2;
                                            drawContext = emojiProcessor2;
                                            jM831getSizeNHjbRc = j17;
                                            j21 = j23;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            emojiProcessor = emojiProcessor2;
                                            j16 = j17;
                                        }
                                        th = th2;
                                        emojiProcessor = emojiProcessor2;
                                        j16 = j17;
                                        IntIntPair$$ExternalSyntheticOutline0.m(emojiProcessor, j16);
                                        throw th;
                                    }
                                    long j26 = j21;
                                    float f6 = f3;
                                    float f7 = f4;
                                    double d56 = d52;
                                    ArrayList arrayList11 = arrayList9;
                                    int i7 = 1;
                                    List listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new Double[]{Double.valueOf(100.0d), Double.valueOf(1000.0d), Double.valueOf(10000.0d)});
                                    List listListOf2 = CollectionsKt__IterablesKt.listOf((Object[]) new String[]{"100", "1k", "10k"});
                                    int size3 = listListOf.size();
                                    int i8 = 0;
                                    while (i8 < size3) {
                                        float fEqFrequencyResponseGraph$lambda$1$0$0$freqToX = EqScreenKt.EqFrequencyResponseGraph$lambda$1$0$0$freqToX(f6, ((Number) listListOf.get(i8)).doubleValue());
                                        long j27 = j18;
                                        drawScope.mo535drawLineNGM6Ib0(j27, (Float.floatToRawIntBits(fEqFrequencyResponseGraph$lambda$1$0$0$freqToX) << 32) | (Float.floatToRawIntBits(8.0f) & 4294967295L), (Float.floatToRawIntBits(fEqFrequencyResponseGraph$lambda$1$0$0$freqToX) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), 0.5f, (496 & 16) != 0 ? 0 : 0, 3);
                                        j18 = j27;
                                        TextRangeKt.m748drawTextd8rzKo$default(drawScope, TextMeasurer.m737measurewNUYSr0$default(textMeasurer2, (String) listListOf2.get(i8), textStyle3, 0L, 1020), 0L, (Float.floatToRawIntBits(fIntBitsToFloat2 + 4.0f) & 4294967295L) | (Float.floatToRawIntBits(fEqFrequencyResponseGraph$lambda$1$0$0$freqToX - (((int) (r10.size >> 32)) / 2.0f)) << 32), 250);
                                        i8++;
                                        i7 = 1;
                                    }
                                    int i9 = i7;
                                    if (arrayList11.isEmpty()) {
                                        emojiProcessor = emojiProcessor2;
                                        j16 = j17;
                                    } else {
                                        AndroidPath androidPathPath = AndroidPath_androidKt.Path();
                                        AndroidPath androidPathPath2 = AndroidPath_androidKt.Path();
                                        float fEqFrequencyResponseGraph$lambda$1$0$0$freqToX2 = EqScreenKt.EqFrequencyResponseGraph$lambda$1$0$0$freqToX(f6, ((Number) ((Pair) CollectionsKt.first((List) arrayList11)).first).doubleValue());
                                        double d57 = f7;
                                        float fDoubleValue = 8.0f + ((float) (((d56 - ((Number) ((Pair) CollectionsKt.first((List) arrayList11)).second).doubleValue()) / d54) * d57));
                                        androidPathPath.moveTo(fEqFrequencyResponseGraph$lambda$1$0$0$freqToX2, fDoubleValue);
                                        androidPathPath2.moveTo(fEqFrequencyResponseGraph$lambda$1$0$0$freqToX2, fIntBitsToFloat2);
                                        androidPathPath2.lineTo(fEqFrequencyResponseGraph$lambda$1$0$0$freqToX2, fDoubleValue);
                                        int size4 = arrayList11.size();
                                        for (int i10 = i9; i10 < size4; i10++) {
                                            Pair pair = (Pair) arrayList11.get(i10);
                                            double dDoubleValue = ((Number) pair.first).doubleValue();
                                            double dDoubleValue2 = ((Number) pair.second).doubleValue();
                                            float fEqFrequencyResponseGraph$lambda$1$0$0$freqToX3 = EqScreenKt.EqFrequencyResponseGraph$lambda$1$0$0$freqToX(f6, dDoubleValue);
                                            float f8 = 8.0f + ((float) (((d56 - dDoubleValue2) / d54) * d57));
                                            androidPathPath.lineTo(fEqFrequencyResponseGraph$lambda$1$0$0$freqToX3, f8);
                                            androidPathPath2.lineTo(fEqFrequencyResponseGraph$lambda$1$0$0$freqToX3, f8);
                                        }
                                        androidPathPath2.lineTo(EqScreenKt.EqFrequencyResponseGraph$lambda$1$0$0$freqToX(f6, ((Number) ((Pair) CollectionsKt.last(arrayList11)).first).doubleValue()), fIntBitsToFloat2);
                                        androidPathPath2.internalPath.close();
                                        emojiProcessor = emojiProcessor2;
                                        j16 = j17;
                                        try {
                                            DrawScope.m548drawPathLG529CI$default(drawScope, androidPathPath2, j20, CropImageView.DEFAULT_ASPECT_RATIO, null, 60);
                                            DrawScope.m548drawPathLG529CI$default(drawScope, androidPathPath, j26, CropImageView.DEFAULT_ASPECT_RATIO, new Stroke(drawScope.mo81toPx0680j_4(2.0f), CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 30), 52);
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    }
                                    IntIntPair$$ExternalSyntheticOutline0.m(emojiProcessor, j16);
                                    return Unit.INSTANCE;
                                }
                            };
                            gapComposer2.updateRememberedValue(objRememberedValue2);
                        }
                        ImageKt.Canvas(6, gapComposer2, modifierM135padding3ABfNKs, (Function1) objRememberedValue2);
                    } else {
                        gapComposer2.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            }, gapComposer), gapComposer, 12607488, 104);
            modifier2 = companion;
        } else {
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(list, d, modifier2, i) { // from class: com.metrolist.music.ui.screens.equalizer.EqFrequencyResponseGraphKt$$ExternalSyntheticLambda1
                public final /* synthetic */ List f$0;
                public final /* synthetic */ double f$1;
                public final /* synthetic */ Modifier f$2;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                    EqScreenKt.EqFrequencyResponseGraph(this.f$0, this.f$1, this.f$2, (Composer) obj4, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final float EqFrequencyResponseGraph$lambda$1$0$0$freqToX(float f, double d) {
        double dLog10 = Math.log10(20.0d);
        return 40.0f + ((float) (((Math.log10(d) - dLog10) / (Math.log10(20000.0d) - dLog10)) * f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public static final void EqScreen(EQViewModel eQViewModel, Composer composer, int i) {
        EQViewModel eQViewModel2;
        GapComposer gapComposer;
        final EQViewModel eQViewModel3;
        Object next;
        MutableState mutableState;
        Function1 function1;
        byte b;
        Modifier.Companion companion;
        Object obj;
        EQViewModel eQViewModel4;
        MutableState mutableState2;
        GapComposer gapComposer2;
        ?? r0;
        GapComposer gapComposer3;
        GapComposer gapComposer4 = (GapComposer) composer;
        gapComposer4.startRestartGroup(-1140094138);
        int i2 = i | 2;
        final byte b2 = 0;
        if (gapComposer4.shouldExecute(i2 & 1, (i2 & 3) != 2)) {
            gapComposer4.startDefaults();
            if ((i & 1) == 0 || gapComposer4.getDefaultsInvalid()) {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer4.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
                if (viewModelStoreOwner == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                eQViewModel3 = (EQViewModel) UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(EQViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer4), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer4);
            } else {
                gapComposer4.skipToGroupEnd();
                eQViewModel3 = eQViewModel;
            }
            gapComposer4.endDefaults();
            NavHostController navHostController = (NavHostController) gapComposer4.consume(MainActivityKt.LocalNavController);
            MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(eQViewModel3.state, gapComposer4);
            Object obj2 = (Context) gapComposer4.consume(AndroidCompositionLocals_androidKt.LocalContext);
            Object objRememberedValue = gapComposer4.rememberedValue();
            Object obj3 = Composer.Companion.Empty;
            if (objRememberedValue == obj3) {
                objRememberedValue = Stack.mutableStateOf$default(null);
                gapComposer4.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue;
            Object objRememberedValue2 = gapComposer4.rememberedValue();
            if (objRememberedValue2 == obj3) {
                objRememberedValue2 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer4.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue2;
            FragmentManager.FragmentIntentSenderContract fragmentIntentSenderContract = new FragmentManager.FragmentIntentSenderContract((byte) 2);
            boolean zChangedInstance = gapComposer4.changedInstance(obj2) | gapComposer4.changedInstance(eQViewModel3);
            Object objRememberedValue3 = gapComposer4.rememberedValue();
            byte b3 = 20;
            if (zChangedInstance || objRememberedValue3 == obj3) {
                objRememberedValue3 = new MainActivity$$ExternalSyntheticLambda21(obj2, eQViewModel3, mutableState3, b3);
                gapComposer4.updateRememberedValue(objRememberedValue3);
            }
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = LifecyclesKt.rememberLauncherForActivityResult(fragmentIntentSenderContract, (Function1) objRememberedValue3, gapComposer4, 0);
            Iterator it = ((EQState) mutableStateCollectAsStateWithLifecycle.getValue()).profiles.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((SavedEQProfile) next).id, ((EQState) mutableStateCollectAsStateWithLifecycle.getValue()).activeProfileId)) {
                        break;
                    }
                }
            }
            SavedEQProfile savedEQProfile = (SavedEQProfile) next;
            List list = ((EQState) mutableStateCollectAsStateWithLifecycle.getValue()).profiles;
            String str = ((EQState) mutableStateCollectAsStateWithLifecycle.getValue()).activeProfileId;
            boolean zChangedInstance2 = gapComposer4.changedInstance(eQViewModel3);
            Object objRememberedValue4 = gapComposer4.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == obj3) {
                objRememberedValue4 = new Function1() { // from class: com.metrolist.music.ui.screens.equalizer.EqScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        byte b4 = b2;
                        Unit unit = Unit.INSTANCE;
                        EQViewModel eQViewModel5 = eQViewModel3;
                        String str2 = (String) obj4;
                        switch (b4) {
                            case 0:
                                AwaitKt.launch$default(ViewModelKt.getViewModelScope(eQViewModel5), null, null, new AsyncImagePainter.AnonymousClass1(str2, eQViewModel5, null, (byte) 24), 3);
                                break;
                            default:
                                str2.getClass();
                                AwaitKt.launch$default(ViewModelKt.getViewModelScope(eQViewModel5), null, null, new DataStoreKt$get$1(eQViewModel5, str2, (Continuation) null, (byte) 9), 3);
                                break;
                        }
                        return unit;
                    }
                };
                gapComposer4.updateRememberedValue(objRememberedValue4);
            }
            Function1 function12 = (Function1) objRememberedValue4;
            boolean zChangedInstance3 = gapComposer4.changedInstance(navHostController);
            Object objRememberedValue5 = gapComposer4.rememberedValue();
            if (zChangedInstance3 || objRememberedValue5 == obj3) {
                objRememberedValue5 = new MainActivity$$ExternalSyntheticLambda2(navHostController, (byte) 22);
                gapComposer4.updateRememberedValue(objRememberedValue5);
            }
            Function0 function0 = (Function0) objRememberedValue5;
            boolean zBooleanValue = ((Boolean) mutableState4.getValue()).booleanValue();
            Object objRememberedValue6 = gapComposer4.rememberedValue();
            if (objRememberedValue6 == obj3) {
                mutableState = mutableStateCollectAsStateWithLifecycle;
                objRememberedValue6 = new PlayerKt$$ExternalSyntheticLambda7(mutableState4, (byte) 19);
                gapComposer4.updateRememberedValue(objRememberedValue6);
            } else {
                mutableState = mutableStateCollectAsStateWithLifecycle;
            }
            Function0 function02 = (Function0) objRememberedValue6;
            Object objRememberedValue7 = gapComposer4.rememberedValue();
            if (objRememberedValue7 == obj3) {
                function1 = function12;
                objRememberedValue7 = new PlayerKt$$ExternalSyntheticLambda7(mutableState4, (byte) 20);
                gapComposer4.updateRememberedValue(objRememberedValue7);
            } else {
                function1 = function12;
            }
            Function0 function03 = (Function0) objRememberedValue7;
            boolean zChangedInstance4 = gapComposer4.changedInstance(navHostController);
            Object objRememberedValue8 = gapComposer4.rememberedValue();
            if (zChangedInstance4 || objRememberedValue8 == obj3) {
                objRememberedValue8 = new StatsScreenKt$$ExternalSyntheticLambda37(navHostController, mutableState4, (byte) 2);
                gapComposer4.updateRememberedValue(objRememberedValue8);
            }
            Function0 function04 = (Function0) objRememberedValue8;
            boolean zChangedInstance5 = gapComposer4.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
            Object objRememberedValue9 = gapComposer4.rememberedValue();
            if (zChangedInstance5 || objRememberedValue9 == obj3) {
                b = 0;
                objRememberedValue9 = new EqScreenKt$$ExternalSyntheticLambda11(managedActivityResultLauncherRememberLauncherForActivityResult, mutableState4, b);
                gapComposer4.updateRememberedValue(objRememberedValue9);
            } else {
                b = 0;
            }
            Function0 function05 = (Function0) objRememberedValue9;
            boolean zChangedInstance6 = gapComposer4.changedInstance(eQViewModel3);
            Object objRememberedValue10 = gapComposer4.rememberedValue();
            if (zChangedInstance6 || objRememberedValue10 == obj3) {
                final byte b4 = 1;
                objRememberedValue10 = new Function1() { // from class: com.metrolist.music.ui.screens.equalizer.EqScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        byte b42 = b4;
                        Unit unit = Unit.INSTANCE;
                        EQViewModel eQViewModel5 = eQViewModel3;
                        String str2 = (String) obj4;
                        switch (b42) {
                            case 0:
                                AwaitKt.launch$default(ViewModelKt.getViewModelScope(eQViewModel5), null, null, new AsyncImagePainter.AnonymousClass1(str2, eQViewModel5, null, (byte) 24), 3);
                                break;
                            default:
                                str2.getClass();
                                AwaitKt.launch$default(ViewModelKt.getViewModelScope(eQViewModel5), null, null, new DataStoreKt$get$1(eQViewModel5, str2, (Continuation) null, (byte) 9), 3);
                                break;
                        }
                        return unit;
                    }
                };
                gapComposer4.updateRememberedValue(objRememberedValue10);
            }
            SavedEQProfile.Companion companion2 = SavedEQProfile.INSTANCE;
            byte b5 = b;
            EQViewModel eQViewModel5 = eQViewModel3;
            EqScreenContent(list, str, savedEQProfile, function1, function0, zBooleanValue, function02, function03, function04, function05, (Function1) objRememberedValue10, gapComposer4, 14156288);
            String str2 = (String) mutableState3.getValue();
            Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
            if (str2 != null) {
                gapComposer4.startReplaceGroup(59991028);
                Modifier modifierM1479glassOverlay6a0pyJM = GlassComponentsKt.m1479glassOverlay6a0pyJM(companion3, GlassComponentsKt.m1480glassShapeixp7dh8(32.0f, 16.0f, gapComposer4), gapComposer4);
                RoundedCornerShape roundedCornerShapeM1480glassShapeixp7dh8 = GlassComponentsKt.m1480glassShapeixp7dh8(32.0f, 16.0f, gapComposer4);
                Object objRememberedValue11 = gapComposer4.rememberedValue();
                if (objRememberedValue11 == obj3) {
                    objRememberedValue11 = new PlayerKt$$ExternalSyntheticLambda7(mutableState3, (byte) 14);
                    gapComposer4.updateRememberedValue(objRememberedValue11);
                }
                eQViewModel4 = eQViewModel5;
                mutableState2 = mutableState;
                companion = companion3;
                obj = obj3;
                boolean z = b5;
                CardKt.m251AlertDialogOix01E0((Function0) objRememberedValue11, Expect_jvmKt.rememberComposableLambda(498272281, new QueueKt$$ExternalSyntheticLambda39(mutableState3, (byte) 3), gapComposer4), modifierM1479glassOverlay6a0pyJM, null, null, f353lambda$1686998123, Expect_jvmKt.rememberComposableLambda(-85832076, new QueueKt$$ExternalSyntheticLambda39(mutableState3, (byte) 4), gapComposer4), roundedCornerShapeM1480glassShapeixp7dh8, 0L, 0L, 0L, 0L, null, gapComposer4, 102432822, 384, 11800);
                GapComposer gapComposer5 = gapComposer4;
                gapComposer5.end(z);
                r0 = z;
                gapComposer2 = gapComposer5;
            } else {
                companion = companion3;
                obj = obj3;
                eQViewModel4 = eQViewModel5;
                boolean z2 = b5;
                mutableState2 = mutableState;
                gapComposer4.startReplaceGroup(60681212);
                gapComposer4.end(z2);
                r0 = z2;
                gapComposer2 = gapComposer4;
            }
            if (((EQState) mutableState2.getValue()).error != null) {
                gapComposer2.startReplaceGroup(60783357);
                Modifier modifierM1479glassOverlay6a0pyJM2 = GlassComponentsKt.m1479glassOverlay6a0pyJM(companion, GlassComponentsKt.m1480glassShapeixp7dh8(32.0f, 16.0f, gapComposer2), gapComposer2);
                RoundedCornerShape roundedCornerShapeM1480glassShapeixp7dh82 = GlassComponentsKt.m1480glassShapeixp7dh8(32.0f, 16.0f, gapComposer2);
                EQViewModel eQViewModel6 = eQViewModel4;
                boolean zChangedInstance7 = gapComposer2.changedInstance(eQViewModel6);
                Object objRememberedValue12 = gapComposer2.rememberedValue();
                if (zChangedInstance7 || objRememberedValue12 == obj) {
                    objRememberedValue12 = new EqScreenKt$$ExternalSyntheticLambda2(eQViewModel6, r0);
                    gapComposer2.updateRememberedValue(objRememberedValue12);
                }
                eQViewModel4 = eQViewModel6;
                Composer composer2 = gapComposer2;
                CardKt.m251AlertDialogOix01E0((Function0) objRememberedValue12, Expect_jvmKt.rememberComposableLambda(216686160, new EqScreenKt$$ExternalSyntheticLambda3(eQViewModel6), gapComposer2), modifierM1479glassOverlay6a0pyJM2, null, null, lambda$410835660, Expect_jvmKt.rememberComposableLambda(1533114859, new QueueKt$$ExternalSyntheticLambda39(mutableState2, (byte) 7), gapComposer2), roundedCornerShapeM1480glassShapeixp7dh82, 0L, 0L, 0L, 0L, null, composer2, 102432816, 384, 11800);
                GapComposer gapComposer6 = composer2;
                gapComposer6.end(r0);
                gapComposer3 = gapComposer6;
            } else {
                gapComposer2.startReplaceGroup(61526396);
                gapComposer2.end(r0);
                gapComposer3 = gapComposer2;
            }
            eQViewModel2 = eQViewModel4;
            gapComposer = gapComposer3;
        } else {
            gapComposer4.skipToGroupEnd();
            eQViewModel2 = eQViewModel;
            gapComposer = gapComposer4;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new EqScreenKt$$ExternalSyntheticLambda3(eQViewModel2, i);
        }
    }

    public static final void EqScreenContent(List list, String str, SavedEQProfile savedEQProfile, Function1 function1, Function0 function0, boolean z, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function1 function12, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(2116955442);
        int i2 = i | (gapComposer.changed(list) ? 4 : 2) | (gapComposer.changed(str) ? 32 : 16) | (gapComposer.changedInstance(savedEQProfile) ? 256 : 128) | (gapComposer.changedInstance(function1) ? 2048 : 1024) | (gapComposer.changedInstance(function0) ? 16384 : 8192) | (gapComposer.changed(z) ? 131072 : 65536) | (gapComposer.changedInstance(function04) ? 67108864 : 33554432) | (gapComposer.changedInstance(function05) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE);
        if (gapComposer.shouldExecute(i2 & 1, ((306783379 & i2) == 306783378 && ((gapComposer.changedInstance(function12) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            ScrimKt.m317ScaffoldTvnljyQ(null, Expect_jvmKt.rememberComposableLambda(-2128690442, new ButtonKt$$ExternalSyntheticLambda6(function0, function02, z, function03, function04, function05), gapComposer), null, null, null, 0, 0L, 0L, null, Expect_jvmKt.rememberComposableLambda(1738997889, new QueueMenuKt$$ExternalSyntheticLambda12(savedEQProfile, str, list, function02, function1, function12), gapComposer), gapComposer, 805306416, 509);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ChipKt$$ExternalSyntheticLambda0(list, str, savedEQProfile, function1, function0, z, function02, function03, function04, function05, function12, i);
        }
    }

    public static final void NoEqualizationItem(int i, Composer composer, Function0 function0, boolean z) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(304705886);
        byte b = 2;
        int i2 = (gapComposer.changed(z) ? 4 : 2) | i | (gapComposer.changedInstance(function0) ? 32 : 16);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            ListItemKt.ListItem(OffsetKt.m137paddingVpY3zN4$default(ImageKt.m46clickableoSLSa3U$default(Modifier.Companion.$$INSTANCE, false, null, function0, 15), 8.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2), false, Expect_jvmKt.rememberComposableLambda(2044564030, new PlayerKt$$ExternalSyntheticLambda45(b, function0, z), gapComposer), null, null, null, null, GlassComponentsKt.glassListItemColors(gapComposer), null, null, Expect_jvmKt.rememberComposableLambda(396864276, new SongMenuKt$$ExternalSyntheticLambda26((byte) 21, z), gapComposer), gapComposer, 384, 1786);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new PlayerKt$$ExternalSyntheticLambda45(i, function0, z);
        }
    }
}
