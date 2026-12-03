package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.LineHeightSpan;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nj {
    public final rj a;
    public final int b;
    public final long c;
    public final a79 d;
    public final CharSequence e;
    public final float f;
    public final List g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02e9  */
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
    /* JADX WARN: Type inference failed for: r1v18, types: [c08[]] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r4v22, types: [c08] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nj(rj rjVar, int i, int i2, long j) {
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
        a79 a79VarA;
        int i15;
        nj njVar;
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
        CharSequence charSequence2 = rjVar.l0;
        this.a = rjVar;
        this.b = i;
        this.c = j;
        if (qi1.i(j) != 0 || qi1.j(j) != 0) {
            hq3.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i < 1) {
            hq3.a("maxLines should be greater than 0");
        }
        Spanned spanned = charSequence2 instanceof Spanned ? (Spanned) charSequence2 : null;
        if (spanned != null) {
            spanned.nextSpanTransition(-1, spanned.length(), LineHeightSpan.class);
            spanned.length();
        }
        b89 b89Var = rjVar.Y;
        if (i2 == 2) {
            i3 = 0;
            if (!e89.a(b89Var.a.h, hk8.h(0))) {
                truncateAt = null;
                truncateAt = null;
                truncateAt = null;
                truncateAt = null;
                truncateAt = null;
                truncateAt = null;
                if (!e89.a(b89Var.a.h, hk8.m(0L, Float.NaN)) && (i19 = b89Var.b.a) != 0 && i19 != 5 && i19 != 4 && charSequence2.length() != 0) {
                    Spannable spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : null;
                    spannableString = spannableString == null ? new SpannableString(charSequence2) : spannableString;
                    if (!w22.D(spannableString, oo3.class)) {
                        spannableString.setSpan(new oo3(), spannableString.length() - 1, spannableString.length() - 1, 33);
                    }
                    charSequence2 = spannableString;
                }
            }
            CharSequence charSequence3 = charSequence2;
            this.e = charSequence3;
            s76 s76Var = b89Var.b;
            ke8 ke8Var = b89Var.a;
            int i20 = s76Var.a;
            int i21 = i20 != 1 ? 3 : i20 == 2 ? 4 : i20 == 3 ? 2 : (i20 != 5 && i20 == 6) ? 1 : i3;
            int i22 = i20 != 4 ? 1 : i3;
            int i23 = s76Var.h != 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : i3;
            int i24 = s76Var.g;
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
                a79VarA = a(i12, i22, truncateAt2, i14, i23, i9, i11, i10, charSequence3);
                Layout layout2 = a79VarA.f;
                i15 = i12;
                if (Build.VERSION.SDK_INT >= 35 || rjVar.k0.getLetterSpacing() == 0.0f || (!(i2 == 4 || i2 == 5) || layout2.getEllipsisCount(0) <= 0)) {
                    njVar = this;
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
                    njVar = this;
                    i16 = i;
                    i17 = i15;
                    a79VarA = njVar.a(i17, i22, truncateAt2, i16, i23, i9, i11, i10, TextUtils.concat(charSequenceArr));
                }
                int i25 = a79VarA.g;
                if (i2 != i18 || a79VarA.a() <= qi1.g(j) || i16 <= i13) {
                    njVar.d = a79VarA;
                } else {
                    int iG = qi1.g(j);
                    int i26 = 0;
                    while (true) {
                        if (i26 >= i25) {
                            break;
                        }
                        if (a79VarA.d(i26) > iG) {
                            i25 = i26;
                            break;
                        }
                        i26++;
                    }
                    if (i25 >= 0 && i25 != njVar.b) {
                        a79VarA = njVar.a(i17, i22, truncateAt2, i25 < 1 ? 1 : i25, i23, i9, i11, i10, njVar.e);
                    }
                    njVar.d = a79VarA;
                }
                layout = a79VarA.f;
                njVar.f = a79VarA.a();
                a79VarA.a();
                njVar.a.k0.c(ke8Var.a.b(), (Float.floatToRawIntBits(njVar.f) & 4294967295L) | (Float.floatToRawIntBits(njVar.d()) << c), ke8Var.a.u());
                if (layout.getText() instanceof Spanned) {
                    CharSequence text = layout.getText();
                    text.getClass();
                    Spanned spanned2 = (Spanned) text;
                    if (spanned2.nextSpanTransition(-1, spanned2.length(), c08.class) != spanned2.length()) {
                        CharSequence text2 = layout.getText();
                        text2.getClass();
                        r1 = (c08[]) ((Spanned) text2).getSpans(0, layout.getText().length(), c08.class);
                    }
                } else {
                    r1 = truncateAt;
                }
                if (r1 != null) {
                    for (?? r0 : r1) {
                        r0.Z.setValue(new f68((Float.floatToRawIntBits(njVar.f) & 4294967295L) | (Float.floatToRawIntBits(njVar.d()) << c)));
                    }
                }
                charSequence = njVar.e;
                if (charSequence instanceof Spanned) {
                    Spanned spanned3 = (Spanned) charSequence;
                    Object[] spans = spanned3.getSpans(0, charSequence.length(), xd6.class);
                    ArrayList arrayList = new ArrayList(spans.length);
                    int length = spans.length;
                    int i27 = 0;
                    ?? r18 = truncateAt;
                    while (i27 < length) {
                        xd6 xd6Var = (xd6) spans[i27];
                        int spanStart = spanned3.getSpanStart(xd6Var);
                        int spanEnd = spanned3.getSpanEnd(xd6Var);
                        int iF = njVar.d.f(spanStart);
                        boolean z2 = iF >= njVar.b;
                        if (njVar.d.f.getEllipsisCount(iF) > 0) {
                            z = spanEnd > njVar.d.f.getEllipsisStart(iF) + njVar.d.f.getLineStart(iF);
                        }
                        boolean z3 = spanEnd > njVar.d.e(iF);
                        if (z || z3) {
                            obj = r18;
                        } else {
                            if (!z2) {
                                boolean z4 = njVar.d.f.getParagraphDirection(iF) == 1;
                                boolean zIsRtlCharAt = njVar.d.f.isRtlCharAt(spanStart);
                                if (z4 && !zIsRtlCharAt) {
                                    njVar.d.i(spanStart, false);
                                    xd6Var.b();
                                    throw r18;
                                }
                                if (z4 && zIsRtlCharAt) {
                                    njVar.d.j(spanStart, false);
                                    xd6Var.b();
                                    throw r18;
                                }
                                a79 a79Var = njVar.d;
                                if (zIsRtlCharAt) {
                                    a79Var.i(spanStart, false);
                                    xd6Var.b();
                                    throw r18;
                                }
                                a79Var.j(spanStart, false);
                                xd6Var.b();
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
                    list = ge2.X;
                }
                njVar.g = list;
            }
            i11 = i7;
            i13 = 1;
            c = ' ';
            truncateAt2 = TextUtils.TruncateAt.END;
            i12 = i21;
            i14 = i;
            a79VarA = a(i12, i22, truncateAt2, i14, i23, i9, i11, i10, charSequence3);
            Layout layout22 = a79VarA.f;
            i15 = i12;
            if (Build.VERSION.SDK_INT >= 35) {
                njVar = this;
                i16 = i;
                i17 = i15;
                i18 = 2;
            }
            int i252 = a79VarA.g;
            if (i2 != i18) {
                njVar.d = a79VarA;
            }
            layout = a79VarA.f;
            njVar.f = a79VarA.a();
            a79VarA.a();
            njVar.a.k0.c(ke8Var.a.b(), (Float.floatToRawIntBits(njVar.f) & 4294967295L) | (Float.floatToRawIntBits(njVar.d()) << c), ke8Var.a.u());
            if (layout.getText() instanceof Spanned) {
            }
            if (r1 != null) {
            }
            charSequence = njVar.e;
            if (charSequence instanceof Spanned) {
            }
            njVar.g = list;
        }
        i3 = 0;
        truncateAt = null;
        CharSequence charSequence32 = charSequence2;
        this.e = charSequence32;
        s76 s76Var2 = b89Var.b;
        ke8 ke8Var2 = b89Var.a;
        int i202 = s76Var2.a;
        if (i202 != 1) {
        }
        if (i202 != 4) {
        }
        if (s76Var2.h != 2) {
        }
        int i242 = s76Var2.g;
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
        a79VarA = a(i12, i22, truncateAt2, i14, i23, i9, i11, i10, charSequence32);
        Layout layout222 = a79VarA.f;
        i15 = i12;
        if (Build.VERSION.SDK_INT >= 35) {
        }
        int i2522 = a79VarA.g;
        if (i2 != i18) {
        }
        layout = a79VarA.f;
        njVar.f = a79VarA.a();
        a79VarA.a();
        njVar.a.k0.c(ke8Var2.a.b(), (Float.floatToRawIntBits(njVar.f) & 4294967295L) | (Float.floatToRawIntBits(njVar.d()) << c), ke8Var2.a.u());
        if (layout.getText() instanceof Spanned) {
        }
        if (r1 != null) {
        }
        charSequence = njVar.e;
        if (charSequence instanceof Spanned) {
        }
        njVar.g = list;
    }

    public final a79 a(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        ne6 ne6Var;
        float fD = d();
        rj rjVar = this.a;
        pl plVar = rjVar.k0;
        int i8 = rjVar.p0;
        e74 e74Var = rjVar.m0;
        b89 b89Var = rjVar.Y;
        oj ojVar = pj.a;
        bf6 bf6Var = b89Var.c;
        return new a79(charSequence, fD, plVar, i, truncateAt, i8, (bf6Var == null || (ne6Var = bf6Var.b) == null) ? false : ne6Var.a, i3, i5, i6, i7, i4, i2, e74Var);
    }

    public final float b(int i) {
        a79 a79Var = this.d;
        return a79Var.h + ((i != a79Var.g + (-1) || a79Var.l == null) ? a79Var.f.getLineBaseline(i) : a79Var.h(i) - r0.ascent) + 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(qc7 qc7Var, int i, w57 w57Var) {
        rt7 r63Var;
        int i2;
        int[] iArrF;
        RectF rectFQ = m52.Q(qc7Var);
        int i3 = (i != 0 && i == 1) ? 1 : 0;
        w0 w0Var = new w0(w57Var, (byte) 2);
        a79 a79Var = this.d;
        Layout layout = a79Var.f;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 34) {
            iArrF = y3.f(a79Var, rectFQ, i3, w0Var);
        } else {
            r81 r81VarC = a79Var.c();
            if (i3 == 1) {
                r63Var = new h1a(layout.getText(), a79Var.k());
            } else {
                CharSequence text = layout.getText();
                r63Var = i4 >= 29 ? new r63(text, a79Var.a) : new s63(text);
            }
            rt7 rt7Var = r63Var;
            int lineForVertical = layout.getLineForVertical((int) rectFQ.top);
            if (rectFQ.top <= a79Var.d(lineForVertical) || (lineForVertical = lineForVertical + 1) < a79Var.g) {
                int i5 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) rectFQ.bottom);
                if (lineForVertical2 != 0 || rectFQ.bottom >= a79Var.h(0)) {
                    int iF = un9.f(a79Var, layout, r81VarC, i5, rectFQ, rt7Var, w0Var, true);
                    while (true) {
                        i2 = i5;
                        if (iF != -1 || i2 >= lineForVertical2) {
                            break;
                        }
                        i5 = i2 + 1;
                        iF = un9.f(a79Var, layout, r81VarC, i5, rectFQ, rt7Var, w0Var, true);
                    }
                    if (iF == -1) {
                        iArrF = null;
                    } else {
                        int i6 = lineForVertical2;
                        int iF2 = un9.f(a79Var, layout, r81VarC, i6, rectFQ, rt7Var, w0Var, false);
                        while (iF2 == -1 && i2 < i6) {
                            i6--;
                            iF2 = un9.f(a79Var, layout, r81VarC, i6, rectFQ, rt7Var, w0Var, false);
                        }
                        if (iF2 != -1) {
                            iArrF = new int[]{rt7Var.c(iF + 1), rt7Var.d(iF2 - 1)};
                        }
                    }
                }
            }
        }
        return iArrF == null ? q79.b : or8.a(iArrF[0], iArrF[1]);
    }

    public final float d() {
        return qi1.h(this.c);
    }

    public final void e(it0 it0Var) {
        Canvas canvasB = xf.b(it0Var);
        a79 a79Var = this.d;
        if (a79Var.d) {
            canvasB.save();
            canvasB.clipRect(0.0f, 0.0f, d(), this.f);
        }
        int i = a79Var.h;
        if (canvasB.getClipBounds(a79Var.o)) {
            if (i != 0) {
                canvasB.translate(0.0f, i);
            }
            ThreadLocal threadLocal = e79.a;
            Object m39Var = threadLocal.get();
            if (m39Var == null) {
                m39Var = new m39();
                threadLocal.set(m39Var);
            }
            m39 m39Var2 = (m39) m39Var;
            m39Var2.a = canvasB;
            try {
                a79Var.f.draw(m39Var2);
                if (i != 0) {
                    canvasB.translate(0.0f, (-1.0f) * i);
                }
            } finally {
                m39Var2.a = null;
            }
        }
        if (a79Var.d) {
            canvasB.restore();
        }
    }

    public final void f(it0 it0Var, long j, g08 g08Var, l49 l49Var, o92 o92Var) {
        pl plVar = this.a.k0;
        byte b = plVar.c;
        plVar.d(j);
        plVar.f(g08Var);
        plVar.g(l49Var);
        plVar.e(o92Var);
        plVar.b(3);
        if (0.0f == 0.0f) {
            e(it0Var);
        } else {
            it0Var.i();
            it0Var.p(0.0f, 0.0f);
            e(it0Var);
            it0Var.q();
        }
        plVar.b(b);
    }

    public final void g(it0 it0Var, nf0 nf0Var, float f, g08 g08Var, l49 l49Var, o92 o92Var) {
        pl plVar = this.a.k0;
        byte b = plVar.c;
        plVar.c(nf0Var, (Float.floatToRawIntBits(d()) << 32) | (Float.floatToRawIntBits(this.f) & 4294967295L), f);
        plVar.f(g08Var);
        plVar.g(l49Var);
        plVar.e(o92Var);
        plVar.b(3);
        if (0.0f == 0.0f) {
            e(it0Var);
        } else {
            it0Var.i();
            it0Var.p(0.0f, 0.0f);
            e(it0Var);
            it0Var.q();
        }
        plVar.b(b);
    }
}
