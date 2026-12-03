package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class np2 extends kl5 implements h74, g86 {
    public d32 s0;
    public float t0;

    @Override // defpackage.g86
    public final Object N(r02 r02Var, Object obj) {
        op2 op2Var = obj instanceof op2 ? (op2) obj : null;
        return op2Var == null ? obj == null ? new op2() : obj : op2Var;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        int iJ;
        int iH;
        int iG;
        int i;
        if (!qi1.d(j) || this.s0 == d32.X) {
            iJ = qi1.j(j);
            iH = qi1.h(j);
        } else {
            int iRound = Math.round(qi1.h(j) * this.t0);
            int iJ2 = qi1.j(j);
            iJ = qi1.h(j);
            if (iRound < iJ2) {
                iRound = iJ2;
            }
            if (iRound <= iJ) {
                iJ = iRound;
            }
            iH = iJ;
        }
        if (!qi1.c(j) || this.s0 == d32.Y) {
            int i2 = qi1.i(j);
            int iG2 = qi1.g(j);
            iG = i2;
            i = iG2;
        } else {
            int iRound2 = Math.round(qi1.g(j) * this.t0);
            int i3 = qi1.i(j);
            iG = qi1.g(j);
            if (iRound2 < i3) {
                iRound2 = i3;
            }
            if (iRound2 <= iG) {
                iG = iRound2;
            }
            i = iG;
        }
        ud6 ud6VarS = x75Var.S(ri1.a(iJ, iH, iG, i));
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 9));
    }
}
