package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k49 extends c02 implements gg1, w39 {
    public ka4 u0;
    public h13 v0;
    public h13 w0;
    public h13 x0;
    public yi8 y0;
    public final j12 z0 = o98.b(new qg8((Object) this, (byte) 8));
    public qc7 A0 = qc7.e;

    public k49(ka4 ka4Var, h13 h13Var, h13 h13Var2, h13 h13Var3) {
        this.u0 = ka4Var;
        this.v0 = h13Var;
        this.w0 = h13Var2;
        this.x0 = h13Var3;
    }

    @Override // defpackage.w39
    public final qc7 C(x64 x64Var) {
        if (!this.r0) {
            return this.A0;
        }
        qc7 qc7Var = (qc7) this.x0.b(x64Var);
        if (qc7Var == null) {
            return this.A0;
        }
        this.A0 = qc7Var;
        return qc7Var;
    }

    @Override // defpackage.kl5
    public final void j1() {
        ka4 ka4Var = this.u0;
        ka4Var.Z = dc9.Z;
        ka4Var.Y = this;
    }

    @Override // defpackage.w39
    public final v39 k0() {
        return (v39) this.z0.getValue();
    }

    @Override // defpackage.kl5
    public final void k1() {
        ka4 ka4Var = this.u0;
        ka4Var.Z = dc9.Y;
        ka4Var.Y = null;
    }

    @Override // defpackage.w39
    public final long x(x64 x64Var) {
        return C(x64Var).e();
    }
}
