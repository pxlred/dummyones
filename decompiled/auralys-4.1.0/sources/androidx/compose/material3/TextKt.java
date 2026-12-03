package androidx.compose.material3;

import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLinkStyles;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import com.google.common.math.IntMath;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.utils.io.ByteChannelKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class TextKt {
    public static final StaticProvidableCompositionLocal LocalTextStyle = new StaticProvidableCompositionLocal(new TextKt$$ExternalSyntheticLambda3((byte) 0), (byte) 1);

    public static final void ProvideTextStyle(final TextStyle textStyle, final Function2 function2, Composer composer, final int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(15327438);
        int i2 = (gapComposer.changed(textStyle) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= gapComposer.changedInstance(function2) ? 32 : 16;
        }
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = LocalTextStyle;
            Stack.CompositionLocalProvider(staticProvidableCompositionLocal.defaultProvidedValue$runtime(((TextStyle) gapComposer.consume(staticProvidableCompositionLocal)).merge(textStyle)), function2, gapComposer, (i2 & 112) | 8);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.TextKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                    TextKt.ProvideTextStyle(textStyle, function2, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0126  */
    /* JADX WARN: Type inference failed for: r46v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v19, types: [int] */
    /* renamed from: Text-Nvy7gAk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m352TextNvy7gAk(final String str, Modifier modifier, long j, long j2, FontStyle fontStyle, FontWeight fontWeight, FontFamily fontFamily, long j3, TextAlign textAlign, long j4, int i, boolean z, int i2, int i3, TextStyle textStyle, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        long jPack;
        int i10;
        final FontStyle fontStyle2;
        int i11;
        FontWeight fontWeight2;
        int i12;
        FontFamily fontFamily2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        GapComposer gapComposer;
        final Modifier modifier2;
        final long j5;
        final TextAlign textAlign2;
        final boolean z2;
        final int i27;
        final int i28;
        final TextStyle textStyle2;
        final FontWeight fontWeight3;
        final FontFamily fontFamily3;
        final long j6;
        final int i29;
        final long j7;
        final long j8;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Modifier modifier3;
        long jColor;
        long jPack2;
        boolean z3;
        TextStyle textStyle3;
        int i30;
        int i31;
        long j9;
        TextAlign textAlign3;
        long jM752getColor0d7_KjU;
        long j10;
        boolean z4;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1809465675);
        if ((i4 & 6) == 0) {
            i7 = (gapComposer2.changed(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i32 = i6 & 2;
        if (i32 != 0) {
            i7 |= 48;
        } else {
            if ((i4 & 48) == 0) {
                i7 |= gapComposer2.changed(modifier) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 == 0) {
                i7 |= 384;
            } else if ((i4 & 384) == 0) {
                i7 |= gapComposer2.changed(j) ? 256 : 128;
            }
            int i33 = i7 | 3072;
            i9 = i6 & 16;
            if (i9 == 0) {
                i33 = i7 | 27648;
                jPack = j2;
            } else {
                jPack = j2;
                if ((i4 & 24576) == 0) {
                    i33 |= gapComposer2.changed(jPack) ? 16384 : 8192;
                }
            }
            i10 = i6 & 32;
            if (i10 == 0) {
                i33 |= 196608;
                fontStyle2 = fontStyle;
            } else {
                fontStyle2 = fontStyle;
                if ((i4 & 196608) == 0) {
                    i33 |= gapComposer2.changed(fontStyle2) ? 131072 : 65536;
                }
            }
            i11 = i6 & 64;
            if (i11 == 0) {
                i33 |= 1572864;
                fontWeight2 = fontWeight;
            } else {
                fontWeight2 = fontWeight;
                if ((i4 & 1572864) == 0) {
                    i33 |= gapComposer2.changed(fontWeight2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                }
            }
            i12 = i6 & 128;
            int i34 = 4194304;
            if (i12 == 0) {
                i33 |= 12582912;
                fontFamily2 = fontFamily;
            } else {
                fontFamily2 = fontFamily;
                if ((i4 & 12582912) == 0) {
                    i33 |= gapComposer2.changed(fontFamily2) ? 8388608 : 4194304;
                }
            }
            i13 = i6 & 256;
            if (i13 == 0) {
                i33 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                i33 |= gapComposer2.changed(j3) ? 67108864 : 33554432;
            }
            i14 = 805306368 | i33;
            i15 = i6 & 1024;
            if (i15 == 0) {
                i17 = i5 | 6;
                i16 = i13;
            } else {
                i16 = i13;
                i17 = i5 | (gapComposer2.changed(textAlign) ? 4 : 2);
            }
            i18 = i6 & 2048;
            if (i18 == 0) {
                i19 = i17 | 48;
            } else {
                i19 = i17 | (gapComposer2.changed(j4) ? 32 : 16);
            }
            int i35 = i19;
            i20 = i6 & 4096;
            if (i20 == 0) {
                i35 |= 384;
            } else {
                if ((i5 & 384) == 0) {
                    i21 = i;
                    i35 |= gapComposer2.changed(i21) ? 256 : 128;
                }
                i22 = i6 & 8192;
                if (i22 != 0) {
                    i23 = i35 | 3072;
                } else {
                    int i36 = i35;
                    if ((i5 & 3072) == 0) {
                        i36 |= gapComposer2.changed(z) ? 2048 : 1024;
                    }
                    i23 = i36;
                }
                i24 = i6 & 16384;
                if (i24 == 0) {
                    i25 = i23;
                    if ((i5 & 24576) == 0) {
                        i25 |= gapComposer2.changed(i2) ? 16384 : 8192;
                    }
                    int i37 = i25 | 1769472;
                    if ((i6 & 131072) == 0 && gapComposer2.changed(textStyle)) {
                        i34 = 8388608;
                    }
                    i26 = i37 | i34;
                    int i38 = 1;
                    if (gapComposer2.shouldExecute(i14 & 1, (i14 & 306783379) == 306783378 || (i26 & 4793491) != 4793490)) {
                        gapComposer = gapComposer2;
                        gapComposer.skipToGroupEnd();
                        modifier2 = modifier;
                        j5 = j;
                        textAlign2 = textAlign;
                        z2 = z;
                        i27 = i2;
                        i28 = i3;
                        textStyle2 = textStyle;
                        fontWeight3 = fontWeight2;
                        fontFamily3 = fontFamily2;
                        j6 = j4;
                        i29 = i21;
                        j7 = jPack;
                        j8 = j3;
                    } else {
                        gapComposer2.startDefaults();
                        if ((i4 & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                            modifier3 = i32 != 0 ? Modifier.Companion.$$INSTANCE : modifier;
                            jColor = i8 != 0 ? ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified) : j;
                            if (i9 != 0) {
                                jPack = IntMath.pack(0L, Float.NaN);
                            }
                            if (i10 != 0) {
                                fontStyle2 = null;
                            }
                            if (i11 != 0) {
                                fontWeight2 = null;
                            }
                            if (i12 != 0) {
                                fontFamily2 = null;
                            }
                            jPack2 = i16 != 0 ? IntMath.pack(0L, Float.NaN) : j3;
                            TextAlign textAlign4 = i15 == 0 ? textAlign : null;
                            long jPack3 = i18 != 0 ? IntMath.pack(0L, Float.NaN) : j4;
                            if (i20 != 0) {
                                i21 = 1;
                            }
                            z3 = i22 != 0 ? true : z;
                            int i39 = i24 != 0 ? Integer.MAX_VALUE : i2;
                            if ((i6 & 131072) != 0) {
                                i26 &= -29360129;
                                textStyle3 = (TextStyle) gapComposer2.consume(LocalTextStyle);
                            } else {
                                textStyle3 = textStyle;
                            }
                            i30 = i39;
                            i31 = i21;
                            j9 = jPack3;
                            textAlign3 = textAlign4;
                        } else {
                            gapComposer2.skipToGroupEnd();
                            if ((i6 & 131072) != 0) {
                                i26 &= -29360129;
                            }
                            modifier3 = modifier;
                            jColor = j;
                            jPack2 = j3;
                            textAlign3 = textAlign;
                            z3 = z;
                            i30 = i2;
                            i38 = i3;
                            textStyle3 = textStyle;
                            i31 = i21;
                            j9 = j4;
                        }
                        gapComposer2.endDefaults();
                        gapComposer2.startReplaceGroup(-565217490);
                        if (jColor != 16) {
                            j10 = j9;
                            jM752getColor0d7_KjU = jColor;
                            z4 = false;
                        } else {
                            gapComposer2.startReplaceGroup(-565216717);
                            jM752getColor0d7_KjU = textStyle3.m752getColor0d7_KjU();
                            if (jM752getColor0d7_KjU != 16) {
                                j10 = j9;
                            } else {
                                j10 = j9;
                                jM752getColor0d7_KjU = ((Color) gapComposer2.consume(ContentColorKt.LocalContentColor)).value;
                            }
                            z4 = false;
                            gapComposer2.end(false);
                        }
                        gapComposer2.end(z4);
                        boolean z5 = z4;
                        if (textAlign3 != null) {
                            z5 = textAlign3.value;
                        }
                        TextStyle textStyle4 = textStyle3;
                        int i40 = i26 << 6;
                        Modifier modifier4 = modifier3;
                        int i41 = i31;
                        int i42 = i30;
                        BasicTextKt.m187BasicTextRWo7tUw(str, modifier4, TextStyle.m751mergedA7vx0o$default(textStyle4, jM752getColor0d7_KjU, jPack, fontWeight2, fontStyle2, fontFamily2, jPack2, z5, j10, 16609104), i41, z3, i42, i38, gapComposer2, ((i14 << 18) & 1879048192) | (i14 & 126) | 3072 | (i40 & 57344) | (i40 & 458752) | (i40 & 3670016) | 12582912, 256);
                        modifier2 = modifier4;
                        gapComposer = gapComposer2;
                        z2 = z3;
                        fontWeight3 = fontWeight2;
                        j6 = j10;
                        textAlign2 = textAlign3;
                        i27 = i42;
                        fontFamily3 = fontFamily2;
                        i28 = i38;
                        i29 = i41;
                        textStyle2 = textStyle4;
                        j7 = jPack;
                        j5 = jColor;
                        j8 = jPack2;
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.TextKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iUpdateChangedFlags = Stack.updateChangedFlags(i4 | 1);
                                int iUpdateChangedFlags2 = Stack.updateChangedFlags(i5);
                                String str2 = str;
                                Modifier modifier5 = modifier2;
                                long j11 = j5;
                                long j12 = j7;
                                FontStyle fontStyle3 = fontStyle2;
                                FontWeight fontWeight4 = fontWeight3;
                                FontFamily fontFamily4 = fontFamily3;
                                long j13 = j8;
                                TextAlign textAlign5 = textAlign2;
                                long j14 = j6;
                                byte b = i29;
                                boolean z6 = z2;
                                int i43 = i27;
                                boolean z7 = i28;
                                TextStyle textStyle5 = textStyle2;
                                int i44 = i6;
                                TextKt.m352TextNvy7gAk(str2, modifier5, j11, j12, fontStyle3, fontWeight4, fontFamily4, j13, textAlign5, j14, b, z6, i43, z7 ? 1 : 0, textStyle5, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i44);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                i25 = i23 | 24576;
                int i372 = i25 | 1769472;
                if ((i6 & 131072) == 0) {
                    i34 = 8388608;
                }
                i26 = i372 | i34;
                int i382 = 1;
                if (gapComposer2.shouldExecute(i14 & 1, (i14 & 306783379) == 306783378 || (i26 & 4793491) != 4793490)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            i21 = i;
            i22 = i6 & 8192;
            if (i22 != 0) {
            }
            i24 = i6 & 16384;
            if (i24 == 0) {
            }
            int i3722 = i25 | 1769472;
            if ((i6 & 131072) == 0) {
            }
            i26 = i3722 | i34;
            int i3822 = 1;
            if (gapComposer2.shouldExecute(i14 & 1, (i14 & 306783379) == 306783378 || (i26 & 4793491) != 4793490)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        int i332 = i7 | 3072;
        i9 = i6 & 16;
        if (i9 == 0) {
        }
        i10 = i6 & 32;
        if (i10 == 0) {
        }
        i11 = i6 & 64;
        if (i11 == 0) {
        }
        i12 = i6 & 128;
        int i342 = 4194304;
        if (i12 == 0) {
        }
        i13 = i6 & 256;
        if (i13 == 0) {
        }
        i14 = 805306368 | i332;
        i15 = i6 & 1024;
        if (i15 == 0) {
        }
        i18 = i6 & 2048;
        if (i18 == 0) {
        }
        int i352 = i19;
        i20 = i6 & 4096;
        if (i20 == 0) {
        }
        i21 = i;
        i22 = i6 & 8192;
        if (i22 != 0) {
        }
        i24 = i6 & 16384;
        if (i24 == 0) {
        }
        int i37222 = i25 | 1769472;
        if ((i6 & 131072) == 0) {
        }
        i26 = i37222 | i342;
        int i38222 = 1;
        if (gapComposer2.shouldExecute(i14 & 1, (i14 & 306783379) == 306783378 || (i26 & 4793491) != 4793490)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0139  */
    /* renamed from: Text-Z58ophY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m353TextZ58ophY(final AnnotatedString annotatedString, Modifier modifier, long j, long j2, FontWeight fontWeight, long j3, TextAlign textAlign, long j4, int i, boolean z, int i2, int i3, Map map, Function1 function1, TextStyle textStyle, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        Modifier modifier2;
        int i8;
        long jPack;
        int i9;
        FontWeight fontWeight2;
        int i10;
        int i11;
        TextAlign textAlign2;
        int i12;
        int i13;
        int i14;
        long j5;
        int i15;
        int i16;
        int i17;
        int i18;
        final int i19;
        int i20;
        int i21;
        int i22;
        GapComposer gapComposer;
        final long j6;
        final int i23;
        final boolean z2;
        final int i24;
        final Map map2;
        final Function1 function12;
        final TextStyle textStyle2;
        final long j7;
        final TextAlign textAlign3;
        long j8;
        final long j9;
        final Modifier modifier3;
        final FontWeight fontWeight3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        long jColor;
        long jPack2;
        TextAlign textAlign4;
        long jPack3;
        int i25;
        Function1 function13;
        Map map3;
        TextStyle textStyle3;
        Function1 function14;
        boolean z3;
        int i26;
        long jM752getColor0d7_KjU;
        long j10;
        boolean z4;
        byte b;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(292247417);
        if ((i4 & 6) == 0) {
            i7 = (gapComposer2.changed(annotatedString) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i27 = i6 & 2;
        if (i27 != 0) {
            i7 |= 48;
        } else {
            if ((i4 & 48) == 0) {
                modifier2 = modifier;
                i7 |= gapComposer2.changed(modifier2) ? 32 : 16;
            }
            int i28 = i7 | 3456;
            i8 = i6 & 16;
            if (i8 == 0) {
                i28 = i7 | 28032;
                jPack = j2;
            } else {
                jPack = j2;
                if ((i4 & 24576) == 0) {
                    i28 |= gapComposer2.changed(jPack) ? 16384 : 8192;
                }
            }
            int i29 = i28 | 196608;
            i9 = i6 & 64;
            if (i9 == 0) {
                i29 = i28 | 1769472;
            } else {
                if ((1572864 & i4) == 0) {
                    fontWeight2 = fontWeight;
                    i29 |= gapComposer2.changed(fontWeight2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                }
                i10 = i29 | 918552576;
                i11 = i6 & 1024;
                if (i11 != 0) {
                    i12 = i5 | 6;
                    textAlign2 = textAlign;
                } else {
                    textAlign2 = textAlign;
                    if ((i5 & 6) == 0) {
                        i12 = i5 | (gapComposer2.changed(textAlign2) ? 4 : 2);
                    } else {
                        i12 = i5;
                    }
                }
                i13 = i6 & 2048;
                if (i13 != 0) {
                    i14 = i27;
                    i15 = i12 | 48;
                    j5 = j4;
                } else {
                    i14 = i27;
                    j5 = j4;
                    if ((i5 & 48) == 0) {
                        i12 |= gapComposer2.changed(j5) ? 32 : 16;
                    }
                    i15 = i12;
                }
                i16 = i6 & 4096;
                if (i16 != 0) {
                    i15 |= 384;
                    i17 = i16;
                } else {
                    i17 = i16;
                    if ((i5 & 384) == 0) {
                        i15 |= gapComposer2.changed(i) ? 256 : 128;
                    }
                    int i30 = i15 | 3072;
                    i18 = i6 & 16384;
                    if (i18 == 0) {
                        i30 = i15 | 27648;
                    } else {
                        if ((i5 & 24576) == 0) {
                            i19 = i2;
                            i30 |= gapComposer2.changed(i19) ? 16384 : 8192;
                        }
                        i20 = i30 | 1769472;
                        i21 = i6 & 131072;
                        if (i21 == 0) {
                            if ((i5 & 12582912) == 0) {
                                i22 = i18;
                                i20 |= gapComposer2.changedInstance(function1) ? 8388608 : 4194304;
                            }
                            if ((i5 & 100663296) == 0) {
                                i20 |= ((i6 & 262144) == 0 && gapComposer2.changed(textStyle)) ? 67108864 : 33554432;
                            }
                            if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) == 306783378 || (i20 & 38347923) != 38347922)) {
                                gapComposer = gapComposer2;
                                gapComposer.skipToGroupEnd();
                                j6 = j;
                                i23 = i;
                                z2 = z;
                                i24 = i3;
                                map2 = map;
                                function12 = function1;
                                textStyle2 = textStyle;
                                j7 = jPack;
                                textAlign3 = textAlign;
                                j8 = j5;
                                j9 = j3;
                                modifier3 = modifier2;
                                fontWeight3 = fontWeight2;
                            } else {
                                gapComposer2.startDefaults();
                                int i31 = i4 & 1;
                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                if (i31 == 0 || gapComposer2.getDefaultsInvalid()) {
                                    if (i14 != 0) {
                                        modifier2 = Modifier.Companion.$$INSTANCE;
                                    }
                                    jColor = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified);
                                    if (i8 != 0) {
                                        jPack = IntMath.pack(0L, Float.NaN);
                                    }
                                    if (i9 != 0) {
                                        fontWeight2 = null;
                                    }
                                    jPack2 = IntMath.pack(0L, Float.NaN);
                                    textAlign4 = i11 != 0 ? null : textAlign;
                                    jPack3 = i13 != 0 ? IntMath.pack(0L, Float.NaN) : j5;
                                    i25 = i17 != 0 ? 1 : i;
                                    if (i22 != 0) {
                                        i19 = Integer.MAX_VALUE;
                                    }
                                    if (i21 != 0) {
                                        Object objRememberedValue = gapComposer2.rememberedValue();
                                        if (objRememberedValue == neverEqualPolicy) {
                                            objRememberedValue = new TextKt$$ExternalSyntheticLambda0((byte) 0);
                                            gapComposer2.updateRememberedValue(objRememberedValue);
                                        }
                                        function13 = (Function1) objRememberedValue;
                                    } else {
                                        function13 = function1;
                                    }
                                    int i32 = i6 & 262144;
                                    map3 = EmptyMap.INSTANCE;
                                    if (i32 != 0) {
                                        i20 &= -234881025;
                                        function14 = function13;
                                        textStyle3 = (TextStyle) gapComposer2.consume(LocalTextStyle);
                                    } else {
                                        textStyle3 = textStyle;
                                        function14 = function13;
                                    }
                                    z3 = true;
                                    i26 = 1;
                                } else {
                                    gapComposer2.skipToGroupEnd();
                                    if ((i6 & 262144) != 0) {
                                        i20 &= -234881025;
                                    }
                                    jColor = j;
                                    jPack2 = j3;
                                    i25 = i;
                                    map3 = map;
                                    function14 = function1;
                                    textStyle3 = textStyle;
                                    textAlign4 = textAlign2;
                                    jPack3 = j5;
                                    z3 = z;
                                    i26 = i3;
                                }
                                gapComposer2.endDefaults();
                                int i33 = i25;
                                gapComposer2.startReplaceGroup(1676919260);
                                if (jColor != 16) {
                                    j10 = jPack3;
                                    jM752getColor0d7_KjU = jColor;
                                    z4 = false;
                                } else {
                                    gapComposer2.startReplaceGroup(1676920033);
                                    jM752getColor0d7_KjU = textStyle3.m752getColor0d7_KjU();
                                    if (jM752getColor0d7_KjU != 16) {
                                        j10 = jPack3;
                                    } else {
                                        j10 = jPack3;
                                        jM752getColor0d7_KjU = ((Color) gapComposer2.consume(ContentColorKt.LocalContentColor)).value;
                                    }
                                    z4 = false;
                                    gapComposer2.end(false);
                                }
                                gapComposer2.end(z4);
                                long j11 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                boolean zChanged = gapComposer2.changed(j11);
                                Object objRememberedValue2 = gapComposer2.rememberedValue();
                                if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                                    objRememberedValue2 = new TextLinkStyles(new SpanStyle(j11, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.Underline, (Shadow) null, 61438), null, null, null);
                                    gapComposer2.updateRememberedValue(objRememberedValue2);
                                }
                                TextLinkStyles textLinkStyles = (TextLinkStyles) objRememberedValue2;
                                boolean zChanged2 = ((i10 & 14) == 4) | gapComposer2.changed(textLinkStyles);
                                Object objRememberedValue3 = gapComposer2.rememberedValue();
                                if (zChanged2 || objRememberedValue3 == neverEqualPolicy) {
                                    b = 0;
                                    objRememberedValue3 = annotatedString.mapAnnotations(new TextKt$$ExternalSyntheticLambda2(b, textLinkStyles));
                                    gapComposer2.updateRememberedValue(objRememberedValue3);
                                } else {
                                    b = 0;
                                }
                                AnnotatedString annotatedString2 = (AnnotatedString) objRememberedValue3;
                                int i34 = textAlign4 != null ? textAlign4.value : b;
                                TextStyle textStyle4 = textStyle3;
                                int i35 = i20 << 6;
                                boolean z5 = z3;
                                int i36 = i26;
                                Function1 function15 = function14;
                                BasicTextKt.m186BasicTextCL7eQgs(annotatedString2, modifier2, TextStyle.m751mergedA7vx0o$default(textStyle4, jM752getColor0d7_KjU, jPack, fontWeight2, null, null, jPack2, i34, j10, 16609104), function15, i33, z5, i19, i36, map3, gapComposer2, ((i20 >> 12) & 7168) | (i10 & 112) | (i35 & 57344) | (i35 & 458752) | (i35 & 3670016) | (i35 & 29360128) | (i35 & 234881024), (i10 >> 9) & 14, 512);
                                gapComposer = gapComposer2;
                                i24 = i36;
                                function12 = function15;
                                j7 = jPack;
                                map2 = map3;
                                z2 = z5;
                                j9 = jPack2;
                                textAlign3 = textAlign4;
                                i23 = i33;
                                j6 = jColor;
                                j8 = j10;
                                textStyle2 = textStyle4;
                                fontWeight3 = fontWeight2;
                                modifier3 = modifier2;
                            }
                            final long j12 = j8;
                            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                            if (recomposeScopeImplEndRestartGroup == null) {
                                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.TextKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iUpdateChangedFlags = Stack.updateChangedFlags(i4 | 1);
                                        int iUpdateChangedFlags2 = Stack.updateChangedFlags(i5);
                                        AnnotatedString annotatedString3 = annotatedString;
                                        Modifier modifier4 = modifier3;
                                        long j13 = j6;
                                        long j14 = j7;
                                        FontWeight fontWeight4 = fontWeight3;
                                        long j15 = j9;
                                        TextAlign textAlign5 = textAlign3;
                                        long j16 = j12;
                                        byte b2 = i23;
                                        boolean z6 = z2;
                                        int i37 = i19;
                                        boolean z7 = i24;
                                        Map map4 = map2;
                                        Function1 function16 = function12;
                                        TextStyle textStyle5 = textStyle2;
                                        int i38 = i6;
                                        TextKt.m353TextZ58ophY(annotatedString3, modifier4, j13, j14, fontWeight4, j15, textAlign5, j16, b2, z6, i37, z7 ? 1 : 0, map4, function16, textStyle5, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i38);
                                        return Unit.INSTANCE;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i20 = i30 | 14352384;
                        i22 = i18;
                        if ((i5 & 100663296) == 0) {
                        }
                        if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) == 306783378 || (i20 & 38347923) != 38347922)) {
                        }
                        final long j122 = j8;
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup == null) {
                        }
                    }
                    i19 = i2;
                    i20 = i30 | 1769472;
                    i21 = i6 & 131072;
                    if (i21 == 0) {
                    }
                    i22 = i18;
                    if ((i5 & 100663296) == 0) {
                    }
                    if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) == 306783378 || (i20 & 38347923) != 38347922)) {
                    }
                    final long j1222 = j8;
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                    }
                }
                int i302 = i15 | 3072;
                i18 = i6 & 16384;
                if (i18 == 0) {
                }
                i19 = i2;
                i20 = i302 | 1769472;
                i21 = i6 & 131072;
                if (i21 == 0) {
                }
                i22 = i18;
                if ((i5 & 100663296) == 0) {
                }
                if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) == 306783378 || (i20 & 38347923) != 38347922)) {
                }
                final long j12222 = j8;
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            fontWeight2 = fontWeight;
            i10 = i29 | 918552576;
            i11 = i6 & 1024;
            if (i11 != 0) {
            }
            i13 = i6 & 2048;
            if (i13 != 0) {
            }
            i16 = i6 & 4096;
            if (i16 != 0) {
            }
            int i3022 = i15 | 3072;
            i18 = i6 & 16384;
            if (i18 == 0) {
            }
            i19 = i2;
            i20 = i3022 | 1769472;
            i21 = i6 & 131072;
            if (i21 == 0) {
            }
            i22 = i18;
            if ((i5 & 100663296) == 0) {
            }
            if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) == 306783378 || (i20 & 38347923) != 38347922)) {
            }
            final long j122222 = j8;
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        int i282 = i7 | 3456;
        i8 = i6 & 16;
        if (i8 == 0) {
        }
        int i292 = i282 | 196608;
        i9 = i6 & 64;
        if (i9 == 0) {
        }
        fontWeight2 = fontWeight;
        i10 = i292 | 918552576;
        i11 = i6 & 1024;
        if (i11 != 0) {
        }
        i13 = i6 & 2048;
        if (i13 != 0) {
        }
        i16 = i6 & 4096;
        if (i16 != 0) {
        }
        int i30222 = i15 | 3072;
        i18 = i6 & 16384;
        if (i18 == 0) {
        }
        i19 = i2;
        i20 = i30222 | 1769472;
        i21 = i6 & 131072;
        if (i21 == 0) {
        }
        i22 = i18;
        if ((i5 & 100663296) == 0) {
        }
        if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) == 306783378 || (i20 & 38347923) != 38347922)) {
        }
        final long j1222222 = j8;
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }
}
