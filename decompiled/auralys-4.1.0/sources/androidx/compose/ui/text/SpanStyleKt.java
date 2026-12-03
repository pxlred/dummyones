package androidx.compose.ui.text;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.BrushStyle;
import androidx.compose.ui.text.style.ColorStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.InlineClassHelperKt;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import coil3.util.LifecyclesKt;
import com.google.common.math.IntMath;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class SpanStyleKt {
    public static final long DefaultFontSize = IntMath.getSp(14);
    public static final long DefaultLetterSpacing = IntMath.getSp(0);
    public static final TextForegroundStyle DefaultColorForegroundStyle = new ColorStyle(-72057594037927936L);

    /* JADX WARN: Removed duplicated region for block: B:102:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0152  */
    /* renamed from: fastMerge-dSHsh3o, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SpanStyle m734fastMergedSHsh3o(SpanStyle spanStyle, long j, Brush brush, float f, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, PlatformSpanStyle platformSpanStyle, DrawStyle drawStyle) {
        BaselineShift baselineShift2;
        Shadow shadow2;
        PlatformSpanStyle platformSpanStyle2;
        DrawStyle drawStyle2;
        TextForegroundStyle colorStyle;
        TextForegroundStyle textForegroundStyle;
        boolean z;
        LocaleList localeList2;
        long j5;
        PlatformSpanStyle platformSpanStyle3;
        FontSynthesis fontSynthesis2 = fontSynthesis;
        FontFamily fontFamily2 = fontFamily;
        String str2 = str;
        long j6 = j3;
        long j7 = j2 & 1095216660480L;
        if ((j7 == 0 || TextUnit.m812equalsimpl0(j2, spanStyle.fontSize)) && ((brush != null || j == 16 || ULong.m1869equalsimpl0(j, spanStyle.textForegroundStyle.mo768getColor0d7_KjU())) && ((fontStyle == null || fontStyle.equals(spanStyle.fontStyle)) && ((fontWeight == null || fontWeight.equals(spanStyle.fontWeight)) && ((fontFamily2 == null || fontFamily2 == spanStyle.fontFamily) && (((j6 & 1095216660480L) == 0 || TextUnit.m812equalsimpl0(j6, spanStyle.letterSpacing)) && ((textDecoration == null || textDecoration.equals(spanStyle.textDecoration)) && Intrinsics.areEqual(brush, spanStyle.textForegroundStyle.getBrush()) && ((brush == null || f == spanStyle.textForegroundStyle.getAlpha()) && ((fontSynthesis2 == null || fontSynthesis2.equals(spanStyle.fontSynthesis)) && (str2 == null || str2.equals(spanStyle.fontFeatureSettings))))))))))) {
            if (baselineShift != null) {
                baselineShift2 = baselineShift;
                if (baselineShift2.equals(spanStyle.baselineShift)) {
                }
                TextForegroundStyle.Unspecified unspecified = TextForegroundStyle.Unspecified.INSTANCE;
                if (brush != null) {
                    if (brush instanceof SolidColor) {
                        long jM901modulateDxMtmZc = IntMath.m901modulateDxMtmZc(((SolidColor) brush).value, f);
                        colorStyle = jM901modulateDxMtmZc != 16 ? new ColorStyle(jM901modulateDxMtmZc) : unspecified;
                    } else {
                        if (!(brush instanceof ShaderBrush)) {
                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                            return null;
                        }
                        colorStyle = new BrushStyle((ShaderBrush) brush, f);
                    }
                } else if (j != 16) {
                    colorStyle = new ColorStyle(j);
                }
                textForegroundStyle = spanStyle.textForegroundStyle;
                textForegroundStyle.getClass();
                z = colorStyle instanceof BrushStyle;
                if (z && (textForegroundStyle instanceof BrushStyle)) {
                    BrushStyle brushStyle = (BrushStyle) colorStyle;
                    ShaderBrush shaderBrush = brushStyle.value;
                    float f2 = brushStyle.alpha;
                    if (Float.isNaN(f2)) {
                        f2 = ((BrushStyle) textForegroundStyle).alpha;
                    }
                    colorStyle = new BrushStyle(shaderBrush, f2);
                } else if ((z || (textForegroundStyle instanceof BrushStyle)) && ((!z && (textForegroundStyle instanceof BrushStyle)) || colorStyle.equals(unspecified))) {
                }
                if (fontFamily2 == null) {
                    fontFamily2 = spanStyle.fontFamily;
                }
                long j8 = j7 == 0 ? spanStyle.fontSize : j2;
                FontWeight fontWeight2 = fontWeight == null ? spanStyle.fontWeight : fontWeight;
                FontStyle fontStyle2 = fontStyle == null ? spanStyle.fontStyle : fontStyle;
                if (fontSynthesis2 == null) {
                    fontSynthesis2 = spanStyle.fontSynthesis;
                }
                if (str2 == null) {
                    str2 = spanStyle.fontFeatureSettings;
                }
                if ((j6 & 1095216660480L) == 0) {
                    j6 = spanStyle.letterSpacing;
                }
                if (baselineShift2 == null) {
                    baselineShift2 = spanStyle.baselineShift;
                }
                TextGeometricTransform textGeometricTransform2 = textGeometricTransform == null ? spanStyle.textGeometricTransform : textGeometricTransform;
                long j9 = j8;
                LocaleList localeList3 = localeList == null ? spanStyle.localeList : localeList;
                if (j4 != 16) {
                    localeList2 = localeList3;
                    j5 = j4;
                } else {
                    localeList2 = localeList3;
                    j5 = spanStyle.background;
                }
                long j10 = j5;
                TextDecoration textDecoration2 = textDecoration == null ? spanStyle.textDecoration : textDecoration;
                Shadow shadow3 = shadow2 == null ? spanStyle.shadow : shadow2;
                platformSpanStyle3 = spanStyle.platformStyle;
                if (platformSpanStyle3 == null) {
                    platformSpanStyle3 = platformSpanStyle2;
                }
                if (drawStyle2 == null) {
                    drawStyle2 = spanStyle.drawStyle;
                }
                return new SpanStyle(colorStyle, j9, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, str2, j6, baselineShift2, textGeometricTransform2, localeList2, j10, textDecoration2, shadow3, platformSpanStyle3, drawStyle2);
            }
            baselineShift2 = baselineShift;
            if (textGeometricTransform == null || textGeometricTransform.equals(spanStyle.textGeometricTransform)) {
                if (localeList == null || localeList.equals(spanStyle.localeList)) {
                    if (j4 == 16 || ULong.m1869equalsimpl0(j4, spanStyle.background)) {
                        shadow2 = shadow;
                        if (shadow2 == null || shadow2.equals(spanStyle.shadow)) {
                            platformSpanStyle2 = platformSpanStyle;
                            if (platformSpanStyle2 == null || platformSpanStyle2.equals(spanStyle.platformStyle)) {
                                drawStyle2 = drawStyle;
                                if (drawStyle2 == null || drawStyle2.equals(spanStyle.drawStyle)) {
                                    return spanStyle;
                                }
                            }
                        }
                        drawStyle2 = drawStyle;
                    }
                    platformSpanStyle2 = platformSpanStyle;
                    drawStyle2 = drawStyle;
                }
            }
            TextForegroundStyle.Unspecified unspecified2 = TextForegroundStyle.Unspecified.INSTANCE;
            if (brush != null) {
            }
            textForegroundStyle = spanStyle.textForegroundStyle;
            textForegroundStyle.getClass();
            z = colorStyle instanceof BrushStyle;
            if (z) {
                colorStyle = z ? textForegroundStyle : textForegroundStyle;
            }
            if (fontFamily2 == null) {
            }
            if (j7 == 0) {
            }
            if (fontWeight == null) {
            }
            if (fontStyle == null) {
            }
            if (fontSynthesis2 == null) {
            }
            if (str2 == null) {
            }
            if ((j6 & 1095216660480L) == 0) {
            }
            if (baselineShift2 == null) {
            }
            if (textGeometricTransform == null) {
            }
            long j92 = j8;
            if (localeList == null) {
            }
            if (j4 != 16) {
            }
            long j102 = j5;
            if (textDecoration == null) {
            }
            if (shadow2 == null) {
            }
            platformSpanStyle3 = spanStyle.platformStyle;
            if (platformSpanStyle3 == null) {
            }
            if (drawStyle2 == null) {
            }
            return new SpanStyle(colorStyle, j92, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, str2, j6, baselineShift2, textGeometricTransform2, localeList2, j102, textDecoration2, shadow3, platformSpanStyle3, drawStyle2);
        }
        baselineShift2 = baselineShift;
        shadow2 = shadow;
        platformSpanStyle2 = platformSpanStyle;
        drawStyle2 = drawStyle;
        TextForegroundStyle.Unspecified unspecified22 = TextForegroundStyle.Unspecified.INSTANCE;
        if (brush != null) {
        }
        textForegroundStyle = spanStyle.textForegroundStyle;
        textForegroundStyle.getClass();
        z = colorStyle instanceof BrushStyle;
        if (z) {
        }
        if (fontFamily2 == null) {
        }
        if (j7 == 0) {
        }
        if (fontWeight == null) {
        }
        if (fontStyle == null) {
        }
        if (fontSynthesis2 == null) {
        }
        if (str2 == null) {
        }
        if ((j6 & 1095216660480L) == 0) {
        }
        if (baselineShift2 == null) {
        }
        if (textGeometricTransform == null) {
        }
        long j922 = j8;
        if (localeList == null) {
        }
        if (j4 != 16) {
        }
        long j1022 = j5;
        if (textDecoration == null) {
        }
        if (shadow2 == null) {
        }
        platformSpanStyle3 = spanStyle.platformStyle;
        if (platformSpanStyle3 == null) {
        }
        if (drawStyle2 == null) {
        }
        return new SpanStyle(colorStyle, j922, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, str2, j6, baselineShift2, textGeometricTransform2, localeList2, j1022, textDecoration2, shadow3, platformSpanStyle3, drawStyle2);
    }

    public static final Object lerpDiscrete(Object obj, Object obj2, float f) {
        return ((double) f) < 0.5d ? obj : obj2;
    }

    /* renamed from: lerpTextUnitInheritable-C3pnCVY, reason: not valid java name */
    public static final long m735lerpTextUnitInheritableC3pnCVY(long j, long j2, float f) {
        long j3 = j & 1095216660480L;
        if (j3 != 0) {
            long j4 = 1095216660480L & j2;
            if (j4 != 0) {
                if (j3 == 0 || j4 == 0) {
                    InlineClassHelperKt.throwIllegalArgumentException("Cannot perform operation for Unspecified type.");
                }
                if (!TextUnitType.m816equalsimpl0(TextUnit.m813getTypeUIouoOA(j), TextUnit.m813getTypeUIouoOA(j2))) {
                    InlineClassHelperKt.throwIllegalArgumentException("Cannot perform operation for " + TextUnitType.m817toStringimpl(TextUnit.m813getTypeUIouoOA(j)) + " and " + TextUnitType.m817toStringimpl(TextUnit.m813getTypeUIouoOA(j2)));
                }
                return IntMath.pack(j3, LifecyclesKt.lerp(TextUnit.m814getValueimpl(j), TextUnit.m814getValueimpl(j2), f));
            }
        }
        return ((TextUnit) lerpDiscrete(new TextUnit(j), new TextUnit(j2), f)).packedValue;
    }
}
