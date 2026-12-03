package com.materialkolor;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.ImageKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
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
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a×\u0001\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00022\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aË\u0001\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00022\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b \u0010!\u001aS\u0010\u001f\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00022\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b\u001f\u0010$¨\u0006%"}, d2 = {"Landroidx/compose/ui/graphics/Color;", "seedColor", "", "isDark", "isAmoled", "primary", "secondary", "tertiary", "neutral", "neutralVariant", "error", "Lcom/materialkolor/PaletteStyle;", "style", "", "contrastLevel", "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;", "specVersion", "Lcom/materialkolor/scheme/DynamicScheme$Platform;", "platform", "Landroidx/compose/material3/Shapes;", "shapes", "Landroidx/compose/material3/Typography;", "typography", "animate", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "animationSpec", "Lkotlin/Function0;", "", "content", "DynamicMaterialTheme-bLGS3X0", "(JZZLandroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Lcom/materialkolor/PaletteStyle;DLcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/DynamicScheme$Platform;Landroidx/compose/material3/Shapes;Landroidx/compose/material3/Typography;ZLandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "DynamicMaterialTheme", "DynamicMaterialTheme-0OstJqQ", "(JZZLandroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Lcom/materialkolor/PaletteStyle;DLcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/DynamicScheme$Platform;Landroidx/compose/material3/Shapes;Landroidx/compose/material3/Typography;ZLandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Lcom/materialkolor/DynamicMaterialThemeState;", "state", "(Lcom/materialkolor/DynamicMaterialThemeState;Landroidx/compose/material3/Shapes;Landroidx/compose/material3/Typography;ZLandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "MaterialKolor:material-kolor"}, k = 2, mv = {2, 4, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DynamicMaterialThemeKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DynamicMaterialTheme(final DynamicMaterialThemeState dynamicMaterialThemeState, Shapes shapes, Typography typography, boolean z, FiniteAnimationSpec finiteAnimationSpec, final Function2 function2, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        final Shapes shapes2;
        final FiniteAnimationSpec finiteAnimationSpec2;
        GapComposer gapComposer;
        final boolean z3;
        final Typography typography2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Shapes shapes3;
        Typography typography3;
        FiniteAnimationSpec finiteAnimationSpec3;
        Typography typography4;
        boolean z4;
        Shapes shapes4;
        int i4;
        FiniteAnimationSpec defaultColorSpring = finiteAnimationSpec;
        dynamicMaterialThemeState.getClass();
        function2.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1163357137);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(dynamicMaterialThemeState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && gapComposer2.changed(shapes)) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && gapComposer2.changed(typography)) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= gapComposer2.changed(z2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) != 0) {
                    i4 = 8192;
                    i3 |= i4;
                } else {
                    if ((32768 & i) == 0 ? gapComposer2.changed(defaultColorSpring) : gapComposer2.changedInstance(defaultColorSpring)) {
                        i4 = 16384;
                    }
                    i3 |= i4;
                }
            }
            if ((196608 & i) == 0) {
                i3 |= gapComposer2.changedInstance(function2) ? 131072 : 65536;
            }
            if (gapComposer2.shouldExecute(i3 & 1, (74899 & i3) == 74898)) {
                gapComposer2.skipToGroupEnd();
                shapes2 = shapes;
                finiteAnimationSpec2 = defaultColorSpring;
                gapComposer = gapComposer2;
                z3 = z2;
                typography2 = typography;
            } else {
                gapComposer2.startDefaults();
                if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                    if ((i2 & 2) != 0) {
                        shapes3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).shapes;
                        i3 &= -113;
                    } else {
                        shapes3 = shapes;
                    }
                    if ((i2 & 4) != 0) {
                        typography3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography;
                        i3 &= -897;
                    } else {
                        typography3 = typography;
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i2 & 16) != 0) {
                        defaultColorSpring = ColorKt.getDefaultColorSpring();
                        i3 &= -57345;
                    }
                    finiteAnimationSpec3 = defaultColorSpring;
                    typography4 = typography3;
                    z4 = z2;
                    shapes4 = shapes3;
                } else {
                    gapComposer2.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    typography4 = typography;
                    finiteAnimationSpec3 = defaultColorSpring;
                    z4 = z2;
                    shapes4 = shapes;
                }
                gapComposer2.endDefaults();
                ColorScheme colorScheme = dynamicMaterialThemeState.getColorScheme(i3 & 14, gapComposer2);
                if (z4) {
                    gapComposer2.startReplaceGroup(1481777801);
                    colorScheme = ColorSchemeKt.animateColorScheme(colorScheme, new DynamicMaterialThemeKt$$ExternalSyntheticLambda0(finiteAnimationSpec3, (byte) 0), null, gapComposer2, 0, 4);
                } else {
                    gapComposer2.startReplaceGroup(1481734990);
                }
                gapComposer2.end(false);
                Stack.CompositionLocalProvider(LocalDynamicMaterialThemeSeedKt.getLocalDynamicMaterialThemeSeed().defaultProvidedValue$runtime(new Color(dynamicMaterialThemeState.m933getSeedColor0d7_KjU())), Expect_jvmKt.rememberComposableLambda(-809648367, new DynamicMaterialThemeKt$$ExternalSyntheticLambda1(colorScheme, shapes4, typography4, function2), gapComposer2), gapComposer2, 56);
                gapComposer = gapComposer2;
                shapes2 = shapes4;
                typography2 = typography4;
                z3 = z4;
                finiteAnimationSpec2 = finiteAnimationSpec3;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.materialkolor.DynamicMaterialThemeKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        DynamicMaterialThemeKt.DynamicMaterialTheme(dynamicMaterialThemeState, shapes2, typography2, z3, finiteAnimationSpec2, function2, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if (gapComposer2.shouldExecute(i3 & 1, (74899 & i3) == 74898)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* renamed from: DynamicMaterialTheme-0OstJqQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m931DynamicMaterialTheme0OstJqQ(final long j, boolean z, boolean z2, Color color, Color color2, Color color3, Color color4, Color color5, PaletteStyle paletteStyle, double d, ColorSpec$SpecVersion colorSpec$SpecVersion, DynamicScheme.Platform platform, Shapes shapes, Typography typography, boolean z3, FiniteAnimationSpec finiteAnimationSpec, final Function2 function2, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        boolean zIsSystemInDarkTheme;
        int i5;
        Color color6;
        int i6;
        Color color7;
        int i7;
        Color color8;
        int i8;
        Color color9;
        int i9;
        int i10;
        int i11;
        int iOrdinal;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z4;
        int i17;
        GapComposer gapComposer;
        final boolean z5;
        final Color color10;
        PaletteStyle paletteStyle2;
        ColorSpec$SpecVersion colorSpec$SpecVersion2;
        final Shapes shapes2;
        Typography typography2;
        final FiniteAnimationSpec finiteAnimationSpec2;
        final boolean z6;
        final Color color11;
        final Color color12;
        final Color color13;
        final Color color14;
        final double d2;
        final DynamicScheme.Platform platform2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        double d3;
        int i18;
        ColorSpec$SpecVersion colorSpec$SpecVersion3;
        int i19;
        int i20;
        DynamicScheme.Platform platform3;
        Shapes shapes3;
        int i21;
        FiniteAnimationSpec defaultColorSpring;
        int i22;
        Color color15;
        boolean z7;
        Color color16;
        Color color17;
        Color color18;
        Color color19;
        boolean z8;
        double d4;
        DynamicScheme.Platform platform4;
        boolean z9;
        Shapes shapes4;
        int i23;
        int i24;
        int i25;
        int i26;
        function2.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1930890550);
        if ((i & 6) == 0) {
            i4 = (gapComposer2.changed(j) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0) {
                zIsSystemInDarkTheme = z;
                int i27 = gapComposer2.changed(zIsSystemInDarkTheme) ? 32 : 16;
                i4 |= i27;
            } else {
                zIsSystemInDarkTheme = z;
            }
            i4 |= i27;
        } else {
            zIsSystemInDarkTheme = z;
        }
        int i28 = i3 & 4;
        if (i28 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                i4 |= gapComposer2.changed(z2) ? 256 : 128;
            }
            i5 = i3 & 8;
            int i29 = 1024;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    color6 = color;
                    i4 |= gapComposer2.changed(color6) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        color7 = color2;
                        i4 |= gapComposer2.changed(color7) ? 16384 : 8192;
                    }
                    i7 = i3 & 32;
                    int i30 = 65536;
                    if (i7 == 0) {
                        i4 |= 196608;
                        color8 = color3;
                    } else {
                        color8 = color3;
                        if ((i & 196608) == 0) {
                            i4 |= gapComposer2.changed(color8) ? 131072 : 65536;
                        }
                    }
                    i8 = i3 & 64;
                    if (i8 == 0) {
                        i4 |= 1572864;
                        color9 = color4;
                    } else {
                        color9 = color4;
                        if ((i & 1572864) == 0) {
                            i4 |= gapComposer2.changed(color9) ? 1048576 : 524288;
                        }
                    }
                    i9 = i3 & 128;
                    if (i9 == 0) {
                        i4 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i4 |= gapComposer2.changed(color5) ? 8388608 : 4194304;
                    }
                    i10 = i3 & 256;
                    if (i10 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            if (paletteStyle == null) {
                                i11 = i10;
                                iOrdinal = -1;
                            } else {
                                i11 = i10;
                                iOrdinal = paletteStyle.ordinal();
                            }
                            i4 |= gapComposer2.changed(iOrdinal) ? 67108864 : 33554432;
                        }
                        if ((i & 805306368) == 0) {
                            if ((i3 & 512) == 0) {
                                i25 = i4;
                                if (gapComposer2.changed(d)) {
                                    i26 = 536870912;
                                }
                                i12 = i25 | i26;
                            } else {
                                i25 = i4;
                            }
                            i26 = WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                            i12 = i25 | i26;
                        } else {
                            i12 = i4;
                        }
                        if ((i2 & 6) == 0) {
                            i13 = i12;
                            if ((i3 & 1024) != 0) {
                                i24 = 2;
                                i14 = i2 | i24;
                            } else {
                                if (gapComposer2.changed(colorSpec$SpecVersion == null ? -1 : colorSpec$SpecVersion.ordinal())) {
                                    i24 = 4;
                                }
                                i14 = i2 | i24;
                            }
                        } else {
                            i13 = i12;
                            i14 = i2;
                        }
                        if ((i2 & 48) == 0) {
                            int i31 = i14;
                            if ((i3 & 2048) != 0) {
                                i23 = 16;
                                i14 = i31 | i23;
                            } else {
                                if (gapComposer2.changed(platform != null ? platform.ordinal() : -1)) {
                                    i23 = 32;
                                }
                                i14 = i31 | i23;
                            }
                        }
                        int i32 = i14;
                        if ((i2 & 384) == 0) {
                            i15 = i32 | (((i3 & 4096) == 0 && gapComposer2.changed(shapes)) ? 256 : 128);
                        } else {
                            i15 = i32;
                        }
                        if ((i2 & 3072) == 0) {
                            if ((i3 & 8192) == 0 && gapComposer2.changed(typography)) {
                                i29 = 2048;
                            }
                            i15 |= i29;
                        }
                        int i33 = i15;
                        i16 = i3 & 16384;
                        if (i16 == 0) {
                            if ((i2 & 24576) == 0) {
                                z4 = z3;
                                i33 |= gapComposer2.changed(z4) ? 16384 : 8192;
                            }
                            if ((i2 & 196608) == 0) {
                                if ((i3 & 32768) == 0) {
                                    if ((i2 & 262144) == 0 ? gapComposer2.changed(finiteAnimationSpec) : gapComposer2.changedInstance(finiteAnimationSpec)) {
                                        i30 = 131072;
                                    }
                                }
                                i33 |= i30;
                            }
                            if ((i2 & 1572864) == 0) {
                                i33 |= gapComposer2.changedInstance(function2) ? 1048576 : 524288;
                            }
                            i17 = i33;
                            if (gapComposer2.shouldExecute(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
                                gapComposer = gapComposer2;
                                gapComposer.skipToGroupEnd();
                                z5 = z2;
                                color10 = color5;
                                paletteStyle2 = paletteStyle;
                                colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                                shapes2 = shapes;
                                typography2 = typography;
                                finiteAnimationSpec2 = finiteAnimationSpec;
                                z6 = z4;
                                color11 = color6;
                                color12 = color7;
                                color13 = color8;
                                color14 = color9;
                                d2 = d;
                                platform2 = platform;
                            } else {
                                gapComposer2.startDefaults();
                                if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                                    if ((i3 & 2) != 0) {
                                        i13 &= -113;
                                        zIsSystemInDarkTheme = ImageKt.isSystemInDarkTheme(gapComposer2);
                                    }
                                    boolean z10 = i28 != 0 ? false : z2;
                                    if (i5 != 0) {
                                        color6 = null;
                                    }
                                    if (i6 != 0) {
                                        color7 = null;
                                    }
                                    if (i7 != 0) {
                                        color8 = null;
                                    }
                                    if (i8 != 0) {
                                        color9 = null;
                                    }
                                    Color color20 = i9 == 0 ? color5 : null;
                                    PaletteStyle paletteStyle3 = i11 != 0 ? PaletteStyle.TonalSpot : paletteStyle;
                                    if ((i3 & 512) != 0) {
                                        i18 = i13 & (-1879048193);
                                        d3 = 0.0d;
                                    } else {
                                        d3 = d;
                                        i18 = i13;
                                    }
                                    boolean z11 = z10;
                                    if ((i3 & 1024) != 0) {
                                        ColorSpec$SpecVersion.Companion.getClass();
                                        i19 = i17 & (-15);
                                        colorSpec$SpecVersion3 = ColorSpec$SpecVersion.Default;
                                    } else {
                                        colorSpec$SpecVersion3 = colorSpec$SpecVersion;
                                        i19 = i17;
                                    }
                                    int i34 = i19;
                                    if ((i3 & 2048) != 0) {
                                        DynamicScheme.Platform.Companion.getClass();
                                        i20 = i34 & (-113);
                                        platform3 = DynamicScheme.Platform.Default;
                                    } else {
                                        i20 = i34;
                                        platform3 = platform;
                                    }
                                    int i35 = i18;
                                    if ((i3 & 4096) != 0) {
                                        shapes3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).shapes;
                                        i20 &= -897;
                                    } else {
                                        shapes3 = shapes;
                                    }
                                    Shapes shapes5 = shapes3;
                                    if ((i3 & 8192) != 0) {
                                        typography2 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography;
                                        i20 &= -7169;
                                    } else {
                                        typography2 = typography;
                                    }
                                    boolean z12 = i16 == 0 ? z4 : false;
                                    if ((i3 & 32768) != 0) {
                                        i22 = i20 & (-458753);
                                        defaultColorSpring = ColorKt.getDefaultColorSpring();
                                        color15 = color6;
                                        z7 = zIsSystemInDarkTheme;
                                        color16 = color7;
                                        color17 = color8;
                                        color18 = color20;
                                        color19 = color9;
                                        paletteStyle2 = paletteStyle3;
                                        z8 = z12;
                                        d4 = d3;
                                        colorSpec$SpecVersion2 = colorSpec$SpecVersion3;
                                        platform4 = platform3;
                                        z9 = z11;
                                        i21 = i35;
                                    } else {
                                        i21 = i35;
                                        defaultColorSpring = finiteAnimationSpec;
                                        i22 = i20;
                                        color15 = color6;
                                        z7 = zIsSystemInDarkTheme;
                                        color16 = color7;
                                        color17 = color8;
                                        color18 = color20;
                                        color19 = color9;
                                        paletteStyle2 = paletteStyle3;
                                        z8 = z12;
                                        d4 = d3;
                                        colorSpec$SpecVersion2 = colorSpec$SpecVersion3;
                                        platform4 = platform3;
                                        z9 = z11;
                                    }
                                    shapes4 = shapes5;
                                } else {
                                    gapComposer2.skipToGroupEnd();
                                    int i36 = (i3 & 2) != 0 ? i13 & (-113) : i13;
                                    if ((i3 & 512) != 0) {
                                        i36 &= -1879048193;
                                    }
                                    int i37 = (i3 & 1024) != 0 ? i17 & (-15) : i17;
                                    if ((i3 & 2048) != 0) {
                                        i37 &= -113;
                                    }
                                    if ((i3 & 4096) != 0) {
                                        i37 &= -897;
                                    }
                                    if ((i3 & 8192) != 0) {
                                        i37 &= -7169;
                                    }
                                    if ((i3 & 32768) != 0) {
                                        i37 &= -458753;
                                    }
                                    paletteStyle2 = paletteStyle;
                                    colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                                    platform4 = platform;
                                    typography2 = typography;
                                    defaultColorSpring = finiteAnimationSpec;
                                    i22 = i37;
                                    z8 = z4;
                                    color15 = color6;
                                    z7 = zIsSystemInDarkTheme;
                                    color16 = color7;
                                    color17 = color8;
                                    color19 = color9;
                                    z9 = z2;
                                    color18 = color5;
                                    d4 = d;
                                    i21 = i36;
                                    shapes4 = shapes;
                                }
                                gapComposer2.endDefaults();
                                gapComposer = gapComposer2;
                                boolean z13 = z8;
                                FiniteAnimationSpec finiteAnimationSpec3 = defaultColorSpring;
                                DynamicMaterialTheme(DynamicMaterialThemeStateKt.m934rememberDynamicMaterialThemeStateCdFbwI(j, z7, z9, color15, color16, color17, color19, color18, paletteStyle2, d4, colorSpec$SpecVersion2, platform4, null, gapComposer, i21 & 2147483646, i22 & 126, 4096), shapes4, typography2, z13, finiteAnimationSpec3, function2, gapComposer, (i22 >> 3) & 524272, 0);
                                finiteAnimationSpec2 = finiteAnimationSpec3;
                                color11 = color15;
                                color14 = color19;
                                double d5 = d4;
                                shapes2 = shapes4;
                                platform2 = platform4;
                                z6 = z13;
                                z5 = z9;
                                color13 = color17;
                                zIsSystemInDarkTheme = z7;
                                color12 = color16;
                                color10 = color18;
                                d2 = d5;
                            }
                            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                            if (recomposeScopeImplEndRestartGroup == null) {
                                final boolean z14 = zIsSystemInDarkTheme;
                                final PaletteStyle paletteStyle4 = paletteStyle2;
                                final ColorSpec$SpecVersion colorSpec$SpecVersion4 = colorSpec$SpecVersion2;
                                final Typography typography3 = typography2;
                                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.materialkolor.DynamicMaterialThemeKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                                        int iUpdateChangedFlags2 = Stack.updateChangedFlags(i2);
                                        DynamicMaterialThemeKt.m931DynamicMaterialTheme0OstJqQ(j, z14, z5, color11, color12, color13, color14, color10, paletteStyle4, d2, colorSpec$SpecVersion4, platform2, shapes2, typography3, z6, finiteAnimationSpec2, function2, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i3);
                                        return Unit.INSTANCE;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i33 |= 24576;
                        z4 = z3;
                        if ((i2 & 196608) == 0) {
                        }
                        if ((i2 & 1572864) == 0) {
                        }
                        i17 = i33;
                        if (gapComposer2.shouldExecute(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup == null) {
                        }
                    }
                    i11 = i10;
                    if ((i & 805306368) == 0) {
                    }
                    if ((i2 & 6) == 0) {
                    }
                    if ((i2 & 48) == 0) {
                    }
                    int i322 = i14;
                    if ((i2 & 384) == 0) {
                    }
                    if ((i2 & 3072) == 0) {
                    }
                    int i332 = i15;
                    i16 = i3 & 16384;
                    if (i16 == 0) {
                    }
                    z4 = z3;
                    if ((i2 & 196608) == 0) {
                    }
                    if ((i2 & 1572864) == 0) {
                    }
                    i17 = i332;
                    if (gapComposer2.shouldExecute(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                    }
                }
                color7 = color2;
                i7 = i3 & 32;
                int i302 = 65536;
                if (i7 == 0) {
                }
                i8 = i3 & 64;
                if (i8 == 0) {
                }
                i9 = i3 & 128;
                if (i9 == 0) {
                }
                i10 = i3 & 256;
                if (i10 == 0) {
                }
                i11 = i10;
                if ((i & 805306368) == 0) {
                }
                if ((i2 & 6) == 0) {
                }
                if ((i2 & 48) == 0) {
                }
                int i3222 = i14;
                if ((i2 & 384) == 0) {
                }
                if ((i2 & 3072) == 0) {
                }
                int i3322 = i15;
                i16 = i3 & 16384;
                if (i16 == 0) {
                }
                z4 = z3;
                if ((i2 & 196608) == 0) {
                }
                if ((i2 & 1572864) == 0) {
                }
                i17 = i3322;
                if (gapComposer2.shouldExecute(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            color6 = color;
            i6 = i3 & 16;
            if (i6 != 0) {
            }
            color7 = color2;
            i7 = i3 & 32;
            int i3022 = 65536;
            if (i7 == 0) {
            }
            i8 = i3 & 64;
            if (i8 == 0) {
            }
            i9 = i3 & 128;
            if (i9 == 0) {
            }
            i10 = i3 & 256;
            if (i10 == 0) {
            }
            i11 = i10;
            if ((i & 805306368) == 0) {
            }
            if ((i2 & 6) == 0) {
            }
            if ((i2 & 48) == 0) {
            }
            int i32222 = i14;
            if ((i2 & 384) == 0) {
            }
            if ((i2 & 3072) == 0) {
            }
            int i33222 = i15;
            i16 = i3 & 16384;
            if (i16 == 0) {
            }
            z4 = z3;
            if ((i2 & 196608) == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            i17 = i33222;
            if (gapComposer2.shouldExecute(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        i5 = i3 & 8;
        int i292 = 1024;
        if (i5 == 0) {
        }
        color6 = color;
        i6 = i3 & 16;
        if (i6 != 0) {
        }
        color7 = color2;
        i7 = i3 & 32;
        int i30222 = 65536;
        if (i7 == 0) {
        }
        i8 = i3 & 64;
        if (i8 == 0) {
        }
        i9 = i3 & 128;
        if (i9 == 0) {
        }
        i10 = i3 & 256;
        if (i10 == 0) {
        }
        i11 = i10;
        if ((i & 805306368) == 0) {
        }
        if ((i2 & 6) == 0) {
        }
        if ((i2 & 48) == 0) {
        }
        int i322222 = i14;
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        int i332222 = i15;
        i16 = i3 & 16384;
        if (i16 == 0) {
        }
        z4 = z3;
        if ((i2 & 196608) == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        i17 = i332222;
        if (gapComposer2.shouldExecute(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0133  */
    /* renamed from: DynamicMaterialTheme-bLGS3X0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m932DynamicMaterialThemebLGS3X0(long j, boolean z, boolean z2, Color color, Color color2, Color color3, Color color4, Color color5, Color color6, PaletteStyle paletteStyle, double d, ColorSpec$SpecVersion colorSpec$SpecVersion, DynamicScheme.Platform platform, Shapes shapes, Typography typography, boolean z3, FiniteAnimationSpec finiteAnimationSpec, Function2 function2, Composer composer, int i, int i2, int i3) {
        int i4;
        boolean zIsSystemInDarkTheme;
        int i5;
        Color color7;
        int i6;
        Color color8;
        int i7;
        Color color9;
        int i8;
        Color color10;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iOrdinal;
        int i14;
        double d2;
        int i15;
        int i16;
        int i17;
        GapComposer gapComposer;
        boolean z4;
        Color color11;
        Color color12;
        DynamicScheme.Platform platform2;
        Shapes shapes2;
        Typography typography2;
        boolean z5;
        FiniteAnimationSpec finiteAnimationSpec2;
        double d3;
        Color color13;
        Color color14;
        Color color15;
        Color color16;
        PaletteStyle paletteStyle2;
        ColorSpec$SpecVersion colorSpec$SpecVersion2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        int i18;
        ColorSpec$SpecVersion colorSpec$SpecVersion3;
        DynamicScheme.Platform platform3;
        int i19;
        Typography typography3;
        ColorSpec$SpecVersion colorSpec$SpecVersion4;
        FiniteAnimationSpec defaultColorSpring;
        Color color17;
        Color color18;
        boolean z6;
        Color color19;
        PaletteStyle paletteStyle3;
        boolean z7;
        Typography typography4;
        int i20;
        int i21;
        boolean z8;
        Color color20;
        Color color21;
        int i22;
        int i23;
        function2.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1812772991);
        if ((i & 6) == 0) {
            i4 = (gapComposer2.changed(j) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0) {
                zIsSystemInDarkTheme = z;
                int i24 = gapComposer2.changed(zIsSystemInDarkTheme) ? 32 : 16;
                i4 |= i24;
            } else {
                zIsSystemInDarkTheme = z;
            }
            i4 |= i24;
        } else {
            zIsSystemInDarkTheme = z;
        }
        int i25 = i3 & 4;
        if (i25 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                i4 |= gapComposer2.changed(z2) ? 256 : 128;
            }
            i5 = i3 & 8;
            int i26 = 1024;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    color7 = color;
                    i4 |= gapComposer2.changed(color7) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                int i27 = 8192;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        color8 = color2;
                        i4 |= gapComposer2.changed(color8) ? 16384 : 8192;
                    }
                    i7 = i3 & 32;
                    if (i7 == 0) {
                        i4 |= 196608;
                        color9 = color3;
                    } else {
                        color9 = color3;
                        if ((i & 196608) == 0) {
                            i4 |= gapComposer2.changed(color9) ? 131072 : 65536;
                        }
                    }
                    i8 = i3 & 64;
                    int i28 = 524288;
                    if (i8 == 0) {
                        i4 |= 1572864;
                        color10 = color4;
                    } else {
                        color10 = color4;
                        if ((i & 1572864) == 0) {
                            i4 |= gapComposer2.changed(color10) ? 1048576 : 524288;
                        }
                    }
                    i9 = i3 & 128;
                    if (i9 == 0) {
                        i4 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i4 |= gapComposer2.changed(color5) ? 8388608 : 4194304;
                    }
                    i10 = i3 & 256;
                    if (i10 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            i11 = i10;
                            i4 |= gapComposer2.changed(color6) ? 67108864 : 33554432;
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
                                if ((i3 & 1024) == 0) {
                                    i14 = i4;
                                    d2 = d;
                                    int i29 = gapComposer2.changed(d2) ? 4 : 2;
                                    i15 = i2 | i29;
                                } else {
                                    i14 = i4;
                                    d2 = d;
                                }
                                i15 = i2 | i29;
                            } else {
                                i14 = i4;
                                d2 = d;
                                i15 = i2;
                            }
                            if ((i2 & 48) != 0) {
                                i16 = i14;
                                if ((i3 & 2048) != 0) {
                                    i23 = 16;
                                    i15 |= i23;
                                } else {
                                    if (gapComposer2.changed(colorSpec$SpecVersion == null ? -1 : colorSpec$SpecVersion.ordinal())) {
                                        i23 = 32;
                                    }
                                    i15 |= i23;
                                }
                            } else {
                                i16 = i14;
                            }
                            if ((i2 & 384) == 0) {
                                if ((i3 & 4096) != 0) {
                                    i22 = 128;
                                    i15 |= i22;
                                } else {
                                    if (gapComposer2.changed(platform != null ? platform.ordinal() : -1)) {
                                        i22 = 256;
                                    }
                                    i15 |= i22;
                                }
                            }
                            if ((i2 & 3072) == 0) {
                                if ((i3 & 8192) == 0 && gapComposer2.changed(shapes)) {
                                    i26 = 2048;
                                }
                                i15 |= i26;
                            }
                            if ((i2 & 24576) == 0) {
                                if ((i3 & 16384) == 0 && gapComposer2.changed(typography)) {
                                    i27 = 16384;
                                }
                                i15 |= i27;
                            }
                            i17 = i3 & 32768;
                            if (i17 == 0) {
                                i15 |= 196608;
                            } else if ((i2 & 196608) == 0) {
                                i15 |= gapComposer2.changed(z3) ? 131072 : 65536;
                            }
                            if ((i2 & 1572864) == 0) {
                                if ((i3 & 65536) == 0) {
                                    if ((i2 & 2097152) == 0 ? gapComposer2.changed(finiteAnimationSpec) : gapComposer2.changedInstance(finiteAnimationSpec)) {
                                        i28 = 1048576;
                                    }
                                }
                                i15 |= i28;
                            }
                            if ((i2 & 12582912) == 0) {
                                i15 |= gapComposer2.changedInstance(function2) ? 8388608 : 4194304;
                            }
                            if (gapComposer2.shouldExecute(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
                                gapComposer = gapComposer2;
                                gapComposer.skipToGroupEnd();
                                z4 = z2;
                                color11 = color5;
                                color12 = color6;
                                platform2 = platform;
                                shapes2 = shapes;
                                typography2 = typography;
                                z5 = z3;
                                finiteAnimationSpec2 = finiteAnimationSpec;
                                d3 = d2;
                                color13 = color7;
                                color14 = color8;
                                color15 = color9;
                                color16 = color10;
                                paletteStyle2 = paletteStyle;
                                colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                            } else {
                                gapComposer2.startDefaults();
                                if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                                    if ((i3 & 2) != 0) {
                                        zIsSystemInDarkTheme = ImageKt.isSystemInDarkTheme(gapComposer2);
                                        i18 = i16 & (-113);
                                    } else {
                                        i18 = i16;
                                    }
                                    boolean z9 = i25 != 0 ? false : z2;
                                    if (i5 != 0) {
                                        color7 = null;
                                    }
                                    if (i6 != 0) {
                                        color8 = null;
                                    }
                                    if (i7 != 0) {
                                        color9 = null;
                                    }
                                    if (i8 != 0) {
                                        color10 = null;
                                    }
                                    Color color22 = i9 != 0 ? null : color5;
                                    Color color23 = i11 == 0 ? color6 : null;
                                    PaletteStyle paletteStyle4 = i13 != 0 ? PaletteStyle.TonalSpot : paletteStyle;
                                    if ((i3 & 1024) != 0) {
                                        i15 &= -15;
                                        d2 = 0.0d;
                                    }
                                    if ((i3 & 2048) != 0) {
                                        ColorSpec$SpecVersion.Companion.getClass();
                                        i15 &= -113;
                                        colorSpec$SpecVersion3 = ColorSpec$SpecVersion.Default;
                                    } else {
                                        colorSpec$SpecVersion3 = colorSpec$SpecVersion;
                                    }
                                    int i30 = i18;
                                    int i31 = i15;
                                    ColorSpec$SpecVersion colorSpec$SpecVersion5 = colorSpec$SpecVersion3;
                                    if ((i3 & 4096) != 0) {
                                        DynamicScheme.Platform.Companion.getClass();
                                        i31 &= -897;
                                        platform3 = DynamicScheme.Platform.Default;
                                    } else {
                                        platform3 = platform;
                                    }
                                    DynamicScheme.Platform platform4 = platform3;
                                    if ((i3 & 8192) != 0) {
                                        shapes2 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).shapes;
                                        i31 &= -7169;
                                    } else {
                                        shapes2 = shapes;
                                    }
                                    int i32 = i31;
                                    if ((i3 & 16384) != 0) {
                                        typography3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography;
                                        i19 = i32 & (-57345);
                                    } else {
                                        i19 = i32;
                                        typography3 = typography;
                                    }
                                    boolean z10 = i17 == 0 ? z3 : false;
                                    if ((i3 & 65536) != 0) {
                                        i19 &= -3670017;
                                        color17 = color7;
                                        color18 = color8;
                                        z6 = z9;
                                        color19 = color10;
                                        paletteStyle3 = paletteStyle4;
                                        defaultColorSpring = ColorKt.getDefaultColorSpring();
                                        z7 = z10;
                                        color12 = color23;
                                        colorSpec$SpecVersion4 = colorSpec$SpecVersion5;
                                    } else {
                                        colorSpec$SpecVersion4 = colorSpec$SpecVersion5;
                                        defaultColorSpring = finiteAnimationSpec;
                                        color17 = color7;
                                        color18 = color8;
                                        z6 = z9;
                                        color19 = color10;
                                        paletteStyle3 = paletteStyle4;
                                        z7 = z10;
                                        color12 = color23;
                                    }
                                    platform2 = platform4;
                                    typography4 = typography3;
                                    i20 = i19;
                                    double d4 = d2;
                                    i21 = i30;
                                    z8 = zIsSystemInDarkTheme;
                                    color20 = color9;
                                    color21 = color22;
                                    d3 = d4;
                                } else {
                                    gapComposer2.skipToGroupEnd();
                                    int i33 = (i3 & 2) != 0 ? i16 & (-113) : i16;
                                    if ((i3 & 1024) != 0) {
                                        i15 &= -15;
                                    }
                                    if ((i3 & 2048) != 0) {
                                        i15 &= -113;
                                    }
                                    int i34 = i15;
                                    if ((i3 & 4096) != 0) {
                                        i34 &= -897;
                                    }
                                    if ((i3 & 8192) != 0) {
                                        i34 &= -7169;
                                    }
                                    if ((i3 & 16384) != 0) {
                                        i34 &= -57345;
                                    }
                                    if ((i3 & 65536) != 0) {
                                        i34 &= -3670017;
                                    }
                                    colorSpec$SpecVersion4 = colorSpec$SpecVersion;
                                    platform2 = platform;
                                    shapes2 = shapes;
                                    typography4 = typography;
                                    z7 = z3;
                                    defaultColorSpring = finiteAnimationSpec;
                                    d3 = d2;
                                    color17 = color7;
                                    z8 = zIsSystemInDarkTheme;
                                    color18 = color8;
                                    color20 = color9;
                                    color19 = color10;
                                    z6 = z2;
                                    color21 = color5;
                                    paletteStyle3 = paletteStyle;
                                    i21 = i33;
                                    i20 = i34;
                                    color12 = color6;
                                }
                                gapComposer2.endDefaults();
                                gapComposer = gapComposer2;
                                boolean z11 = z7;
                                FiniteAnimationSpec finiteAnimationSpec3 = defaultColorSpring;
                                DynamicMaterialTheme(DynamicMaterialThemeStateKt.m935rememberDynamicMaterialThemeStateUQznLDA(j, z8, z6, color17, color18, color20, color19, color21, color12, paletteStyle3, d3, colorSpec$SpecVersion4, platform2, null, gapComposer, i21 & 2147483646, i20 & 1022, 8192), shapes2, typography4, z11, finiteAnimationSpec3, function2, gapComposer, (i20 >> 6) & 524272, 0);
                                finiteAnimationSpec2 = finiteAnimationSpec3;
                                color13 = color17;
                                color16 = color19;
                                paletteStyle2 = paletteStyle3;
                                colorSpec$SpecVersion2 = colorSpec$SpecVersion4;
                                typography2 = typography4;
                                z5 = z11;
                                z4 = z6;
                                color15 = color20;
                                zIsSystemInDarkTheme = z8;
                                color14 = color18;
                                color11 = color21;
                            }
                            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                            if (recomposeScopeImplEndRestartGroup == null) {
                                recomposeScopeImplEndRestartGroup.block = new DynamicMaterialThemeKt$$ExternalSyntheticLambda4(j, zIsSystemInDarkTheme, z4, color13, color14, color15, color16, color11, color12, paletteStyle2, d3, colorSpec$SpecVersion2, platform2, shapes2, typography2, z5, finiteAnimationSpec2, function2, i, i2, i3);
                                return;
                            }
                            return;
                        }
                        i4 |= 805306368;
                        i13 = i12;
                        if ((i2 & 6) != 0) {
                        }
                        if ((i2 & 48) != 0) {
                        }
                        if ((i2 & 384) == 0) {
                        }
                        if ((i2 & 3072) == 0) {
                        }
                        if ((i2 & 24576) == 0) {
                        }
                        i17 = i3 & 32768;
                        if (i17 == 0) {
                        }
                        if ((i2 & 1572864) == 0) {
                        }
                        if ((i2 & 12582912) == 0) {
                        }
                        if (gapComposer2.shouldExecute(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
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
                    if ((i2 & 48) != 0) {
                    }
                    if ((i2 & 384) == 0) {
                    }
                    if ((i2 & 3072) == 0) {
                    }
                    if ((i2 & 24576) == 0) {
                    }
                    i17 = i3 & 32768;
                    if (i17 == 0) {
                    }
                    if ((i2 & 1572864) == 0) {
                    }
                    if ((i2 & 12582912) == 0) {
                    }
                    if (gapComposer2.shouldExecute(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                    }
                }
                color8 = color2;
                i7 = i3 & 32;
                if (i7 == 0) {
                }
                i8 = i3 & 64;
                int i282 = 524288;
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
                if ((i2 & 48) != 0) {
                }
                if ((i2 & 384) == 0) {
                }
                if ((i2 & 3072) == 0) {
                }
                if ((i2 & 24576) == 0) {
                }
                i17 = i3 & 32768;
                if (i17 == 0) {
                }
                if ((i2 & 1572864) == 0) {
                }
                if ((i2 & 12582912) == 0) {
                }
                if (gapComposer2.shouldExecute(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            color7 = color;
            i6 = i3 & 16;
            int i272 = 8192;
            if (i6 != 0) {
            }
            color8 = color2;
            i7 = i3 & 32;
            if (i7 == 0) {
            }
            i8 = i3 & 64;
            int i2822 = 524288;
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
            if ((i2 & 48) != 0) {
            }
            if ((i2 & 384) == 0) {
            }
            if ((i2 & 3072) == 0) {
            }
            if ((i2 & 24576) == 0) {
            }
            i17 = i3 & 32768;
            if (i17 == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if (gapComposer2.shouldExecute(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        i5 = i3 & 8;
        int i262 = 1024;
        if (i5 == 0) {
        }
        color7 = color;
        i6 = i3 & 16;
        int i2722 = 8192;
        if (i6 != 0) {
        }
        color8 = color2;
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        i8 = i3 & 64;
        int i28222 = 524288;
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
        if ((i2 & 48) != 0) {
        }
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        i17 = i3 & 32768;
        if (i17 == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if (gapComposer2.shouldExecute(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }
}
