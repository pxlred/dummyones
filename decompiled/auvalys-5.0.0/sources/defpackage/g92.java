package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g92 extends kl5 implements h74, m92, d53, sx5 {
    public final e92 A0;
    public final e86 B0;
    public final a86 C0;
    public final e92 D0;
    public final e92 E0;
    public f80 s0;
    public s08 t0;
    public h13 u0;
    public h13 v0;
    public v13 w0;
    public h13 x0;
    public final f92 y0;
    public v63 z0;

    public g92(f80 f80Var, s08 s08Var, h13 h13Var, h13 h13Var2, v13 v13Var, h13 h13Var3) {
        f80Var.getClass();
        h13Var.getClass();
        this.s0 = f80Var;
        this.t0 = s08Var;
        this.u0 = h13Var;
        this.v0 = h13Var2;
        this.w0 = v13Var;
        this.x0 = h13Var3;
        this.y0 = new f92(this);
        this.A0 = new e92(this, (byte) 0);
        this.B0 = new e86(null, js5.Z);
        this.C0 = new a86(0.0f);
        this.D0 = new e92(this, (byte) 1);
        this.E0 = new e92(this, (byte) 2);
    }

    @Override // defpackage.d53
    public final void A0(yv5 yv5Var) {
        if (yv5Var.A1().r0) {
            boolean zA = this.s0.a();
            e86 e86Var = this.B0;
            if (zA) {
                e86Var.setValue(yv5Var);
            } else if (((x64) e86Var.getValue()) != null) {
                e86Var.setValue(null);
            }
        }
    }

    @Override // defpackage.sx5
    public final void J0() {
        f72.P(this, new il1(this, (byte) 3));
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        f92 f92Var = this.y0;
        f92Var.getClass();
        lt0 lt0Var = r74Var.X;
        float fA = lt0Var.a();
        float fW0 = lt0Var.w0();
        long jB = lt0Var.b();
        y64 layoutDirection = r74Var.getLayoutDirection();
        boolean z = (fA == f92Var.X && fW0 == f92Var.Y && f68.a(jB, f92Var.Z) && layoutDirection == f92Var.h0) ? false : true;
        if (z) {
            f92Var.X = fA;
            f92Var.Y = fW0;
            f92Var.Z = jB;
            layoutDirection.getClass();
            f92Var.h0 = layoutDirection;
        }
        if (z) {
            r1();
        }
        this.E0.b(r74Var);
        h13 h13Var = this.x0;
        if (h13Var != null) {
            h13Var.b(r74Var);
        }
        r74Var.d();
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        x75Var.getClass();
        ud6 ud6VarS = x75Var.S(j);
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new p70((Object) ud6VarS, (Object) this, (byte) 24));
    }

    @Override // defpackage.kl5
    public final void j1() {
        this.z0 = eh9.y0(this).b();
        f72.P(this, new il1(this, (byte) 3));
    }

    @Override // defpackage.kl5
    public final void k1() {
        t63 t63VarY0 = eh9.y0(this);
        v63 v63Var = this.z0;
        if (v63Var != null) {
            t63VarY0.a(v63Var);
            this.z0 = null;
        }
        f92 f92Var = this.y0;
        f92Var.X = 1.0f;
        f92Var.Y = 1.0f;
        f92Var.Z = 9205357640488583168L;
        f92Var.h0 = y64.X;
        f92Var.i0 = 0.0f;
        f92Var.j0 = null;
        f92Var.k0.X.clear();
        this.B0.setValue(null);
    }

    public final void r1() {
        if (Build.VERSION.SDK_INT >= 31) {
            h13 h13Var = this.u0;
            f92 f92Var = this.y0;
            f92Var.getClass();
            h13Var.getClass();
            f92Var.i0 = 0.0f;
            f92Var.j0 = null;
            h13Var.b(f92Var);
            v63 v63Var = this.z0;
            if (v63Var != null) {
                v63Var.g(f92Var.j0);
            }
            this.C0.i(f92Var.i0);
        }
    }
}
