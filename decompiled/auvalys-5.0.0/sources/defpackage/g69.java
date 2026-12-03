package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g69 extends kl5 implements gg1, h74 {
    public final b89 s0;
    public qh9 t0;
    public s08 u0;

    public g69(b89 b89Var) {
        this.s0 = b89Var;
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        s08 s08Var = this.u0;
        if (s08Var == null) {
            throw um2.c("Min size state is not set.");
        }
        e86 e86Var = (e86) s08Var.g;
        qh9 qh9Var = this.t0;
        if (qh9Var == null) {
            throw um2.c("Font resolution state is not set.");
        }
        Object value = qh9Var.getValue();
        if (!tt3.o0(value, s08Var.f)) {
            s08Var.f = value;
            e86Var.setValue(Boolean.TRUE);
        }
        if (((Boolean) e86Var.getValue()).booleanValue()) {
            s08Var.b = u49.a((b89) s08Var.e, (r02) s08Var.c, (zv2) s08Var.d);
            e86Var.setValue(Boolean.FALSE);
        }
        long j2 = s08Var.b;
        ud6 ud6VarS = x75Var.S(ri1.e(j, ri1.b((int) (j2 >> 32), 0, (int) (j2 & 4294967295L), 0, 10)));
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 25));
    }

    @Override // defpackage.kl5
    public final void j1() {
        b89 b89VarP = ut8.p(this.s0, eh9.A0(this).D0);
        zv2 zv2Var = (zv2) dt1.M(this, jg1.l);
        r1(b89VarP, zv2Var);
        y64 y64Var = eh9.A0(this).D0;
        r02 r02Var = eh9.A0(this).C0;
        qh9 qh9Var = this.t0;
        if (qh9Var == null) {
            throw um2.c("Font resolution state is not set.");
        }
        this.u0 = new s08(y64Var, r02Var, zv2Var, b89VarP, qh9Var.getValue());
    }

    @Override // defpackage.kl5
    public final void k1() {
        this.t0 = null;
        this.u0 = null;
    }

    @Override // defpackage.b02, defpackage.un6
    public final void l() {
        s08 s08Var = this.u0;
        if (s08Var != null) {
            s08.a(s08Var, null, eh9.A0(this).C0, null, 29);
        }
        d6.O(this);
    }

    @Override // defpackage.b02
    public final void m0() {
        s08 s08Var = this.u0;
        if (s08Var != null) {
            s08.a(s08Var, eh9.A0(this).D0, null, null, 30);
        }
        d6.O(this);
    }

    public final void r1(b89 b89Var, zv2 zv2Var) {
        ke8 ke8Var = b89Var.a;
        aw2 aw2Var = ke8Var.f;
        ax2 ax2Var = ke8Var.c;
        if (ax2Var == null) {
            ax2Var = ax2.i0;
        }
        ww2 ww2Var = ke8Var.d;
        int i = ww2Var != null ? ww2Var.a : 0;
        xw2 xw2Var = ke8Var.e;
        this.t0 = ((bw2) zv2Var).b(aw2Var, ax2Var, i, xw2Var != null ? xw2Var.a : 65535);
        d6.O(this);
    }
}
