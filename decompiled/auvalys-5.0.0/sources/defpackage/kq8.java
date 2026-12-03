package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kq8 extends c02 implements un6, eu2, mv2 {
    public f13 u0;
    public boolean v0;
    public final cu8 w0;

    public kq8(f13 f13Var) {
        this.u0 = f13Var;
        cu8 cu8VarA = xt8.a(new zh(this, (byte) 7));
        r1(cu8VarA);
        this.w0 = cu8VarA;
    }

    @Override // defpackage.un6
    public final long G() {
        i72 i72Var = y76.w;
        r02 r02Var = eh9.A0(this).C0;
        i72Var.getClass();
        return aq8.k(r02Var.M0(10.0f), r02Var.M0(40.0f), r02Var.M0(10.0f), r02Var.M0(40.0f));
    }

    @Override // defpackage.un6
    public final void P(jn6 jn6Var, kn6 kn6Var, long j) {
        this.w0.P(jn6Var, kn6Var, j);
    }

    @Override // defpackage.eu2
    public final void U(ov2 ov2Var) {
        this.v0 = ov2Var.b();
    }

    @Override // defpackage.un6
    public final void Z() {
        this.w0.Z();
    }
}
