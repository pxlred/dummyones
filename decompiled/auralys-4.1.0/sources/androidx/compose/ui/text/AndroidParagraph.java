package androidx.compose.ui.text;

import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.LineHeightSpan;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda0;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.android.AndroidLayoutApi34;
import androidx.compose.ui.text.android.LayoutIntrinsics;
import androidx.compose.ui.text.android.StaticLayoutFactory;
import androidx.compose.ui.text.android.TextAndroidCanvas;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.android.TextLayout_androidKt;
import androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinderApi29;
import androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinderUnderApi29;
import androidx.compose.ui.text.android.selection.SegmentFinder;
import androidx.compose.ui.text.android.style.IndentationFixSpan;
import androidx.compose.ui.text.android.style.PlaceholderSpan;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt;
import androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt$NoopSpan$1;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.TextUnit;
import androidx.core.provider.CallbackWrapper;
import coil3.ImageLoader$Builder;
import coil3.network.NetworkFetcher;
import com.google.common.math.IntMath;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class AndroidParagraph {
    public final CharSequence charSequence;
    public final long constraints;
    public final TextLayout layout;
    public final int maxLines;
    public final AndroidParagraphIntrinsics paragraphIntrinsics;
    public final List placeholderRects;
    public final float resolvedLineHeight;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0135  */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r1v18, types: [androidx.compose.ui.text.platform.style.ShaderBrushSpan[]] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r4v22, types: [androidx.compose.ui.text.platform.style.ShaderBrushSpan] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AndroidParagraph(AndroidParagraphIntrinsics androidParagraphIntrinsics, int i, int i2, long j) {
        int i3;
        TextUtils.TruncateAt truncateAt;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        TextUtils.TruncateAt truncateAt2;
        char c;
        TextUtils.TruncateAt truncateAt3;
        int i14;
        TextLayout textLayoutConstructTextLayout;
        int i15;
        AndroidParagraph androidParagraph;
        int i16;
        int i17;
        int i18;
        Layout layout;
        ?? r1;
        CharSequence charSequence;
        List list;
        boolean z;
        Object obj;
        int i19;
        CharSequence charSequence2 = androidParagraphIntrinsics.charSequence;
        this.paragraphIntrinsics = androidParagraphIntrinsics;
        this.maxLines = i;
        this.constraints = j;
        if (Constraints.m785getMinHeightimpl(j) != 0 || Constraints.m786getMinWidthimpl(j) != 0) {
            InlineClassHelperKt.throwIllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i < 1) {
            InlineClassHelperKt.throwIllegalArgumentException("maxLines should be greater than 0");
        }
        Spanned spanned = charSequence2 instanceof Spanned ? (Spanned) charSequence2 : null;
        if (spanned != null) {
            spanned.nextSpanTransition(-1, spanned.length(), LineHeightSpan.class);
            spanned.length();
        }
        TextStyle textStyle = androidParagraphIntrinsics.style;
        if (i2 == 2) {
            i3 = 0;
            if (!TextUnit.m812equalsimpl0(textStyle.spanStyle.letterSpacing, IntMath.getSp(0))) {
                truncateAt = null;
                truncateAt = null;
                truncateAt = null;
                truncateAt = null;
                truncateAt = null;
                truncateAt = null;
                if (!TextUnit.m812equalsimpl0(textStyle.spanStyle.letterSpacing, IntMath.pack(0L, Float.NaN)) && (i19 = textStyle.paragraphStyle.textAlign) != 0 && i19 != 5 && i19 != 4 && charSequence2.length() != 0) {
                    Spannable spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : null;
                    spannableString = spannableString == null ? new SpannableString(charSequence2) : spannableString;
                    if (!StaticLayoutFactory.hasSpan(spannableString, IndentationFixSpan.class)) {
                        spannableString.setSpan(new IndentationFixSpan(), spannableString.length() - 1, spannableString.length() - 1, 33);
                    }
                    charSequence2 = spannableString;
                }
            }
            CharSequence charSequence3 = charSequence2;
            this.charSequence = charSequence3;
            ParagraphStyle paragraphStyle = textStyle.paragraphStyle;
            SpanStyle spanStyle = textStyle.spanStyle;
            int i20 = paragraphStyle.textAlign;
            int i21 = i20 != 1 ? 3 : i20 == 2 ? 4 : i20 == 3 ? 2 : (i20 != 5 && i20 == 6) ? 1 : i3;
            int i22 = i20 != 4 ? 1 : i3;
            int i23 = paragraphStyle.hyphens != 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : i3;
            int i24 = paragraphStyle.lineBreak;
            i4 = i24 & 255;
            if (i4 != 1) {
                i5 = i4 == 2 ? 1 : i4 == 3 ? 2 : i3;
            }
            i6 = (i24 >> 8) & 255;
            if (i6 != 1) {
                i7 = i6 == 2 ? 1 : i6 == 3 ? 2 : i6 == 4 ? 3 : i3;
            }
            i8 = (i24 >> 16) & 255;
            if (i8 != 1 && i8 == 2) {
                i9 = i5;
                i10 = 1;
            } else {
                i9 = i5;
                i10 = i3;
            }
            if (i2 == 2) {
                if (i2 == 5) {
                    truncateAt3 = TextUtils.TruncateAt.MIDDLE;
                } else if (i2 == 4) {
                    truncateAt3 = TextUtils.TruncateAt.START;
                } else {
                    i11 = i7;
                    i12 = i21;
                    i13 = 1;
                    truncateAt2 = truncateAt;
                    c = ' ';
                }
                i11 = i7;
                i12 = i21;
                truncateAt2 = truncateAt3;
                c = ' ';
                i14 = i;
                i13 = 1;
                textLayoutConstructTextLayout = constructTextLayout(i12, i22, truncateAt2, i14, i23, i9, i11, i10, charSequence3);
                Layout layout2 = textLayoutConstructTextLayout.layout;
                i15 = i12;
                if (Build.VERSION.SDK_INT >= 35 || androidParagraphIntrinsics.textPaint.getLetterSpacing() == CropImageView.DEFAULT_ASPECT_RATIO || (!(i2 == 4 || i2 == 5) || layout2.getEllipsisCount(0) <= 0)) {
                    androidParagraph = this;
                    i16 = i;
                    i17 = i15;
                    i18 = 2;
                } else {
                    int ellipsisStart = layout2.getEllipsisStart(0);
                    int ellipsisCount = layout2.getEllipsisCount(0) + ellipsisStart;
                    CharSequence charSequenceSubSequence = charSequence3.subSequence(0, ellipsisStart);
                    CharSequence charSequenceSubSequence2 = charSequence3.subSequence(ellipsisCount, charSequence3.length());
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[0] = charSequenceSubSequence;
                    charSequenceArr[i13] = "…";
                    i18 = 2;
                    charSequenceArr[2] = charSequenceSubSequence2;
                    androidParagraph = this;
                    i16 = i;
                    i17 = i15;
                    textLayoutConstructTextLayout = androidParagraph.constructTextLayout(i17, i22, truncateAt2, i16, i23, i9, i11, i10, TextUtils.concat(charSequenceArr));
                }
                int i25 = textLayoutConstructTextLayout.lineCount;
                if (i2 != i18 || textLayoutConstructTextLayout.getHeight() <= Constraints.m783getMaxHeightimpl(j) || i16 <= i13) {
                    androidParagraph.layout = textLayoutConstructTextLayout;
                } else {
                    int iM783getMaxHeightimpl = Constraints.m783getMaxHeightimpl(j);
                    int i26 = 0;
                    while (true) {
                        if (i26 >= i25) {
                            break;
                        }
                        if (textLayoutConstructTextLayout.getLineBottom(i26) > iM783getMaxHeightimpl) {
                            i25 = i26;
                            break;
                        }
                        i26++;
                    }
                    if (i25 >= 0 && i25 != androidParagraph.maxLines) {
                        textLayoutConstructTextLayout = androidParagraph.constructTextLayout(i17, i22, truncateAt2, i25 < 1 ? 1 : i25, i23, i9, i11, i10, androidParagraph.charSequence);
                    }
                    androidParagraph.layout = textLayoutConstructTextLayout;
                }
                layout = textLayoutConstructTextLayout.layout;
                androidParagraph.resolvedLineHeight = textLayoutConstructTextLayout.getHeight();
                textLayoutConstructTextLayout.getHeight();
                androidParagraph.paragraphIntrinsics.textPaint.m764setBrush12SF9DM(spanStyle.textForegroundStyle.getBrush(), (Float.floatToRawIntBits(androidParagraph.resolvedLineHeight) & 4294967295L) | (Float.floatToRawIntBits(androidParagraph.getWidth()) << c), spanStyle.textForegroundStyle.getAlpha());
                if (layout.getText() instanceof Spanned) {
                    CharSequence text = layout.getText();
                    text.getClass();
                    Spanned spanned2 = (Spanned) text;
                    if (spanned2.nextSpanTransition(-1, spanned2.length(), ShaderBrushSpan.class) != spanned2.length()) {
                        CharSequence text2 = layout.getText();
                        text2.getClass();
                        r1 = (ShaderBrushSpan[]) ((Spanned) text2).getSpans(0, layout.getText().length(), ShaderBrushSpan.class);
                    }
                } else {
                    r1 = truncateAt;
                }
                if (r1 != null) {
                    for (?? r0 : r1) {
                        r0.size$delegate.setValue(new Size((Float.floatToRawIntBits(androidParagraph.resolvedLineHeight) & 4294967295L) | (Float.floatToRawIntBits(androidParagraph.getWidth()) << c)));
                    }
                }
                charSequence = androidParagraph.charSequence;
                if (charSequence instanceof Spanned) {
                    Spanned spanned3 = (Spanned) charSequence;
                    Object[] spans = spanned3.getSpans(0, charSequence.length(), PlaceholderSpan.class);
                    ArrayList arrayList = new ArrayList(spans.length);
                    int length = spans.length;
                    int i27 = 0;
                    ?? r18 = truncateAt;
                    while (i27 < length) {
                        PlaceholderSpan placeholderSpan = (PlaceholderSpan) spans[i27];
                        int spanStart = spanned3.getSpanStart(placeholderSpan);
                        int spanEnd = spanned3.getSpanEnd(placeholderSpan);
                        int lineForOffset = androidParagraph.layout.getLineForOffset(spanStart);
                        boolean z2 = lineForOffset >= androidParagraph.maxLines;
                        if (androidParagraph.layout.layout.getEllipsisCount(lineForOffset) > 0) {
                            z = spanEnd > androidParagraph.layout.layout.getEllipsisStart(lineForOffset) + androidParagraph.layout.layout.getLineStart(lineForOffset);
                        }
                        boolean z3 = spanEnd > androidParagraph.layout.getLineEnd(lineForOffset);
                        if (z || z3) {
                            obj = r18;
                        } else {
                            if (!z2) {
                                boolean z4 = androidParagraph.layout.layout.getParagraphDirection(lineForOffset) == 1;
                                boolean zIsRtlCharAt = androidParagraph.layout.layout.isRtlCharAt(spanStart);
                                if (z4 && !zIsRtlCharAt) {
                                    androidParagraph.layout.getPrimaryHorizontal(spanStart, false);
                                    placeholderSpan.getWidthPx();
                                    throw r18;
                                }
                                if (z4 && zIsRtlCharAt) {
                                    androidParagraph.layout.getSecondaryHorizontal(spanStart, false);
                                    placeholderSpan.getWidthPx();
                                    throw r18;
                                }
                                TextLayout textLayout = androidParagraph.layout;
                                if (zIsRtlCharAt) {
                                    textLayout.getPrimaryHorizontal(spanStart, false);
                                    placeholderSpan.getWidthPx();
                                    throw r18;
                                }
                                textLayout.getSecondaryHorizontal(spanStart, false);
                                placeholderSpan.getWidthPx();
                                throw r18;
                            }
                            obj = r18;
                        }
                        arrayList.add(obj);
                        i27++;
                        r18 = obj;
                    }
                    list = arrayList;
                } else {
                    list = EmptyList.INSTANCE;
                }
                androidParagraph.placeholderRects = list;
            }
            i11 = i7;
            i13 = 1;
            c = ' ';
            truncateAt2 = TextUtils.TruncateAt.END;
            i12 = i21;
            i14 = i;
            textLayoutConstructTextLayout = constructTextLayout(i12, i22, truncateAt2, i14, i23, i9, i11, i10, charSequence3);
            Layout layout22 = textLayoutConstructTextLayout.layout;
            i15 = i12;
            if (Build.VERSION.SDK_INT >= 35) {
                androidParagraph = this;
                i16 = i;
                i17 = i15;
                i18 = 2;
            }
            int i252 = textLayoutConstructTextLayout.lineCount;
            if (i2 != i18) {
                androidParagraph.layout = textLayoutConstructTextLayout;
            }
            layout = textLayoutConstructTextLayout.layout;
            androidParagraph.resolvedLineHeight = textLayoutConstructTextLayout.getHeight();
            textLayoutConstructTextLayout.getHeight();
            androidParagraph.paragraphIntrinsics.textPaint.m764setBrush12SF9DM(spanStyle.textForegroundStyle.getBrush(), (Float.floatToRawIntBits(androidParagraph.resolvedLineHeight) & 4294967295L) | (Float.floatToRawIntBits(androidParagraph.getWidth()) << c), spanStyle.textForegroundStyle.getAlpha());
            if (layout.getText() instanceof Spanned) {
            }
            if (r1 != null) {
            }
            charSequence = androidParagraph.charSequence;
            if (charSequence instanceof Spanned) {
            }
            androidParagraph.placeholderRects = list;
        }
        i3 = 0;
        truncateAt = null;
        CharSequence charSequence32 = charSequence2;
        this.charSequence = charSequence32;
        ParagraphStyle paragraphStyle2 = textStyle.paragraphStyle;
        SpanStyle spanStyle2 = textStyle.spanStyle;
        int i202 = paragraphStyle2.textAlign;
        if (i202 != 1) {
        }
        if (i202 != 4) {
        }
        if (paragraphStyle2.hyphens != 2) {
        }
        int i242 = paragraphStyle2.lineBreak;
        i4 = i242 & 255;
        if (i4 != 1) {
        }
        i6 = (i242 >> 8) & 255;
        if (i6 != 1) {
        }
        i8 = (i242 >> 16) & 255;
        if (i8 != 1) {
            i9 = i5;
            i10 = 1;
        }
        if (i2 == 2) {
        }
        i14 = i;
        textLayoutConstructTextLayout = constructTextLayout(i12, i22, truncateAt2, i14, i23, i9, i11, i10, charSequence32);
        Layout layout222 = textLayoutConstructTextLayout.layout;
        i15 = i12;
        if (Build.VERSION.SDK_INT >= 35) {
        }
        int i2522 = textLayoutConstructTextLayout.lineCount;
        if (i2 != i18) {
        }
        layout = textLayoutConstructTextLayout.layout;
        androidParagraph.resolvedLineHeight = textLayoutConstructTextLayout.getHeight();
        textLayoutConstructTextLayout.getHeight();
        androidParagraph.paragraphIntrinsics.textPaint.m764setBrush12SF9DM(spanStyle2.textForegroundStyle.getBrush(), (Float.floatToRawIntBits(androidParagraph.resolvedLineHeight) & 4294967295L) | (Float.floatToRawIntBits(androidParagraph.getWidth()) << c), spanStyle2.textForegroundStyle.getAlpha());
        if (layout.getText() instanceof Spanned) {
        }
        if (r1 != null) {
        }
        charSequence = androidParagraph.charSequence;
        if (charSequence instanceof Spanned) {
        }
        androidParagraph.placeholderRects = list;
    }

    public final TextLayout constructTextLayout(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        PlatformParagraphStyle platformParagraphStyle;
        float width = getWidth();
        AndroidParagraphIntrinsics androidParagraphIntrinsics = this.paragraphIntrinsics;
        AndroidTextPaint androidTextPaint = androidParagraphIntrinsics.textPaint;
        int i8 = androidParagraphIntrinsics.textDirectionHeuristic;
        LayoutIntrinsics layoutIntrinsics = androidParagraphIntrinsics.layoutIntrinsics;
        TextStyle textStyle = androidParagraphIntrinsics.style;
        AndroidParagraphHelper_androidKt$NoopSpan$1 androidParagraphHelper_androidKt$NoopSpan$1 = AndroidParagraphHelper_androidKt.NoopSpan;
        PlatformTextStyle platformTextStyle = textStyle.platformStyle;
        return new TextLayout(charSequence, width, androidTextPaint, i, truncateAt, i8, (platformTextStyle == null || (platformParagraphStyle = platformTextStyle.paragraphStyle) == null) ? false : platformParagraphStyle.includeFontPadding, i3, i5, i6, i7, i4, i2, layoutIntrinsics);
    }

    public final float getLineBaseline(int i) {
        TextLayout textLayout = this.layout;
        return textLayout.topPadding + ((i != textLayout.lineCount + (-1) || textLayout.lastLineFontMetrics == null) ? textLayout.layout.getLineBaseline(i) : textLayout.getLineTop(i) - r0.ascent) + CropImageView.DEFAULT_ASPECT_RATIO;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
    /* renamed from: getRangeForRect-8-6BmAI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m724getRangeForRect86BmAI(Rect rect, int i, ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0) {
        SegmentFinder graphemeClusterSegmentFinderApi29;
        int i2;
        int[] rangeForRect$ui_text;
        RectF androidRectF = ColorKt.toAndroidRectF(rect);
        int i3 = (i != 0 && i == 1) ? 1 : 0;
        ComposerKt$$ExternalSyntheticLambda0 composerKt$$ExternalSyntheticLambda0 = new ComposerKt$$ExternalSyntheticLambda0((byte) 28, viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0);
        TextLayout textLayout = this.layout;
        Layout layout = textLayout.layout;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 34) {
            rangeForRect$ui_text = AndroidLayoutApi34.getRangeForRect$ui_text(textLayout, androidRectF, i3, composerKt$$ExternalSyntheticLambda0);
        } else {
            ImageLoader$Builder layoutHelper = textLayout.getLayoutHelper();
            if (i3 == 1) {
                graphemeClusterSegmentFinderApi29 = new CallbackWrapper(layout.getText(), textLayout.getWordIterator(), (byte) 12);
            } else {
                CharSequence text = layout.getText();
                graphemeClusterSegmentFinderApi29 = i4 >= 29 ? new GraphemeClusterSegmentFinderApi29(text, textLayout.textPaint) : new GraphemeClusterSegmentFinderUnderApi29(text);
            }
            SegmentFinder segmentFinder = graphemeClusterSegmentFinderApi29;
            int lineForVertical = layout.getLineForVertical((int) androidRectF.top);
            if (androidRectF.top <= textLayout.getLineBottom(lineForVertical) || (lineForVertical = lineForVertical + 1) < textLayout.lineCount) {
                int i5 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) androidRectF.bottom);
                if (lineForVertical2 != 0 || androidRectF.bottom >= textLayout.getLineTop(0)) {
                    int startOrEndOffsetForRectWithinLine = StaticLayoutFactory.getStartOrEndOffsetForRectWithinLine(textLayout, layout, layoutHelper, i5, androidRectF, segmentFinder, composerKt$$ExternalSyntheticLambda0, true);
                    while (true) {
                        i2 = i5;
                        if (startOrEndOffsetForRectWithinLine != -1 || i2 >= lineForVertical2) {
                            break;
                        }
                        i5 = i2 + 1;
                        startOrEndOffsetForRectWithinLine = StaticLayoutFactory.getStartOrEndOffsetForRectWithinLine(textLayout, layout, layoutHelper, i5, androidRectF, segmentFinder, composerKt$$ExternalSyntheticLambda0, true);
                    }
                    if (startOrEndOffsetForRectWithinLine == -1) {
                        rangeForRect$ui_text = null;
                    } else {
                        int i6 = lineForVertical2;
                        int startOrEndOffsetForRectWithinLine2 = StaticLayoutFactory.getStartOrEndOffsetForRectWithinLine(textLayout, layout, layoutHelper, i6, androidRectF, segmentFinder, composerKt$$ExternalSyntheticLambda0, false);
                        while (startOrEndOffsetForRectWithinLine2 == -1 && i2 < i6) {
                            i6--;
                            startOrEndOffsetForRectWithinLine2 = StaticLayoutFactory.getStartOrEndOffsetForRectWithinLine(textLayout, layout, layoutHelper, i6, androidRectF, segmentFinder, composerKt$$ExternalSyntheticLambda0, false);
                        }
                        if (startOrEndOffsetForRectWithinLine2 != -1) {
                            rangeForRect$ui_text = new int[]{segmentFinder.previousStartBoundary(startOrEndOffsetForRectWithinLine + 1), segmentFinder.nextEndBoundary(startOrEndOffsetForRectWithinLine2 - 1)};
                        }
                    }
                }
            }
        }
        return rangeForRect$ui_text == null ? TextRange.Zero : TextRangeKt.TextRange(rangeForRect$ui_text[0], rangeForRect$ui_text[1]);
    }

    public final float getWidth() {
        return Constraints.m784getMaxWidthimpl(this.constraints);
    }

    public final void paint(Canvas canvas) {
        android.graphics.Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        TextLayout textLayout = this.layout;
        if (textLayout.didExceedMaxLines) {
            nativeCanvas.save();
            nativeCanvas.clipRect(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, getWidth(), this.resolvedLineHeight);
        }
        int i = textLayout.topPadding;
        if (nativeCanvas.getClipBounds(textLayout.rect)) {
            if (i != 0) {
                nativeCanvas.translate(CropImageView.DEFAULT_ASPECT_RATIO, i);
            }
            ThreadLocal threadLocal = TextLayout_androidKt.SharedTextAndroidCanvas;
            Object textAndroidCanvas = threadLocal.get();
            if (textAndroidCanvas == null) {
                textAndroidCanvas = new TextAndroidCanvas();
                threadLocal.set(textAndroidCanvas);
            }
            TextAndroidCanvas textAndroidCanvas2 = (TextAndroidCanvas) textAndroidCanvas;
            textAndroidCanvas2._nativeCanvas = nativeCanvas;
            try {
                textLayout.layout.draw(textAndroidCanvas2);
                if (i != 0) {
                    nativeCanvas.translate(CropImageView.DEFAULT_ASPECT_RATIO, (-1.0f) * i);
                }
            } finally {
                textAndroidCanvas2._nativeCanvas = null;
            }
        }
        if (textLayout.didExceedMaxLines) {
            nativeCanvas.restore();
        }
    }

    /* renamed from: paint-LG529CI, reason: not valid java name */
    public final void m725paintLG529CI(Canvas canvas, long j, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        AndroidTextPaint androidTextPaint = this.paragraphIntrinsics.textPaint;
        byte b = androidTextPaint.backingBlendMode;
        androidTextPaint.m765setColor8_81llA(j);
        androidTextPaint.setShadow(shadow);
        androidTextPaint.setTextDecoration(textDecoration);
        androidTextPaint.setDrawStyle(drawStyle);
        androidTextPaint.m763setBlendModes9anfk8(3);
        NetworkFetcher.AnonymousClass2 anonymousClass2 = new NetworkFetcher.AnonymousClass2(1, this, AndroidParagraph.class, "paint", "paint(Landroidx/compose/ui/graphics/Canvas;)V", 0, (byte) 5);
        if (CropImageView.DEFAULT_ASPECT_RATIO == CropImageView.DEFAULT_ASPECT_RATIO) {
            anonymousClass2.invoke(canvas);
        } else {
            canvas.save();
            canvas.translate(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            anonymousClass2.invoke(canvas);
            canvas.restore();
        }
        androidTextPaint.m763setBlendModes9anfk8(b);
    }

    /* renamed from: paint-hn5TExg, reason: not valid java name */
    public final void m726painthn5TExg(Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        AndroidTextPaint androidTextPaint = this.paragraphIntrinsics.textPaint;
        byte b = androidTextPaint.backingBlendMode;
        androidTextPaint.m764setBrush12SF9DM(brush, (Float.floatToRawIntBits(getWidth()) << 32) | (Float.floatToRawIntBits(this.resolvedLineHeight) & 4294967295L), f);
        androidTextPaint.setShadow(shadow);
        androidTextPaint.setTextDecoration(textDecoration);
        androidTextPaint.setDrawStyle(drawStyle);
        androidTextPaint.m763setBlendModes9anfk8(3);
        NetworkFetcher.AnonymousClass2 anonymousClass2 = new NetworkFetcher.AnonymousClass2(1, this, AndroidParagraph.class, "paint", "paint(Landroidx/compose/ui/graphics/Canvas;)V", 0, (byte) 6);
        if (CropImageView.DEFAULT_ASPECT_RATIO == CropImageView.DEFAULT_ASPECT_RATIO) {
            anonymousClass2.invoke(canvas);
        } else {
            canvas.save();
            canvas.translate(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            anonymousClass2.invoke(canvas);
            canvas.restore();
        }
        androidTextPaint.m763setBlendModes9anfk8(b);
    }
}
