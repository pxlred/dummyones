package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hp3 extends c02 implements gg1 {
    public yi8 A0;
    public r49 B0;
    public um C0;
    public p08 D0;
    public final um E0;
    public final li0 F0;
    public boolean u0;
    public boolean v0;
    public aq5 w0;
    public float x0 = 2.0f;
    public float y0 = 1.0f;
    public boolean z0;

    public hp3(boolean z, boolean z2, aq5 aq5Var, r49 r49Var, p08 p08Var) {
        this.u0 = z;
        this.v0 = z2;
        this.w0 = aq5Var;
        this.B0 = r49Var;
        this.D0 = p08Var;
        this.E0 = new um(new d72((this.z0 && z) ? 2.0f : 1.0f), mj7.p, (Object) null, 12);
        li0 li0Var = new li0(new ni0(), new x41(this, (byte) 25));
        r1(li0Var);
        this.F0 = li0Var;
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.kl5
    public final void j1() {
        byte b = 2;
        this.A0 = rr5.Y(f1(), null, null, new gp3(this, null, b), 3);
        if (this.C0 == null) {
            r49 r49VarV = this.B0;
            if (r49VarV == null) {
                r49VarV = s57.v(((h75) dt1.M(this, j75.b)).a, (t79) dt1.M(this, u79.a));
            }
            long jD = r49VarV.d(this.u0, this.v0, this.z0);
            this.C0 = new um(new p81(jD), new bh9(jk.Z, new kk(p81.f(jD), b)), (Object) null, 12);
        }
    }

    public final void u1() {
        ek1 ek1Var = null;
        rr5.Y(f1(), null, null, new gp3(this, ek1Var, (byte) 0), 3);
        rr5.Y(f1(), null, null, new gp3(this, ek1Var, (byte) 1), 3);
    }

    public final Object v1(vt8 vt8Var) throws Throwable {
        this.z0 = false;
        this.w0.a.a(new dk0(new ArrayList(), this, (byte) 8), vt8Var);
        return jm1.X;
    }
}
