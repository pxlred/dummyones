package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m68 extends kl5 implements h74 {
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public boolean w0;

    @Override // defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        long jR1 = r1(iz4Var);
        if (qi1.e(jR1)) {
            return qi1.g(jR1);
        }
        if (!this.w0) {
            i = ri1.g(i, jR1);
        }
        return ri1.f(x75Var.s0(i), jR1);
    }

    @Override // defpackage.h74
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        long jR1 = r1(iz4Var);
        if (qi1.f(jR1)) {
            return qi1.h(jR1);
        }
        if (!this.w0) {
            i = ri1.f(i, jR1);
        }
        return ri1.g(x75Var.E(i), jR1);
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        int iJ;
        int iH;
        int i;
        int iG;
        long jA;
        long jR1 = r1(e85Var);
        if (this.w0) {
            jA = ri1.e(j, jR1);
        } else {
            if (Float.isNaN(this.s0)) {
                iJ = qi1.j(j);
                int iH2 = qi1.h(jR1);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = qi1.j(jR1);
            }
            if (Float.isNaN(this.u0)) {
                iH = qi1.h(j);
                int iJ2 = qi1.j(jR1);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = qi1.h(jR1);
            }
            if (Float.isNaN(this.t0)) {
                i = qi1.i(j);
                int iG2 = qi1.g(jR1);
                if (i > iG2) {
                    i = iG2;
                }
            } else {
                i = qi1.i(jR1);
            }
            if (Float.isNaN(this.v0)) {
                iG = qi1.g(j);
                int i2 = qi1.i(jR1);
                if (iG < i2) {
                    iG = i2;
                }
            } else {
                iG = qi1.g(jR1);
            }
            jA = ri1.a(iJ, iH, i, iG);
        }
        ud6 ud6VarS = x75Var.S(jA);
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 22));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long r1(e85 e85Var) {
        int iM0;
        int iM02;
        int iM03;
        int i = 0;
        if (Float.isNaN(this.u0)) {
            iM0 = Integer.MAX_VALUE;
        } else {
            iM0 = e85Var.M0(this.u0);
            if (iM0 < 0) {
                iM0 = 0;
            }
        }
        if (Float.isNaN(this.v0)) {
            iM02 = Integer.MAX_VALUE;
        } else {
            iM02 = e85Var.M0(this.v0);
            if (iM02 < 0) {
                iM02 = 0;
            }
        }
        if (Float.isNaN(this.s0)) {
            iM03 = 0;
        } else {
            iM03 = e85Var.M0(this.s0);
            if (iM03 < 0) {
                iM03 = 0;
            }
            if (iM03 > iM0) {
                iM03 = iM0;
            }
            if (iM03 == Integer.MAX_VALUE) {
            }
        }
        if (!Float.isNaN(this.t0)) {
            int iM04 = e85Var.M0(this.t0);
            if (iM04 < 0) {
                iM04 = 0;
            }
            if (iM04 > iM02) {
                iM04 = iM02;
            }
            if (iM04 != Integer.MAX_VALUE) {
                i = iM04;
            }
        }
        return ri1.a(iM03, iM0, i, iM02);
    }

    @Override // defpackage.h74
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        long jR1 = r1(iz4Var);
        if (qi1.f(jR1)) {
            return qi1.h(jR1);
        }
        if (!this.w0) {
            i = ri1.f(i, jR1);
        }
        return ri1.g(x75Var.P(i), jR1);
    }

    @Override // defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        long jR1 = r1(iz4Var);
        if (qi1.e(jR1)) {
            return qi1.g(jR1);
        }
        if (!this.w0) {
            i = ri1.g(i, jR1);
        }
        return ri1.f(x75Var.j(i), jR1);
    }
}
