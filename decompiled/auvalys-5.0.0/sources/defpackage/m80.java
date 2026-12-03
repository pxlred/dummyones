package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m80 extends kl5 implements m92, sx5, ow7 {
    public m52 A0;
    public long s0;
    public nf0 t0;
    public float u0;
    public p08 v0;
    public long w0;
    public y64 x0;
    public m52 y0;
    public p08 z0;

    @Override // defpackage.sx5
    public final void J0() {
        this.w0 = 9205357640488583168L;
        this.x0 = null;
        this.y0 = null;
        this.z0 = null;
        y12.i0(this);
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        m52 m52Var;
        m52 m52Var2;
        lt0 lt0Var = r74Var.X;
        if (this.v0 == oz.z) {
            if (!di9.a(this.s0, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u))) {
                n92.I0(r74Var, this.s0, 0L, 0L, 0.0f, null, 0, 126);
            }
            nf0 nf0Var = this.t0;
            if (nf0Var != null) {
                n92.T0(r74Var, nf0Var, 0L, 0L, this.u0, null, 0, 118);
            }
        } else {
            if (f68.a(lt0Var.b(), this.w0) && r74Var.getLayoutDirection() == this.x0 && tt3.o0(this.z0, this.v0)) {
                m52Var = this.y0;
                m52Var.getClass();
            } else {
                f72.P(this, new r4(this, r74Var, (byte) 11));
                m52Var = this.A0;
                this.A0 = null;
            }
            this.y0 = m52Var;
            this.w0 = lt0Var.b();
            this.x0 = r74Var.getLayoutDirection();
            this.z0 = this.v0;
            m52Var.getClass();
            if (di9.a(this.s0, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u))) {
                m52Var2 = m52Var;
            } else {
                m52 m52Var3 = m52Var;
                v62.M(r74Var, m52Var3, this.s0, null, 60);
                m52Var2 = m52Var3;
            }
            nf0 nf0Var2 = this.t0;
            if (nf0Var2 != null) {
                v62.L(r74Var, m52Var2, nf0Var2, this.u0, null, 56);
            }
        }
        r74Var.d();
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        uw7.n(ww7Var, this.v0);
    }

    @Override // defpackage.ow7
    public final boolean y() {
        return false;
    }
}
