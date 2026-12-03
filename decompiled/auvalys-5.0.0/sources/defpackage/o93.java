package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o93 extends kl5 implements gg1, h74, sx5 {
    public b89 s0;
    public byte t0;
    public int u0;
    public boolean v0;
    public int w0;
    public int x0;
    public b89 y0;
    public qh9 z0;

    @Override // defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        s1(iz4Var);
        int i2 = this.w0;
        if (i2 == this.x0) {
            return i2;
        }
        int iS0 = x75Var.s0(i);
        int i3 = this.w0;
        int i4 = this.x0;
        if (iS0 < i3) {
            iS0 = i3;
        }
        return iS0 > i4 ? i4 : iS0;
    }

    @Override // defpackage.sx5
    public final void J0() {
        if (this.z0 != null) {
            f72.P(this, new n93(this, (byte) 1));
        }
        this.v0 = true;
        d6.O(this);
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        if (this.v0) {
            r1(e85Var, t1(), (zv2) dt1.M(this, jg1.l));
            this.v0 = false;
        }
        int i = this.w0;
        int iB = i != -1 ? v62.B(i, qi1.i(j), qi1.g(j)) : qi1.i(j);
        int i2 = this.x0;
        ud6 ud6VarS = x75Var.S(qi1.a(0, 0, iB, i2 != -1 ? v62.B(i2, qi1.i(j), qi1.g(j)) : qi1.g(j), 3, j));
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 10));
    }

    @Override // defpackage.kl5
    public final void j1() {
        zv2 zv2Var = (zv2) dt1.M(this, jg1.l);
        this.y0 = ut8.p(this.s0, eh9.A0(this).D0);
        aw2 aw2Var = t1().a.f;
        ax2 ax2Var = t1().a.c;
        if (ax2Var == null) {
            ax2Var = ax2.i0;
        }
        ww2 ww2Var = t1().a.d;
        int i = ww2Var != null ? ww2Var.a : 0;
        xw2 xw2Var = t1().a.e;
        this.z0 = ((bw2) zv2Var).b(aw2Var, ax2Var, i, xw2Var != null ? xw2Var.a : 65535);
        f72.P(this, new n93(this, (byte) 0));
        this.v0 = true;
    }

    @Override // defpackage.kl5
    public final void k1() {
        this.y0 = null;
        this.z0 = null;
        this.v0 = false;
    }

    @Override // defpackage.b02, defpackage.un6
    public final void l() {
        this.v0 = true;
        d6.O(this);
    }

    @Override // defpackage.b02
    public final void m0() {
        this.y0 = ut8.p(this.s0, eh9.A0(this).D0);
        this.v0 = true;
        d6.O(this);
    }

    public final void r1(e85 e85Var, b89 b89Var, zv2 zv2Var) {
        a79 a79Var = u49.b(b89Var, e85Var, zv2Var, 3, true).d;
        float fG = a79Var.g(0);
        float fG2 = a79Var.g(1);
        float fG3 = a79Var.g(2);
        this.w0 = s22.v(fG, fG2, fG3, this.t0, 1);
        this.x0 = s22.v(fG, fG2, fG3, this.u0, Integer.MAX_VALUE);
    }

    public final void s1(iz4 iz4Var) {
        if (this.v0) {
            r1(iz4Var, t1(), (zv2) dt1.M(this, jg1.l));
            this.v0 = false;
        }
        int i = this.w0;
        this.w0 = i >= 0 ? i : 0;
        int i2 = this.x0;
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        this.x0 = i2;
    }

    public final b89 t1() {
        b89 b89Var = this.y0;
        if (b89Var != null) {
            return b89Var;
        }
        throw um2.c("Resolved style is not set.");
    }

    @Override // defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        s1(iz4Var);
        int i2 = this.w0;
        int i3 = this.x0;
        if (i2 == i3) {
            return i3;
        }
        int iJ = x75Var.j(i);
        int i4 = this.w0;
        int i5 = this.x0;
        if (iJ < i4) {
            iJ = i4;
        }
        return iJ > i5 ? i5 : iJ;
    }
}
