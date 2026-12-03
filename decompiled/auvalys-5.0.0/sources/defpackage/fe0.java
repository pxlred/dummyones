package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fe0 implements b85 {
    public final qd a;
    public final boolean b;

    public fe0(qd qdVar, boolean z) {
        this.a = qdVar;
        this.b = z;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        int iJ;
        int i;
        ud6 ud6VarS;
        boolean zIsEmpty = list.isEmpty();
        he2 he2Var = he2.X;
        if (zIsEmpty) {
            return e85Var.c0(qi1.j(j), qi1.i(j), he2Var, new w10((byte) 22));
        }
        long j2 = this.b ? j : j & (-8589934589L);
        if (list.size() == 1) {
            x75 x75Var = (x75) list.get(0);
            Object objZ = x75Var.Z();
            ce0 ce0Var = objZ instanceof ce0 ? (ce0) objZ : null;
            if (ce0Var != null ? ce0Var.t0 : false) {
                iJ = qi1.j(j);
                i = qi1.i(j);
                int iJ2 = qi1.j(j);
                int i2 = qi1.i(j);
                if (!((i2 >= 0) & (iJ2 >= 0))) {
                    iq3.a("width and height must be >= 0");
                }
                ud6VarS = x75Var.S(ri1.h(iJ2, iJ2, i2, i2));
            } else {
                ud6VarS = x75Var.S(j2);
                iJ = Math.max(qi1.j(j), ud6VarS.X);
                i = Math.max(qi1.i(j), ud6VarS.Y);
            }
            int i3 = i;
            int i4 = iJ;
            return e85Var.c0(i4, i3, he2Var, new ee0(ud6VarS, x75Var, e85Var, i4, i3, this));
        }
        ud6[] ud6VarArr = new ud6[list.size()];
        yc7 yc7Var = new yc7();
        yc7Var.X = qi1.j(j);
        yc7 yc7Var2 = new yc7();
        yc7Var2.X = qi1.i(j);
        int size = list.size();
        boolean z = false;
        for (int i5 = 0; i5 < size; i5++) {
            x75 x75Var2 = (x75) list.get(i5);
            Object objZ2 = x75Var2.Z();
            ce0 ce0Var2 = objZ2 instanceof ce0 ? (ce0) objZ2 : null;
            if (ce0Var2 != null ? ce0Var2.t0 : false) {
                z = true;
            } else {
                ud6 ud6VarS2 = x75Var2.S(j2);
                ud6VarArr[i5] = ud6VarS2;
                yc7Var.X = Math.max(yc7Var.X, ud6VarS2.X);
                yc7Var2.X = Math.max(yc7Var2.X, ud6VarS2.Y);
            }
        }
        if (z) {
            int i6 = yc7Var.X;
            int i7 = i6 != Integer.MAX_VALUE ? i6 : 0;
            int i8 = yc7Var2.X;
            long jA = ri1.a(i7, i6, i8 != Integer.MAX_VALUE ? i8 : 0, i8);
            int size2 = list.size();
            for (int i9 = 0; i9 < size2; i9++) {
                x75 x75Var3 = (x75) list.get(i9);
                Object objZ3 = x75Var3.Z();
                ce0 ce0Var3 = objZ3 instanceof ce0 ? (ce0) objZ3 : null;
                if (ce0Var3 != null ? ce0Var3.t0 : false) {
                    ud6VarArr[i9] = x75Var3.S(jA);
                }
            }
        }
        return e85Var.c0(yc7Var.X, yc7Var2.X, he2Var, new ck((Object) ud6VarArr, (Object) list, (Object) e85Var, (Object) yc7Var, (Object) yc7Var2, (Object) this, (byte) 3));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fe0)) {
            return false;
        }
        fe0 fe0Var = (fe0) obj;
        return tt3.o0(this.a, fe0Var.a) && this.b == fe0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ")";
    }
}
