package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p74 implements se1, q46, ff1 {
    public static final yj7 V0 = new yj7("Undefined intrinsics block and it is required", 1);
    public static final do3 W0 = new do3(18);
    public static final k74 X0 = new k74();
    public static final tg Y0 = new tg((byte) 15);
    public b85 A0;
    public xd5 B0;
    public r02 C0;
    public y64 D0;
    public cu9 E0;
    public ig1 F0;
    public n74 G0;
    public n74 H0;
    public boolean I0;
    public final go0 J0;
    public final t74 K0;
    public c84 L0;
    public yv5 M0;
    public boolean N0;
    public ll5 O0;
    public ll5 P0;
    public em Q0;
    public fm R0;
    public boolean S0;
    public int T0;
    public boolean U0;
    public final boolean X;
    public int Y;
    public boolean Z;
    public long h0;
    public boolean i0;
    public boolean j0;
    public int k0;
    public p74 l0;
    public int m0;
    public final ya4 n0;
    public dr5 o0;
    public boolean p0;
    public p74 q0;
    public p46 r0;
    public du9 s0;
    public int t0;
    public boolean u0;
    public boolean v0;
    public lw7 w0;
    public boolean x0;
    public final dr5 y0;
    public boolean z0;

    public p74(boolean z, int i) {
        this.X = z;
        this.Y = i;
        this.h0 = 9223372034707292159L;
        this.i0 = true;
        this.j0 = true;
        this.k0 = -4;
        this.n0 = new ya4(new dr5(new p74[16]), new il1(this, (byte) 17));
        this.y0 = new dr5(new p74[16]);
        this.z0 = true;
        this.A0 = V0;
        this.C0 = s74.a;
        this.D0 = y64.X;
        this.E0 = X0;
        ig1.m.getClass();
        this.F0 = hg1.b;
        n74 n74Var = n74.Z;
        this.G0 = n74Var;
        this.H0 = n74Var;
        this.J0 = new go0(this);
        this.K0 = new t74(this);
        this.N0 = true;
        this.O0 = il5.b;
    }

    public static void U(p74 p74Var, boolean z, int i) {
        p74 p74VarU;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (p74Var.l0 == null) {
            gq3.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        p46 p46Var = p74Var.r0;
        if (p46Var == null || p74Var.u0 || p74Var.X) {
            return;
        }
        ((rg) p46Var).w(p74Var, true, z, z2);
        if (z3) {
            oz4 oz4Var = p74Var.K0.q;
            oz4Var.getClass();
            t74 t74Var = oz4Var.j0;
            p74 p74VarU2 = t74Var.a.u();
            n74 n74Var = t74Var.a.G0;
            if (p74VarU2 == null || n74Var == n74.Z) {
                return;
            }
            while (p74VarU2.G0 == n74Var && (p74VarU = p74VarU2.u()) != null) {
                p74VarU2 = p74VarU;
            }
            int iOrdinal = n74Var.ordinal();
            if (iOrdinal == 0) {
                if (p74VarU2.l0 != null) {
                    U(p74VarU2, z, 6);
                    return;
                } else {
                    W(p74VarU2, z, 6);
                    return;
                }
            }
            if (iOrdinal != 1) {
                qi0.p("Intrinsics isn't used by the parent");
            } else if (p74VarU2.l0 != null) {
                p74VarU2.T(z);
            } else {
                p74VarU2.V(z);
            }
        }
    }

    public static void W(p74 p74Var, boolean z, int i) {
        p46 p46Var;
        p74 p74VarU;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (p74Var.u0 || p74Var.X || (p46Var = p74Var.r0) == null) {
            return;
        }
        ((rg) p46Var).w(p74Var, false, z, z2);
        if (z3) {
            t74 t74Var = p74Var.K0.p.j0;
            p74 p74VarU2 = t74Var.a.u();
            n74 n74Var = t74Var.a.G0;
            if (p74VarU2 == null || n74Var == n74.Z) {
                return;
            }
            while (p74VarU2.G0 == n74Var && (p74VarU = p74VarU2.u()) != null) {
                p74VarU2 = p74VarU;
            }
            int iOrdinal = n74Var.ordinal();
            if (iOrdinal == 0) {
                W(p74VarU2, z, 6);
            } else if (iOrdinal == 1) {
                p74VarU2.V(z);
            } else {
                qi0.p("Intrinsics isn't used by the parent");
            }
        }
    }

    public static void X(p74 p74Var) {
        t74 t74Var = p74Var.K0;
        if (o74.a[t74Var.d.ordinal()] != 1) {
            df5.r("Unexpected state ", t74Var.d);
            return;
        }
        if (t74Var.e) {
            U(p74Var, true, 6);
            return;
        }
        if (t74Var.f) {
            p74Var.T(true);
        }
        if (p74Var.q()) {
            W(p74Var, true, 6);
        } else if (p74Var.p()) {
            p74Var.V(true);
        }
    }

    private final String j(p74 p74Var) {
        String strG = g(0);
        p74 p74Var2 = p74Var.q0;
        return "Cannot insert " + p74Var + " because it already has a parent or an owner. This tree: " + strG + " Other tree: " + (p74Var2 != null ? p74Var2.g(0) : null);
    }

    public final void A(long j, rb3 rb3Var, int i, boolean z) {
        go0 go0Var = this.J0;
        yv5 yv5Var = (yv5) go0Var.e;
        lj5 lj5Var = yv5.Z0;
        ((yv5) go0Var.e).G1(yv5.e1, yv5Var.x1(j), rb3Var, i, z);
    }

    public final void B(int i, p74 p74Var) {
        if (p74Var.q0 != null && p74Var.r0 != null) {
            gq3.b(j(p74Var));
        }
        p74Var.q0 = this;
        ya4 ya4Var = this.n0;
        ((dr5) ya4Var.X).a(i, p74Var);
        ((il1) ya4Var.Y).a();
        P();
        if (p74Var.X) {
            this.m0++;
        }
        G();
        p46 p46Var = this.r0;
        if (p46Var != null) {
            p74Var.d(p46Var);
        }
        if (p74Var.K0.l > 0) {
            t74 t74Var = this.K0;
            t74Var.d(t74Var.l + 1);
        }
        if (p74Var.T0 > 0) {
            b0(this.T0 + 1);
        }
    }

    public final void C() {
        if (this.N0) {
            go0 go0Var = this.J0;
            yv5 yv5Var = (lq3) go0Var.d;
            yv5 yv5Var2 = ((yv5) go0Var.e).A0;
            this.M0 = null;
            while (true) {
                if (tt3.o0(yv5Var, yv5Var2)) {
                    break;
                }
                if ((yv5Var != null ? yv5Var.X0 : null) != null) {
                    this.M0 = yv5Var;
                    break;
                }
                yv5Var = yv5Var != null ? yv5Var.A0 : null;
            }
            this.N0 = false;
        }
        yv5 yv5Var3 = this.M0;
        if (yv5Var3 != null && yv5Var3.X0 == null) {
            throw wl1.e("layer was not set. This error is usually caused by operating off of the UI thread. Did you call invalidate() instead of postInvalidate()?");
        }
        if (yv5Var3 != null) {
            yv5Var3.I1();
            return;
        }
        p74 p74VarU = u();
        if (p74VarU != null) {
            p74VarU.C();
            return;
        }
        p46 p46Var = this.r0;
        if (p46Var != null) {
            ((rg) p46Var).invalidate();
        }
    }

    public final void D() {
        go0 go0Var = this.J0;
        yv5 yv5Var = (yv5) go0Var.e;
        lq3 lq3Var = (lq3) go0Var.d;
        while (yv5Var != lq3Var) {
            yv5Var.getClass();
            j74 j74Var = (j74) yv5Var;
            o46 o46Var = j74Var.X0;
            if (o46Var != null) {
                ((y63) o46Var).c();
            }
            yv5Var = j74Var.z0;
        }
        o46 o46Var2 = lq3Var.X0;
        if (o46Var2 != null) {
            ((y63) o46Var2).c();
        }
    }

    public final void E() {
        if (this.X) {
            p74 p74VarU = u();
            if (p74VarU != null) {
                p74VarU.E();
                return;
            }
            return;
        }
        if (this.l0 != null) {
            U(this, false, 7);
        } else {
            W(this, false, 7);
        }
    }

    public final void F() {
        if (this.x0) {
            return;
        }
        if (((uv5) this.J0.c).j0 != null || this.P0 != null) {
            this.v0 = true;
            return;
        }
        lw7 lw7Var = this.w0;
        this.x0 = true;
        ad7 ad7Var = new ad7();
        ad7Var.X = new lw7();
        s46 snapshotObserver = ((rg) s74.a(this)).getSnapshotObserver();
        by1 by1Var = new by1(this, ad7Var, (byte) 28);
        snapshotObserver.a.c(this, snapshotObserver.d, by1Var);
        this.x0 = false;
        this.w0 = (lw7) ad7Var.X;
        this.v0 = false;
        rg rgVar = (rg) s74.a(this);
        rgVar.getSemanticsOwner().b(this, lw7Var);
        rgVar.y();
    }

    public final void G() {
        p74 p74Var;
        if (this.m0 > 0) {
            this.p0 = true;
        }
        if (!this.X || (p74Var = this.q0) == null) {
            return;
        }
        p74Var.G();
    }

    public final boolean H() {
        return this.r0 != null;
    }

    public final boolean I() {
        return this.K0.p.x0;
    }

    public final Boolean J() {
        oz4 oz4Var = this.K0.q;
        if (oz4Var != null) {
            return Boolean.valueOf(oz4Var.v0 != nz4.Z);
        }
        return null;
    }

    @Override // defpackage.q46
    public final boolean K() {
        return H();
    }

    public final void L() {
        p74 p74VarU;
        if (this.G0 == n74.Z) {
            f();
        }
        oz4 oz4Var = this.K0.q;
        oz4Var.getClass();
        boolean z = true;
        try {
            oz4Var.k0 = true;
            if (!oz4Var.p0) {
                gq3.b("replace() called on item that was not placed");
            }
            oz4Var.G0 = false;
            if (oz4Var.v0 == nz4.Z) {
                z = false;
            }
            oz4Var.e1(oz4Var.s0, oz4Var.t0, oz4Var.u0);
            if (z && !oz4Var.G0 && (p74VarU = oz4Var.j0.a.u()) != null) {
                p74VarU.T(false);
            }
            oz4Var.k0 = false;
        } catch (Throwable th) {
            oz4Var.k0 = false;
            throw th;
        }
    }

    public final void M(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            ya4 ya4Var = this.n0;
            dr5 dr5Var = (dr5) ya4Var.X;
            il1 il1Var = (il1) ya4Var.Y;
            Object objK = dr5Var.k(i5);
            il1Var.a();
            ((dr5) ya4Var.X).a(i6, (p74) objK);
            il1Var.a();
        }
        P();
        G();
        E();
    }

    public final void N(p74 p74Var) {
        if (p74Var.K0.l > 0) {
            this.K0.d(r0.l - 1);
        }
        if (this.r0 != null) {
            p74Var.h();
        }
        p74Var.q0 = null;
        if (p74Var.T0 > 0) {
            b0(this.T0 - 1);
        }
        ((yv5) p74Var.J0.e).A0 = null;
        if (p74Var.X) {
            this.m0--;
            dr5 dr5Var = (dr5) p74Var.n0.X;
            Object[] objArr = dr5Var.X;
            int i = dr5Var.Z;
            for (int i2 = 0; i2 < i; i2++) {
                ((yv5) ((p74) objArr[i2]).J0.e).A0 = null;
            }
        }
        G();
        P();
    }

    public final void O(yv5 yv5Var) {
        p46 p46Var = this.r0;
        sc7 rectManager = p46Var != null ? ((rg) p46Var).getRectManager() : null;
        t74 t74Var = this.K0;
        boolean z = t74Var.d != l74.i0 || q() || p();
        if (this.k0 != -4 && rectManager != null) {
            if (yv5Var == ((yv5) this.J0.e)) {
                this.j0 = true;
                if (!z) {
                    rectManager.g(this);
                }
            } else {
                this.i0 = true;
                dr5 dr5VarZ = z();
                Object[] objArr = dr5VarZ.X;
                int i = dr5VarZ.Z;
                for (int i2 = 0; i2 < i; i2++) {
                    p74 p74Var = (p74) objArr[i2];
                    p74Var.j0 = true;
                    if (!z) {
                        rectManager.g(p74Var);
                    }
                }
                if (this.k0 != -4) {
                    rectManager.f = true;
                    int iD = rectManager.d(this);
                    long[] jArr = (long[]) rectManager.c.Z;
                    int i3 = iD + 2;
                    long j = jArr[i3];
                    jArr[i3] = j | (((j >> 63) & 1) << 60);
                }
                rectManager.j();
            }
        }
        t74Var.p.g1();
    }

    public final void P() {
        if (!this.X) {
            this.z0 = true;
            return;
        }
        p74 p74VarU = u();
        if (p74VarU != null) {
            p74VarU.P();
        }
    }

    public final void Q() {
        ya4 ya4Var = this.n0;
        int i = ((dr5) ya4Var.X).Z;
        while (true) {
            i--;
            dr5 dr5Var = (dr5) ya4Var.X;
            if (-1 >= i) {
                dr5Var.g();
                ((il1) ya4Var.Y).a();
                return;
            }
            N((p74) dr5Var.X[i]);
        }
    }

    public final void R(int i, int i2) {
        if (i2 < 0) {
            gq3.a("count (" + i2 + ") must be greater than 0");
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            ya4 ya4Var = this.n0;
            N((p74) ((dr5) ya4Var.X).X[i3]);
            Object objK = ((dr5) ya4Var.X).k(i3);
            ((il1) ya4Var.Y).a();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void S() {
        p74 p74VarU;
        if (this.G0 == n74.Z) {
            f();
        }
        a85 a85Var = this.K0.p;
        t74 t74Var = a85Var.j0;
        try {
            a85Var.k0 = true;
            if (!a85Var.o0) {
                gq3.b("replace called on unplaced item");
            }
            boolean z = a85Var.x0;
            a85Var.a1(a85Var.r0, a85Var.u0, a85Var.s0, a85Var.t0);
            if (z && !a85Var.K0 && (p74VarU = t74Var.a.u()) != null) {
                p74VarU.V(false);
            }
        } finally {
        }
    }

    public final void T(boolean z) {
        p46 p46Var;
        if (this.X || (p46Var = this.r0) == null) {
            return;
        }
        ((rg) p46Var).x(this, true, z);
    }

    public final void V(boolean z) {
        p46 p46Var;
        if (this.X || (p46Var = this.r0) == null) {
            return;
        }
        ((rg) p46Var).x(this, false, z);
    }

    public final void Y() {
        dr5 dr5VarZ = z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var = (p74) objArr[i2];
            n74 n74Var = p74Var.H0;
            p74Var.G0 = n74Var;
            if (n74Var != n74.Z) {
                p74Var.Y();
            }
        }
    }

    public final void Z(Throwable th) throws Throwable {
        ig1 ig1Var = this.F0;
        rb2 rb2Var = eg1.a;
        sb6 sb6Var = (sb6) ig1Var;
        sb6Var.getClass();
        dg1 dg1Var = (dg1) tt3.H0(sb6Var, rb2Var);
        if (dg1Var == null) {
            throw th;
        }
        sd0.t0(th, new r4(dg1Var, this, (byte) 26));
        throw th;
    }

    @Override // defpackage.se1
    public final void a() {
        du9 du9Var = this.s0;
        if (du9Var != null) {
            du9Var.a();
        }
        c84 c84Var = this.L0;
        if (c84Var != null) {
            c84Var.a();
        }
        go0 go0Var = this.J0;
        yv5 yv5Var = ((lq3) go0Var.d).z0;
        for (yv5 yv5Var2 = (yv5) go0Var.e; !tt3.o0(yv5Var2, yv5Var) && yv5Var2 != null; yv5Var2 = yv5Var2.z0) {
            yv5Var2.N1();
        }
    }

    public final void a0(r02 r02Var) {
        if (tt3.o0(this.C0, r02Var)) {
            return;
        }
        this.C0 = r02Var;
        E();
        p74 p74VarU = u();
        if (p74VarU != null) {
            p74VarU.C();
        } else {
            p46 p46Var = this.r0;
            if (p46Var != null) {
                ((rg) p46Var).invalidate();
            }
        }
        D();
        for (kl5 kl5Var = (kl5) this.J0.g; kl5Var != null; kl5Var = kl5Var.j0) {
            kl5Var.l();
        }
    }

    @Override // defpackage.se1
    public final void b() {
        mf mfVarM65getAutofillManager;
        du9 du9Var = this.s0;
        if (du9Var != null) {
            du9Var.b();
        }
        c84 c84Var = this.L0;
        if (c84Var != null) {
            c84Var.i(true);
        }
        this.U0 = true;
        kl5 kl5Var = (wx8) this.J0.f;
        for (kl5 kl5Var2 = kl5Var; kl5Var2 != null; kl5Var2 = kl5Var2.i0) {
            if (kl5Var2.r0) {
                kl5Var2.m1();
            }
        }
        for (kl5 kl5Var3 = kl5Var; kl5Var3 != null; kl5Var3 = kl5Var3.i0) {
            if (kl5Var3.r0) {
                kl5Var3.o1();
            }
        }
        while (kl5Var != null) {
            if (kl5Var.r0) {
                kl5Var.i1();
            }
            kl5Var = kl5Var.i0;
        }
        if (H()) {
            this.w0 = null;
            this.v0 = false;
        }
        p46 p46Var = this.r0;
        if (p46Var == null || (mfVarM65getAutofillManager = ((rg) p46Var).getAutofillManager()) == null || !mfVarM65getAutofillManager.l0.f(this.Y)) {
            return;
        }
        mfVarM65getAutofillManager.X.M(mfVarM65getAutofillManager.Z, this.Y, false);
    }

    public final void b0(int i) {
        p74 p74VarU;
        p74 p74VarU2;
        int i2 = this.T0;
        if (i2 != i) {
            if (i > 0 && i2 == 0 && (p74VarU2 = u()) != null) {
                p74VarU2.b0(p74VarU2.T0 + 1);
            }
            if (i == 0 && this.T0 > 0 && (p74VarU = u()) != null) {
                p74VarU.b0(p74VarU.T0 - 1);
            }
            this.T0 = i;
        }
    }

    public final void c(ll5 ll5Var) {
        int i;
        go0 go0Var;
        int i2;
        go0 go0Var2;
        lq5 lq5Var;
        uv5 uv5Var;
        lq5 lq5Var2;
        lq5 lq5Var3;
        lq5 lq5Var4;
        boolean z;
        go0 go0Var3;
        go0 go0Var4 = this.J0;
        boolean zG = go0Var4.g(16);
        kl5 kl5Var = (wx8) go0Var4.f;
        boolean zG2 = go0Var4.g(1024);
        this.O0 = ll5Var;
        lq3 lq3Var = (lq3) go0Var4.d;
        p74 p74Var = (p74) go0Var4.b;
        kl5 kl5Var2 = (kl5) go0Var4.g;
        uv5 uv5Var2 = (uv5) go0Var4.c;
        if (kl5Var2 == uv5Var2) {
            gq3.b("padChain called on already padded chain");
        }
        kl5 kl5Var3 = (kl5) go0Var4.g;
        kl5Var3.i0 = uv5Var2;
        uv5Var2.j0 = kl5Var3;
        lq5 lq5Var5 = (lq5) go0Var4.h;
        int i3 = lq5Var5.b;
        p74 p74Var2 = p74Var;
        for (p74 p74VarU = p74Var.u(); p74VarU != null; p74VarU = p74VarU.u()) {
            p74Var2 = p74VarU;
        }
        go0 go0Var5 = p74Var2.J0;
        lq5 lq5Var6 = (lq5) go0Var5.i;
        if (lq5Var6 == null) {
            lq5Var6 = new lq5();
            go0Var5.i = lq5Var6;
        }
        int i4 = lq5Var6.b - 1;
        lq5 lq5Var7 = i4 >= 0 ? (lq5) lq5Var6.l(i4) : new lq5();
        lq5 lq5Var8 = (lq5) go0Var5.j;
        if (lq5Var8 == null) {
            lq5Var8 = new lq5();
        }
        boolean z2 = true;
        go0Var5.j = null;
        lq5Var8.a(ll5Var);
        g94 g94Var = null;
        while (lq5Var8.j()) {
            ll5 ll5Var2 = (ll5) lq5Var8.l(lq5Var8.b - 1);
            g94 g94Var2 = g94Var;
            if (ll5Var2 instanceof ya1) {
                ya1 ya1Var = (ya1) ll5Var2;
                lq5Var8.a(ya1Var.c);
                lq5Var8.a(ya1Var.b);
            } else if (ll5Var2 instanceof jl5) {
                lq5Var7.a(ll5Var2);
            } else {
                if (g94Var2 == null) {
                    go0Var3 = go0Var4;
                    g94Var = new g94(lq5Var7, (byte) 21);
                } else {
                    go0Var3 = go0Var4;
                    g94Var = g94Var2;
                }
                ll5Var2.a(g94Var);
                go0Var4 = go0Var3;
            }
            g94Var = g94Var2;
            go0Var3 = go0Var4;
            go0Var4 = go0Var3;
        }
        go0 go0Var6 = go0Var4;
        int i5 = lq5Var7.b;
        int i6 = 0;
        if (i5 == i3) {
            kl5 kl5Var4 = uv5Var2.j0;
            i = 0;
            while (kl5Var4 != null && i6 < i3) {
                jl5 jl5Var = (jl5) lq5Var5.g(i6);
                jl5 jl5Var2 = (jl5) lq5Var7.g(i6);
                if (tt3.o0(jl5Var, jl5Var2)) {
                    lq5Var3 = lq5Var5;
                    lq5Var4 = lq5Var7;
                    z = 2;
                } else {
                    lq5Var3 = lq5Var5;
                    lq5Var4 = lq5Var7;
                    z = jl5Var.getClass() == jl5Var2.getClass() ? z2 : false;
                }
                if (!z) {
                    kl5Var4 = kl5Var4.i0;
                    break;
                }
                if (z == z2) {
                    go0.n(jl5Var, jl5Var2, kl5Var4);
                }
                kl5Var4 = kl5Var4.j0;
                i6++;
                lq5Var5 = lq5Var3;
                lq5Var7 = lq5Var4;
                z2 = true;
            }
            lq5Var3 = lq5Var5;
            lq5Var4 = lq5Var7;
            kl5 kl5Var5 = kl5Var4;
            if (i6 >= i3) {
                go0Var = go0Var6;
                lq5Var5 = lq5Var3;
                lq5Var7 = lq5Var4;
                go0Var2 = go0Var;
                lq5Var = lq5Var5;
                uv5Var = uv5Var2;
                lq5Var2 = lq5Var7;
                i2 = i;
            } else {
                if (kl5Var5 == null) {
                    throw wl1.e("structuralUpdate requires a non-null tail");
                }
                boolean z3 = p74Var.P0 != null;
                go0Var2 = go0Var6;
                lq5Var = lq5Var3;
                lq5Var2 = lq5Var4;
                go0Var2.l(i6, lq5Var, lq5Var2, kl5Var5, !z3);
                uv5Var = uv5Var2;
                i2 = 1;
            }
        } else {
            i = 0;
            go0Var = go0Var6;
            ll5 ll5Var3 = p74Var.P0;
            if (ll5Var3 != null && i3 == 0) {
                kl5 kl5VarB = uv5Var2;
                for (int i7 = 0; i7 < lq5Var7.b; i7++) {
                    kl5VarB = go0.b((jl5) lq5Var7.g(i7), kl5VarB);
                }
                kl5 kl5Var6 = kl5Var.i0;
                while (kl5Var6 != null && kl5Var6 != uv5Var2) {
                    int i8 = i | kl5Var6.Z;
                    kl5Var6.h0 = i8;
                    kl5Var6 = kl5Var6.i0;
                    i = i8;
                }
                go0Var2 = go0Var;
                lq5Var = lq5Var5;
                uv5Var = uv5Var2;
                lq5Var2 = lq5Var7;
                i2 = 1;
            } else if (i5 == 0) {
                kl5 kl5Var7 = uv5Var2.j0;
                for (int i9 = 0; kl5Var7 != null && i9 < lq5Var5.b; i9++) {
                    kl5Var7 = go0.c(kl5Var7).j0;
                }
                p74 p74VarU2 = p74Var.u();
                lq3Var.A0 = p74VarU2 != null ? (lq3) p74VarU2.J0.d : null;
                go0Var.e = lq3Var;
                go0Var2 = go0Var;
                lq5Var = lq5Var5;
                uv5Var = uv5Var2;
                lq5Var2 = lq5Var7;
                i2 = i;
            } else {
                boolean z4 = ll5Var3 != null;
                i2 = 1;
                go0Var2 = go0Var;
                lq5Var = lq5Var5;
                uv5Var = uv5Var2;
                lq5Var2 = lq5Var7;
                go0Var2.l(0, lq5Var, lq5Var2, uv5Var, !z4);
            }
        }
        go0Var2.h = lq5Var2;
        lq5Var.d();
        lq5Var6.a(lq5Var);
        lq5Var8.d();
        go0Var5.j = lq5Var8;
        kl5 kl5Var8 = uv5Var.j0;
        if (kl5Var8 != null) {
            kl5Var = kl5Var8;
        }
        kl5Var.i0 = null;
        uv5Var.j0 = null;
        uv5Var.h0 = -1;
        uv5Var.l0 = null;
        if (kl5Var == uv5Var) {
            gq3.b("trimChain did not update the head");
        }
        go0Var2.g = kl5Var;
        if (i2 != 0) {
            go0Var2.m();
        }
        boolean zG3 = go0Var2.g(16);
        boolean zG4 = go0Var2.g(1024);
        this.K0.j();
        if (this.l0 == null && go0Var2.g(512)) {
            c0(this);
        }
        if (zG == zG3 && zG2 == zG4) {
            return;
        }
        sc7 rectManager = ((rg) s74.a(this)).getRectManager();
        rectManager.getClass();
        if (!H() || this.k0 == -4) {
            return;
        }
        yy2 yy2Var = rectManager.c;
        int iD = rectManager.d(this);
        long[] jArr = (long[]) yy2Var.Z;
        int i10 = iD + 2;
        jArr[i10] = (jArr[i10] & (-6917529027641081857L)) | ((zG4 ? 1L : 0L) * 2305843009213693952L) | ((zG3 ? 1L : 0L) * 4611686018427387904L);
    }

    public final void c0(p74 p74Var) {
        if (tt3.o0(p74Var, this.l0)) {
            return;
        }
        this.l0 = p74Var;
        t74 t74Var = this.K0;
        if (p74Var != null) {
            if (t74Var.q == null) {
                t74Var.q = new oz4(t74Var);
            }
            go0 go0Var = this.J0;
            yv5 yv5Var = ((lq3) go0Var.d).z0;
            for (yv5 yv5Var2 = (yv5) go0Var.e; !tt3.o0(yv5Var2, yv5Var) && yv5Var2 != null; yv5Var2 = yv5Var2.z0) {
                yv5Var2.v1();
            }
        } else {
            t74Var.q = null;
            t74Var.f = false;
            t74Var.e = false;
        }
        E();
    }

    public final void d(p46 p46Var) {
        p74 p74Var;
        lw7 lw7VarW;
        if (this.r0 != null) {
            gq3.b("Cannot attach " + this + " as it already is attached.  Tree: " + g(0));
        }
        p74 p74Var2 = this.q0;
        if (p74Var2 != null && !tt3.o0(p74Var2.r0, p46Var)) {
            p74 p74VarU = u();
            p46 p46Var2 = p74VarU != null ? p74VarU.r0 : null;
            String strG = g(0);
            p74 p74Var3 = this.q0;
            gq3.b("Attaching to a different owner(" + p46Var + ") than the parent's owner(" + p46Var2 + "). This tree: " + strG + " Parent tree: " + (p74Var3 != null ? p74Var3.g(0) : null));
        }
        p74 p74VarU2 = u();
        t74 t74Var = this.K0;
        if (p74VarU2 == null) {
            t74Var.p.x0 = true;
            ((rg) p46Var).getRectManager().g(this);
            oz4 oz4Var = t74Var.q;
            if (oz4Var != null) {
                oz4Var.v0 = nz4.X;
            }
        }
        go0 go0Var = this.J0;
        ((yv5) go0Var.e).A0 = p74VarU2 != null ? (lq3) p74VarU2.J0.d : null;
        this.r0 = p46Var;
        this.t0 = (p74VarU2 != null ? p74VarU2.t0 : -1) + 1;
        ll5 ll5Var = this.P0;
        if (ll5Var != null) {
            c(ll5Var);
        }
        this.P0 = null;
        ((rg) p46Var).getLayoutNodes().i(this.Y, this);
        p74 p74Var4 = this.q0;
        if (p74Var4 == null || (p74Var = p74Var4.l0) == null) {
            p74Var = this.l0;
        }
        c0(p74Var);
        if (this.l0 == null && go0Var.g(512)) {
            c0(this);
        }
        if (!this.U0) {
            for (kl5 kl5Var = (kl5) go0Var.g; kl5Var != null; kl5Var = kl5Var.j0) {
                kl5Var.h1();
            }
        }
        dr5 dr5Var = (dr5) this.n0.X;
        Object[] objArr = dr5Var.X;
        int i = dr5Var.Z;
        for (int i2 = 0; i2 < i; i2++) {
            ((p74) objArr[i2]).d(p46Var);
        }
        if (!this.U0) {
            go0Var.j();
        }
        E();
        if (p74VarU2 != null) {
            p74VarU2.E();
        }
        em emVar = this.Q0;
        if (emVar != null) {
            emVar.b(p46Var);
        }
        t74Var.j();
        if (!this.U0 && go0Var.g(8)) {
            F();
        }
        mf mfVarM65getAutofillManager = ((rg) p46Var).getAutofillManager();
        if (mfVarM65getAutofillManager == null || (lw7VarW = w()) == null || !lw7VarW.X.b(tw7.r)) {
            return;
        }
        mfVarM65getAutofillManager.l0.a(this.Y);
        mfVarM65getAutofillManager.X.M(mfVarM65getAutofillManager.Z, this.Y, true);
    }

    public final void d0(b85 b85Var) {
        if (tt3.o0(this.A0, b85Var)) {
            return;
        }
        this.A0 = b85Var;
        xd5 xd5Var = this.B0;
        if (xd5Var != null) {
            ((e86) xd5Var.Z).setValue(b85Var);
        }
        E();
    }

    public final void e() {
        this.H0 = this.G0;
        n74 n74Var = n74.Z;
        this.G0 = n74Var;
        dr5 dr5VarZ = z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var = (p74) objArr[i2];
            if (p74Var.G0 != n74Var) {
                p74Var.e();
            }
        }
    }

    public final void e0(ll5 ll5Var) {
        if (this.X && this.O0 != il5.b) {
            gq3.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.U0) {
            gq3.a("modifier is updated when deactivated");
        }
        if (!H()) {
            this.P0 = ll5Var;
            return;
        }
        c(ll5Var);
        if (this.v0) {
            F();
        }
    }

    public final void f() {
        this.H0 = this.G0;
        this.G0 = n74.Z;
        dr5 dr5VarZ = z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var = (p74) objArr[i2];
            if (p74Var.G0 == n74.Y) {
                p74Var.f();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [kl5] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final void f0(cu9 cu9Var) {
        if (tt3.o0(this.E0, cu9Var)) {
            return;
        }
        this.E0 = cu9Var;
        kl5 kl5Var = (kl5) this.J0.g;
        if ((kl5Var.h0 & 16) != 0) {
            while (kl5Var != null) {
                if ((kl5Var.Z & 16) != 0) {
                    c02 c02VarT0 = kl5Var;
                    ?? dr5Var = 0;
                    while (c02VarT0 != 0) {
                        if (c02VarT0 instanceof un6) {
                            ((un6) c02VarT0).V0();
                        } else if ((c02VarT0.Z & 16) != 0 && (c02VarT0 instanceof c02)) {
                            kl5 kl5Var2 = c02VarT0.t0;
                            int i = 0;
                            c02VarT0 = c02VarT0;
                            dr5Var = dr5Var;
                            while (kl5Var2 != null) {
                                if ((kl5Var2.Z & 16) != 0) {
                                    i++;
                                    dr5Var = dr5Var;
                                    if (i == 1) {
                                        c02VarT0 = kl5Var2;
                                    } else {
                                        if (dr5Var == 0) {
                                            dr5Var = new dr5(new kl5[16]);
                                        }
                                        if (c02VarT0 != 0) {
                                            dr5Var.b(c02VarT0);
                                            c02VarT0 = 0;
                                        }
                                        dr5Var.b(kl5Var2);
                                    }
                                }
                                kl5Var2 = kl5Var2.j0;
                                c02VarT0 = c02VarT0;
                                dr5Var = dr5Var;
                            }
                            if (i == 1) {
                            }
                        }
                        c02VarT0 = eh9.t0(dr5Var);
                    }
                }
                if ((kl5Var.h0 & 16) == 0) {
                    return;
                } else {
                    kl5Var = kl5Var.j0;
                }
            }
        }
    }

    public final String g(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        dr5 dr5VarZ = z();
        Object[] objArr = dr5VarZ.X;
        int i3 = dr5VarZ.Z;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(((p74) objArr[i4]).g(i + 1));
        }
        String string = sb.toString();
        return i == 0 ? string.substring(0, string.length() - 1) : string;
    }

    public final void g0() {
        if (this.m0 <= 0 || !this.p0) {
            return;
        }
        this.p0 = false;
        dr5 dr5Var = this.o0;
        if (dr5Var == null) {
            dr5Var = new dr5(new p74[16]);
            this.o0 = dr5Var;
        }
        dr5Var.g();
        dr5 dr5Var2 = (dr5) this.n0.X;
        Object[] objArr = dr5Var2.X;
        int i = dr5Var2.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var = (p74) objArr[i2];
            if (p74Var.X) {
                dr5Var.c(dr5Var.Z, p74Var.z());
            } else {
                dr5Var.b(p74Var);
            }
        }
        t74 t74Var = this.K0;
        t74Var.p.E0 = true;
        oz4 oz4Var = t74Var.q;
        if (oz4Var != null) {
            oz4Var.y0 = true;
        }
    }

    public final void h() {
        q74 q74Var;
        p46 p46Var = this.r0;
        if (p46Var == null) {
            p74 p74VarU = u();
            gq3.c("Cannot detach node that is already detached!  Tree: " + (p74VarU != null ? p74VarU.g(0) : null));
            ju1.j();
            return;
        }
        p74 p74VarU2 = u();
        t74 t74Var = this.K0;
        if (p74VarU2 != null) {
            p74VarU2.C();
            p74VarU2.E();
            a85 a85Var = t74Var.p;
            n74 n74Var = n74.Z;
            a85Var.p0 = n74Var;
            oz4 oz4Var = t74Var.q;
            if (oz4Var != null) {
                oz4Var.n0 = n74Var;
            }
        }
        q74 q74Var2 = t74Var.p.C0;
        q74Var2.b = true;
        q74Var2.c = false;
        q74Var2.e = false;
        q74Var2.d = false;
        q74Var2.f = false;
        q74Var2.g = false;
        q74Var2.h = null;
        oz4 oz4Var2 = t74Var.q;
        if (oz4Var2 != null && (q74Var = oz4Var2.w0) != null) {
            q74Var.b = true;
            q74Var.c = false;
            q74Var.e = false;
            q74Var.d = false;
            q74Var.f = false;
            q74Var.g = false;
            q74Var.h = null;
        }
        go0 go0Var = this.J0;
        kl5 kl5Var = (wx8) go0Var.f;
        yv5 yv5Var = ((lq3) go0Var.d).z0;
        for (yv5 yv5Var2 = (yv5) go0Var.e; !tt3.o0(yv5Var2, yv5Var) && yv5Var2 != null; yv5Var2 = yv5Var2.z0) {
            yv5Var2.T1();
            if (yv5Var2.y0.I()) {
                yv5Var2.O1();
            }
        }
        fm fmVar = this.R0;
        if (fmVar != null) {
            fmVar.b(p46Var);
        }
        for (kl5 kl5Var2 = kl5Var; kl5Var2 != null; kl5Var2 = kl5Var2.i0) {
            if (kl5Var2.r0) {
                kl5Var2.o1();
            }
        }
        this.u0 = true;
        dr5 dr5Var = (dr5) this.n0.X;
        Object[] objArr = dr5Var.X;
        int i = dr5Var.Z;
        for (int i2 = 0; i2 < i; i2++) {
            ((p74) objArr[i2]).h();
        }
        this.u0 = false;
        while (kl5Var != null) {
            if (kl5Var.r0) {
                kl5Var.i1();
            }
            kl5Var = kl5Var.i0;
        }
        rg rgVar = (rg) p46Var;
        rgVar.getLayoutNodes().g(this.Y);
        ro2 ro2Var = rgVar.Y0;
        eq eqVar = (eq) ro2Var.e;
        ((or1) eqVar.Y).n(this);
        ((or1) eqVar.Z).n(this);
        ((or1) eqVar.h0).n(this);
        ((dr5) ((ya4) ro2Var.f).X).j(this);
        rgVar.S0 = true;
        mf mfVarM65getAutofillManager = rgVar.getAutofillManager();
        if (mfVarM65getAutofillManager != null && mfVarM65getAutofillManager.l0.f(this.Y)) {
            mfVarM65getAutofillManager.X.M(mfVarM65getAutofillManager.Z, this.Y, false);
        }
        rgVar.getRectManager().h(this);
        this.r0 = null;
        c0(null);
        this.t0 = 0;
        a85 a85Var2 = t74Var.p;
        a85Var2.m0 = Integer.MAX_VALUE;
        a85Var2.l0 = Integer.MAX_VALUE;
        a85Var2.x0 = false;
        oz4 oz4Var3 = t74Var.q;
        if (oz4Var3 != null) {
            oz4Var3.m0 = Integer.MAX_VALUE;
            oz4Var3.l0 = Integer.MAX_VALUE;
            oz4Var3.v0 = nz4.Z;
        }
        if (go0Var.g(8)) {
            lw7 lw7Var = this.w0;
            this.w0 = null;
            this.v0 = false;
            rgVar.getSemanticsOwner().b(this, lw7Var);
            rgVar.y();
        }
    }

    public final void i(it0 it0Var, v63 v63Var) throws Throwable {
        try {
            ((yv5) this.J0.e).t1(it0Var, v63Var);
        } catch (Throwable th) {
            Z(th);
            throw null;
        }
    }

    public final void k() {
        if (this.l0 != null) {
            U(this, false, 5);
        } else {
            W(this, false, 5);
        }
        a85 a85Var = this.K0.p;
        qi1 qi1Var = a85Var.n0 ? new qi1(a85Var.h0) : null;
        p46 p46Var = this.r0;
        if (qi1Var != null) {
            if (p46Var != null) {
                ((rg) p46Var).s(this, qi1Var.a);
            }
        } else if (p46Var != null) {
            ((rg) p46Var).r(true);
        }
    }

    public final List l() {
        oz4 oz4Var = this.K0.q;
        oz4Var.getClass();
        dr5 dr5Var = oz4Var.x0;
        t74 t74Var = oz4Var.j0;
        t74Var.a.n();
        if (!oz4Var.y0) {
            return dr5Var.f();
        }
        p74 p74Var = t74Var.a;
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var2 = (p74) objArr[i2];
            if (dr5Var.Z <= i2) {
                oz4 oz4Var2 = p74Var2.K0.q;
                oz4Var2.getClass();
                dr5Var.b(oz4Var2);
            } else {
                oz4 oz4Var3 = p74Var2.K0.q;
                oz4Var3.getClass();
                Object[] objArr2 = dr5Var.X;
                Object obj = objArr2[i2];
                objArr2[i2] = oz4Var3;
            }
        }
        dr5Var.l(((dr5) ((jq5) p74Var.n()).Y).Z, dr5Var.Z);
        oz4Var.y0 = false;
        return dr5Var.f();
    }

    public final List m() {
        return this.K0.p.Q0();
    }

    public final List n() {
        return z().f();
    }

    public final List o() {
        return ((dr5) this.n0.X).f();
    }

    public final boolean p() {
        return this.K0.p.A0;
    }

    public final boolean q() {
        return this.K0.p.z0;
    }

    public final n74 r() {
        return this.K0.p.p0;
    }

    public final n74 s() {
        n74 n74Var;
        oz4 oz4Var = this.K0.q;
        return (oz4Var == null || (n74Var = oz4Var.n0) == null) ? n74.Z : n74Var;
    }

    public final xd5 t() {
        xd5 xd5Var = this.B0;
        if (xd5Var != null) {
            return xd5Var;
        }
        xd5 xd5Var2 = new xd5(this, this.A0);
        this.B0 = xd5Var2;
        return xd5Var2;
    }

    public final String toString() {
        return t32.O(this) + " children: " + ((dr5) ((jq5) n()).Y).Z + " measurePolicy: " + this.A0 + " deactivated: " + this.U0 + " isVirtual: " + this.X + " isPlaced: " + I();
    }

    public final p74 u() {
        p74 p74Var = this.q0;
        while (p74Var != null && p74Var.X) {
            p74Var = p74Var.q0;
        }
        return p74Var;
    }

    public final int v() {
        return this.K0.p.m0;
    }

    public final lw7 w() {
        if (H() && !this.U0 && this.J0.g(8)) {
            return this.w0;
        }
        return null;
    }

    public final float x() {
        return this.K0.p.J0;
    }

    public final dr5 y() {
        boolean z = this.z0;
        dr5 dr5Var = this.y0;
        if (z) {
            dr5Var.g();
            dr5Var.c(dr5Var.Z, z());
            Arrays.sort(dr5Var.X, 0, dr5Var.Z, Y0);
            this.z0 = false;
        }
        return dr5Var;
    }

    public final dr5 z() {
        g0();
        if (this.m0 == 0) {
            return (dr5) this.n0.X;
        }
        dr5 dr5Var = this.o0;
        dr5Var.getClass();
        return dr5Var;
    }

    public p74(int i) {
        this((i & 1) == 0, nw7.a.addAndGet(1));
    }
}
