package defpackage;

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v86 implements Comparable {
    public static final String Y;
    public final ci0 X;

    static {
        String str = File.separator;
        str.getClass();
        Y = str;
    }

    public v86(ci0 ci0Var) {
        ci0Var.getClass();
        this.X = ci0Var;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iC = c.c(this);
        ci0 ci0Var = this.X;
        if (iC == -1) {
            iC = 0;
        } else if (iC < ci0Var.d() && ci0Var.i(iC) == 92) {
            iC++;
        }
        int iD = ci0Var.d();
        int i = iC;
        while (iC < iD) {
            if (ci0Var.i(iC) == 47 || ci0Var.i(iC) == 92) {
                arrayList.add(ci0Var.n(i, iC));
                i = iC + 1;
            }
            iC++;
        }
        if (i < ci0Var.d()) {
            arrayList.add(ci0Var.n(i, ci0Var.d()));
        }
        return arrayList;
    }

    public final String b() {
        ci0 ci0Var = c.a;
        ci0 ci0VarO = this.X;
        int iK = ci0.k(ci0VarO, ci0Var);
        if (iK == -1) {
            iK = ci0.k(ci0VarO, c.b);
        }
        if (iK != -1) {
            ci0VarO = ci0.o(ci0VarO, iK + 1, 0, 2);
        } else if (f() != null && ci0VarO.d() == 2) {
            ci0VarO = ci0.h0;
        }
        return ci0VarO.q();
    }

    public final v86 c() {
        ci0 ci0Var = c.d;
        ci0 ci0Var2 = this.X;
        if (tt3.o0(ci0Var2, ci0Var)) {
            return null;
        }
        ci0 ci0Var3 = c.a;
        if (tt3.o0(ci0Var2, ci0Var3)) {
            return null;
        }
        ci0 ci0Var4 = c.b;
        if (tt3.o0(ci0Var2, ci0Var4)) {
            return null;
        }
        ci0 ci0Var5 = c.e;
        ci0Var2.getClass();
        ci0Var5.getClass();
        int iD = ci0Var2.d();
        byte[] bArr = ci0Var5.X;
        if (ci0Var2.m(iD - bArr.length, ci0Var5, bArr.length) && (ci0Var2.d() == 2 || ci0Var2.m(ci0Var2.d() - 3, ci0Var3, 1) || ci0Var2.m(ci0Var2.d() - 3, ci0Var4, 1))) {
            return null;
        }
        int iK = ci0.k(ci0Var2, ci0Var3);
        if (iK == -1) {
            iK = ci0.k(ci0Var2, ci0Var4);
        }
        if (iK == 2 && f() != null) {
            if (ci0Var2.d() == 3) {
                return null;
            }
            return new v86(ci0.o(ci0Var2, 0, 3, 1));
        }
        if (iK == 1) {
            ci0Var4.getClass();
            if (ci0Var2.m(0, ci0Var4, ci0Var4.d())) {
                return null;
            }
        }
        if (iK != -1 || f() == null) {
            return iK == -1 ? new v86(ci0Var) : iK == 0 ? new v86(ci0.o(ci0Var2, 0, 1, 1)) : new v86(ci0.o(ci0Var2, 0, iK, 1));
        }
        if (ci0Var2.d() == 2) {
            return null;
        }
        return new v86(ci0.o(ci0Var2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        v86 v86Var = (v86) obj;
        v86Var.getClass();
        return this.X.compareTo(v86Var.X);
    }

    public final v86 d(v86 v86Var) {
        v86Var.getClass();
        ci0 ci0Var = v86Var.X;
        int iC = c.c(this);
        ci0 ci0Var2 = this.X;
        v86 v86Var2 = iC == -1 ? null : new v86(ci0Var2.n(0, iC));
        int iC2 = c.c(v86Var);
        if (!tt3.o0(v86Var2, iC2 == -1 ? null : new v86(ci0Var.n(0, iC2)))) {
            df5.n("Paths of different roots cannot be relative to each other: ", this, " and ", v86Var);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = v86Var.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && tt3.o0(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && ci0Var2.d() == ci0Var.d()) {
            return r24.x(".");
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(c.e) != -1) {
            df5.n("Impossible relative path to resolve: ", this, " and ", v86Var);
            return null;
        }
        if (tt3.o0(ci0Var, c.d)) {
            return this;
        }
        tf0 tf0Var = new tf0();
        ci0 ci0VarB = c.b(v86Var);
        if (ci0VarB == null && (ci0VarB = c.b(this)) == null) {
            ci0VarB = c.f(Y);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            tf0Var.h0(c.e);
            tf0Var.h0(ci0VarB);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            tf0Var.h0((ci0) arrayListA.get(i));
            tf0Var.h0(ci0VarB);
            i++;
        }
        return c.d(tf0Var, false);
    }

    public final v86 e(String str) {
        str.getClass();
        tf0 tf0Var = new tf0();
        tf0Var.E0(str);
        return c.a(this, c.d(tf0Var, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof v86) && tt3.o0(((v86) obj).X, this.X);
    }

    public final Character f() {
        ci0 ci0Var = c.a;
        ci0 ci0Var2 = this.X;
        if (ci0.g(ci0Var2, ci0Var) != -1 || ci0Var2.d() < 2 || ci0Var2.i(1) != 58) {
            return null;
        }
        char cI = (char) ci0Var2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final int hashCode() {
        return this.X.hashCode();
    }

    public final File toFile() {
        return new File(this.X.q());
    }

    public final String toString() {
        return this.X.q();
    }
}
