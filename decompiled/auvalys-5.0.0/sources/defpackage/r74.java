package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r74 implements n92 {
    public final lt0 X = new lt0();
    public m92 Y;

    @Override // defpackage.n92
    public final void A(sj sjVar, long j, float f, o92 o92Var, int i) {
        this.X.A(sjVar, j, f, o92Var, i);
    }

    @Override // defpackage.n92
    public final void B(long j, long j2, long j3, float f, int i, tj tjVar, int i2) {
        this.X.B(j, j2, j3, f, i, tjVar, i2);
    }

    @Override // defpackage.n92
    public final void C0(long j, long j2, long j3, long j4, o92 o92Var, float f) {
        this.X.C0(j, j2, j3, j4, o92Var, f);
    }

    @Override // defpackage.r02
    public final float D0(float f) {
        return this.X.a() * f;
    }

    @Override // defpackage.r02
    public final long H(float f) {
        return this.X.H(f);
    }

    @Override // defpackage.n92
    public final eq H0() {
        return this.X.Y;
    }

    @Override // defpackage.r02
    public final long I(long j) {
        return this.X.I(j);
    }

    @Override // defpackage.n92
    public final void J(long j, h13 h13Var, v63 v63Var) {
        v63Var.e(this, getLayoutDirection(), j, new ox3((Object) this, (Object) this.Y, h13Var, (byte) 2));
    }

    @Override // defpackage.n92
    public final void L(long j, long j2, long j3, float f, o92 o92Var, int i) {
        this.X.L(j, j2, j3, f, o92Var, i);
    }

    @Override // defpackage.r02
    public final int M0(float f) {
        return this.X.M0(f);
    }

    @Override // defpackage.n92
    public final void O(long j, float f, float f2, long j2, long j3, float f3, o92 o92Var) {
        this.X.O(j, f, f2, j2, j3, f3, o92Var);
    }

    @Override // defpackage.n92
    public final long P0() {
        return this.X.P0();
    }

    @Override // defpackage.r02
    public final float Q(long j) {
        return this.X.Q(j);
    }

    @Override // defpackage.r02
    public final long S0(long j) {
        return this.X.S0(j);
    }

    @Override // defpackage.n92
    public final void T(nf0 nf0Var, float f, long j, float f2, int i) {
        this.X.T(nf0Var, f, j, f2, i);
    }

    @Override // defpackage.n92
    public final void V(lj3 lj3Var, s81 s81Var) {
        this.X.V(lj3Var, s81Var);
    }

    @Override // defpackage.r02
    public final float W0(long j) {
        return this.X.W0(j);
    }

    @Override // defpackage.r02
    public final float a() {
        return this.X.a();
    }

    @Override // defpackage.n92
    public final long b() {
        return this.X.b();
    }

    public final void d() {
        lt0 lt0Var = this.X;
        eq eqVar = lt0Var.Y;
        it0 it0VarZ = lt0Var.Y.z();
        b02 b02Var = this.Y;
        if (b02Var == null) {
            throw wl1.e("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        kl5 kl5Var = (kl5) b02Var;
        kl5 kl5VarT0 = kl5Var.X.j0;
        if (kl5VarT0 == null || (kl5VarT0.h0 & 4) == 0) {
            kl5VarT0 = null;
        } else {
            while (kl5VarT0 != null) {
                int i = kl5VarT0.Z;
                if ((i & 2) != 0) {
                    break;
                } else if ((i & 4) != 0) {
                    break;
                } else {
                    kl5VarT0 = kl5VarT0.j0;
                }
            }
            kl5VarT0 = null;
        }
        if (kl5VarT0 == null) {
            yv5 yv5VarX0 = eh9.x0(b02Var, 4);
            if (yv5VarX0.A1() == kl5Var.X) {
                yv5VarX0 = yv5VarX0.z0;
                yv5VarX0.getClass();
            }
            yv5VarX0.Q1(it0VarZ, (v63) eqVar.Z);
            return;
        }
        dr5 dr5Var = null;
        while (kl5VarT0 != null) {
            if (kl5VarT0 instanceof m92) {
                m92 m92Var = (m92) kl5VarT0;
                v63 v63Var = (v63) eqVar.Z;
                yv5 yv5VarX02 = eh9.x0(m92Var, 4);
                long jE0 = y32.e0(yv5VarX02.Z);
                p74 p74Var = yv5VarX02.y0;
                p74Var.getClass();
                ((rg) s74.a(p74Var)).getSharedDrawScope().j(it0VarZ, jE0, yv5VarX02, m92Var, v63Var);
            } else if ((kl5VarT0.Z & 4) != 0 && (kl5VarT0 instanceof c02)) {
                int i2 = 0;
                for (kl5 kl5Var2 = ((c02) kl5VarT0).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                    if ((kl5Var2.Z & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            kl5VarT0 = kl5Var2;
                        } else {
                            if (dr5Var == null) {
                                dr5Var = new dr5(new kl5[16]);
                            }
                            if (kl5VarT0 != null) {
                                dr5Var.b(kl5VarT0);
                                kl5VarT0 = null;
                            }
                            dr5Var.b(kl5Var2);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            kl5VarT0 = eh9.t0(dr5Var);
        }
    }

    @Override // defpackage.r02
    public final long d0(float f) {
        return this.X.d0(f);
    }

    @Override // defpackage.n92
    public final y64 getLayoutDirection() {
        return this.X.X.b;
    }

    public final void j(it0 it0Var, long j, yv5 yv5Var, m92 m92Var, v63 v63Var) {
        m92 m92Var2 = this.Y;
        this.Y = m92Var;
        y64 y64Var = yv5Var.y0.D0;
        eq eqVar = this.X.Y;
        r02 r02VarC = eqVar.C();
        y64 y64VarE = eqVar.E();
        it0 it0VarZ = eqVar.z();
        long jF = eqVar.F();
        v63 v63Var2 = (v63) eqVar.Z;
        eqVar.P(yv5Var);
        eqVar.Q(y64Var);
        eqVar.O(it0Var);
        eqVar.R(j);
        eqVar.Z = v63Var;
        it0Var.i();
        try {
            m92Var.K0(this);
            it0Var.q();
            eqVar.P(r02VarC);
            eqVar.Q(y64VarE);
            eqVar.O(it0VarZ);
            eqVar.R(jF);
            eqVar.Z = v63Var2;
            this.Y = m92Var2;
        } catch (Throwable th) {
            it0Var.q();
            eqVar.P(r02VarC);
            eqVar.Q(y64VarE);
            eqVar.O(it0VarZ);
            eqVar.R(jF);
            eqVar.Z = v63Var2;
            throw th;
        }
    }

    @Override // defpackage.r02
    public final float j0(int i) {
        return this.X.j0(i);
    }

    @Override // defpackage.r02
    public final float n0(float f) {
        return this.X.n0(f);
    }

    @Override // defpackage.n92
    public final void p0(long j, float f, long j2, float f2, o92 o92Var, int i) {
        this.X.p0(j, f, j2, f2, o92Var, i);
    }

    @Override // defpackage.n92
    public final void q0(nf0 nf0Var, long j, long j2, float f, o92 o92Var, int i) {
        this.X.q0(nf0Var, j, j2, f, o92Var, i);
    }

    @Override // defpackage.n92
    public final void t0(lj3 lj3Var, long j, long j2, long j3, long j4, float f, s81 s81Var, int i) {
        this.X.t0(lj3Var, j, j2, j3, j4, f, s81Var, i);
    }

    @Override // defpackage.n92
    public final void w(sj sjVar, nf0 nf0Var, float f, o92 o92Var, int i) {
        this.X.w(sjVar, nf0Var, f, o92Var, i);
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.X.w0();
    }

    @Override // defpackage.n92
    public final void z0(nf0 nf0Var, long j, long j2, long j3, float f, o92 o92Var) {
        this.X.z0(nf0Var, j, j2, j3, f, o92Var);
    }
}
