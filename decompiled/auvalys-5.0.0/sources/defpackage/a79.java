package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a79 {
    public final TextPaint a;
    public final TextUtils.TruncateAt b;
    public final boolean c;
    public final boolean d;
    public n86 e;
    public final Layout f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final Paint.FontMetricsInt l;
    public final int m;
    public final bj4[] n;
    public final Rect o = new Rect();
    public r81 p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019f A[PHI: r14
      0x019f: PHI (r14v7 int) = (r14v6 int), (r14v9 int) binds: [B:94:0x01b1, B:87:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c1  */
    /* JADX WARN: Type inference failed for: r13v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r26v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a79(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, e74 e74Var) throws Throwable {
        int i9;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutE;
        boolean z2;
        int i10;
        bj4[] bj4VarArr;
        int i11;
        int i12;
        long jA;
        int i13;
        long j;
        char c;
        Throwable th;
        int i14;
        long jA2;
        long jA3;
        int iIsFallbackLineSpacingEnabled;
        int i15;
        ?? r6;
        boolean z3;
        int i16;
        bj4 bj4Var;
        bj4 bj4Var2;
        int i17;
        this.a = textPaint;
        this.b = truncateAt;
        this.c = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicB = e79.b(i2);
        Layout.Alignment alignment = l39.a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : l39.b : l39.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z4 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, ma0.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = e74Var.a();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            if (metricsA == null || e74Var.c() > f || z4) {
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristicB;
                layoutE = hk8.e(charSequence, textPaint, iCeil, charSequence.length(), textDirectionHeuristic, alignment2, i9, truncateAt, (int) Math.ceil(d), i8, z, i4, i5, i6, i7);
                z2 = false;
            } else {
                if (iCeil < 0) {
                    hq3.a("negative width");
                }
                if (iCeil < 0) {
                    hq3.a("negative ellipsized width");
                }
                layoutE = Build.VERSION.SDK_INT >= 33 ? h4.i(charSequence, textPaint, iCeil, alignment2, metricsA, z, truncateAt, iCeil) : new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z, truncateAt, iCeil);
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristicB;
                z2 = true;
            }
            this.f = layoutE;
            Trace.endSection();
            int iMin = Math.min(layoutE.getLineCount(), i9);
            this.g = iMin;
            int i18 = iMin - 1;
            this.d = iMin >= i9 && (layoutE.getEllipsisCount(i18) > 0 || layoutE.getLineEnd(i18) != charSequence.length());
            if (layoutE.getText() instanceof Spanned) {
                CharSequence text = layoutE.getText();
                text.getClass();
                if (w22.D((Spanned) text, bj4.class) || layoutE.getText().length() <= 0) {
                    CharSequence text2 = layoutE.getText();
                    text2.getClass();
                    i10 = 0;
                    bj4VarArr = (bj4[]) ((Spanned) text2).getSpans(0, layoutE.getText().length(), bj4.class);
                }
            } else {
                bj4VarArr = null;
                i10 = 0;
            }
            this.n = bj4VarArr;
            if (bj4VarArr == null || (bj4Var2 = (bj4) rt.K0(bj4VarArr)) == null) {
                i11 = 2;
                i12 = i10;
            } else {
                if (bj4Var2.Z) {
                    i11 = 2;
                    i17 = bj4Var2.j0 == 2 ? 1 : i17;
                    i12 = i17;
                } else {
                    i11 = 2;
                }
                i17 = i10;
                i12 = i17;
            }
            int i19 = (bj4VarArr == null || (bj4Var = (bj4) rt.K0(bj4VarArr)) == null || !bj4Var.h0 || bj4Var.j0 != i11) ? i10 : 1;
            if (i12 == 0 || i19 == 0) {
                jA = e79.b;
                if (z) {
                    i13 = 33;
                } else if (z2) {
                    i13 = 33;
                    iIsFallbackLineSpacingEnabled = Build.VERSION.SDK_INT >= 33 ? ((BoringLayout) layoutE).isFallbackLineSpacingEnabled() : i10;
                    if (iIsFallbackLineSpacingEnabled != 0) {
                        TextPaint paint = layoutE.getPaint();
                        CharSequence text3 = layoutE.getText();
                        th = null;
                        c = ' ';
                        Rect rectD = y32.D(paint, text3, layoutE.getLineStart(i10), layoutE.getLineEnd(i10));
                        int lineAscent = layoutE.getLineAscent(i10);
                        j = 4294967295L;
                        int i20 = rectD.top;
                        int topPadding = i20 < lineAscent ? lineAscent - i20 : layoutE.getTopPadding();
                        i14 = 1;
                        rectD = iMin != 1 ? y32.D(paint, text3, layoutE.getLineStart(i18), layoutE.getLineEnd(i18)) : rectD;
                        int lineDescent = layoutE.getLineDescent(i18);
                        int i21 = rectD.bottom;
                        int bottomPadding = i21 > lineDescent ? i21 - lineDescent : layoutE.getBottomPadding();
                        jA2 = (topPadding == 0 && bottomPadding == 0) ? jA2 : e79.a(topPadding, bottomPadding);
                        jA3 = e79.a(i12 == 0 ? i10 : (int) (jA2 >> c), i19 == 0 ? i10 : (int) (jA2 & j));
                    }
                    jA2 = jA;
                    jA3 = e79.a(i12 == 0 ? i10 : (int) (jA2 >> c), i19 == 0 ? i10 : (int) (jA2 & j));
                } else {
                    i13 = 33;
                    StaticLayout staticLayout = (StaticLayout) layoutE;
                    int i22 = Build.VERSION.SDK_INT;
                    if (i22 >= 33) {
                        iIsFallbackLineSpacingEnabled = staticLayout.isFallbackLineSpacingEnabled();
                    } else if (i22 >= 28) {
                        iIsFallbackLineSpacingEnabled = 1;
                    }
                    if (iIsFallbackLineSpacingEnabled != 0) {
                    }
                    jA2 = jA;
                    jA3 = e79.a(i12 == 0 ? i10 : (int) (jA2 >> c), i19 == 0 ? i10 : (int) (jA2 & j));
                }
                th = null;
                c = ' ';
                j = 4294967295L;
                i14 = 1;
                jA2 = jA;
                jA3 = e79.a(i12 == 0 ? i10 : (int) (jA2 >> c), i19 == 0 ? i10 : (int) (jA2 & j));
            } else {
                jA3 = e79.b;
                jA = jA3;
                th = null;
                c = ' ';
                j = 4294967295L;
                i14 = 1;
                i13 = 33;
            }
            if (bj4VarArr != null) {
                int length2 = bj4VarArr.length;
                int iMax = i10;
                int iMax2 = iMax;
                for (int i23 = iMax2; i23 < length2; i23++) {
                    bj4 bj4Var3 = bj4VarArr[i23];
                    int i24 = bj4Var3.o0;
                    iMax = i24 < 0 ? Math.max(iMax, Math.abs(i24)) : iMax;
                    int i25 = bj4Var3.p0;
                    if (i25 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i25));
                    }
                }
                jA = (iMax == 0 && iMax2 == 0) ? e79.b : e79.a(iMax, iMax2);
            }
            this.h = Math.max((int) (jA3 >> c), (int) (jA >> c));
            this.i = Math.max((int) (jA3 & j), (int) (jA & j));
            TextPaint textPaint2 = this.a;
            bj4[] bj4VarArr2 = this.n;
            int i26 = this.g - i14;
            Layout layout = this.f;
            if (layout.getLineStart(i26) != layout.getLineEnd(i26) || bj4VarArr2 == null || bj4VarArr2.length == 0) {
                i15 = i10;
                r6 = th;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                if (bj4VarArr2.length == 0) {
                    w57.n("Array is empty.");
                    throw th;
                }
                bj4 bj4Var4 = bj4VarArr2[i10];
                int length3 = spannableString.length();
                if (i26 == 0 || !(z3 = bj4Var4.h0)) {
                    ?? r15 = bj4Var4.h0;
                    z3 = r15 == true ? 1 : 0;
                    i16 = r15;
                } else {
                    i16 = i10;
                }
                spannableString.setSpan(new bj4(bj4Var4.X, length3, i16, z3, bj4Var4.i0, bj4Var4.j0), i10, spannableString.length(), i13);
                i15 = i10;
                StaticLayout staticLayoutE = hk8.e(spannableString, textPaint2, Integer.MAX_VALUE, spannableString.length(), textDirectionHeuristic, w64.a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.c, 0, 0, 0, 0);
                Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutE.getLineAscent(i15);
                fontMetricsInt.descent = staticLayoutE.getLineDescent(i15);
                fontMetricsInt.top = staticLayoutE.getLineTop(i15);
                fontMetricsInt.bottom = staticLayoutE.getLineBottom(i15);
                r6 = fontMetricsInt;
            }
            this.m = r6 != 0 ? ((Paint.FontMetricsInt) r6).bottom - ((int) g(i18)) : i15;
            this.l = r6;
            Layout layout2 = this.f;
            this.j = n62.B(layout2, i18, layout2.getPaint());
            Layout layout3 = this.f;
            this.k = n62.C(layout3, i18, layout3.getPaint());
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final int a() {
        boolean z = this.d;
        Layout layout = this.f;
        return (z ? layout.getLineBottom(this.g - 1) : layout.getHeight()) + this.h + this.i + this.m;
    }

    public final float b(int i) {
        if (i == this.g - 1) {
            return this.j + this.k;
        }
        return 0.0f;
    }

    public final r81 c() {
        r81 r81Var = this.p;
        if (r81Var != null) {
            return r81Var;
        }
        r81 r81Var2 = new r81();
        r81Var2.X = this.f;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iB0 = rp8.b0(((Layout) r81Var2.X).getText(), '\n', length, 4);
            length = iB0 < 0 ? ((Layout) r81Var2.X).getText().length() : iB0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) r81Var2.X).getText().length());
        r81Var2.Z = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        r81Var2.Y = arrayList2;
        r81Var2.h0 = new boolean[((ArrayList) r81Var2.Z).size()];
        ((ArrayList) r81Var2.Z).size();
        this.p = r81Var2;
        return r81Var2;
    }

    public final float d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.g;
        int i3 = i2 - 1;
        Layout layout = this.f;
        if (i != i3 || (fontMetricsInt = this.l) == null) {
            return this.h + layout.getLineBottom(i) + (i == i2 + (-1) ? this.i : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final int e(int i) {
        ThreadLocal threadLocal = e79.a;
        Layout layout = this.f;
        return (layout.getEllipsisCount(i) <= 0 || this.b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final int f(int i) {
        int i2 = this.g;
        if (i2 <= 0) {
            return 0;
        }
        Layout layout = this.f;
        if (i >= layout.getText().length()) {
            return i2 - 1;
        }
        if (i <= 0) {
            return 0;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int i3 = i2 - 1;
        return lineForOffset > i3 ? i3 : lineForOffset;
    }

    public final float g(int i) {
        return d(i) - h(i);
    }

    public final float h(int i) {
        return this.f.getLineTop(i) + (i == 0 ? 0 : this.h);
    }

    public final float i(int i, boolean z) {
        return b(f(i)) + c().w(i, true, z);
    }

    public final float j(int i, boolean z) {
        return b(f(i)) + c().w(i, false, z);
    }

    public final n86 k() {
        n86 n86Var = this.e;
        if (n86Var != null) {
            return n86Var;
        }
        Layout layout = this.f;
        n86 n86Var2 = new n86(layout.getText(), layout.getText().length(), this.a.getTextLocale());
        this.e = n86Var2;
        return n86Var2;
    }
}
