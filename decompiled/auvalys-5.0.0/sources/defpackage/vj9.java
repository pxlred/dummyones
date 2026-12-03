package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vj9 extends kl5 implements h74 {
    public float s0;
    public float t0;

    @Override // defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        int iS0 = x75Var.s0(i);
        int iM0 = !Float.isNaN(this.t0) ? iz4Var.M0(this.t0) : 0;
        return iS0 < iM0 ? iM0 : iS0;
    }

    @Override // defpackage.h74
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        int iE = x75Var.E(i);
        int iM0 = !Float.isNaN(this.s0) ? iz4Var.M0(this.s0) : 0;
        return iE < iM0 ? iM0 : iE;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        int iJ;
        int i;
        if (Float.isNaN(this.s0) || qi1.j(j) != 0) {
            iJ = qi1.j(j);
        } else {
            int iM0 = e85Var.M0(this.s0);
            iJ = qi1.h(j);
            if (iM0 < 0) {
                iM0 = 0;
            }
            if (iM0 <= iJ) {
                iJ = iM0;
            }
        }
        int iH = qi1.h(j);
        if (Float.isNaN(this.t0) || qi1.i(j) != 0) {
            i = qi1.i(j);
        } else {
            int iM02 = e85Var.M0(this.t0);
            i = qi1.g(j);
            int i2 = iM02 >= 0 ? iM02 : 0;
            if (i2 <= i) {
                i = i2;
            }
        }
        ud6 ud6VarS = x75Var.S(ri1.a(iJ, iH, i, qi1.g(j)));
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 27));
    }

    @Override // defpackage.h74
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        int iP = x75Var.P(i);
        int iM0 = !Float.isNaN(this.s0) ? iz4Var.M0(this.s0) : 0;
        return iP < iM0 ? iM0 : iP;
    }

    @Override // defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        int iJ = x75Var.j(i);
        int iM0 = !Float.isNaN(this.t0) ? iz4Var.M0(this.t0) : 0;
        return iJ < iM0 ? iM0 : iJ;
    }
}
