package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q31 extends c02 implements un6, gg1, v64 {
    public final e86 A0 = n62.N(new ms3(0));
    public final cu8 B0;
    public final cu8 C0;
    public xe u0;
    public boolean v0;
    public int w0;
    public qo x0;
    public float y0;
    public float z0;

    public q31(xe xeVar, boolean z, int i, qo qoVar) {
        this.u0 = xeVar;
        this.v0 = z;
        this.w0 = i;
        this.x0 = qoVar;
        cu8 cu8VarA = xt8.a(new o31(this, (byte) 1));
        r1(cu8VarA);
        this.B0 = cu8VarA;
        cu8 cu8VarA2 = xt8.a(new o31(this, (byte) 0));
        r1(cu8VarA2);
        this.C0 = cu8VarA2;
    }

    @Override // defpackage.un6
    public final void P(jn6 jn6Var, kn6 kn6Var, long j) {
        this.B0.P(jn6Var, kn6Var, j);
        this.C0.P(jn6Var, kn6Var, j);
    }

    @Override // defpackage.un6
    public final void Z() {
        this.B0.Z();
        this.C0.Z();
    }

    @Override // defpackage.v64, defpackage.g85
    public final void d(long j) {
        this.A0.setValue(new ms3(y32.C(j)));
        this.u0.Z.setValue(new d72(eh9.A0(this).C0.j0((int) (j >> 32))));
    }

    public final float u1() {
        r02 r02Var = eh9.A0(this).C0;
        xp5 xp5Var = aa9.a;
        return (r02Var.D0(74.0f) * r02Var.M0(this.u0.o())) / r02Var.M0(256.0f);
    }
}
