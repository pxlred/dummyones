package androidx.compose.ui.text;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.android.CharSequenceCharacterIterator;
import androidx.compose.ui.text.android.LayoutIntrinsics;
import androidx.compose.ui.text.android.StaticLayoutFactory;
import androidx.compose.ui.text.android.style.LetterSpacingSpanEm;
import androidx.compose.ui.text.android.style.LetterSpacingSpanPx;
import androidx.compose.ui.text.android.style.LineHeightSpan;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import androidx.compose.ui.text.android.style.ShadowSpan;
import androidx.compose.ui.text.android.style.SkewXSpan;
import androidx.compose.ui.text.android.style.TextDecorationSpan;
import androidx.compose.ui.text.android.style.TypefaceSpan;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.TypefaceResult;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.intl.PlatformLocaleKt;
import androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt;
import androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt$NoopSpan$1;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.platform.AndroidTextPaint_androidKt;
import androidx.compose.ui.text.platform.EmojiCompatStatus;
import androidx.compose.ui.text.platform.style.DrawStyleSpan;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import androidx.datastore.core.AtomicInt;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiProcessor;
import androidx.emoji2.text.TypefaceEmojiSpan;
import coil3.size.SizeKt;
import com.google.common.math.IntMath;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda11;
import com.metrolist.music.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda20;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.network.sockets.DatagramKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import kotlin.ULong;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class AndroidParagraphIntrinsics implements ParagraphIntrinsics {
    public final int _mayHaveNewLine;
    public final List annotations;
    public final CharSequence charSequence;
    public final Density density;
    public final boolean emojiCompatProcessed;
    public final FontFamily.Resolver fontFamilyResolver;
    public final LayoutIntrinsics layoutIntrinsics;
    public final List placeholders;
    public EmojiProcessor resolvedTypefaces;
    public final TextStyle style;
    public final String text;
    public final int textDirectionHeuristic;
    public final AndroidTextPaint textPaint;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07fe  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0898 A[LOOP:6: B:436:0x0896->B:437:0x0898, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x08a9  */
    /* JADX WARN: Type inference failed for: r6v14, types: [android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AndroidParagraphIntrinsics(String str, TextStyle textStyle, List list, List list2, FontFamily.Resolver resolver, Density density, boolean z) throws Throwable {
        boolean zBooleanValue;
        int i;
        Object obj;
        HistoryScreenKt$$ExternalSyntheticLambda20 historyScreenKt$$ExternalSyntheticLambda20;
        TextForegroundStyle textForegroundStyle;
        Typeface typeface;
        boolean z2;
        CharSequence charSequence;
        float f;
        long j;
        int i2;
        TextIndent textIndent;
        ParagraphStyle paragraphStyle;
        ArrayList arrayList;
        int size;
        int i3;
        int i4;
        ArrayList arrayList2;
        SpanStyle spanStyle;
        int size2;
        int i5;
        boolean z3;
        TextIndent textIndent2;
        int size3;
        int i6;
        int i7;
        int i8;
        Density density2;
        int i9;
        long j2;
        int i10;
        PlatformParagraphStyle platformParagraphStyle;
        CharSequence charSequence2;
        PlatformParagraphStyle platformParagraphStyle2;
        Locale locale;
        this.text = str;
        this.style = textStyle;
        this.annotations = list;
        this.placeholders = list2;
        this.fontFamilyResolver = resolver;
        this.density = density;
        float density3 = density.getDensity();
        AndroidTextPaint androidTextPaint = new AndroidTextPaint(1);
        ((TextPaint) androidTextPaint).density = density3;
        androidTextPaint.textDecoration = TextDecoration.None;
        byte b = 3;
        androidTextPaint.backingBlendMode = (byte) 3;
        androidTextPaint.shadow = Shadow.None;
        this.textPaint = androidTextPaint;
        boolean hasEmojiCompat = TextRangeKt.getHasEmojiCompat(textStyle);
        SpanStyle spanStyle2 = textStyle.spanStyle;
        ParagraphStyle paragraphStyle2 = textStyle.paragraphStyle;
        if (hasEmojiCompat) {
            AtomicInt atomicInt = EmojiCompatStatus.delegate;
            AtomicInt atomicInt2 = EmojiCompatStatus.delegate;
            State fontLoadState = (State) atomicInt2.delegate;
            if (fontLoadState == null) {
                if (EmojiCompat.isConfigured()) {
                    fontLoadState = atomicInt2.getFontLoadState();
                    atomicInt2.delegate = fontLoadState;
                } else {
                    fontLoadState = AndroidTextPaint_androidKt.Falsey;
                }
            }
            zBooleanValue = ((Boolean) fontLoadState.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.emojiCompatProcessed = zBooleanValue;
        int i11 = paragraphStyle2.textDirection;
        LocaleList localeList = spanStyle2.localeList;
        if (i11 != 4) {
            if (i11 != 5) {
                if (i11 == 1) {
                    i = 0;
                } else if (i11 == 2) {
                    i = 1;
                } else {
                    if (i11 != 3 && i11 != 0) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Invalid TextDirection.");
                        throw null;
                    }
                    int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((localeList == null || (locale = ((androidx.compose.ui.text.intl.Locale) localeList.localeList.get(0)).platformLocale) == null) ? Locale.getDefault() : locale);
                    i = (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) ? 2 : 3;
                }
            }
        }
        this.textDirectionHeuristic = i;
        this._mayHaveNewLine = -1;
        HistoryScreenKt$$ExternalSyntheticLambda20 historyScreenKt$$ExternalSyntheticLambda202 = new HistoryScreenKt$$ExternalSyntheticLambda20(b, this);
        TextMotion textMotion = paragraphStyle2.textMotion;
        textMotion = textMotion == null ? TextMotion.Static : textMotion;
        androidTextPaint.setFlags(textMotion.subpixelTextPositioning ? androidTextPaint.getFlags() | 128 : androidTextPaint.getFlags() & (-129));
        int i12 = textMotion.linearity;
        if (i12 == 1) {
            androidTextPaint.setFlags(androidTextPaint.getFlags() | 64);
            androidTextPaint.setHinting(0);
        } else if (i12 == 2) {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(1);
        } else if (i12 == 3) {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(0);
        } else {
            androidTextPaint.getFlags();
        }
        int size4 = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size4) {
                obj = null;
                break;
            }
            obj = list.get(i13);
            if (((AnnotatedString.Range) obj).item instanceof SpanStyle) {
                break;
            } else {
                i13++;
            }
        }
        boolean z4 = obj != null;
        long j3 = spanStyle2.fontSize;
        FontWeight fontWeight = spanStyle2.fontWeight;
        FontStyle fontStyle = spanStyle2.fontStyle;
        String str2 = spanStyle2.fontFeatureSettings;
        LocaleList localeList2 = spanStyle2.localeList;
        TextForegroundStyle textForegroundStyle2 = spanStyle2.textForegroundStyle;
        TextGeometricTransform textGeometricTransform = spanStyle2.textGeometricTransform;
        long j4 = spanStyle2.letterSpacing;
        long jM813getTypeUIouoOA = TextUnit.m813getTypeUIouoOA(j3);
        boolean z5 = z4;
        if (TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA, 4294967296L)) {
            androidTextPaint.setTextSize(density.mo80toPxR2X_6o(j3));
        } else if (TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA, 8589934592L)) {
            androidTextPaint.setTextSize(TextUnit.m814getValueimpl(j3) * androidTextPaint.getTextSize());
        }
        FontFamily fontFamily = spanStyle2.fontFamily;
        if (fontFamily == null && fontStyle == null && fontWeight == null) {
            historyScreenKt$$ExternalSyntheticLambda20 = historyScreenKt$$ExternalSyntheticLambda202;
            textForegroundStyle = textForegroundStyle2;
        } else {
            FontWeight fontWeight2 = fontWeight == null ? FontWeight.Normal : fontWeight;
            int i14 = fontStyle != null ? fontStyle.value : 0;
            FontSynthesis fontSynthesis = spanStyle2.fontSynthesis;
            int i15 = fontSynthesis != null ? fontSynthesis.value : DatagramKt.MAX_DATAGRAM_SIZE;
            historyScreenKt$$ExternalSyntheticLambda20 = historyScreenKt$$ExternalSyntheticLambda202;
            AndroidParagraphIntrinsics androidParagraphIntrinsics = (AndroidParagraphIntrinsics) historyScreenKt$$ExternalSyntheticLambda20.f$0;
            textForegroundStyle = textForegroundStyle2;
            TypefaceResult typefaceResultM753resolveDPcqOEQ = ((FontFamilyResolverImpl) androidParagraphIntrinsics.fontFamilyResolver).m753resolveDPcqOEQ(fontFamily, fontWeight2, i14, i15);
            if (typefaceResultM753resolveDPcqOEQ instanceof TypefaceResult.Immutable) {
                Object obj2 = ((TypefaceResult.Immutable) typefaceResultM753resolveDPcqOEQ).value;
                obj2.getClass();
                typeface = (Typeface) obj2;
            } else {
                EmojiProcessor emojiProcessor = new EmojiProcessor(typefaceResultM753resolveDPcqOEQ, androidParagraphIntrinsics.resolvedTypefaces);
                androidParagraphIntrinsics.resolvedTypefaces = emojiProcessor;
                Object obj3 = emojiProcessor.mGlyphChecker;
                obj3.getClass();
                typeface = (Typeface) obj3;
            }
            androidTextPaint.setTypeface(typeface);
        }
        if (localeList2 != null) {
            LocaleList localeList3 = LocaleList.Empty;
            if (!localeList2.equals(PlatformLocaleKt.platformLocaleDelegate.getCurrent())) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(localeList2, 10));
                Iterator it = localeList2.localeList.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((androidx.compose.ui.text.intl.Locale) it.next()).platformLocale);
                }
                Locale[] localeArr = (Locale[]) arrayList3.toArray(new Locale[0]);
                androidTextPaint.setTextLocales(new android.os.LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
            }
        }
        if (str2 != null && !str2.equals("")) {
            androidTextPaint.setFontFeatureSettings(str2);
        }
        if (textGeometricTransform != null && !textGeometricTransform.equals(TextGeometricTransform.None)) {
            androidTextPaint.setTextScaleX(androidTextPaint.getTextScaleX() * textGeometricTransform.scaleX);
            androidTextPaint.setTextSkewX(androidTextPaint.getTextSkewX() + textGeometricTransform.skewX);
        }
        androidTextPaint.m765setColor8_81llA(textForegroundStyle.mo768getColor0d7_KjU());
        androidTextPaint.m764setBrush12SF9DM(textForegroundStyle.getBrush(), 9205357640488583168L, textForegroundStyle.getAlpha());
        androidTextPaint.setShadow(spanStyle2.shadow);
        androidTextPaint.setTextDecoration(spanStyle2.textDecoration);
        androidTextPaint.setDrawStyle(spanStyle2.drawStyle);
        if (TextUnitType.m816equalsimpl0(TextUnit.m813getTypeUIouoOA(j4), 4294967296L) && TextUnit.m814getValueimpl(j4) != CropImageView.DEFAULT_ASPECT_RATIO) {
            float textScaleX = androidTextPaint.getTextScaleX() * androidTextPaint.getTextSize();
            float fMo80toPxR2X_6o = density.mo80toPxR2X_6o(j4);
            if (textScaleX != CropImageView.DEFAULT_ASPECT_RATIO) {
                androidTextPaint.setLetterSpacing(fMo80toPxR2X_6o / textScaleX);
            }
        } else if (TextUnitType.m816equalsimpl0(TextUnit.m813getTypeUIouoOA(j4), 8589934592L)) {
            androidTextPaint.setLetterSpacing(TextUnit.m814getValueimpl(j4));
        }
        long j5 = spanStyle2.background;
        BaselineShift baselineShift = spanStyle2.baselineShift;
        boolean z6 = z5 && TextUnitType.m816equalsimpl0(TextUnit.m813getTypeUIouoOA(j4), 4294967296L) && TextUnit.m814getValueimpl(j4) != CropImageView.DEFAULT_ASPECT_RATIO;
        Rgb rgb = ColorSpaces.Unspecified;
        boolean z7 = (ULong.m1869equalsimpl0(j5, ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb)) || ULong.m1869equalsimpl0(j5, 0L)) ? false : true;
        if (baselineShift != null) {
            float f2 = baselineShift.multiplier;
            z2 = Math.abs(f2) <= Float.MAX_VALUE && f2 != CropImageView.DEFAULT_ASPECT_RATIO;
        }
        SpanStyle spanStyle3 = (z6 || z7 || z2) ? new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, z6 ? j4 : IntMath.pack(0L, Float.NaN), z2 ? baselineShift : null, (TextGeometricTransform) null, (LocaleList) null, z7 ? j5 : ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb), (TextDecoration) null, (Shadow) null, 63103) : null;
        List list3 = this.annotations;
        if (spanStyle3 != null) {
            int size5 = list3.size() + 1;
            ArrayList arrayList4 = new ArrayList(size5);
            int i16 = 0;
            while (i16 < size5) {
                arrayList4.add(i16 == 0 ? new AnnotatedString.Range(0, this.text.length(), spanStyle3) : (AnnotatedString.Range) this.annotations.get(i16 - 1));
                i16++;
            }
            list3 = arrayList4;
        }
        String str3 = this.text;
        float textSize = this.textPaint.getTextSize();
        TextStyle textStyle2 = this.style;
        List list4 = this.placeholders;
        Density density4 = this.density;
        boolean z8 = this.emojiCompatProcessed;
        String str4 = this.text;
        if (this._mayHaveNewLine == -1) {
            this._mayHaveNewLine = (str4.length() > 512 || StringsKt.contains$default(str4, '\n')) ? 1 : 0;
        }
        AndroidParagraphHelper_androidKt$NoopSpan$1 androidParagraphHelper_androidKt$NoopSpan$1 = AndroidParagraphHelper_androidKt.NoopSpan;
        if (z8 && EmojiCompat.isConfigured()) {
            PlatformTextStyle platformTextStyle = textStyle2.platformStyle;
            EmojiSupportMatch emojiSupportMatch = (platformTextStyle == null || (platformParagraphStyle2 = platformTextStyle.paragraphStyle) == null) ? null : new EmojiSupportMatch(platformParagraphStyle2.emojiSupportMatch);
            CharSequence charSequenceProcess = EmojiCompat.get().process(0, str3.length(), (emojiSupportMatch != null && emojiSupportMatch.value == 2) ? 1 : 0, str3);
            charSequenceProcess.getClass();
            charSequence = charSequenceProcess;
        } else {
            charSequence = str3;
        }
        if (list3.isEmpty() && list4.isEmpty() && Intrinsics.areEqual(textStyle2.paragraphStyle.textIndent, TextIndent.None)) {
            charSequence2 = charSequence;
            if ((textStyle2.paragraphStyle.lineHeight & 1095216660480L) != 0) {
            }
        } else {
            SpannableString spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
            SpanStyle spanStyle4 = textStyle2.spanStyle;
            ParagraphStyle paragraphStyle3 = textStyle2.paragraphStyle;
            if (Intrinsics.areEqual(spanStyle4.textDecoration, TextDecoration.Underline)) {
                spannableString.setSpan(AndroidParagraphHelper_androidKt.NoopSpan, 0, str3.length(), 33);
            }
            PlatformTextStyle platformTextStyle2 = textStyle2.platformStyle;
            if (((platformTextStyle2 == null || (platformParagraphStyle = platformTextStyle2.paragraphStyle) == null) ? false : platformParagraphStyle.includeFontPadding) && paragraphStyle3.lineHeightStyle == null) {
                float fM869resolveLineHeightInPxo2QH7mI = SizeKt.m869resolveLineHeightInPxo2QH7mI(paragraphStyle3.lineHeight, textSize, density4);
                if (!Float.isNaN(fM869resolveLineHeightInPxo2QH7mI)) {
                    spannableString.setSpan(new LineHeightSpan(fM869resolveLineHeightInPxo2QH7mI), 0, spannableString.length(), 33);
                }
                f = Float.MAX_VALUE;
                j = 1095216660480L;
            } else {
                LineHeightStyle lineHeightStyle = paragraphStyle3.lineHeightStyle;
                lineHeightStyle = lineHeightStyle == null ? LineHeightStyle.Default : lineHeightStyle;
                f = Float.MAX_VALUE;
                j = 1095216660480L;
                float fM869resolveLineHeightInPxo2QH7mI2 = SizeKt.m869resolveLineHeightInPxo2QH7mI(paragraphStyle3.lineHeight, textSize, density4);
                if (!Float.isNaN(fM869resolveLineHeightInPxo2QH7mI2)) {
                    int length = (spannableString.length() == 0 || StringsKt.last(spannableString) == '\n') ? spannableString.length() + 1 : spannableString.length();
                    int i17 = lineHeightStyle.trim;
                    i2 = 0;
                    spannableString.setSpan(new LineHeightStyleSpan(fM869resolveLineHeightInPxo2QH7mI2, length, (i17 & 1) > 0, (i17 & 16) > 0, lineHeightStyle.alignment, lineHeightStyle.mode), 0, spannableString.length(), 33);
                }
                textIndent = paragraphStyle3.textIndent;
                if (textIndent == null) {
                    long j6 = textIndent.firstLine;
                    long j7 = textIndent.restLine;
                    int i18 = i2;
                    if ((TextUnit.m812equalsimpl0(j6, IntMath.getSp(i18)) && TextUnit.m812equalsimpl0(j7, IntMath.getSp(i18))) || (j6 & j) == 0 || (j7 & j) == 0) {
                        paragraphStyle = paragraphStyle3;
                    } else {
                        long jM813getTypeUIouoOA2 = TextUnit.m813getTypeUIouoOA(j6);
                        float fMo80toPxR2X_6o2 = TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA2, 4294967296L) ? density4.mo80toPxR2X_6o(j6) : TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA2, 8589934592L) ? TextUnit.m814getValueimpl(j6) * textSize : 0.0f;
                        long jM813getTypeUIouoOA3 = TextUnit.m813getTypeUIouoOA(j7);
                        paragraphStyle = paragraphStyle3;
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fMo80toPxR2X_6o2), (int) Math.ceil(TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA3, 4294967296L) ? density4.mo80toPxR2X_6o(j7) : TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA3, 8589934592L) ? TextUnit.m814getValueimpl(j7) * textSize : 0.0f)), 0, spannableString.length(), 33);
                    }
                } else {
                    paragraphStyle = paragraphStyle3;
                }
                arrayList = new ArrayList(list3.size());
                size = list3.size();
                for (i3 = 0; i3 < size; i3++) {
                    AnnotatedString.Range range = (AnnotatedString.Range) list3.get(i3);
                    Object obj4 = range.item;
                    if (obj4 instanceof SpanStyle) {
                        SpanStyle spanStyle5 = (SpanStyle) obj4;
                        if (spanStyle5.fontFamily != null || spanStyle5.fontStyle != null || spanStyle5.fontWeight != null || ((SpanStyle) obj4).fontSynthesis != null) {
                            arrayList.add(range);
                        }
                    }
                }
                SpanStyle spanStyle6 = textStyle2.spanStyle;
                FontFamily fontFamily2 = spanStyle6.fontFamily;
                SpanStyle spanStyle7 = (fontFamily2 != null && spanStyle6.fontStyle == null && spanStyle6.fontWeight == null && spanStyle6.fontSynthesis == null) ? null : new SpanStyle(0L, 0L, spanStyle6.fontWeight, spanStyle6.fontStyle, spanStyle6.fontSynthesis, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65475);
                AlbumMenuKt$$ExternalSyntheticLambda11 albumMenuKt$$ExternalSyntheticLambda11 = new AlbumMenuKt$$ExternalSyntheticLambda11(spannableString, historyScreenKt$$ExternalSyntheticLambda20, (byte) 7);
                if (arrayList.size() <= 1) {
                    int size6 = arrayList.size();
                    int i19 = size6 * 2;
                    int[] iArr = new int[i19];
                    int size7 = arrayList.size();
                    for (int i20 = 0; i20 < size7; i20++) {
                        AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList.get(i20);
                        iArr[i20] = range2.start;
                        iArr[i20 + size6] = range2.end;
                    }
                    if (i19 > 1) {
                        Arrays.sort(iArr);
                    }
                    if (i19 == 0) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1("Array is empty.");
                        throw null;
                    }
                    int i21 = iArr[0];
                    int i22 = 0;
                    while (i22 < i19) {
                        int i23 = iArr[i22];
                        if (i23 == i21) {
                            i4 = i22;
                            arrayList2 = arrayList;
                            spanStyle = spanStyle7;
                        } else {
                            int size8 = arrayList.size();
                            SpanStyle spanStyleMerge = spanStyle7;
                            int i24 = 0;
                            while (i24 < size8) {
                                int i25 = i22;
                                AnnotatedString.Range range3 = (AnnotatedString.Range) arrayList.get(i24);
                                ArrayList arrayList5 = arrayList;
                                int i26 = range3.start;
                                SpanStyle spanStyle8 = spanStyle7;
                                int i27 = range3.end;
                                if (i26 != i27 && AnnotatedStringKt.intersect(i21, i23, i26, i27)) {
                                    SpanStyle spanStyle9 = (SpanStyle) range3.item;
                                    spanStyleMerge = spanStyleMerge != null ? spanStyleMerge.merge(spanStyle9) : spanStyle9;
                                }
                                i24++;
                                arrayList = arrayList5;
                                i22 = i25;
                                spanStyle7 = spanStyle8;
                            }
                            i4 = i22;
                            arrayList2 = arrayList;
                            spanStyle = spanStyle7;
                            if (spanStyleMerge != null) {
                                albumMenuKt$$ExternalSyntheticLambda11.invoke(spanStyleMerge, Integer.valueOf(i21), Integer.valueOf(i23));
                            }
                            i21 = i23;
                        }
                        i22 = i4 + 1;
                        arrayList = arrayList2;
                        spanStyle7 = spanStyle;
                    }
                } else if (!arrayList.isEmpty()) {
                    SpanStyle spanStyle10 = (SpanStyle) ((AnnotatedString.Range) arrayList.get(0)).item;
                    albumMenuKt$$ExternalSyntheticLambda11.invoke(spanStyle7 != null ? spanStyle7.merge(spanStyle10) : spanStyle10, Integer.valueOf(((AnnotatedString.Range) arrayList.get(0)).start), Integer.valueOf(((AnnotatedString.Range) arrayList.get(0)).end));
                }
                size2 = list3.size();
                i5 = 0;
                z3 = false;
                while (i5 < size2) {
                    AnnotatedString.Range range4 = (AnnotatedString.Range) list3.get(i5);
                    Object obj5 = range4.item;
                    if (obj5 instanceof SpanStyle) {
                        int i28 = range4.start;
                        int i29 = range4.end;
                        if (i28 < 0 || i28 >= spannableString.length() || i29 <= i28 || i29 > spannableString.length()) {
                            i7 = size2;
                            i8 = i5;
                            density2 = density4;
                        } else {
                            SpanStyle spanStyle11 = (SpanStyle) obj5;
                            long j8 = spanStyle11.letterSpacing;
                            BaselineShift baselineShift2 = spanStyle11.baselineShift;
                            TextForegroundStyle textForegroundStyle3 = spanStyle11.textForegroundStyle;
                            if (baselineShift2 != null) {
                                float f3 = baselineShift2.multiplier;
                                if (Math.abs(f3) > f || f3 == CropImageView.DEFAULT_ASPECT_RATIO) {
                                    i7 = size2;
                                } else {
                                    i7 = size2;
                                    spannableString.setSpan(new SkewXSpan(f3, (byte) 1), i28, i29, 33);
                                }
                                int i30 = i5;
                                SizeKt.m871setColorRPmYEkk(spannableString, textForegroundStyle3.mo768getColor0d7_KjU(), i28, i29);
                                Brush brush = textForegroundStyle3.getBrush();
                                float alpha = textForegroundStyle3.getAlpha();
                                if (brush != null) {
                                    if (brush instanceof SolidColor) {
                                        SizeKt.m871setColorRPmYEkk(spannableString, ((SolidColor) brush).value, i28, i29);
                                    } else {
                                        spannableString.setSpan(new ShaderBrushSpan((ShaderBrush) brush, alpha), i28, i29, 33);
                                    }
                                }
                                TextDecoration textDecoration = spanStyle11.textDecoration;
                                if (textDecoration != null) {
                                    int i31 = textDecoration.mask;
                                    TextDecorationSpan textDecorationSpan = new TextDecorationSpan((i31 | 1) == i31, (i31 | 2) == i31);
                                    i9 = 33;
                                    spannableString.setSpan(textDecorationSpan, i28, i29, 33);
                                } else {
                                    i9 = 33;
                                }
                                Density density5 = density4;
                                SizeKt.m872setFontSizeKmRG4DE(spannableString, spanStyle11.fontSize, density5, i28, i29);
                                density2 = density5;
                                String str5 = spanStyle11.fontFeatureSettings;
                                if (str5 != null) {
                                    spannableString.setSpan(new TypefaceSpan((byte) 1, str5), i28, i29, i9);
                                }
                                TextGeometricTransform textGeometricTransform2 = spanStyle11.textGeometricTransform;
                                if (textGeometricTransform2 != null) {
                                    spannableString.setSpan(new ScaleXSpan(textGeometricTransform2.scaleX), i28, i29, i9);
                                    spannableString.setSpan(new SkewXSpan(textGeometricTransform2.skewX, (byte) 0), i28, i29, i9);
                                }
                                SizeKt.setLocaleList(spannableString, spanStyle11.localeList, i28, i29);
                                long j9 = spanStyle11.background;
                                if (j9 != 16) {
                                    spannableString.setSpan(new BackgroundColorSpan(ColorKt.m498toArgb8_81llA(j9)), i28, i29, 33);
                                }
                                Shadow shadow = spanStyle11.shadow;
                                if (shadow != null) {
                                    long j10 = shadow.offset;
                                    j2 = j8;
                                    int iM498toArgb8_81llA = ColorKt.m498toArgb8_81llA(shadow.color);
                                    i8 = i30;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                                    float f4 = shadow.blurRadius;
                                    ShadowSpan shadowSpan = new ShadowSpan(iM498toArgb8_81llA, fIntBitsToFloat, fIntBitsToFloat2, f4 == CropImageView.DEFAULT_ASPECT_RATIO ? Float.MIN_VALUE : f4);
                                    i10 = 33;
                                    spannableString.setSpan(shadowSpan, i28, i29, 33);
                                } else {
                                    j2 = j8;
                                    i8 = i30;
                                    i10 = 33;
                                }
                                DrawStyle drawStyle = spanStyle11.drawStyle;
                                if (drawStyle != null) {
                                    spannableString.setSpan(new DrawStyleSpan(drawStyle), i28, i29, i10);
                                }
                                if (TextUnitType.m816equalsimpl0(TextUnit.m813getTypeUIouoOA(j2), 4294967296L) || TextUnitType.m816equalsimpl0(TextUnit.m813getTypeUIouoOA(j2), 8589934592L)) {
                                    z3 = true;
                                }
                            }
                        }
                    }
                    density4 = density2;
                    i5 = i8 + 1;
                    size2 = i7;
                }
                Density density6 = density4;
                if (z3) {
                    int size9 = list3.size();
                    for (int i32 = 0; i32 < size9; i32++) {
                        AnnotatedString.Range range5 = (AnnotatedString.Range) list3.get(i32);
                        AnnotatedString.Annotation annotation = (AnnotatedString.Annotation) range5.item;
                        if (annotation instanceof SpanStyle) {
                            int i33 = range5.start;
                            int i34 = range5.end;
                            if (i33 >= 0 && i33 < spannableString.length() && i34 > i33 && i34 <= spannableString.length()) {
                                long j11 = ((SpanStyle) annotation).letterSpacing;
                                long jM813getTypeUIouoOA4 = TextUnit.m813getTypeUIouoOA(j11);
                                Object letterSpacingSpanPx = TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA4, 4294967296L) ? new LetterSpacingSpanPx(density6.mo80toPxR2X_6o(j11)) : TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA4, 8589934592L) ? new LetterSpacingSpanEm(TextUnit.m814getValueimpl(j11)) : null;
                                if (letterSpacingSpanPx != null) {
                                    spannableString.setSpan(letterSpacingSpanPx, i33, i34, 33);
                                }
                            }
                        }
                    }
                }
                textIndent2 = paragraphStyle.textIndent;
                if (textIndent2 != null) {
                    long j12 = textIndent2.firstLine;
                    long jM813getTypeUIouoOA5 = TextUnit.m813getTypeUIouoOA(j12);
                    if (TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA5, 4294967296L)) {
                        density6.mo80toPxR2X_6o(j12);
                    } else if (TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA5, 8589934592L)) {
                        TextUnit.m814getValueimpl(j12);
                    }
                }
                size3 = list3.size();
                for (i6 = 0; i6 < size3; i6++) {
                    Object obj6 = ((AnnotatedString.Range) list3.get(i6)).item;
                }
                charSequence2 = spannableString;
                if (list4.size() > 0) {
                    AnnotatedString.Range range6 = (AnnotatedString.Range) list4.get(0);
                    if (range6.item != null) {
                        PathKt$$ExternalSyntheticBUOutline0.m();
                        throw null;
                    }
                    for (Object obj7 : spannableString.getSpans(range6.start, range6.end, TypefaceEmojiSpan.class)) {
                        spannableString.removeSpan((TypefaceEmojiSpan) obj7);
                    }
                    throw null;
                }
            }
            i2 = 0;
            textIndent = paragraphStyle3.textIndent;
            if (textIndent == null) {
            }
            arrayList = new ArrayList(list3.size());
            size = list3.size();
            while (i3 < size) {
            }
            SpanStyle spanStyle62 = textStyle2.spanStyle;
            FontFamily fontFamily22 = spanStyle62.fontFamily;
            if (fontFamily22 != null) {
                AlbumMenuKt$$ExternalSyntheticLambda11 albumMenuKt$$ExternalSyntheticLambda112 = new AlbumMenuKt$$ExternalSyntheticLambda11(spannableString, historyScreenKt$$ExternalSyntheticLambda20, (byte) 7);
                if (arrayList.size() <= 1) {
                }
                size2 = list3.size();
                i5 = 0;
                z3 = false;
                while (i5 < size2) {
                }
                Density density62 = density4;
                if (z3) {
                }
                textIndent2 = paragraphStyle.textIndent;
                if (textIndent2 != null) {
                }
                size3 = list3.size();
                while (i6 < size3) {
                }
                charSequence2 = spannableString;
                if (list4.size() > 0) {
                }
            }
        }
        this.charSequence = charSequence2;
        this.layoutIntrinsics = new LayoutIntrinsics(charSequence2, this.textPaint, this.textDirectionHeuristic);
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final boolean getHasStaleResolvedFonts() {
        EmojiProcessor emojiProcessor = this.resolvedTypefaces;
        if (emojiProcessor != null ? emojiProcessor.isStaleResolvedFont() : false) {
            return true;
        }
        if (!this.emojiCompatProcessed && TextRangeKt.getHasEmojiCompat(this.style)) {
            AtomicInt atomicInt = EmojiCompatStatus.delegate;
            AtomicInt atomicInt2 = EmojiCompatStatus.delegate;
            State fontLoadState = (State) atomicInt2.delegate;
            if (fontLoadState == null) {
                if (EmojiCompat.isConfigured()) {
                    fontLoadState = atomicInt2.getFontLoadState();
                    atomicInt2.delegate = fontLoadState;
                } else {
                    fontLoadState = AndroidTextPaint_androidKt.Falsey;
                }
            }
            if (((Boolean) fontLoadState.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float getMaxIntrinsicWidth() {
        return this.layoutIntrinsics.getMaxIntrinsicWidth();
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float getMinIntrinsicWidth() {
        LayoutIntrinsics layoutIntrinsics = this.layoutIntrinsics;
        float f = layoutIntrinsics._minIntrinsicWidth;
        TextPaint textPaint = layoutIntrinsics.textPaint;
        if (!Float.isNaN(f)) {
            return layoutIntrinsics._minIntrinsicWidth;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = layoutIntrinsics.charSequence;
        lineInstance.setText(new CharSequenceCharacterIterator(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, StaticLayoutFactory.IntRangeComparator);
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new IntRange(i, next, 1));
            } else {
                IntRange intRange = (IntRange) priorityQueue.peek();
                if (intRange != null && intRange.last - intRange.first < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new IntRange(i, next, 1));
                }
            }
            i = next;
        }
        boolean zIsEmpty = priorityQueue.isEmpty();
        float desiredWidth = CropImageView.DEFAULT_ASPECT_RATIO;
        if (!zIsEmpty) {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1();
                return CropImageView.DEFAULT_ASPECT_RATIO;
            }
            IntRange intRange2 = (IntRange) it.next();
            desiredWidth = Layout.getDesiredWidth(layoutIntrinsics.getCharSequenceForIntrinsicWidth(), intRange2.first, intRange2.last, textPaint);
            while (it.hasNext()) {
                IntRange intRange3 = (IntRange) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(layoutIntrinsics.getCharSequenceForIntrinsicWidth(), intRange3.first, intRange3.last, textPaint));
            }
        }
        layoutIntrinsics._minIntrinsicWidth = desiredWidth;
        return desiredWidth;
    }
}
