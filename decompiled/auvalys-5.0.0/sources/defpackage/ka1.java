package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ka1 implements b85, zk7 {
    public final at a;
    public final lb0 b;

    public ka1(at atVar, lb0 lb0Var) {
        this.a = atVar;
        this.b = lb0Var;
    }

    @Override // defpackage.b85
    public final int a(kt3 kt3Var, List list, int i) {
        int iM0 = kt3Var.M0(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iM0, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            x75 x75Var = (x75) list.get(i2);
            float fT = v62.T(v62.R(x75Var));
            if (fT == 0.0f) {
                int iMin2 = Math.min(x75Var.j(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, x75Var.P(iMin2));
            } else if (fT > 0.0f) {
                f += fT;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            x75 x75Var2 = (x75) list.get(i3);
            float fT2 = v62.T(v62.R(x75Var2));
            if (fT2 > 0.0f) {
                iMax = Math.max(iMax, x75Var2.P(iRound != Integer.MAX_VALUE ? Math.round(iRound * fT2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        return f72.O(this, qi1.i(j), qi1.j(j), qi1.g(j), qi1.h(j), e85Var.M0(this.a.a()), e85Var, list, new ud6[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.b85
    public final int c(kt3 kt3Var, List list, int i) {
        int iM0 = kt3Var.M0(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iM0, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            x75 x75Var = (x75) list.get(i2);
            float fT = v62.T(v62.R(x75Var));
            if (fT == 0.0f) {
                int iMin2 = Math.min(x75Var.j(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, x75Var.E(iMin2));
            } else if (fT > 0.0f) {
                f += fT;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            x75 x75Var2 = (x75) list.get(i3);
            float fT2 = v62.T(v62.R(x75Var2));
            if (fT2 > 0.0f) {
                iMax = Math.max(iMax, x75Var2.E(iRound != Integer.MAX_VALUE ? Math.round(iRound * fT2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.b85
    public final int d(kt3 kt3Var, List list, int i) {
        int iM0 = kt3Var.M0(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            x75 x75Var = (x75) list.get(i3);
            float fT = v62.T(v62.R(x75Var));
            int iJ = x75Var.j(i);
            if (fT == 0.0f) {
                i2 += iJ;
            } else if (fT > 0.0f) {
                f += fT;
                iMax = Math.max(iMax, Math.round(iJ / fT));
            }
        }
        return ((list.size() - 1) * iM0) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.b85
    public final int e(kt3 kt3Var, List list, int i) {
        int iM0 = kt3Var.M0(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            x75 x75Var = (x75) list.get(i3);
            float fT = v62.T(v62.R(x75Var));
            int iS0 = x75Var.s0(i);
            if (fT == 0.0f) {
                i2 += iS0;
            } else if (fT > 0.0f) {
                f += fT;
                iMax = Math.max(iMax, Math.round(iS0 / fT));
            }
        }
        return ((list.size() - 1) * iM0) + Math.round(iMax * f) + i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ka1)) {
            return false;
        }
        ka1 ka1Var = (ka1) obj;
        return this.a.equals(ka1Var.a) && this.b.equals(ka1Var.b);
    }

    @Override // defpackage.zk7
    public final void f(int i, int[] iArr, int[] iArr2, e85 e85Var) {
        this.a.i(e85Var, i, iArr, iArr2);
    }

    @Override // defpackage.zk7
    public final long g(int i, int i2, int i3, boolean z) {
        return !z ? ri1.a(0, i3, i, i2) : s55.y(0, i3, i, i2);
    }

    @Override // defpackage.zk7
    public final c85 h(ud6[] ud6VarArr, e85 e85Var, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        return e85Var.c0(i2, i, he2.X, new ja1((byte) 0, i2, ud6VarArr, this, e85Var, iArr));
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.zk7
    public final int i(ud6 ud6Var) {
        return ud6Var.X;
    }

    @Override // defpackage.zk7
    public final int j(ud6 ud6Var) {
        return ud6Var.Y;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + ")";
    }
}
