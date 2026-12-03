package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ch9 implements jr8 {
    public final i86 X = new i86();
    public final boolean Y;
    public final int Z;
    public final int h0;
    public final String i0;
    public final float j0;
    public final int k0;

    public ch9(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.Z = 0;
            this.h0 = -1;
            this.i0 = "sans-serif";
            this.Y = false;
            this.j0 = 0.85f;
            this.k0 = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.Z = bArr[24];
        this.h0 = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.i0 = "Serif".equals(new String(bArr, 43, bArr.length - 43, StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.k0 = i;
        boolean z = (bArr[0] & 32) != 0;
        this.Y = z;
        if (z) {
            this.j0 = ao9.g(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.j0 = 0.85f;
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            boolean z3 = (i & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jr8
    public final void E(byte[] bArr, int i, int i2, ir8 ir8Var, ui1 ui1Var) {
        String strY;
        int i3;
        int i4;
        i86 i86Var = this.X;
        i86Var.L(i + i2, bArr);
        i86Var.N(i);
        int i5 = 1;
        int i6 = 0;
        int i7 = 2;
        w02.A(i86Var.a() >= 2);
        int iH = i86Var.H();
        if (iH == 0) {
            strY = "";
        } else {
            int i8 = i86Var.b;
            Charset charsetJ = i86Var.J();
            int i9 = iH - (i86Var.b - i8);
            if (charsetJ == null) {
                charsetJ = StandardCharsets.UTF_8;
            }
            strY = i86Var.y(i9, charsetJ);
        }
        if (strY.isEmpty()) {
            xt2 xt2Var = fm3.Y;
            ui1Var.accept(new nq1(-9223372036854775807L, -9223372036854775807L, jd7.i0));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strY);
        b(spannableStringBuilder, this.Z, 0, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.h0, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.i0;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fG = this.j0;
        while (i86Var.a() >= 8) {
            int i10 = i86Var.b;
            int iM = i86Var.m();
            int iM2 = i86Var.m();
            if (iM2 == 1937013100) {
                w02.A(i86Var.a() >= i7 ? i5 : i6);
                int iH2 = i86Var.H();
                int i11 = i6;
                while (i11 < iH2) {
                    w02.A(i86Var.a() >= 12 ? i5 : i6);
                    int iH3 = i86Var.H();
                    int iH4 = i86Var.H();
                    i86Var.O(i7);
                    int i12 = i11;
                    int iA = i86Var.A();
                    i86Var.O(i5);
                    int iM3 = i86Var.m();
                    if (iH4 > spannableStringBuilder.length()) {
                        StringBuilder sbN = um2.n("Truncating styl end (", iH4, ") to cueText.length() (");
                        sbN.append(spannableStringBuilder.length());
                        sbN.append(").");
                        r55.p0("Tx3gParser", sbN.toString());
                        iH4 = spannableStringBuilder.length();
                    }
                    if (iH3 >= iH4) {
                        r55.p0("Tx3gParser", wl1.l("Ignoring styl with start (", iH3, ") >= end (", iH4, ")."));
                        i4 = i12;
                    } else {
                        i4 = i12;
                        int i13 = iH4;
                        b(spannableStringBuilder, iA, this.Z, iH3, i13, 0);
                        a(spannableStringBuilder, iM3, this.h0, iH3, i13, 0);
                    }
                    i11 = i4 + 1;
                    i5 = 1;
                    i6 = 0;
                    i7 = 2;
                }
                i3 = i7;
            } else if (iM2 == 1952608120 && this.Y) {
                i3 = 2;
                w02.A(i86Var.a() >= 2);
                fG = ao9.g(i86Var.H() / this.k0, 0.0f, 0.95f);
            } else {
                i3 = 2;
            }
            i86Var.N(i10 + iM);
            i7 = i3;
            i5 = 1;
            i6 = 0;
        }
        ui1Var.accept(new nq1(-9223372036854775807L, -9223372036854775807L, fm3.n(new kq1(spannableStringBuilder, null, null, null, fG, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0))));
    }
}
