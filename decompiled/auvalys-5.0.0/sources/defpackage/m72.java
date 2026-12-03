package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m72 extends kl5 implements of9, v64 {
    public m72 s0;
    public m72 t0;
    public long u0;

    @Override // defpackage.of9
    public final Object E() {
        return u02.Z;
    }

    @Override // defpackage.v64, defpackage.g85
    public final void d(long j) {
        this.u0 = j;
    }

    @Override // defpackage.kl5
    public final void k1() {
        this.t0 = null;
        this.s0 = null;
    }

    public final boolean r1() {
        m72 m72Var = this.s0;
        if (m72Var != null) {
            return m72Var.r1();
        }
        m72 m72Var2 = this.t0;
        if (m72Var2 != null) {
            return m72Var2.r1();
        }
        return false;
    }

    public final void s1() {
        m72 m72Var = this.t0;
        if (m72Var != null) {
            m72Var.s1();
            return;
        }
        m72 m72Var2 = this.s0;
        if (m72Var2 != null) {
            m72Var2.s1();
        }
    }

    public final void t1() {
        m72 m72Var = this.t0;
        if (m72Var != null) {
            m72Var.t1();
        }
        m72 m72Var2 = this.s0;
        if (m72Var2 != null) {
            m72Var2.t1();
        }
        this.s0 = null;
    }

    public final void u1(or1 or1Var) {
        of9 of9Var;
        m72 m72Var;
        m72 m72Var2 = this.s0;
        if (m72Var2 == null || !n72.r(m72Var2, k02.D(or1Var))) {
            if (this.X.r0) {
                ad7 ad7Var = new ad7();
                zl8.k(this, new l72(ad7Var, this, or1Var, (byte) 0));
                of9Var = (of9) ad7Var.X;
            } else {
                of9Var = null;
            }
            m72Var = (m72) of9Var;
        } else {
            m72Var = m72Var2;
        }
        if (m72Var != null && m72Var2 == null) {
            m72Var.s1();
            m72Var.u1(or1Var);
            m72 m72Var3 = this.t0;
            if (m72Var3 != null) {
                m72Var3.t1();
            }
        } else if (m72Var == null && m72Var2 != null) {
            m72 m72Var4 = this.t0;
            if (m72Var4 != null) {
                m72Var4.s1();
                m72Var4.u1(or1Var);
            }
            m72Var2.t1();
        } else if (!tt3.o0(m72Var, m72Var2)) {
            if (m72Var != null) {
                m72Var.s1();
                m72Var.u1(or1Var);
            }
            if (m72Var2 != null) {
                m72Var2.t1();
            }
        } else if (m72Var != null) {
            m72Var.u1(or1Var);
        } else {
            m72 m72Var5 = this.t0;
            if (m72Var5 != null) {
                m72Var5.u1(or1Var);
            }
        }
        this.s0 = m72Var;
    }

    public final void v1() {
        m72 m72Var = this.t0;
        if (m72Var != null) {
            m72Var.v1();
            return;
        }
        m72 m72Var2 = this.s0;
        if (m72Var2 != null) {
            m72Var2.v1();
        }
    }
}
