package com.metrolist.music.ui.component;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda4;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda17;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.SheetDefaultsKt;
import androidx.compose.material3.SheetState;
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
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.CompositionLocalsKt;
import coil3.ComponentRegistry$Builder$$ExternalSyntheticLambda2;
import com.metrolist.music.App;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda30;
import com.metrolist.music.db.entities.CachedItem$$ExternalSyntheticLambda0;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda11;
import com.metrolist.music.utils.Updater$getLatestRelease$2;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class BottomSheetMenuKt {
    public static final StaticProvidableCompositionLocal LocalMenuState = new StaticProvidableCompositionLocal(new CachedItem$$ExternalSyntheticLambda0((byte) 11), (byte) 1);

    /* renamed from: AnimatedBottomSheet-ockOeQw, reason: not valid java name */
    public static final void m1453AnimatedBottomSheetockOeQw(final boolean z, final Function0 function0, final Modifier modifier, final SheetState sheetState, float f, Shape shape, final long j, final long j2, long j3, final ComposableLambdaImpl composableLambdaImpl, Function2 function2, ModalBottomSheetProperties modalBottomSheetProperties, final ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i) {
        int i2;
        GapComposer gapComposer;
        final float f2;
        final Shape shape2;
        final long j4;
        final Function2 function22;
        final ModalBottomSheetProperties modalBottomSheetProperties2;
        int i3;
        float f3;
        Function2 mainActivity$$ExternalSyntheticLambda30;
        boolean z2;
        final ModalBottomSheetProperties modalBottomSheetProperties3;
        long j5;
        Shape shape3;
        Object c01391;
        NeverEqualPolicy neverEqualPolicy;
        int i4;
        int i5;
        final boolean z3;
        function0.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1775066435);
        if ((i & 6) == 0) {
            i2 = (gapComposer2.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer2.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer2.changed(sheetState) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= gapComposer2.changed(j) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= gapComposer2.changed(j2) ? 8388608 : 4194304;
        }
        if ((805306368 & i) == 0) {
            i2 |= WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        }
        boolean z4 = true;
        if (gapComposer2.shouldExecute(i2 & 1, (273228947 & i2) != 273228946)) {
            gapComposer2.startDefaults();
            if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                RoundedCornerShape roundedCornerShapeM1482glassTopShapeixp7dh8 = GlassComponentsKt.m1482glassTopShapeixp7dh8(16.0f, gapComposer2);
                long value = ColorSchemeKt.getValue(29, gapComposer2);
                long jColor = ColorKt.Color(Color.m485getRedimpl(value), Color.m484getGreenimpl(value), Color.m482getBlueimpl(value), 0.32f, Color.m483getColorSpaceimpl(value));
                i3 = i2 & (-1879564289);
                f3 = 640.0f;
                mainActivity$$ExternalSyntheticLambda30 = new MainActivity$$ExternalSyntheticLambda30((byte) 3);
                z2 = false;
                modalBottomSheetProperties3 = CardKt.properties;
                j5 = jColor;
                shape3 = roundedCornerShapeM1482glassTopShapeixp7dh8;
            } else {
                gapComposer2.skipToGroupEnd();
                i3 = i2 & (-1879564289);
                f3 = f;
                shape3 = shape;
                j5 = j3;
                mainActivity$$ExternalSyntheticLambda30 = function2;
                z2 = false;
                modalBottomSheetProperties3 = modalBottomSheetProperties;
            }
            gapComposer2.endDefaults();
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy2) {
                objRememberedValue = Stack.mutableStateOf$default(composableLambdaImpl2);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            int i6 = i3 & 14;
            boolean z5 = i6 == 4 ? true : z2;
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (z5 || objRememberedValue2 == neverEqualPolicy2) {
                neverEqualPolicy = neverEqualPolicy2;
                i4 = i6;
                i5 = i3;
                c01391 = new App.C01391((byte) 26, composableLambdaImpl2, mutableState, null, z);
                z3 = z;
                gapComposer2.updateRememberedValue(c01391);
            } else {
                i5 = i3;
                c01391 = objRememberedValue2;
                i4 = i6;
                neverEqualPolicy = neverEqualPolicy2;
                z3 = z;
            }
            Stack.LaunchedEffect(gapComposer2, composableLambdaImpl2, (Function2) c01391);
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean z6 = i4 == 4 ? true : z2;
            if ((((i5 & 7168) ^ 3072) <= 2048 || !gapComposer2.changed(sheetState)) && (i5 & 3072) != 2048) {
                z4 = z2;
            }
            boolean z7 = z6 | z4;
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            if (z7 || objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new Updater$getLatestRelease$2(z3, sheetState, null);
                gapComposer2.updateRememberedValue(objRememberedValue3);
            }
            Stack.LaunchedEffect(gapComposer2, boolValueOf, (Function2) objRememberedValue3);
            if (!sheetState.isVisible() && !z3) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final float f4 = f3;
                    final byte b = 0;
                    final Shape shape4 = shape3;
                    final long j6 = j5;
                    final Function2 function23 = mainActivity$$ExternalSyntheticLambda30;
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.BottomSheetMenuKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b2 = b;
                            Unit unit = Unit.INSTANCE;
                            int i7 = i;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iUpdateChangedFlags = Stack.updateChangedFlags(i7 | 1);
                                    BottomSheetMenuKt.m1453AnimatedBottomSheetockOeQw(z3, function0, modifier, sheetState, f4, shape4, j, j2, j6, composableLambdaImpl, function23, modalBottomSheetProperties3, composableLambdaImpl2, (Composer) obj, iUpdateChangedFlags);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i7 | 1);
                                    BottomSheetMenuKt.m1453AnimatedBottomSheetockOeQw(z3, function0, modifier, sheetState, f4, shape4, j, j2, j6, composableLambdaImpl, function23, modalBottomSheetProperties3, composableLambdaImpl2, (Composer) obj, iUpdateChangedFlags2);
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            Shape shape5 = shape3;
            long j7 = j5;
            float f5 = f3;
            Function2 function24 = mainActivity$$ExternalSyntheticLambda30;
            int i7 = i5 >> 3;
            gapComposer = gapComposer2;
            ModalBottomSheetProperties modalBottomSheetProperties4 = modalBottomSheetProperties3;
            CardKt.m262ModalBottomSheetYbuCTN8(function0, modifier, sheetState, f5, false, shape5, 0L, j2, j7, composableLambdaImpl, function24, modalBottomSheetProperties4, Expect_jvmKt.rememberComposableLambda(235313189, new AlbumMenuKt$$ExternalSyntheticLambda11(shape5, mutableState, (byte) 8), gapComposer2), gapComposer, (i7 & 896) | (i7 & 14) | 102236160 | (i7 & 112) | (29360128 & i5), 3078, 16);
            shape2 = shape5;
            modalBottomSheetProperties2 = modalBottomSheetProperties4;
            f2 = f5;
            function22 = function24;
            j4 = j7;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            f2 = f;
            shape2 = shape;
            j4 = j3;
            function22 = function2;
            modalBottomSheetProperties2 = modalBottomSheetProperties;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b2 = 1;
            recomposeScopeImplEndRestartGroup2.block = new Function2() { // from class: com.metrolist.music.ui.component.BottomSheetMenuKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b22 = b2;
                    Unit unit = Unit.INSTANCE;
                    int i72 = i;
                    switch (b22) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(i72 | 1);
                            BottomSheetMenuKt.m1453AnimatedBottomSheetockOeQw(z, function0, modifier, sheetState, f2, shape2, j, j2, j4, composableLambdaImpl, function22, modalBottomSheetProperties2, composableLambdaImpl2, (Composer) obj, iUpdateChangedFlags);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iUpdateChangedFlags2 = Stack.updateChangedFlags(i72 | 1);
                            BottomSheetMenuKt.m1453AnimatedBottomSheetockOeQw(z, function0, modifier, sheetState, f2, shape2, j, j2, j4, composableLambdaImpl, function22, modalBottomSheetProperties2, composableLambdaImpl2, (Composer) obj, iUpdateChangedFlags2);
                            break;
                    }
                    return unit;
                }
            };
        }
    }

    /* renamed from: BottomSheetMenu-FNF3uiM, reason: not valid java name */
    public static final void m1454BottomSheetMenuFNF3uiM(Modifier modifier, MenuState menuState, long j, Composer composer, int i) {
        GapComposer gapComposer;
        long j2;
        long j3;
        int i2;
        menuState.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-878106736);
        int i3 = i | (gapComposer2.changed(modifier) ? 4 : 2) | (gapComposer2.changed(menuState) ? 32 : 16) | 128;
        if (gapComposer2.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
            gapComposer2.startDefaults();
            if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                j3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surface;
                i2 = i3 & (-897);
            } else {
                gapComposer2.skipToGroupEnd();
                i2 = i3 & (-897);
                j3 = j;
            }
            gapComposer2.endDefaults();
            FocusOwner focusOwner = (FocusOwner) gapComposer2.consume(CompositionLocalsKt.LocalFocusManager);
            SheetState sheetStateRememberBottomSheetState = SheetDefaultsKt.rememberBottomSheetState(gapComposer2);
            boolean zBooleanValue = ((Boolean) menuState.isVisible$delegate.getValue()).booleanValue();
            long j4 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.onSurface;
            Modifier modifierThen = modifier.then(SizeKt.FillWholeMaxHeight);
            boolean zChangedInstance = gapComposer2.changedInstance(focusOwner) | ((i2 & 112) == 32);
            Object objRememberedValue = gapComposer2.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new ComponentRegistry$Builder$$ExternalSyntheticLambda2(focusOwner, menuState, (byte) 11);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            gapComposer = gapComposer2;
            m1453AnimatedBottomSheetockOeQw(zBooleanValue, (Function0) objRememberedValue, modifierThen, sheetStateRememberBottomSheetState, CropImageView.DEFAULT_ASPECT_RATIO, null, j3, j4, 0L, DialogKt.lambda$2082406657, null, null, Expect_jvmKt.rememberComposableLambda(-1851244428, new ListItemKt$$ExternalSyntheticLambda17((byte) 3, (Object) menuState), gapComposer2), gapComposer, 0);
            j2 = j3;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            j2 = j;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ButtonKt$$ExternalSyntheticLambda4(modifier, menuState, j2, i, (byte) 6);
        }
    }
}
