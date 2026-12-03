package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hj1 extends kl5 implements m92, h74, ow7 {
    public qd s0;
    public lj1 t0;
    public float u0 = 1.0f;
    public boolean v0 = true;
    public ti1 w0;
    public final qx x0;

    public hj1(qx qxVar, qd qdVar, lj1 lj1Var, ti1 ti1Var) {
        this.s0 = qdVar;
        this.t0 = lj1Var;
        this.w0 = ti1Var;
        this.x0 = qxVar;
    }

    @Override // defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        long jB = ri1.b(0, i, 0, 0, 13);
        ti1 ti1Var = this.w0;
        if (ti1Var != null) {
            ti1Var.g(jB);
        }
        if (this.x0.g() == 9205357640488583168L) {
            return x75Var.s0(i);
        }
        long jS1 = s1(jB);
        return Math.max(qi1.i(jS1), x75Var.s0(i));
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        lt0 lt0Var = r74Var.X;
        long jR1 = r1(lt0Var.b());
        long jA = this.s0.a(co9.b(jR1), co9.b(lt0Var.b()), r74Var.getLayoutDirection());
        int i = (int) (jA >> 32);
        int i2 = (int) (jA & 4294967295L);
        eq eqVar = lt0Var.Y;
        long jF = eqVar.F();
        eqVar.z().i();
        try {
            n85 n85Var = (n85) eqVar.Y;
            if (this.v0) {
                n85.y(n85Var, 0.0f, 0.0f, 31);
            }
            n85Var.J(i, i2);
            this.x0.e(r74Var, jR1, this.u0, null);
            eqVar.z().q();
            eqVar.R(jF);
            r74Var.d();
        } catch (Throwable th) {
            wl1.t(eqVar, jF);
            throw th;
        }
    }

    @Override // defpackage.h74
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        long jB = ri1.b(0, 0, 0, i, 7);
        ti1 ti1Var = this.w0;
        if (ti1Var != null) {
            ti1Var.g(jB);
        }
        if (this.x0.g() == 9205357640488583168L) {
            return x75Var.E(i);
        }
        long jS1 = s1(jB);
        return Math.max(qi1.j(jS1), x75Var.E(i));
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        ti1 ti1Var = this.w0;
        if (ti1Var != null) {
            ti1Var.g(j);
        }
        ud6 ud6VarS = x75Var.S(s1(j));
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 0));
    }

    @Override // defpackage.kl5
    public final void j1() {
        im1 im1VarF1 = f1();
        qx qxVar = this.x0;
        qxVar.p0 = im1VarF1;
        qxVar.i();
    }

    @Override // defpackage.kl5
    public final void k1() {
        this.x0.f();
    }

    @Override // defpackage.kl5
    public final void l1() {
        this.x0.l(null);
    }

    public final long r1(long j) {
        if (f68.c(j)) {
            return 0L;
        }
        long jG = this.x0.g();
        if (jG != 9205357640488583168L) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jG >> 32));
            if (Math.abs(fIntBitsToFloat) > Float.MAX_VALUE) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            }
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jG & 4294967295L));
            if (Math.abs(fIntBitsToFloat2) > Float.MAX_VALUE) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            }
            long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
            long jB = this.t0.b(jFloatToRawIntBits, j);
            if (Math.abs(Float.intBitsToFloat((int) (jB >> 32))) <= Float.MAX_VALUE && Math.abs(Float.intBitsToFloat((int) (4294967295L & jB))) <= Float.MAX_VALUE) {
                return y32.c0(jFloatToRawIntBits, jB);
            }
        }
        return j;
    }

    public final long s1(long j) {
        float fJ;
        int i;
        float f;
        boolean zF = qi1.f(j);
        boolean zE = qi1.e(j);
        if (!zF || !zE) {
            boolean z = qi1.d(j) && qi1.c(j);
            qx qxVar = this.x0;
            long jG = qxVar.g();
            if (jG != 9205357640488583168L) {
                if (z && (zF || zE)) {
                    fJ = qi1.h(j);
                    i = qi1.g(j);
                } else {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jG >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jG & 4294967295L));
                    if (Math.abs(fIntBitsToFloat) <= Float.MAX_VALUE) {
                        int i2 = co9.b;
                        float fJ2 = qi1.j(j);
                        float fH = qi1.h(j);
                        if (fIntBitsToFloat < fJ2) {
                            fIntBitsToFloat = fJ2;
                        }
                        if (fIntBitsToFloat <= fH) {
                            fH = fIntBitsToFloat;
                        }
                        fJ = fH;
                    } else {
                        fJ = qi1.j(j);
                    }
                    if (Math.abs(fIntBitsToFloat2) <= Float.MAX_VALUE) {
                        int i3 = co9.b;
                        float fI = qi1.i(j);
                        float fG = qi1.g(j);
                        if (fIntBitsToFloat2 < fI) {
                            fIntBitsToFloat2 = fI;
                        }
                        if (fIntBitsToFloat2 <= fG) {
                            fG = fIntBitsToFloat2;
                        }
                        f = fG;
                        long jR1 = r1((Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(fJ) << 32));
                        return qi1.a(ri1.g(k75.m0(Float.intBitsToFloat((int) (jR1 >> 32))), j), 0, ri1.f(k75.m0(Float.intBitsToFloat((int) (jR1 & 4294967295L))), j), 0, 10, j);
                    }
                    i = qi1.i(j);
                }
                f = i;
                long jR12 = r1((Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(fJ) << 32));
                return qi1.a(ri1.g(k75.m0(Float.intBitsToFloat((int) (jR12 >> 32))), j), 0, ri1.f(k75.m0(Float.intBitsToFloat((int) (jR12 & 4294967295L))), j), 0, 10, j);
            }
            if (z && ((px) qxVar.w0.X.getValue()).a() != null) {
                return qi1.a(qi1.h(j), 0, qi1.g(j), 0, 10, j);
            }
        }
        return j;
    }

    @Override // defpackage.h74
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        long jB = ri1.b(0, 0, 0, i, 7);
        ti1 ti1Var = this.w0;
        if (ti1Var != null) {
            ti1Var.g(jB);
        }
        if (this.x0.g() == 9205357640488583168L) {
            return x75Var.P(i);
        }
        long jS1 = s1(jB);
        return Math.max(qi1.j(jS1), x75Var.P(i));
    }

    @Override // defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        long jB = ri1.b(0, i, 0, 0, 13);
        ti1 ti1Var = this.w0;
        if (ti1Var != null) {
            ti1Var.g(jB);
        }
        if (this.x0.g() == 9205357640488583168L) {
            return x75Var.j(i);
        }
        long jS1 = s1(jB);
        return Math.max(qi1.i(jS1), x75Var.j(i));
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
    }
}
