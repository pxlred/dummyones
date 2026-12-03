package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class na3 extends kl5 implements m92 {
    public s08 s0;
    public f13 t0;
    public v63 u0;
    public final cd9 v0;
    public sj w0;
    public final e21 x0;

    public na3(s08 s08Var, f13 f13Var) {
        this.s0 = s08Var;
        this.t0 = f13Var;
        cd9 cd9VarJ = yd5.j();
        cd9VarJ.C(1);
        this.v0 = cd9VarJ;
        this.x0 = new e21((byte) 4);
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        sj sjVarA;
        lt0 lt0Var = r74Var.X;
        ka3 ka3Var = (ka3) this.t0.a();
        if (ka3Var != null) {
            float f = ka3Var.a;
            sa3 sa3Var = ka3Var.d;
            if (f > 0.0f) {
                r74Var.d();
                v63 v63Var = this.u0;
                if (v63Var != null) {
                    long jCeil = ((((int) Math.ceil(Float.intBitsToFloat((int) (r8 >> 32)))) + 2) << 32) | ((((int) Math.ceil(Float.intBitsToFloat((int) (r8 & 4294967295L)))) + 2) & 4294967295L);
                    m52 m52VarA = ((r08) this.s0.g).a(lt0Var.b(), r74Var.getLayoutDirection(), r74Var);
                    if (m52VarA instanceof v26) {
                        sjVarA = this.w0;
                        if (sjVarA == null) {
                            sjVarA = vj.a();
                            this.w0 = sjVarA;
                        }
                    } else {
                        sjVarA = null;
                    }
                    long jA = sa3Var.a();
                    cd9 cd9Var = this.v0;
                    cd9Var.t(jA);
                    Paint paint = (Paint) cd9Var.Z;
                    float fD0 = r74Var.D0(f);
                    float fB = f68.b(lt0Var.b()) / 2.0f;
                    if (fD0 > fB) {
                        fD0 = fB;
                    }
                    cd9Var.B(((float) Math.ceil(fD0)) * 2.0f);
                    float fD02 = r74Var.D0(ka3Var.b);
                    paint.setMaskFilter(fD02 > 0.0f ? new BlurMaskFilter(fD02, BlurMaskFilter.Blur.NORMAL) : null);
                    if (Build.VERSION.SDK_INT >= 33) {
                        sk skVarB = sa3Var.b(r74Var, (r08) this.s0.g, this.x0);
                        paint.setShader(skVarB != null ? skVarB.a : null);
                    }
                    v63Var.f(ka3Var.c);
                    int iW = sa3Var.w();
                    x63 x63Var = v63Var.a;
                    if (x63Var.w() != iW) {
                        x63Var.h(iW);
                    }
                    r74Var.J(jCeil, new s4(m52VarA, sjVarA, this, (byte) 24), v63Var);
                    ((n85) lt0Var.Y.Y).J(-1.0f, -1.0f);
                    try {
                        a52.y(r74Var, v63Var);
                        return;
                    } finally {
                        ((n85) lt0Var.Y.Y).J(1.0f, 1.0f);
                    }
                }
                return;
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
        this.u0 = eh9.y0(this).b();
    }

    @Override // defpackage.kl5
    public final void k1() {
        t63 t63VarY0 = eh9.y0(this);
        v63 v63Var = this.u0;
        if (v63Var != null) {
            t63VarY0.a(v63Var);
            this.u0 = null;
        }
        this.w0 = null;
        this.x0.X.clear();
    }
}
