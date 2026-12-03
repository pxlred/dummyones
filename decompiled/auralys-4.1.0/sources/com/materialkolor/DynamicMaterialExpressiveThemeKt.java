package com.materialkolor;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.ImageKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.MaterialThemeKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.MotionScheme;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.ui.graphics.Color;
import com.materialkolor.dynamiccolor.ColorSpec$SpecVersion;
import com.materialkolor.ktx.ColorKt;
import com.materialkolor.ktx.ColorSchemeKt;
import com.materialkolor.scheme.DynamicScheme;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aã\u0001\u0010!\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00042\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00000\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a×\u0001\u0010!\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00042\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00000\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007¢\u0006\u0004\b\"\u0010#\u001a_\u0010!\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020$2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00042\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00000\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007¢\u0006\u0004\b!\u0010&¨\u0006'"}, d2 = {"Landroidx/compose/ui/graphics/Color;", "seedColor", "Landroidx/compose/material3/MotionScheme;", "motionScheme", "", "isDark", "isAmoled", "primary", "secondary", "tertiary", "neutral", "neutralVariant", "error", "Lcom/materialkolor/PaletteStyle;", "style", "", "contrastLevel", "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;", "specVersion", "Lcom/materialkolor/scheme/DynamicScheme$Platform;", "platform", "Landroidx/compose/material3/Shapes;", "shapes", "Landroidx/compose/material3/Typography;", "typography", "animate", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "animationSpec", "Lkotlin/Function0;", "", "content", "DynamicMaterialExpressiveTheme-25t2yfg", "(JLandroidx/compose/material3/MotionScheme;ZZLandroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Lcom/materialkolor/PaletteStyle;DLcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/DynamicScheme$Platform;Landroidx/compose/material3/Shapes;Landroidx/compose/material3/Typography;ZLandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "DynamicMaterialExpressiveTheme", "DynamicMaterialExpressiveTheme-aFsTsbY", "(JLandroidx/compose/material3/MotionScheme;ZZLandroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Lcom/materialkolor/PaletteStyle;DLcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/DynamicScheme$Platform;Landroidx/compose/material3/Shapes;Landroidx/compose/material3/Typography;ZLandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Lcom/materialkolor/DynamicMaterialThemeState;", "state", "(Lcom/materialkolor/DynamicMaterialThemeState;Landroidx/compose/material3/MotionScheme;Landroidx/compose/material3/Shapes;Landroidx/compose/material3/Typography;ZLandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "MaterialKolor:material-kolor"}, k = 2, mv = {2, 4, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DynamicMaterialExpressiveThemeKt {
    /* JADX WARN: Removed duplicated region for block: B:118:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DynamicMaterialExpressiveTheme(final DynamicMaterialThemeState dynamicMaterialThemeState, MotionScheme motionScheme, Shapes shapes, Typography typography, boolean z, FiniteAnimationSpec finiteAnimationSpec, final Function2 function2, Composer composer, final int i, final int i2) {
        int i3;
        MotionScheme motionScheme2;
        Shapes shapes2;
        Typography typography2;
        int i4;
        boolean z2;
        Function2 function22;
        final MotionScheme motionScheme3;
        final Shapes shapes3;
        final Typography typography3;
        final FiniteAnimationSpec finiteAnimationSpec2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        FiniteAnimationSpec finiteAnimationSpec3;
        MotionScheme motionScheme4;
        int i5;
        FiniteAnimationSpec defaultColorSpring = finiteAnimationSpec;
        dynamicMaterialThemeState.getClass();
        function2.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-668723622);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changed(dynamicMaterialThemeState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                motionScheme2 = motionScheme;
                i3 |= gapComposer.changed(motionScheme2) ? 32 : 16;
            }
            if ((i & 384) != 0) {
                if ((i2 & 4) == 0) {
                    shapes2 = shapes;
                    int i7 = gapComposer.changed(shapes2) ? 256 : 128;
                    i3 |= i7;
                } else {
                    shapes2 = shapes;
                }
                i3 |= i7;
            } else {
                shapes2 = shapes;
            }
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    typography2 = typography;
                    int i8 = gapComposer.changed(typography2) ? 2048 : 1024;
                    i3 |= i8;
                } else {
                    typography2 = typography;
                }
                i3 |= i8;
            } else {
                typography2 = typography;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z2 = z;
                    i3 |= gapComposer.changed(z2) ? 16384 : 8192;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) != 0) {
                        i5 = 65536;
                        i3 |= i5;
                    } else {
                        if ((262144 & i) == 0 ? gapComposer.changed(defaultColorSpring) : gapComposer.changedInstance(defaultColorSpring)) {
                            i5 = 131072;
                        }
                        i3 |= i5;
                    }
                }
                if ((1572864 & i) == 0) {
                    function22 = function2;
                    i3 |= gapComposer.changedInstance(function22) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                } else {
                    function22 = function2;
                }
                if (gapComposer.shouldExecute(i3 & 1, (599187 & i3) != 599186)) {
                    gapComposer.startDefaults();
                    if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                        MotionScheme motionScheme5 = i6 != 0 ? null : motionScheme2;
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                            shapes2 = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).shapes;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            typography2 = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).typography;
                        }
                        if (i4 != 0) {
                            z2 = false;
                        }
                        if ((i2 & 32) != 0) {
                            defaultColorSpring = ColorKt.getDefaultColorSpring();
                            i3 &= -458753;
                        }
                        finiteAnimationSpec3 = defaultColorSpring;
                        motionScheme4 = motionScheme5;
                    } else {
                        gapComposer.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                        finiteAnimationSpec3 = defaultColorSpring;
                        motionScheme4 = motionScheme2;
                    }
                    Shapes shapes4 = shapes2;
                    Typography typography4 = typography2;
                    gapComposer.endDefaults();
                    ColorScheme colorScheme = dynamicMaterialThemeState.getColorScheme(i3 & 14, gapComposer);
                    if (z2) {
                        gapComposer.startReplaceGroup(-1886633696);
                        colorScheme = ColorSchemeKt.animateColorScheme(colorScheme, new DynamicMaterialThemeKt$$ExternalSyntheticLambda0(finiteAnimationSpec3, (byte) 1), null, gapComposer, 0, 4);
                    } else {
                        gapComposer.startReplaceGroup(-1886676507);
                    }
                    gapComposer.end(false);
                    MotionScheme motionScheme6 = motionScheme4;
                    Stack.CompositionLocalProvider(LocalDynamicMaterialThemeSeedKt.getLocalDynamicMaterialThemeSeed().defaultProvidedValue$runtime(new Color(dynamicMaterialThemeState.m933getSeedColor0d7_KjU())), Expect_jvmKt.rememberComposableLambda(1191521050, new MaterialThemeKt$$ExternalSyntheticLambda3(colorScheme, motionScheme6, shapes4, typography4, function22, (byte) 2), gapComposer), gapComposer, 56);
                    finiteAnimationSpec2 = finiteAnimationSpec3;
                    motionScheme3 = motionScheme6;
                    shapes3 = shapes4;
                    typography3 = typography4;
                } else {
                    gapComposer.skipToGroupEnd();
                    motionScheme3 = motionScheme2;
                    shapes3 = shapes2;
                    typography3 = typography2;
                    finiteAnimationSpec2 = defaultColorSpring;
                }
                final boolean z3 = z2;
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.materialkolor.DynamicMaterialExpressiveThemeKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            DynamicMaterialExpressiveThemeKt.DynamicMaterialExpressiveTheme(dynamicMaterialThemeState, motionScheme3, shapes3, typography3, z3, finiteAnimationSpec2, function2, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 24576;
            z2 = z;
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            if (gapComposer.shouldExecute(i3 & 1, (599187 & i3) != 599186)) {
            }
            final boolean z32 = z2;
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        motionScheme2 = motionScheme;
        if ((i & 384) != 0) {
        }
        if ((i & 3072) != 0) {
        }
        i4 = i2 & 16;
        if (i4 != 0) {
        }
        z2 = z;
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if (gapComposer.shouldExecute(i3 & 1, (599187 & i3) != 599186)) {
        }
        final boolean z322 = z2;
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0139  */
    /* renamed from: DynamicMaterialExpressiveTheme-25t2yfg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m929DynamicMaterialExpressiveTheme25t2yfg(final long j, MotionScheme motionScheme, boolean z, boolean z2, Color color, Color color2, Color color3, Color color4, Color color5, Color color6, PaletteStyle paletteStyle, double d, ColorSpec$SpecVersion colorSpec$SpecVersion, DynamicScheme.Platform platform, Shapes shapes, Typography typography, boolean z3, FiniteAnimationSpec finiteAnimationSpec, final Function2 function2, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        MotionScheme motionScheme2;
        boolean z4;
        int i5;
        int i6;
        int i7;
        Color color7;
        int i8;
        Color color8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iOrdinal;
        int i17;
        Shapes shapes2;
        int i18;
        int i19;
        final boolean z5;
        final Color color9;
        final Color color10;
        final Color color11;
        double d2;
        ColorSpec$SpecVersion colorSpec$SpecVersion2;
        DynamicScheme.Platform platform2;
        Typography typography2;
        final boolean z6;
        Shapes shapes3;
        final Color color12;
        final Color color13;
        final boolean z7;
        GapComposer gapComposer;
        final Color color14;
        final PaletteStyle paletteStyle2;
        final FiniteAnimationSpec finiteAnimationSpec2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean zIsSystemInDarkTheme;
        double d3;
        DynamicScheme.Platform platform3;
        Typography typography3;
        int i20;
        int i21;
        Shapes shapes4;
        Color color15;
        boolean z8;
        Color color16;
        Color color17;
        PaletteStyle paletteStyle3;
        FiniteAnimationSpec defaultColorSpring;
        Typography typography4;
        boolean z9;
        Color color18;
        MotionScheme motionScheme3;
        Color color19;
        boolean z10;
        Color color20;
        function2.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(621670704);
        if ((i & 6) == 0) {
            i4 = (gapComposer2.changed(j) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i22 = i3 & 2;
        if (i22 != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                motionScheme2 = motionScheme;
                i4 |= gapComposer2.changed(motionScheme2) ? 32 : 16;
            }
            if ((i & 384) != 0) {
                if ((i3 & 4) == 0) {
                    z4 = z;
                    int i23 = gapComposer2.changed(z4) ? 256 : 128;
                    i4 |= i23;
                } else {
                    z4 = z;
                }
                i4 |= i23;
            } else {
                z4 = z;
            }
            i5 = i3 & 8;
            int i24 = 1024;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    i4 |= gapComposer2.changed(z2) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                int i25 = 8192;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        i4 |= gapComposer2.changed(color) ? 16384 : 8192;
                    }
                    i7 = i3 & 32;
                    if (i7 == 0) {
                        i4 |= 196608;
                        color7 = color2;
                    } else {
                        color7 = color2;
                        if ((i & 196608) == 0) {
                            i4 |= gapComposer2.changed(color7) ? 131072 : 65536;
                        }
                    }
                    i8 = i3 & 64;
                    if (i8 == 0) {
                        i4 |= 1572864;
                        color8 = color3;
                    } else {
                        color8 = color3;
                        if ((i & 1572864) == 0) {
                            i4 |= gapComposer2.changed(color8) ? 1048576 : 524288;
                        }
                    }
                    i9 = i3 & 128;
                    int i26 = 4194304;
                    if (i9 == 0) {
                        i4 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i4 |= gapComposer2.changed(color4) ? 8388608 : 4194304;
                    }
                    i10 = i3 & 256;
                    if (i10 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            i11 = i10;
                            i4 |= gapComposer2.changed(color5) ? 67108864 : 33554432;
                        }
                        i12 = i3 & 512;
                        if (i12 == 0) {
                            if ((i & 805306368) == 0) {
                                i13 = i12;
                                i4 |= gapComposer2.changed(color6) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                            }
                            i14 = i3 & 1024;
                            if (i14 == 0) {
                                i16 = i2 | 6;
                                i15 = i14;
                            } else if ((i2 & 6) == 0) {
                                if (paletteStyle == null) {
                                    i15 = i14;
                                    iOrdinal = -1;
                                } else {
                                    i15 = i14;
                                    iOrdinal = paletteStyle.ordinal();
                                }
                                i16 = i2 | (gapComposer2.changed(iOrdinal) ? 4 : 2);
                            } else {
                                i15 = i14;
                                i16 = i2;
                            }
                            if ((i2 & 48) == 0) {
                                i16 |= ((i3 & 2048) == 0 && gapComposer2.changed(d)) ? 32 : 16;
                            }
                            int i27 = i16;
                            i17 = i3 & 4096;
                            if (i17 == 0) {
                                i27 |= 384;
                            } else if ((i2 & 384) == 0) {
                                i27 |= gapComposer2.changed(colorSpec$SpecVersion == null ? -1 : colorSpec$SpecVersion.ordinal()) ? 256 : 128;
                            }
                            if ((i2 & 3072) == 0) {
                                if ((i3 & 8192) == 0) {
                                    if (gapComposer2.changed(platform != null ? platform.ordinal() : -1)) {
                                        i24 = 2048;
                                    }
                                }
                                i27 |= i24;
                            }
                            if ((i2 & 24576) != 0) {
                                if ((i3 & 16384) == 0) {
                                    shapes2 = shapes;
                                    if (gapComposer2.changed(shapes2)) {
                                        i25 = 16384;
                                    }
                                } else {
                                    shapes2 = shapes;
                                }
                                i27 |= i25;
                            } else {
                                shapes2 = shapes;
                            }
                            if ((i2 & 196608) != 0) {
                                i18 = i27 | (((i3 & 32768) == 0 && gapComposer2.changed(typography)) ? 131072 : 65536);
                            } else {
                                i18 = i27;
                            }
                            i19 = i3 & 65536;
                            if (i19 == 0) {
                                i18 |= 1572864;
                            } else if ((i2 & 1572864) == 0) {
                                i18 |= gapComposer2.changed(z3) ? 1048576 : 524288;
                            }
                            if ((i2 & 12582912) == 0) {
                                if ((i3 & 131072) == 0) {
                                    if ((i2 & 16777216) == 0 ? gapComposer2.changed(finiteAnimationSpec) : gapComposer2.changedInstance(finiteAnimationSpec)) {
                                        i26 = 8388608;
                                    }
                                }
                                i18 |= i26;
                            }
                            if ((i2 & 100663296) == 0) {
                                i18 |= gapComposer2.changedInstance(function2) ? 67108864 : 33554432;
                            }
                            if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
                                gapComposer2.skipToGroupEnd();
                                z5 = z2;
                                color9 = color;
                                color10 = color4;
                                color11 = color5;
                                d2 = d;
                                colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                                platform2 = platform;
                                typography2 = typography;
                                z6 = z3;
                                shapes3 = shapes2;
                                color12 = color7;
                                color13 = color8;
                                z7 = z4;
                                gapComposer = gapComposer2;
                                color14 = color6;
                                paletteStyle2 = paletteStyle;
                                finiteAnimationSpec2 = finiteAnimationSpec;
                            } else {
                                gapComposer2.startDefaults();
                                if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                                    if (i22 != 0) {
                                        motionScheme2 = null;
                                    }
                                    if ((i3 & 4) != 0) {
                                        zIsSystemInDarkTheme = ImageKt.isSystemInDarkTheme(gapComposer2);
                                        i4 &= -897;
                                    } else {
                                        zIsSystemInDarkTheme = z4;
                                    }
                                    boolean z11 = i5 != 0 ? false : z2;
                                    Color color21 = i6 != 0 ? null : color;
                                    if (i7 != 0) {
                                        color7 = null;
                                    }
                                    if (i8 != 0) {
                                        color8 = null;
                                    }
                                    Color color22 = i9 != 0 ? null : color4;
                                    Color color23 = i11 != 0 ? null : color5;
                                    Color color24 = i13 == 0 ? color6 : null;
                                    PaletteStyle paletteStyle4 = i15 != 0 ? PaletteStyle.Expressive : paletteStyle;
                                    if ((i3 & 2048) != 0) {
                                        i18 &= -113;
                                        d3 = 0.0d;
                                    } else {
                                        d3 = d;
                                    }
                                    int i28 = i18;
                                    ColorSpec$SpecVersion colorSpec$SpecVersion3 = i17 != 0 ? ColorSpec$SpecVersion.SPEC_2025 : colorSpec$SpecVersion;
                                    Color color25 = color24;
                                    if ((i3 & 8192) != 0) {
                                        DynamicScheme.Platform.Companion.getClass();
                                        i28 &= -7169;
                                        platform3 = DynamicScheme.Platform.Default;
                                    } else {
                                        platform3 = platform;
                                    }
                                    DynamicScheme.Platform platform4 = platform3;
                                    if ((i3 & 16384) != 0) {
                                        i28 &= -57345;
                                        shapes2 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).shapes;
                                    }
                                    if ((i3 & 32768) != 0) {
                                        typography3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography;
                                        i28 &= -458753;
                                    } else {
                                        typography3 = typography;
                                    }
                                    boolean z12 = i19 == 0 ? z3 : false;
                                    if ((i3 & 131072) != 0) {
                                        platform2 = platform4;
                                        i20 = i28 & (-29360129);
                                        i21 = i4;
                                        shapes4 = shapes2;
                                        color15 = color7;
                                        z8 = z11;
                                        color16 = color22;
                                        color17 = color21;
                                        paletteStyle3 = paletteStyle4;
                                        typography4 = typography3;
                                        colorSpec$SpecVersion2 = colorSpec$SpecVersion3;
                                        z9 = zIsSystemInDarkTheme;
                                        color18 = color8;
                                        motionScheme3 = motionScheme2;
                                        color19 = color23;
                                        color20 = color25;
                                        double d4 = d3;
                                        defaultColorSpring = ColorKt.getDefaultColorSpring();
                                        z10 = z12;
                                        d2 = d4;
                                    } else {
                                        platform2 = platform4;
                                        i20 = i28;
                                        i21 = i4;
                                        shapes4 = shapes2;
                                        color15 = color7;
                                        z8 = z11;
                                        color16 = color22;
                                        color17 = color21;
                                        paletteStyle3 = paletteStyle4;
                                        d2 = d3;
                                        defaultColorSpring = finiteAnimationSpec;
                                        typography4 = typography3;
                                        colorSpec$SpecVersion2 = colorSpec$SpecVersion3;
                                        z9 = zIsSystemInDarkTheme;
                                        color18 = color8;
                                        motionScheme3 = motionScheme2;
                                        color19 = color23;
                                        z10 = z12;
                                        color20 = color25;
                                    }
                                } else {
                                    gapComposer2.skipToGroupEnd();
                                    if ((i3 & 4) != 0) {
                                        i4 &= -897;
                                    }
                                    if ((i3 & 2048) != 0) {
                                        i18 &= -113;
                                    }
                                    int i29 = i18;
                                    if ((i3 & 8192) != 0) {
                                        i29 &= -7169;
                                    }
                                    if ((i3 & 16384) != 0) {
                                        i29 &= -57345;
                                    }
                                    if ((i3 & 32768) != 0) {
                                        i29 &= -458753;
                                    }
                                    if ((i3 & 131072) != 0) {
                                        i29 &= -29360129;
                                    }
                                    color17 = color;
                                    d2 = d;
                                    colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                                    platform2 = platform;
                                    typography4 = typography;
                                    z10 = z3;
                                    defaultColorSpring = finiteAnimationSpec;
                                    i20 = i29;
                                    i21 = i4;
                                    shapes4 = shapes2;
                                    color15 = color7;
                                    color18 = color8;
                                    motionScheme3 = motionScheme2;
                                    z9 = z4;
                                    z8 = z2;
                                    color16 = color4;
                                    color19 = color5;
                                    color20 = color6;
                                    paletteStyle3 = paletteStyle;
                                }
                                gapComposer2.endDefaults();
                                MotionScheme motionScheme4 = motionScheme3;
                                int i30 = i21 >> 3;
                                Shapes shapes5 = shapes4;
                                DynamicMaterialThemeState dynamicMaterialThemeStateM935rememberDynamicMaterialThemeStateUQznLDA = DynamicMaterialThemeStateKt.m935rememberDynamicMaterialThemeStateUQznLDA(j, z9, z8, color17, color15, color18, color16, color19, color20, paletteStyle3, d2, colorSpec$SpecVersion2, platform2, null, gapComposer2, (i30 & 234881024) | (i30 & 896) | (i21 & 14) | (i30 & 112) | (i30 & 7168) | (i30 & 57344) | (i30 & 458752) | (i30 & 3670016) | (29360128 & i30) | ((i20 << 27) & 1879048192), (i20 >> 3) & 1022, 8192);
                                int i31 = i20 >> 6;
                                Typography typography5 = typography4;
                                boolean z13 = z10;
                                FiniteAnimationSpec finiteAnimationSpec3 = defaultColorSpring;
                                DynamicMaterialExpressiveTheme(dynamicMaterialThemeStateM935rememberDynamicMaterialThemeStateUQznLDA, motionScheme4, shapes5, typography5, z13, finiteAnimationSpec3, function2, gapComposer2, (i21 & 112) | (i31 & 896) | (i31 & 7168) | (i31 & 57344) | (i31 & 458752) | (i31 & 3670016), 0);
                                shapes3 = shapes5;
                                finiteAnimationSpec2 = finiteAnimationSpec3;
                                z5 = z8;
                                color12 = color15;
                                color10 = color16;
                                color14 = color20;
                                z6 = z13;
                                motionScheme2 = motionScheme4;
                                typography2 = typography5;
                                z7 = z9;
                                color9 = color17;
                                color13 = color18;
                                color11 = color19;
                                paletteStyle2 = paletteStyle3;
                                gapComposer = gapComposer2;
                            }
                            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                            if (recomposeScopeImplEndRestartGroup == null) {
                                final MotionScheme motionScheme5 = motionScheme2;
                                final DynamicScheme.Platform platform5 = platform2;
                                final Typography typography6 = typography2;
                                final double d5 = d2;
                                final ColorSpec$SpecVersion colorSpec$SpecVersion4 = colorSpec$SpecVersion2;
                                final Shapes shapes6 = shapes3;
                                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.materialkolor.DynamicMaterialExpressiveThemeKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                                        int iUpdateChangedFlags2 = Stack.updateChangedFlags(i2);
                                        DynamicMaterialExpressiveThemeKt.m929DynamicMaterialExpressiveTheme25t2yfg(j, motionScheme5, z7, z5, color9, color12, color13, color10, color11, color14, paletteStyle2, d5, colorSpec$SpecVersion4, platform5, shapes6, typography6, z6, finiteAnimationSpec2, function2, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i3);
                                        return Unit.INSTANCE;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i4 |= 805306368;
                        i13 = i12;
                        i14 = i3 & 1024;
                        if (i14 == 0) {
                        }
                        if ((i2 & 48) == 0) {
                        }
                        int i272 = i16;
                        i17 = i3 & 4096;
                        if (i17 == 0) {
                        }
                        if ((i2 & 3072) == 0) {
                        }
                        if ((i2 & 24576) != 0) {
                        }
                        if ((i2 & 196608) != 0) {
                        }
                        i19 = i3 & 65536;
                        if (i19 == 0) {
                        }
                        if ((i2 & 12582912) == 0) {
                        }
                        if ((i2 & 100663296) == 0) {
                        }
                        if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup == null) {
                        }
                    }
                    i11 = i10;
                    i12 = i3 & 512;
                    if (i12 == 0) {
                    }
                    i13 = i12;
                    i14 = i3 & 1024;
                    if (i14 == 0) {
                    }
                    if ((i2 & 48) == 0) {
                    }
                    int i2722 = i16;
                    i17 = i3 & 4096;
                    if (i17 == 0) {
                    }
                    if ((i2 & 3072) == 0) {
                    }
                    if ((i2 & 24576) != 0) {
                    }
                    if ((i2 & 196608) != 0) {
                    }
                    i19 = i3 & 65536;
                    if (i19 == 0) {
                    }
                    if ((i2 & 12582912) == 0) {
                    }
                    if ((i2 & 100663296) == 0) {
                    }
                    if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                    }
                }
                i7 = i3 & 32;
                if (i7 == 0) {
                }
                i8 = i3 & 64;
                if (i8 == 0) {
                }
                i9 = i3 & 128;
                int i262 = 4194304;
                if (i9 == 0) {
                }
                i10 = i3 & 256;
                if (i10 == 0) {
                }
                i11 = i10;
                i12 = i3 & 512;
                if (i12 == 0) {
                }
                i13 = i12;
                i14 = i3 & 1024;
                if (i14 == 0) {
                }
                if ((i2 & 48) == 0) {
                }
                int i27222 = i16;
                i17 = i3 & 4096;
                if (i17 == 0) {
                }
                if ((i2 & 3072) == 0) {
                }
                if ((i2 & 24576) != 0) {
                }
                if ((i2 & 196608) != 0) {
                }
                i19 = i3 & 65536;
                if (i19 == 0) {
                }
                if ((i2 & 12582912) == 0) {
                }
                if ((i2 & 100663296) == 0) {
                }
                if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            i6 = i3 & 16;
            int i252 = 8192;
            if (i6 != 0) {
            }
            i7 = i3 & 32;
            if (i7 == 0) {
            }
            i8 = i3 & 64;
            if (i8 == 0) {
            }
            i9 = i3 & 128;
            int i2622 = 4194304;
            if (i9 == 0) {
            }
            i10 = i3 & 256;
            if (i10 == 0) {
            }
            i11 = i10;
            i12 = i3 & 512;
            if (i12 == 0) {
            }
            i13 = i12;
            i14 = i3 & 1024;
            if (i14 == 0) {
            }
            if ((i2 & 48) == 0) {
            }
            int i272222 = i16;
            i17 = i3 & 4096;
            if (i17 == 0) {
            }
            if ((i2 & 3072) == 0) {
            }
            if ((i2 & 24576) != 0) {
            }
            if ((i2 & 196608) != 0) {
            }
            i19 = i3 & 65536;
            if (i19 == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if ((i2 & 100663296) == 0) {
            }
            if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        motionScheme2 = motionScheme;
        if ((i & 384) != 0) {
        }
        i5 = i3 & 8;
        int i242 = 1024;
        if (i5 == 0) {
        }
        i6 = i3 & 16;
        int i2522 = 8192;
        if (i6 != 0) {
        }
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        i8 = i3 & 64;
        if (i8 == 0) {
        }
        i9 = i3 & 128;
        int i26222 = 4194304;
        if (i9 == 0) {
        }
        i10 = i3 & 256;
        if (i10 == 0) {
        }
        i11 = i10;
        i12 = i3 & 512;
        if (i12 == 0) {
        }
        i13 = i12;
        i14 = i3 & 1024;
        if (i14 == 0) {
        }
        if ((i2 & 48) == 0) {
        }
        int i2722222 = i16;
        i17 = i3 & 4096;
        if (i17 == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) != 0) {
        }
        if ((i2 & 196608) != 0) {
        }
        i19 = i3 & 65536;
        if (i19 == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if ((i2 & 100663296) == 0) {
        }
        if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0135  */
    /* renamed from: DynamicMaterialExpressiveTheme-aFsTsbY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m930DynamicMaterialExpressiveThemeaFsTsbY(long j, MotionScheme motionScheme, boolean z, boolean z2, Color color, Color color2, Color color3, Color color4, Color color5, PaletteStyle paletteStyle, double d, ColorSpec$SpecVersion colorSpec$SpecVersion, DynamicScheme.Platform platform, Shapes shapes, Typography typography, boolean z3, FiniteAnimationSpec finiteAnimationSpec, Function2 function2, Composer composer, int i, int i2, int i3) {
        int i4;
        MotionScheme motionScheme2;
        boolean z4;
        int i5;
        int i6;
        int i7;
        Color color6;
        int i8;
        Color color7;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iOrdinal;
        double d2;
        int i14;
        int i15;
        int i16;
        int i17;
        int iOrdinal2;
        int i18;
        int i19;
        int i20;
        boolean z5;
        Color color8;
        Color color9;
        ColorSpec$SpecVersion colorSpec$SpecVersion2;
        DynamicScheme.Platform platform2;
        Shapes shapes2;
        Typography typography2;
        boolean z6;
        Color color10;
        boolean z7;
        GapComposer gapComposer;
        FiniteAnimationSpec finiteAnimationSpec2;
        double d3;
        Color color11;
        Color color12;
        PaletteStyle paletteStyle2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean zIsSystemInDarkTheme;
        DynamicScheme.Platform platform3;
        Shapes shapes3;
        Typography typography3;
        FiniteAnimationSpec defaultColorSpring;
        Typography typography4;
        int i21;
        Color color13;
        MotionScheme motionScheme3;
        Color color14;
        Color color15;
        boolean z8;
        PaletteStyle paletteStyle3;
        int i22;
        Shapes shapes4;
        Color color16;
        boolean z9;
        Color color17;
        boolean z10;
        function2.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-261271577);
        if ((i & 6) == 0) {
            i4 = (gapComposer2.changed(j) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i23 = i3 & 2;
        if (i23 != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                motionScheme2 = motionScheme;
                i4 |= gapComposer2.changed(motionScheme2) ? 32 : 16;
            }
            int i24 = 256;
            if ((i & 384) != 0) {
                if ((i3 & 4) == 0) {
                    z4 = z;
                    int i25 = gapComposer2.changed(z4) ? 256 : 128;
                    i4 |= i25;
                } else {
                    z4 = z;
                }
                i4 |= i25;
            } else {
                z4 = z;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    i4 |= gapComposer2.changed(z2) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                int i26 = 8192;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        i4 |= gapComposer2.changed(color) ? 16384 : 8192;
                    }
                    i7 = i3 & 32;
                    if (i7 == 0) {
                        i4 |= 196608;
                        color6 = color2;
                    } else {
                        color6 = color2;
                        if ((i & 196608) == 0) {
                            i4 |= gapComposer2.changed(color6) ? 131072 : 65536;
                        }
                    }
                    i8 = i3 & 64;
                    int i27 = 524288;
                    if (i8 == 0) {
                        i4 |= 1572864;
                        color7 = color3;
                    } else {
                        color7 = color3;
                        if ((i & 1572864) == 0) {
                            i4 |= gapComposer2.changed(color7) ? 1048576 : 524288;
                        }
                    }
                    i9 = i3 & 128;
                    if (i9 == 0) {
                        i4 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i4 |= gapComposer2.changed(color4) ? 8388608 : 4194304;
                    }
                    i10 = i3 & 256;
                    if (i10 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            i11 = i10;
                            i4 |= gapComposer2.changed(color5) ? 67108864 : 33554432;
                        }
                        i12 = i3 & 512;
                        if (i12 == 0) {
                            if ((i & 805306368) == 0) {
                                if (paletteStyle == null) {
                                    i13 = i12;
                                    iOrdinal = -1;
                                } else {
                                    i13 = i12;
                                    iOrdinal = paletteStyle.ordinal();
                                }
                                i4 |= gapComposer2.changed(iOrdinal) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                            }
                            if ((i2 & 6) != 0) {
                                d2 = d;
                                i14 = i2 | (((i3 & 1024) == 0 && gapComposer2.changed(d2)) ? 4 : 2);
                            } else {
                                d2 = d;
                                i14 = i2;
                            }
                            int i28 = i14;
                            i15 = i3 & 2048;
                            if (i15 == 0) {
                                i16 = i15;
                                i17 = i28 | 48;
                            } else if ((i2 & 48) == 0) {
                                if (colorSpec$SpecVersion == null) {
                                    i16 = i15;
                                    iOrdinal2 = -1;
                                } else {
                                    i16 = i15;
                                    iOrdinal2 = colorSpec$SpecVersion.ordinal();
                                }
                                i17 = i28 | (gapComposer2.changed(iOrdinal2) ? 32 : 16);
                            } else {
                                i16 = i15;
                                i17 = i28;
                            }
                            int i29 = i17;
                            if ((i2 & 384) == 0) {
                                i18 = i29;
                            } else if ((i3 & 4096) != 0) {
                                i24 = 128;
                                i18 = i29 | i24;
                            } else {
                                if (!gapComposer2.changed(platform != null ? platform.ordinal() : -1)) {
                                }
                                i18 = i29 | i24;
                            }
                            int i30 = i18;
                            if ((i2 & 3072) != 0) {
                                i19 = i30 | (((i3 & 8192) == 0 && gapComposer2.changed(shapes)) ? 2048 : 1024);
                            } else {
                                i19 = i30;
                            }
                            if ((i2 & 24576) == 0) {
                                if ((i3 & 16384) == 0 && gapComposer2.changed(typography)) {
                                    i26 = 16384;
                                }
                                i19 |= i26;
                            }
                            i20 = i3 & 32768;
                            if (i20 == 0) {
                                i19 |= 196608;
                            } else if ((i2 & 196608) == 0) {
                                i19 |= gapComposer2.changed(z3) ? 131072 : 65536;
                            }
                            if ((i2 & 1572864) == 0) {
                                if ((i3 & 65536) == 0) {
                                    if ((i2 & 2097152) == 0 ? gapComposer2.changed(finiteAnimationSpec) : gapComposer2.changedInstance(finiteAnimationSpec)) {
                                        i27 = 1048576;
                                    }
                                }
                                i19 |= i27;
                            }
                            if ((i2 & 12582912) == 0) {
                                i19 |= gapComposer2.changedInstance(function2) ? 8388608 : 4194304;
                            }
                            if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
                                gapComposer2.skipToGroupEnd();
                                z5 = z2;
                                color8 = color4;
                                color9 = color5;
                                colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                                platform2 = platform;
                                shapes2 = shapes;
                                typography2 = typography;
                                z6 = z3;
                                color10 = color7;
                                z7 = z4;
                                gapComposer = gapComposer2;
                                finiteAnimationSpec2 = finiteAnimationSpec;
                                d3 = d2;
                                color11 = color6;
                                color12 = color;
                                paletteStyle2 = paletteStyle;
                            } else {
                                gapComposer2.startDefaults();
                                if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                                    if (i23 != 0) {
                                        motionScheme2 = null;
                                    }
                                    if ((i3 & 4) != 0) {
                                        zIsSystemInDarkTheme = ImageKt.isSystemInDarkTheme(gapComposer2);
                                        i4 &= -897;
                                    } else {
                                        zIsSystemInDarkTheme = z4;
                                    }
                                    boolean z11 = i5 != 0 ? false : z2;
                                    Color color18 = i6 != 0 ? null : color;
                                    if (i7 != 0) {
                                        color6 = null;
                                    }
                                    if (i8 != 0) {
                                        color7 = null;
                                    }
                                    Color color19 = i9 != 0 ? null : color4;
                                    Color color20 = i11 == 0 ? color5 : null;
                                    PaletteStyle paletteStyle4 = i13 != 0 ? PaletteStyle.Expressive : paletteStyle;
                                    if ((i3 & 1024) != 0) {
                                        i19 &= -15;
                                        d2 = 0.0d;
                                    }
                                    int i31 = i19;
                                    colorSpec$SpecVersion2 = i16 != 0 ? ColorSpec$SpecVersion.SPEC_2025 : colorSpec$SpecVersion;
                                    Color color21 = color20;
                                    if ((i3 & 4096) != 0) {
                                        DynamicScheme.Platform.Companion.getClass();
                                        i31 &= -897;
                                        platform3 = DynamicScheme.Platform.Default;
                                    } else {
                                        platform3 = platform;
                                    }
                                    DynamicScheme.Platform platform4 = platform3;
                                    if ((i3 & 8192) != 0) {
                                        shapes3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).shapes;
                                        i31 &= -7169;
                                    } else {
                                        shapes3 = shapes;
                                    }
                                    Shapes shapes5 = shapes3;
                                    if ((i3 & 16384) != 0) {
                                        typography3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography;
                                        i31 &= -57345;
                                    } else {
                                        typography3 = typography;
                                    }
                                    boolean z12 = i20 == 0 ? z3 : false;
                                    if ((i3 & 65536) != 0) {
                                        i31 &= -3670017;
                                        typography4 = typography3;
                                        i21 = i4;
                                        color13 = color6;
                                        motionScheme3 = motionScheme2;
                                        color14 = color19;
                                        color15 = color18;
                                        defaultColorSpring = ColorKt.getDefaultColorSpring();
                                    } else {
                                        defaultColorSpring = finiteAnimationSpec;
                                        typography4 = typography3;
                                        i21 = i4;
                                        color13 = color6;
                                        motionScheme3 = motionScheme2;
                                        color14 = color19;
                                        color15 = color18;
                                    }
                                    z8 = z12;
                                    paletteStyle3 = paletteStyle4;
                                    platform2 = platform4;
                                    i22 = i31;
                                    shapes4 = shapes5;
                                    Color color22 = color7;
                                    color16 = color21;
                                    double d4 = d2;
                                    z9 = zIsSystemInDarkTheme;
                                    color17 = color22;
                                    z10 = z11;
                                    d3 = d4;
                                } else {
                                    gapComposer2.skipToGroupEnd();
                                    if ((i3 & 4) != 0) {
                                        i4 &= -897;
                                    }
                                    if ((i3 & 1024) != 0) {
                                        i19 &= -15;
                                    }
                                    int i32 = i19;
                                    if ((i3 & 4096) != 0) {
                                        i32 &= -897;
                                    }
                                    if ((i3 & 8192) != 0) {
                                        i32 &= -7169;
                                    }
                                    if ((i3 & 16384) != 0) {
                                        i32 &= -57345;
                                    }
                                    if ((i3 & 65536) != 0) {
                                        i32 &= -3670017;
                                    }
                                    double d5 = d2;
                                    z9 = z4;
                                    d3 = d5;
                                    z10 = z2;
                                    color15 = color;
                                    colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                                    platform2 = platform;
                                    shapes4 = shapes;
                                    typography4 = typography;
                                    z8 = z3;
                                    defaultColorSpring = finiteAnimationSpec;
                                    i21 = i4;
                                    color13 = color6;
                                    color17 = color7;
                                    color14 = color4;
                                    color16 = color5;
                                    i22 = i32;
                                    motionScheme3 = motionScheme2;
                                    paletteStyle3 = paletteStyle;
                                }
                                gapComposer2.endDefaults();
                                MotionScheme motionScheme4 = motionScheme3;
                                int i33 = i21 >> 3;
                                Shapes shapes6 = shapes4;
                                int i34 = (i33 & 234881024) | (i21 & 14) | (i33 & 112) | (i33 & 896) | (i33 & 7168) | (i33 & 57344) | (i33 & 458752) | (i33 & 3670016) | (i33 & 29360128) | ((i22 << 27) & 1879048192);
                                int i35 = i22 >> 3;
                                Typography typography5 = typography4;
                                boolean z13 = z8;
                                FiniteAnimationSpec finiteAnimationSpec3 = defaultColorSpring;
                                DynamicMaterialExpressiveTheme(DynamicMaterialThemeStateKt.m934rememberDynamicMaterialThemeStateCdFbwI(j, z9, z10, color15, color13, color17, color14, color16, paletteStyle3, d3, colorSpec$SpecVersion2, platform2, null, gapComposer2, i34, i35 & 126, 4096), motionScheme4, shapes6, typography5, z13, finiteAnimationSpec3, function2, gapComposer2, (i35 & 3670016) | (i21 & 112) | (i35 & 896) | (i35 & 7168) | (i35 & 57344) | (i35 & 458752), 0);
                                shapes2 = shapes6;
                                finiteAnimationSpec2 = finiteAnimationSpec3;
                                z6 = z13;
                                z5 = z10;
                                color11 = color13;
                                color8 = color14;
                                paletteStyle2 = paletteStyle3;
                                motionScheme2 = motionScheme4;
                                typography2 = typography5;
                                z7 = z9;
                                color12 = color15;
                                color10 = color17;
                                color9 = color16;
                                gapComposer = gapComposer2;
                            }
                            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                            if (recomposeScopeImplEndRestartGroup == null) {
                                recomposeScopeImplEndRestartGroup.block = new DynamicMaterialThemeKt$$ExternalSyntheticLambda4(j, motionScheme2, z7, z5, color12, color11, color10, color8, color9, paletteStyle2, d3, colorSpec$SpecVersion2, platform2, shapes2, typography2, z6, finiteAnimationSpec2, function2, i, i2, i3);
                                return;
                            }
                            return;
                        }
                        i4 |= 805306368;
                        i13 = i12;
                        if ((i2 & 6) != 0) {
                        }
                        int i282 = i14;
                        i15 = i3 & 2048;
                        if (i15 == 0) {
                        }
                        int i292 = i17;
                        if ((i2 & 384) == 0) {
                        }
                        int i302 = i18;
                        if ((i2 & 3072) != 0) {
                        }
                        if ((i2 & 24576) == 0) {
                        }
                        i20 = i3 & 32768;
                        if (i20 == 0) {
                        }
                        if ((i2 & 1572864) == 0) {
                        }
                        if ((i2 & 12582912) == 0) {
                        }
                        if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup == null) {
                        }
                    }
                    i11 = i10;
                    i12 = i3 & 512;
                    if (i12 == 0) {
                    }
                    i13 = i12;
                    if ((i2 & 6) != 0) {
                    }
                    int i2822 = i14;
                    i15 = i3 & 2048;
                    if (i15 == 0) {
                    }
                    int i2922 = i17;
                    if ((i2 & 384) == 0) {
                    }
                    int i3022 = i18;
                    if ((i2 & 3072) != 0) {
                    }
                    if ((i2 & 24576) == 0) {
                    }
                    i20 = i3 & 32768;
                    if (i20 == 0) {
                    }
                    if ((i2 & 1572864) == 0) {
                    }
                    if ((i2 & 12582912) == 0) {
                    }
                    if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                    }
                }
                i7 = i3 & 32;
                if (i7 == 0) {
                }
                i8 = i3 & 64;
                int i272 = 524288;
                if (i8 == 0) {
                }
                i9 = i3 & 128;
                if (i9 == 0) {
                }
                i10 = i3 & 256;
                if (i10 == 0) {
                }
                i11 = i10;
                i12 = i3 & 512;
                if (i12 == 0) {
                }
                i13 = i12;
                if ((i2 & 6) != 0) {
                }
                int i28222 = i14;
                i15 = i3 & 2048;
                if (i15 == 0) {
                }
                int i29222 = i17;
                if ((i2 & 384) == 0) {
                }
                int i30222 = i18;
                if ((i2 & 3072) != 0) {
                }
                if ((i2 & 24576) == 0) {
                }
                i20 = i3 & 32768;
                if (i20 == 0) {
                }
                if ((i2 & 1572864) == 0) {
                }
                if ((i2 & 12582912) == 0) {
                }
                if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            i6 = i3 & 16;
            int i262 = 8192;
            if (i6 != 0) {
            }
            i7 = i3 & 32;
            if (i7 == 0) {
            }
            i8 = i3 & 64;
            int i2722 = 524288;
            if (i8 == 0) {
            }
            i9 = i3 & 128;
            if (i9 == 0) {
            }
            i10 = i3 & 256;
            if (i10 == 0) {
            }
            i11 = i10;
            i12 = i3 & 512;
            if (i12 == 0) {
            }
            i13 = i12;
            if ((i2 & 6) != 0) {
            }
            int i282222 = i14;
            i15 = i3 & 2048;
            if (i15 == 0) {
            }
            int i292222 = i17;
            if ((i2 & 384) == 0) {
            }
            int i302222 = i18;
            if ((i2 & 3072) != 0) {
            }
            if ((i2 & 24576) == 0) {
            }
            i20 = i3 & 32768;
            if (i20 == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        motionScheme2 = motionScheme;
        int i242 = 256;
        if ((i & 384) != 0) {
        }
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        i6 = i3 & 16;
        int i2622 = 8192;
        if (i6 != 0) {
        }
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        i8 = i3 & 64;
        int i27222 = 524288;
        if (i8 == 0) {
        }
        i9 = i3 & 128;
        if (i9 == 0) {
        }
        i10 = i3 & 256;
        if (i10 == 0) {
        }
        i11 = i10;
        i12 = i3 & 512;
        if (i12 == 0) {
        }
        i13 = i12;
        if ((i2 & 6) != 0) {
        }
        int i2822222 = i14;
        i15 = i3 & 2048;
        if (i15 == 0) {
        }
        int i2922222 = i17;
        if ((i2 & 384) == 0) {
        }
        int i3022222 = i18;
        if ((i2 & 3072) != 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        i20 = i3 & 32768;
        if (i20 == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if (gapComposer2.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }
}
