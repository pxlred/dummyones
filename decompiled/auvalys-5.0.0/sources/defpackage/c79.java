package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c79 {
    public final b79 a;
    public final oo5 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public c79(b79 b79Var, oo5 oo5Var, long j) {
        this.a = b79Var;
        this.b = oo5Var;
        this.c = j;
        ArrayList arrayList = oo5Var.h;
        float fB = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((o76) arrayList.get(0)).a.b(0);
        if (!arrayList.isEmpty()) {
            o76 o76Var = (o76) i81.R0(arrayList);
            fB = o76Var.a.b(r4.d.g - 1) + o76Var.f;
        }
        this.e = fB;
        this.f = oo5Var.g;
    }

    public final bg7 a(int i) {
        oo5 oo5Var = this.b;
        oo5Var.k(i);
        int length = ((cp) oo5Var.a.X).Y.length();
        ArrayList arrayList = oo5Var.h;
        o76 o76Var = (o76) arrayList.get(i == length ? arrayList.size() - 1 : s22.A(i, arrayList));
        return o76Var.a.d.f.isRtlCharAt(o76Var.d(i)) ? bg7.Y : bg7.X;
    }

    public final qc7 b(int i) {
        float fJ;
        float fJ2;
        float fI;
        float fI2;
        oo5 oo5Var = this.b;
        oo5Var.j(i);
        ArrayList arrayList = oo5Var.h;
        o76 o76Var = (o76) arrayList.get(s22.A(i, arrayList));
        nj njVar = o76Var.a;
        int iD = o76Var.d(i);
        CharSequence charSequence = njVar.e;
        if (iD < 0 || iD >= charSequence.length()) {
            hq3.a("offset(" + iD + ") is out of bounds [0," + charSequence.length() + ")");
        }
        a79 a79Var = njVar.d;
        int iF = a79Var.f(iD);
        float fH = a79Var.h(iF);
        float fD = a79Var.d(iF);
        Layout layout = a79Var.f;
        boolean z = layout.getParagraphDirection(iF) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iD);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fI = a79Var.j(iD, false);
                fI2 = a79Var.j(iD + 1, true);
            } else if (zIsRtlCharAt) {
                fI = a79Var.i(iD, false);
                fI2 = a79Var.i(iD + 1, true);
            } else {
                fJ = a79Var.j(iD, false);
                fJ2 = a79Var.j(iD + 1, true);
            }
            float f = fI;
            fJ = fI2;
            fJ2 = f;
        } else {
            fJ = a79Var.i(iD, false);
            fJ2 = a79Var.i(iD + 1, true);
        }
        RectF rectF = new RectF(fJ, fH, fJ2, fD);
        return o76Var.a(new qc7(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }

    public final qc7 c(int i) {
        oo5 oo5Var = this.b;
        oo5Var.k(i);
        int length = ((cp) oo5Var.a.X).Y.length();
        ArrayList arrayList = oo5Var.h;
        o76 o76Var = (o76) arrayList.get(i == length ? arrayList.size() - 1 : s22.A(i, arrayList));
        nj njVar = o76Var.a;
        a79 a79Var = njVar.d;
        int iD = o76Var.d(i);
        CharSequence charSequence = njVar.e;
        if (iD < 0 || iD > charSequence.length()) {
            hq3.a("offset(" + iD + ") is out of bounds [0," + charSequence.length() + "]");
        }
        float fI = a79Var.i(iD, false);
        int iF = a79Var.f(iD);
        return o76Var.a(new qc7(fI, a79Var.h(iF), fI, a79Var.d(iF)));
    }

    public final boolean d() {
        oo5 oo5Var = this.b;
        return oo5Var.c || ((float) ((int) (this.c & 4294967295L))) < oo5Var.e;
    }

    public final boolean e() {
        return ((float) ((int) (this.c >> 32))) < this.b.d || d();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c79) {
            c79 c79Var = (c79) obj;
            if (tt3.o0(this.a, c79Var.a) && this.b == c79Var.b && us3.a(this.c, c79Var.c) && this.d == c79Var.d && this.e == c79Var.e && this.f.equals(c79Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final float f(int i, boolean z) {
        oo5 oo5Var = this.b;
        oo5Var.k(i);
        int length = ((cp) oo5Var.a.X).Y.length();
        ArrayList arrayList = oo5Var.h;
        o76 o76Var = (o76) arrayList.get(i == length ? arrayList.size() - 1 : s22.A(i, arrayList));
        nj njVar = o76Var.a;
        int iD = o76Var.d(i);
        a79 a79Var = njVar.d;
        return z ? a79Var.i(iD, false) : a79Var.j(iD, false);
    }

    public final float g(int i) {
        oo5 oo5Var = this.b;
        oo5Var.l(i);
        ArrayList arrayList = oo5Var.h;
        o76 o76Var = (o76) arrayList.get(s22.B(i, arrayList));
        nj njVar = o76Var.a;
        int i2 = i - o76Var.d;
        a79 a79Var = njVar.d;
        return a79Var.f.getLineLeft(i2) + (i2 == a79Var.g + (-1) ? a79Var.j : 0.0f);
    }

    public final float h(int i) {
        oo5 oo5Var = this.b;
        oo5Var.l(i);
        ArrayList arrayList = oo5Var.h;
        o76 o76Var = (o76) arrayList.get(s22.B(i, arrayList));
        nj njVar = o76Var.a;
        int i2 = i - o76Var.d;
        a79 a79Var = njVar.d;
        return a79Var.f.getLineRight(i2) + (i2 == a79Var.g + (-1) ? a79Var.k : 0.0f);
    }

    public final int hashCode() {
        return this.f.hashCode() + yf9.b(this.e, yf9.b(this.d, wl1.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final int i(int i) {
        oo5 oo5Var = this.b;
        oo5Var.l(i);
        ArrayList arrayList = oo5Var.h;
        o76 o76Var = (o76) arrayList.get(s22.B(i, arrayList));
        nj njVar = o76Var.a;
        return njVar.d.f.getLineStart(i - o76Var.d) + o76Var.b;
    }

    public final bg7 j(int i) {
        oo5 oo5Var = this.b;
        oo5Var.k(i);
        int length = ((cp) oo5Var.a.X).Y.length();
        ArrayList arrayList = oo5Var.h;
        o76 o76Var = (o76) arrayList.get(i == length ? arrayList.size() - 1 : s22.A(i, arrayList));
        nj njVar = o76Var.a;
        int iD = o76Var.d(i);
        a79 a79Var = njVar.d;
        return a79Var.f.getParagraphDirection(a79Var.f(iD)) == 1 ? bg7.X : bg7.Y;
    }

    public final sj k(int i, int i2) {
        oo5 oo5Var = this.b;
        cp cpVar = (cp) oo5Var.a.X;
        if (i < 0 || i > i2 || i2 > cpVar.Y.length()) {
            int length = cpVar.Y.length();
            StringBuilder sbU = u06.u("Start(", i, ") or End(", i2, ") is out of range [0..");
            sbU.append(length);
            sbU.append("), or start > end!");
            hq3.a(sbU.toString());
        }
        if (i == i2) {
            return vj.a();
        }
        sj sjVarA = vj.a();
        s22.D(oo5Var.h, or8.a(i, i2), new w41(sjVarA, i, i2));
        return sjVarA;
    }

    public final long l(int i) {
        int iP;
        int iL;
        int iL2;
        oo5 oo5Var = this.b;
        oo5Var.k(i);
        int length = ((cp) oo5Var.a.X).Y.length();
        ArrayList arrayList = oo5Var.h;
        o76 o76Var = (o76) arrayList.get(i == length ? arrayList.size() - 1 : s22.A(i, arrayList));
        nj njVar = o76Var.a;
        int iD = o76Var.d(i);
        n86 n86VarK = njVar.d.k();
        if (n86VarK.k(n86VarK.p(iD))) {
            n86VarK.c(iD);
            iP = iD;
            while (iP != -1 && (!n86VarK.k(iP) || n86VarK.g(iP))) {
                iP = n86VarK.p(iP);
            }
        } else {
            n86VarK.c(iD);
            iP = n86VarK.j(iD) ? (!n86VarK.h(iD) || n86VarK.f(iD)) ? n86VarK.p(iD) : iD : n86VarK.f(iD) ? n86VarK.p(iD) : -1;
        }
        if (iP == -1) {
            iP = iD;
        }
        if (n86VarK.g(n86VarK.l(iD))) {
            n86VarK.c(iD);
            iL = iD;
            while (iL != -1 && (n86VarK.k(iL) || !n86VarK.g(iL))) {
                iL = n86VarK.l(iL);
            }
        } else {
            n86VarK.c(iD);
            if (n86VarK.f(iD)) {
                if (!n86VarK.h(iD) || n86VarK.j(iD)) {
                    iL2 = n86VarK.l(iD);
                    iL = iL2;
                } else {
                    iL = iD;
                }
            } else if (n86VarK.j(iD)) {
                iL2 = n86VarK.l(iD);
                iL = iL2;
            } else {
                iL = -1;
            }
        }
        if (iL != -1) {
            iD = iL;
        }
        return o76Var.b(or8.a(iP, iD), false);
    }

    public final boolean m(int i) {
        oo5 oo5Var = this.b;
        oo5Var.l(i);
        ArrayList arrayList = oo5Var.h;
        o76 o76Var = (o76) arrayList.get(s22.B(i, arrayList));
        nj njVar = o76Var.a;
        int i2 = i - o76Var.d;
        Layout layout = njVar.d.f;
        ThreadLocal threadLocal = e79.a;
        return layout.getEllipsisCount(i2) > 0;
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + us3.b(this.c) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ")";
    }
}
