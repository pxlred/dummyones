package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ef0 extends kl5 implements we0, v64 {
    public dj1 s0;
    public boolean t0;

    public static final qc7 r1(ef0 ef0Var, yv5 yv5Var, r4 r4Var) {
        qc7 qc7Var;
        if (ef0Var.r0 && ef0Var.t0) {
            yv5 yv5VarZ0 = eh9.z0(ef0Var);
            if (!yv5Var.A1().r0) {
                yv5Var = null;
            }
            if (yv5Var != null && (qc7Var = (qc7) r4Var.a()) != null) {
                return qc7Var.j(yv5VarZ0.k0(yv5Var, false).e());
            }
        }
        return null;
    }

    @Override // defpackage.v64
    public final void D(x64 x64Var) {
        this.t0 = true;
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.we0
    public final Object h0(yv5 yv5Var, r4 r4Var, fk1 fk1Var) {
        Object objG = r55.G(new l5(this, yv5Var, r4Var, new eb(this, yv5Var, r4Var, (byte) 7), (ek1) null), fk1Var);
        return objG == jm1.X ? objG : dj9.a;
    }
}
