package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u74 implements vq8, e85 {
    public final /* synthetic */ x74 X;
    public final /* synthetic */ c84 Y;

    public u74(c84 c84Var) {
        this.Y = c84Var;
        this.X = c84Var.l0;
    }

    @Override // defpackage.r02
    public final float D0(float f) {
        return this.X.a() * f;
    }

    @Override // defpackage.vq8
    public final List F(v13 v13Var, Object obj) {
        c84 c84Var = this.Y;
        p74 p74Var = c84Var.X;
        tq5 tq5Var = c84Var.k0;
        p74 p74Var2 = (p74) tq5Var.g(obj);
        if (p74Var2 != null && ((dr5) ((jq5) p74Var.o()).Y).i(p74Var2) < c84Var.h0) {
            return p74Var2.m();
        }
        tq5 tq5Var2 = c84Var.p0;
        tq5 tq5Var3 = c84Var.n0;
        dr5 dr5Var = c84Var.q0;
        if (dr5Var.Z < c84Var.i0) {
            gq3.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        p74 p74Var3 = (p74) tq5Var.g(obj);
        int i = dr5Var.Z;
        int i2 = c84Var.i0;
        if (i == i2) {
            dr5Var.b(obj);
        } else {
            Object[] objArr = dr5Var.X;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        c84Var.i0++;
        boolean zB = tq5Var3.b(obj);
        if (zB || p74Var3 != null) {
            if (!zB && p74Var3 != null) {
                c84Var.j(((dr5) ((jq5) p74Var.o()).Y).i(p74Var3), ((dr5) ((jq5) p74Var.o()).Y).Z);
                c84Var.s0++;
                tq5Var.k(obj);
                tq5Var3.m(obj, p74Var3);
                tq5Var2.m(obj, c84Var.e(obj));
                if (p74Var.H()) {
                    c84Var.h();
                }
            }
            p74 p74Var4 = (p74) tq5Var3.g(obj);
            v74 v74Var = p74Var4 != null ? (v74) c84Var.j0.g(p74Var4) : null;
            if (v74Var != null && v74Var.d) {
                c84Var.m(p74Var4, obj, false, v13Var);
            }
            if ((v74Var != null ? v74Var.f : null) != null) {
                c84Var.c(v74Var, true);
            }
        } else {
            c84Var.k(obj, v13Var, false);
            tq5Var2.m(obj, c84Var.e(obj));
        }
        p74 p74Var5 = (p74) tq5Var3.g(obj);
        if (p74Var5 == null) {
            return ge2.X;
        }
        List listQ0 = p74Var5.K0.p.Q0();
        jq5 jq5Var = (jq5) listQ0;
        int i3 = ((dr5) jq5Var.Y).Z;
        for (int i4 = 0; i4 < i3; i4++) {
            ((a85) jq5Var.get(i4)).j0.b = true;
        }
        return listQ0;
    }

    @Override // defpackage.r02
    public final long H(float f) {
        return this.X.H(f);
    }

    @Override // defpackage.r02
    public final long I(long j) {
        return this.X.I(j);
    }

    @Override // defpackage.e85
    public final c85 L0(int i, int i2, Map map, h13 h13Var, h13 h13Var2) {
        return this.X.L0(i, i2, map, h13Var, h13Var2);
    }

    @Override // defpackage.r02
    public final int M0(float f) {
        return this.X.M0(f);
    }

    @Override // defpackage.r02
    public final float Q(long j) {
        return this.X.Q(j);
    }

    @Override // defpackage.r02
    public final long S0(long j) {
        return this.X.S0(j);
    }

    @Override // defpackage.r02
    public final float W0(long j) {
        return this.X.W0(j);
    }

    @Override // defpackage.r02
    public final float a() {
        return this.X.Y;
    }

    @Override // defpackage.e85
    public final c85 c0(int i, int i2, Map map, h13 h13Var) {
        return this.X.L0(i, i2, map, null, h13Var);
    }

    @Override // defpackage.r02
    public final long d0(float f) {
        return this.X.d0(f);
    }

    @Override // defpackage.kt3
    public final y64 getLayoutDirection() {
        return this.X.X;
    }

    @Override // defpackage.r02
    public final float j0(int i) {
        return this.X.j0(i);
    }

    @Override // defpackage.r02
    public final float n0(float f) {
        return this.X.n0(f);
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.X.Z;
    }

    @Override // defpackage.kt3
    public final boolean y0() {
        return this.X.y0();
    }
}
