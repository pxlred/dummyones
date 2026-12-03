package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oo5 {
    public final r81 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public oo5(r81 r81Var, long j, int i, int i2) {
        int i3;
        boolean z;
        int i4;
        int iG;
        int i5;
        this.a = r81Var;
        this.b = i;
        if (qi1.j(j) != 0 || qi1.i(j) != 0) {
            hq3.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) r81Var.Z;
        int size = arrayList2.size();
        float f = 0.0f;
        int i6 = 0;
        int i7 = 0;
        while (i6 < size) {
            p76 p76Var = (p76) arrayList2.get(i6);
            rj rjVar = p76Var.a;
            int iH = qi1.h(j);
            if (qi1.c(j)) {
                i4 = i6;
                iG = qi1.g(j) - ((int) Math.ceil(f));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                i4 = i6;
                iG = qi1.g(j);
            }
            i3 = 0;
            nj njVar = new nj(rjVar, this.b - i7, i2, ri1.b(0, iH, 0, iG, 5));
            float f2 = njVar.f + f;
            a79 a79Var = njVar.d;
            int i8 = i7 + a79Var.g;
            arrayList.add(new o76(njVar, p76Var.b, p76Var.c, i7, i8, f, f2));
            if (!a79Var.d) {
                if (i8 == this.b) {
                    i5 = i4;
                    if (i5 != r55.R((ArrayList) this.a.Z)) {
                    }
                } else {
                    i5 = i4;
                }
                i6 = i5 + 1;
                i7 = i8;
                f = f2;
            }
            z = true;
            i7 = i8;
            f = f2;
            break;
        }
        i3 = 0;
        z = false;
        this.e = f;
        this.f = i7;
        this.c = z;
        this.h = arrayList;
        this.d = qi1.h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i9 = i3; i9 < size2; i9++) {
            o76 o76Var = (o76) arrayList.get(i9);
            List list = o76Var.a.g;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i10 = i3; i10 < size3; i10++) {
                qc7 qc7Var = (qc7) list.get(i10);
                arrayList4.add(qc7Var != null ? o76Var.a(qc7Var) : null);
            }
            n81.v0(arrayList3, arrayList4);
        }
        if (arrayList3.size() < ((List) this.a.Y).size()) {
            int size4 = ((List) this.a.Y).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i11 = i3; i11 < size4; i11++) {
                arrayList5.add(null);
            }
            arrayList3 = i81.b1(arrayList3, arrayList5);
        }
        this.g = arrayList3;
    }

    public final void a(long j, float[] fArr) {
        j(q79.f(j));
        k(q79.e(j));
        yc7 yc7Var = new yc7();
        yc7Var.X = 0;
        s22.D(this.h, j, new h60(j, (Object) fArr, (Object) yc7Var, (Object) new xc7(), (byte) 4));
    }

    public final float b(int i) {
        l(i);
        ArrayList arrayList = this.h;
        o76 o76Var = (o76) arrayList.get(s22.B(i, arrayList));
        nj njVar = o76Var.a;
        return njVar.d.d(i - o76Var.d) + o76Var.f;
    }

    public final int c(int i, boolean z) {
        int iE;
        l(i);
        ArrayList arrayList = this.h;
        o76 o76Var = (o76) arrayList.get(s22.B(i, arrayList));
        nj njVar = o76Var.a;
        int i2 = i - o76Var.d;
        a79 a79Var = njVar.d;
        if (z) {
            Layout layout = a79Var.f;
            ThreadLocal threadLocal = e79.a;
            if (layout.getEllipsisCount(i2) <= 0 || a79Var.b != TextUtils.TruncateAt.END) {
                r81 r81VarC = a79Var.c();
                Layout layout2 = (Layout) r81VarC.X;
                iE = r81VarC.A(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                iE = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            iE = a79Var.e(i2);
        }
        return iE + o76Var.b;
    }

    public final int d(int i) {
        int length = ((cp) this.a.X).Y.length();
        ArrayList arrayList = this.h;
        o76 o76Var = (o76) arrayList.get(i >= length ? arrayList.size() - 1 : i < 0 ? 0 : s22.A(i, arrayList));
        return o76Var.a.d.f(o76Var.d(i)) + o76Var.d;
    }

    public final int e(float f) {
        int lineForVertical;
        ArrayList arrayList = this.h;
        o76 o76Var = (o76) arrayList.get(s22.C(arrayList, f));
        int i = o76Var.c - o76Var.b;
        int i2 = o76Var.d;
        if (i == 0) {
            return i2;
        }
        nj njVar = o76Var.a;
        float f2 = f - o76Var.f;
        a79 a79Var = njVar.d;
        int i3 = (int) (f2 - 0.0f);
        int i4 = a79Var.g;
        if (i4 <= 0) {
            lineForVertical = 0;
        } else {
            lineForVertical = a79Var.f.getLineForVertical(i3 - a79Var.h);
            int i5 = i4 - 1;
            if (lineForVertical > i5) {
                lineForVertical = i5;
            }
        }
        return lineForVertical + i2;
    }

    public final float f(int i) {
        l(i);
        ArrayList arrayList = this.h;
        o76 o76Var = (o76) arrayList.get(s22.B(i, arrayList));
        nj njVar = o76Var.a;
        return njVar.d.h(i - o76Var.d) + o76Var.f;
    }

    public final int g(long j) {
        int offsetForHorizontal;
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.h;
        o76 o76Var = (o76) arrayList.get(s22.C(arrayList, fIntBitsToFloat));
        int i2 = o76Var.c;
        int i3 = o76Var.b;
        if (i2 - i3 == 0) {
            return i3;
        }
        nj njVar = o76Var.a;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat(i) - o76Var.f;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L);
        a79 a79Var = njVar.d;
        int iIntBitsToFloat = (int) (Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits)) - 0.0f);
        Layout layout = a79Var.f;
        int lineForVertical = layout.getLineForVertical(iIntBitsToFloat - a79Var.h);
        if (lineForVertical >= a79Var.g) {
            offsetForHorizontal = layout.getText().length();
        } else {
            offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, (a79Var.b(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
        }
        return offsetForHorizontal + i3;
    }

    public final long h(qc7 qc7Var, int i, w57 w57Var) {
        long jB;
        long j;
        float f = qc7Var.b;
        ArrayList arrayList = this.h;
        int iC = s22.C(arrayList, f);
        float f2 = ((o76) arrayList.get(iC)).g;
        float f3 = qc7Var.d;
        if (f2 >= f3 || iC == arrayList.size() - 1) {
            o76 o76Var = (o76) arrayList.get(iC);
            return o76Var.b(o76Var.a.c(o76Var.c(qc7Var), i, w57Var), true);
        }
        int iC2 = s22.C(arrayList, f3);
        long jB2 = q79.b;
        while (true) {
            jB = q79.b;
            if (!q79.b(jB2, jB) || iC > iC2) {
                break;
            }
            o76 o76Var2 = (o76) arrayList.get(iC);
            jB2 = o76Var2.b(o76Var2.a.c(o76Var2.c(qc7Var), i, w57Var), true);
            iC++;
        }
        if (q79.b(jB2, jB)) {
            return jB;
        }
        while (true) {
            j = q79.b;
            if (!q79.b(jB, j) || iC > iC2) {
                break;
            }
            o76 o76Var3 = (o76) arrayList.get(iC2);
            jB = o76Var3.b(o76Var3.a.c(o76Var3.c(qc7Var), i, w57Var), true);
            iC2--;
        }
        return q79.b(jB, j) ? jB2 : or8.a((int) (jB2 >> 32), (int) (4294967295L & jB));
    }

    public final void i(it0 it0Var, long j, g08 g08Var, l49 l49Var, o92 o92Var) {
        it0Var.i();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            o76 o76Var = (o76) arrayList.get(i);
            o76Var.a.f(it0Var, j, g08Var, l49Var, o92Var);
            it0Var.p(0.0f, o76Var.a.f);
        }
        it0Var.q();
    }

    public final void j(int i) {
        cp cpVar = (cp) this.a.X;
        if (i < 0 || i >= cpVar.Y.length()) {
            hq3.a("offset(" + i + ") is out of bounds [0, " + cpVar.Y.length() + ")");
        }
    }

    public final void k(int i) {
        cp cpVar = (cp) this.a.X;
        if (i < 0 || i > cpVar.Y.length()) {
            hq3.a("offset(" + i + ") is out of bounds [0, " + cpVar.Y.length() + "]");
        }
    }

    public final void l(int i) {
        boolean z = false;
        int i2 = this.f;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        hq3.a("lineIndex(" + i + ") is out of bounds [0, " + i2 + ")");
    }
}
