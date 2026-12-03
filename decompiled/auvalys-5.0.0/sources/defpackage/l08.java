package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Paint;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l08 extends kl5 implements m92 {
    public s08 s0;
    public f13 t0;
    public v63 u0;
    public final cd9 v0 = yd5.j();

    public l08(s08 s08Var, f13 f13Var) {
        this.s0 = s08Var;
        this.t0 = f13Var;
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        lt0 lt0Var = r74Var.X;
        f08 f08Var = (f08) this.t0.a();
        if (f08Var == null) {
            r74Var.d();
            return;
        }
        long j = f08Var.b;
        float f = f08Var.a;
        v63 v63Var = this.u0;
        if (v63Var != null) {
            long jB = lt0Var.b();
            y64 layoutDirection = r74Var.getLayoutDirection();
            final float fD0 = r74Var.D0(f);
            final float fD02 = r74Var.D0(g72.a(j));
            final float fD03 = r74Var.D0(g72.b(j));
            float f2 = 4.0f * fD0;
            long jCeil = (((int) Math.ceil((Float.intBitsToFloat((int) (jB >> 32)) + f2) + fD02)) << 32) | (((int) Math.ceil(Float.intBitsToFloat((int) (jB & 4294967295L)) + f2 + fD03)) & 4294967295L);
            final m52 m52VarA = ((r08) this.s0.g).a(jB, layoutDirection, r74Var);
            long j2 = f08Var.c;
            cd9 cd9Var = this.v0;
            cd9Var.t(j2);
            float fD04 = r74Var.D0(f);
            ((Paint) cd9Var.Z).setMaskFilter(fD04 > 0.0f ? new BlurMaskFilter(fD04, BlurMaskFilter.Blur.NORMAL) : null);
            v63Var.f(f08Var.d);
            x63 x63Var = v63Var.a;
            if (x63Var.w() != 3) {
                x63Var.h(3);
            }
            r74Var.J(jCeil, new h13() { // from class: k08
                @Override // defpackage.h13
                public final Object b(Object obj) {
                    m52 m52Var = m52VarA;
                    l08 l08Var = this;
                    n92 n92Var = (n92) obj;
                    n92Var.getClass();
                    float f3 = fD0 * 2.0f;
                    float f4 = fD02;
                    float f5 = f3 + f4;
                    float f6 = fD03;
                    float f7 = f3 + f6;
                    ((n85) n92Var.H0().Y).J(f5, f7);
                    try {
                        it0 it0VarZ = n92Var.H0().z();
                        v62.K(it0VarZ, m52Var, l08Var.v0);
                        it0VarZ.p(-f4, -f6);
                        v62.K(it0VarZ, m52Var, j08.a);
                        it0VarZ.p(f4, f6);
                        ((n85) n92Var.H0().Y).J(-f5, -f7);
                        return dj9.a;
                    } catch (Throwable th) {
                        ((n85) n92Var.H0().Y).J(-f5, -f7);
                        throw th;
                    }
                }
            }, v63Var);
            float f3 = 2.0f * (-fD0);
            ((n85) lt0Var.Y.Y).J(f3, f3);
            try {
                a52.y(r74Var, v63Var);
            } finally {
                float f4 = -f3;
                ((n85) lt0Var.Y.Y).J(f4, f4);
            }
        }
        r74Var.d();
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
