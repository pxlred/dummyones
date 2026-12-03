package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qq3 extends kl5 implements m92 {
    public s08 s0;
    public f13 t0;
    public v63 u0;
    public sj w0;
    public final cd9 v0 = yd5.j();
    public float x0 = Float.NaN;

    public qq3(s08 s08Var, f13 f13Var) {
        this.s0 = s08Var;
        this.t0 = f13Var;
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        nq3 nq3Var;
        sj sjVarA;
        lt0 lt0Var = r74Var.X;
        r74Var.d();
        if (Build.VERSION.SDK_INT < 31 || (nq3Var = (nq3) this.t0.a()) == null) {
            return;
        }
        long j = nq3Var.b;
        v63 v63Var = this.u0;
        if (v63Var != null) {
            long jB = lt0Var.b();
            y64 layoutDirection = r74Var.getLayoutDirection();
            float fD0 = r74Var.D0(nq3Var.a);
            float fD02 = r74Var.D0(g72.a(j));
            float fD03 = r74Var.D0(g72.b(j));
            m52 m52VarA = ((r08) this.s0.g).a(jB, layoutDirection, r74Var);
            if (m52VarA instanceof v26) {
                sjVarA = this.w0;
                if (sjVarA == null) {
                    sjVarA = vj.a();
                    this.w0 = sjVarA;
                }
            } else {
                sjVarA = null;
            }
            this.v0.t(nq3Var.c);
            v63Var.f(nq3Var.d);
            x63 x63Var = v63Var.a;
            if (x63Var.w() != 3) {
                x63Var.h(3);
            }
            if (this.x0 != fD0) {
                v63Var.g(fD0 > 0.0f ? new gd0(null, fD0, fD0, 3) : null);
                this.x0 = fD0;
            }
            sj sjVar = sjVarA;
            r74Var.J(y32.d0(lt0Var.b()), new cc3(m52VarA, sjVar, this, fD02, fD03), v63Var);
            it0 it0VarZ = lt0Var.Y.z();
            it0VarZ.i();
            n62.t(it0VarZ, m52VarA, sjVar);
            a52.y(r74Var, v63Var);
            it0VarZ.q();
        }
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.kl5
    public final void j1() {
        v63 v63VarB = eh9.y0(this).b();
        x63 x63Var = v63VarB.a;
        if (x63Var.C() != 1) {
            x63Var.Q(1);
        }
        this.u0 = v63VarB;
    }

    @Override // defpackage.kl5
    public final void k1() {
        t63 t63VarY0 = eh9.y0(this);
        v63 v63Var = this.u0;
        if (v63Var != null) {
            t63VarY0.a(v63Var);
            this.u0 = null;
        }
    }
}
