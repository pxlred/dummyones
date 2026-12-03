package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c92 extends t82 {
    public gv1 P0;
    public x13 Q0;
    public x13 R0;

    @Override // defpackage.t82
    public final void A1(long j) {
        if (!this.r0 || tt3.o0(this.Q0, b92.a)) {
            return;
        }
        rr5.Y(f1(), null, lm1.h0, new lu0((Object) this, j, (ek1) null, (byte) 2), 1);
    }

    @Override // defpackage.t82
    public final void B1(x72 x72Var) {
        q26 q26Var;
        if (!this.r0 || tt3.o0(this.R0, b92.b) || (q26Var = this.u0) == null) {
            return;
        }
        rr5.Y(f1(), null, lm1.h0, new yb(this, x72Var, q26Var, (ek1) null, (byte) 10), 1);
    }

    @Override // defpackage.t82
    public final Object v1(yb ybVar, re reVar) {
        q26 q26Var = this.u0;
        dj9 dj9Var = dj9.a;
        if (q26Var != null) {
            gv1 gv1Var = this.P0;
            yb ybVar2 = new yb(ybVar, this, q26Var, (ek1) null, (byte) 9);
            gv1Var.getClass();
            Object objG = r55.G(new kh1(gv1Var, ybVar2, null, (byte) 10), reVar);
            jm1 jm1Var = jm1.X;
            if (objG != jm1Var) {
                objG = dj9Var;
            }
            if (objG == jm1Var) {
                return objG;
            }
        }
        return dj9Var;
    }
}
