package defpackage;

import android.os.Trace;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qx extends d76 implements ge7 {
    public static final gk x0 = new gk((byte) 28);
    public s81 l0;
    public boolean m0;
    public t14 n0;
    public im1 p0;
    public tx s0;
    public kx t0;
    public final sj8 u0;
    public final sj8 v0;
    public final y67 w0;
    public final e86 j0 = n62.N(null);
    public float k0 = 1.0f;
    public long o0 = 9205357640488583168L;
    public h13 q0 = x0;
    public lj1 r0 = kj1.b;

    public qx(kx kxVar) {
        this.t0 = kxVar;
        this.u0 = k75.k(kxVar);
        sj8 sj8VarK = k75.k(lx.a);
        this.v0 = sj8VarK;
        this.w0 = s22.k(sj8VarK);
    }

    @Override // defpackage.d76
    public final boolean a(float f) {
        this.k0 = f;
        return true;
    }

    @Override // defpackage.ge7
    public final void b() {
        t14 t14Var = this.n0;
        if (t14Var != null) {
            t14Var.j(null);
        }
        this.n0 = null;
        Object objJ = j();
        ge7 ge7Var = objJ instanceof ge7 ? (ge7) objJ : null;
        if (ge7Var != null) {
            ge7Var.b();
        }
        this.m0 = false;
    }

    @Override // defpackage.d76
    public final boolean c(s81 s81Var) {
        this.l0 = s81Var;
        return true;
    }

    @Override // defpackage.ge7
    public final void f() {
        t14 t14Var = this.n0;
        if (t14Var != null) {
            t14Var.j(null);
        }
        this.n0 = null;
        Object objJ = j();
        ge7 ge7Var = objJ instanceof ge7 ? (ge7) objJ : null;
        if (ge7Var != null) {
            ge7Var.f();
        }
        this.m0 = false;
    }

    @Override // defpackage.d76
    public final long g() {
        d76 d76VarJ = j();
        if (d76VarJ != null) {
            return d76VarJ.g();
        }
        return 9205357640488583168L;
    }

    @Override // defpackage.d76
    public final void h(n92 n92Var) {
        long jB = n92Var.b();
        if (!f68.a(this.o0, jB)) {
            this.o0 = jB;
        }
        d76 d76VarJ = j();
        if (d76VarJ != null) {
            d76VarJ.e(n92Var, n92Var.b(), this.k0, this.l0);
        }
    }

    @Override // defpackage.ge7
    public final void i() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            Object objJ = j();
            ge7 ge7Var = objJ instanceof ge7 ? (ge7) objJ : null;
            if (ge7Var != null) {
                ge7Var.i();
            }
            k();
            this.m0 = true;
        } finally {
            Trace.endSection();
        }
    }

    public final d76 j() {
        return (d76) this.j0.getValue();
    }

    public final void k() {
        kx kxVar = this.t0;
        if (kxVar == null) {
            return;
        }
        im1 im1Var = this.p0;
        ek1 ek1Var = null;
        if (im1Var == null) {
            tt3.N0("scope");
            throw null;
        }
        gb gbVar = new gb((Object) this, (Object) kxVar, ek1Var, (byte) 1);
        zl1 zl1VarH = im1Var.H();
        int i = co9.b;
        xl1 xl1VarK0 = zl1VarH.k0(t.U0);
        bm1 bm1Var = xl1VarK0 instanceof bm1 ? (bm1) xl1VarK0 : null;
        lm1 lm1Var = lm1.h0;
        yi8 yi8VarX = (bm1Var == null || bm1Var.equals(w32.b)) ? rr5.X(im1Var, w32.b, lm1Var, gbVar) : rr5.X(r55.h(new rz1(im1Var.H())), new sz1(bm1Var), lm1Var, gbVar);
        t14 t14Var = this.n0;
        if (t14Var != null) {
            t14Var.j(null);
        }
        this.n0 = yi8VarX;
    }

    public final void l(kx kxVar) {
        if (tt3.o0(this.t0, kxVar)) {
            return;
        }
        this.t0 = kxVar;
        if (kxVar == null) {
            t14 t14Var = this.n0;
            if (t14Var != null) {
                t14Var.j(null);
            }
            this.n0 = null;
        } else if (this.m0) {
            k();
        }
        if (kxVar != null) {
            this.u0.n(null, kxVar);
        }
    }

    public final yk3 m(yk3 yk3Var, boolean z) {
        vk3 vk3VarA = yk3.a(yk3Var);
        vk3VarA.d = new yq3(yk3Var, this, (byte) 4);
        xk3 xk3Var = yk3Var.s;
        if (xk3Var.g == null) {
            vk3VarA.l = n68.a;
        }
        if (xk3Var.h == null) {
            lj1 lj1Var = this.r0;
            int i = co9.b;
            vk3VarA.m = (tt3.o0(lj1Var, kj1.b) || tt3.o0(lj1Var, kj1.c)) ? zo7.Y : zo7.X;
        }
        if (xk3Var.i == null) {
            vk3VarA.n = nt6.Y;
        }
        if (z) {
            de2 de2Var = de2.X;
            vk3VarA.f = de2Var;
            vk3VarA.g = de2Var;
            vk3VarA.h = de2Var;
        }
        return vk3VarA.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(px pxVar) {
        cl3 cl3Var;
        d76 d76VarA;
        sj8 sj8Var = this.v0;
        px pxVar2 = (px) sj8Var.getValue();
        px pxVar3 = (px) this.q0.b(pxVar);
        sj8Var.m(pxVar3);
        lj1 lj1Var = this.r0;
        if (!(pxVar3 instanceof ox)) {
            if (pxVar3 instanceof mx) {
                cl3Var = ((mx) pxVar3).b;
            }
            d76VarA = null;
            if (d76VarA == null) {
                d76VarA = pxVar3.a();
            }
            this.j0.setValue(d76VarA);
            if (pxVar2.a() == pxVar3.a()) {
                Object objA = pxVar2.a();
                ge7 ge7Var = objA instanceof ge7 ? (ge7) objA : null;
                if (ge7Var != null) {
                    ge7Var.f();
                }
                Object objA2 = pxVar3.a();
                ge7 ge7Var2 = objA2 instanceof ge7 ? (ge7) objA2 : null;
                if (ge7Var2 != null) {
                    ge7Var2.i();
                    return;
                }
                return;
            }
            return;
        }
        cl3Var = ((ox) pxVar3).b;
        me9 me9VarA = ((ie9) y12.W(cl3Var.b(), bl3.a)).a(l80.d, cl3Var);
        if (me9VarA instanceof aq1) {
            d76 d76VarA2 = pxVar2.a();
            if (!(pxVar2 instanceof nx)) {
                d76VarA2 = null;
            }
            d76 d76VarA3 = pxVar3.a();
            ww1 ww1Var = ta2.Y;
            d76VarA = new yp1(d76VarA2, d76VarA3, lj1Var, o32.b0(((aq1) me9VarA).c, xa2.MILLISECONDS), ((cl3Var instanceof lr8) && ((lr8) cl3Var).g) ? false : true, ((Boolean) y12.W(cl3Var.b(), l80.s)).booleanValue());
        } else {
            d76VarA = null;
        }
        if (d76VarA == null) {
        }
        this.j0.setValue(d76VarA);
        if (pxVar2.a() == pxVar3.a()) {
        }
    }
}
