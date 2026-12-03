package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class li0 extends kl5 implements sx5, og0, m92 {
    public final ni0 s0;
    public boolean t0;
    public h13 u0;

    public li0(ni0 ni0Var, h13 h13Var) {
        this.s0 = ni0Var;
        this.u0 = h13Var;
        ni0Var.X = this;
    }

    @Override // defpackage.sx5
    public final void J0() {
        r1();
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        boolean z = this.t0;
        ni0 ni0Var = this.s0;
        if (!z) {
            ni0Var.Y = null;
            f72.P(this, new r4(this, ni0Var, (byte) 16));
            if (ni0Var.Y == null) {
                throw wl1.e("DrawResult not defined, did you forget to call onDraw?");
            }
            this.t0 = true;
        }
        or1 or1Var = ni0Var.Y;
        or1Var.getClass();
        ((h13) or1Var.Y).b(r74Var);
    }

    @Override // defpackage.og0
    public final r02 a() {
        return eh9.A0(this).C0;
    }

    @Override // defpackage.og0
    public final long b() {
        return y32.e0(eh9.x0(this, 4).Z);
    }

    @Override // defpackage.m92
    public final void f0() {
        r1();
    }

    @Override // defpackage.og0
    public final y64 getLayoutDirection() {
        return eh9.A0(this).D0;
    }

    @Override // defpackage.b02, defpackage.un6
    public final void l() {
        r1();
    }

    @Override // defpackage.kl5
    public final void l1() {
        r1();
    }

    @Override // defpackage.b02
    public final void m0() {
        r1();
    }

    public final void r1() {
        this.t0 = false;
        this.s0.Y = null;
        y12.i0(this);
    }

    @Override // defpackage.kl5
    public final void k1() {
    }
}
