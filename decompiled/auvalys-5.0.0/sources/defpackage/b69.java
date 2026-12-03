package defpackage;

import android.content.ClipDescription;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b69 {
    public boolean A;
    public final zi9 a;
    public rc4 d;
    public f13 f;
    public e31 g;
    public im1 h;
    public qe6 i;
    public z83 j;
    public kv2 k;
    public final e86 l;
    public final e86 m;
    public long n;
    public q79 o;
    public long p;
    public final e86 q;
    public final e86 r;
    public int s;
    public h69 t;
    public u58 u;
    public q79 v;
    public final e86 w;
    public final ka4 x;
    public final z59 y;
    public final y59 z;
    public gy5 b = y76.x;
    public h13 c = new e59(2);
    public final e86 e = n62.N(new h69(0, 7, (String) null));

    public b69(zi9 zi9Var) {
        this.a = zi9Var;
        Boolean bool = Boolean.TRUE;
        this.l = n62.N(bool);
        this.m = n62.N(bool);
        this.n = 0L;
        this.p = 0L;
        this.q = n62.N(null);
        this.r = n62.N(null);
        this.s = -1;
        this.t = new h69(0L, 7, (String) null);
        this.w = n62.N(Boolean.FALSE);
        this.x = new ka4((byte) 23);
        this.y = new z59(this);
        this.z = new y59(this);
    }

    public static h69 b(cp cpVar, long j) {
        return new h69(cpVar, j, (q79) null);
    }

    public final yi8 a(boolean z) {
        im1 im1Var = this.h;
        ek1 ek1Var = null;
        if (im1Var == null) {
            return null;
        }
        return rr5.Y(im1Var, null, lm1.h0, new mw3(this, z, ek1Var, (byte) 1), 1);
    }

    public final void c() {
        im1 im1Var = this.h;
        if (im1Var != null) {
            rr5.Y(im1Var, null, lm1.h0, new c07((Object) this, (ek1) null, (byte) 10), 1);
        }
    }

    public final void d(dy5 dy5Var) {
        if (!q79.c(l().b)) {
            rc4 rc4Var = this.d;
            d79 d79VarD = rc4Var != null ? rc4Var.d() : null;
            int iE = (dy5Var == null || d79VarD == null) ? q79.e(l().b) : this.b.i(d79VarD.b(dy5Var.a, true));
            h69 h69VarA = h69.a(l(), null, or8.a(iE, iE), 5);
            this.c.b(h69VarA);
            this.v = new q79(h69VarA.b);
        }
        r((dy5Var == null || l().a.Y.length() <= 0) ? o83.X : o83.Z);
        u(false);
    }

    public final void e(boolean z) {
        kv2 kv2Var;
        rc4 rc4Var = this.d;
        if (rc4Var != null && !rc4Var.b() && (kv2Var = this.k) != null) {
            kv2.a(kv2Var);
        }
        this.t = l();
        u(z);
        r(o83.Y);
    }

    public final g76 f() {
        String str;
        q79 q79Var;
        cp cpVarK = k();
        if (cpVarK == null || (str = cpVarK.Y) == null || (q79Var = this.v) == null) {
            return null;
        }
        long j = q79Var.a;
        return new g76(str, new q79(or8.a(this.b.n((int) (j >> 32)), this.b.n((int) (j & 4294967295L)))));
    }

    public final dy5 g() {
        return (dy5) this.r.getValue();
    }

    public final boolean h() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final boolean i() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final long j(boolean z) {
        d79 d79VarD;
        long j;
        rc4 rc4Var = this.d;
        if (rc4Var == null || (d79VarD = rc4Var.d()) == null) {
            return 9205357640488583168L;
        }
        c79 c79Var = d79VarD.a;
        cp cpVarK = k();
        if (cpVarK == null) {
            return 9205357640488583168L;
        }
        if (!tt3.o0(cpVarK.Y, c79Var.a.a.Y)) {
            return 9205357640488583168L;
        }
        h69 h69VarL = l();
        if (z) {
            long j2 = h69VarL.b;
            int i = q79.c;
            j = j2 >> 32;
        } else {
            long j3 = h69VarL.b;
            int i2 = q79.c;
            j = j3 & 4294967295L;
        }
        return ur8.e(c79Var, this.b.n((int) j), z, q79.g(l().b));
    }

    public final cp k() {
        rc4 rc4Var = this.d;
        if (rc4Var != null) {
            return (cp) rc4Var.a.b;
        }
        return null;
    }

    public final h69 l() {
        return (h69) this.e.getValue();
    }

    public final void m() {
        yi8 yi8Var;
        k49 k49Var = (k49) this.x.Y;
        if (k49Var == null || (yi8Var = k49Var.y0) == null) {
            return;
        }
        yi8Var.j(null);
        k49Var.y0 = null;
    }

    public final void n(q79 q79Var) {
        cp cpVarK;
        String str;
        im1 im1Var;
        if (q79Var == null) {
            return;
        }
        long j = q79Var.a;
        qe6 qe6Var = this.i;
        if (qe6Var == null || (cpVarK = k()) == null || (str = cpVarK.Y) == null) {
            return;
        }
        gy5 gy5Var = this.b;
        long jA = or8.a(gy5Var.n((int) (j >> 32)), gy5Var.n((int) (j & 4294967295L)));
        if (str.length() <= 0 || q79.c(jA) || (im1Var = this.h) == null) {
            return;
        }
        rr5.Y(im1Var, null, null, new g81(qe6Var, str, jA, q79Var, this, gy5Var, null, (byte) 3), 3);
    }

    public final void o() {
        im1 im1Var = this.h;
        if (im1Var != null) {
            rr5.Y(im1Var, null, lm1.h0, new u59(this, null, (byte) 1), 1);
        }
    }

    public final void p(dy5 dy5Var) {
        this.r.setValue(dy5Var);
    }

    public final void q(m83 m83Var) {
        this.q.setValue(m83Var);
    }

    public final void r(o83 o83Var) {
        rc4 rc4Var = this.d;
        if (rc4Var != null) {
            if (rc4Var.a() == o83Var) {
                rc4Var = null;
            }
            if (rc4Var != null) {
                rc4Var.k.setValue(o83Var);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        if (((java.lang.Boolean) r3.q.getValue()).booleanValue() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s() {
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            if (i()) {
                rc4 rc4Var = this.d;
                if (rc4Var != null) {
                }
                ww6.v(z88VarC, z88VarG, h13VarE);
                this.x.j0();
            }
        } finally {
            ww6.v(z88VarC, z88VarG, h13VarE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(fk1 fk1Var) {
        a69 a69Var;
        if (fk1Var instanceof a69) {
            a69Var = (a69) fk1Var;
            int i = a69Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                a69Var.k0 = i - Integer.MIN_VALUE;
            } else {
                a69Var = new a69(this, fk1Var);
            }
        }
        Object objValueOf = a69Var.i0;
        int i2 = a69Var.k0;
        if (i2 == 0) {
            x32.R(objValueOf);
            e31 e31Var = this.g;
            if (e31Var != null) {
                a69Var.h0 = this;
                a69Var.k0 = 1;
                if (!(e31Var instanceof bg)) {
                    qi0.m(u06.m("Extracting native reference is only supported from androidx.compose.ui.platform.AndroidClipboard instances but received ", dd7.a(e31Var.getClass()).b()));
                    return null;
                }
                ClipDescription primaryClipDescription = ((bg) e31Var).a.n().getPrimaryClipDescription();
                objValueOf = Boolean.valueOf(primaryClipDescription == null ? false : primaryClipDescription.hasMimeType("text/*"));
                Object obj = jm1.X;
                if (objValueOf == obj) {
                    return obj;
                }
            }
            return dj9.a;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = a69Var.h0;
        x32.R(objValueOf);
        Boolean bool = (Boolean) objValueOf;
        bool.getClass();
        this.w.setValue(bool);
        return dj9.a;
    }

    public final void u(boolean z) {
        rc4 rc4Var = this.d;
        if (rc4Var != null) {
            rc4Var.l.setValue(Boolean.valueOf(z));
        }
        if (z) {
            s();
        } else {
            m();
        }
    }

    public final long v(h69 h69Var, long j, boolean z, boolean z2, ou7 ou7Var, boolean z3, a93 a93Var) {
        d79 d79VarD;
        long j2;
        long j3;
        nu7 nu7Var;
        boolean z4;
        boolean z5;
        z83 z83Var;
        int i;
        rc4 rc4Var = this.d;
        if (rc4Var == null || (d79VarD = rc4Var.d()) == null) {
            return q79.b;
        }
        gy5 gy5Var = this.b;
        long j4 = h69Var.b;
        cp cpVar = h69Var.a;
        int i2 = q79.c;
        long jA = or8.a(gy5Var.n((int) (j4 >> 32)), this.b.n((int) (j4 & 4294967295L)));
        int iB = d79VarD.b(j, false);
        int i3 = (z2 || z) ? iB : (int) (jA >> 32);
        int i4 = (!z2 || z) ? iB : (int) (jA & 4294967295L);
        u58 u58Var = this.u;
        int i5 = (z || u58Var == null || (i = this.s) == -1) ? -1 : i;
        c79 c79Var = d79VarD.a;
        if (z) {
            j3 = j4;
            j2 = 4294967295L;
            nu7Var = null;
        } else {
            j2 = 4294967295L;
            int i6 = (int) (jA >> 32);
            j3 = j4;
            fu7 fu7Var = new fu7(e32.x(i6, c79Var), i6, 1L);
            int i7 = (int) (jA & 4294967295L);
            nu7Var = new nu7(fu7Var, new fu7(e32.x(i7, c79Var), i7, 1L), q79.g(jA));
        }
        u58 u58Var2 = new u58(z2, 1, 1, nu7Var, new zt7(1L, 1, i3, i4, i5, c79Var));
        if (!u58Var2.m(u58Var)) {
            return j3;
        }
        this.u = u58Var2;
        this.s = iB;
        nu7 nu7VarA = ou7Var.a(u58Var2);
        long jA2 = or8.a(this.b.i(nu7VarA.a.b), this.b.i(nu7VarA.b.b));
        long j5 = j3;
        if (q79.b(jA2, j5)) {
            return j5;
        }
        boolean z6 = q79.g(jA2) != q79.g(j5) && q79.b(or8.a((int) (jA2 & j2), (int) (jA2 >> 32)), j5);
        boolean z7 = q79.c(jA2) && q79.c(j5);
        if (z3 && cpVar.Y.length() > 0 && !z6 && !z7 && a93Var != null && (z83Var = this.j) != null) {
            ((de6) z83Var).a(a93Var.a);
        }
        this.c.b(b(cpVar, jA2));
        this.v = new q79(jA2);
        if (!z3) {
            u(!q79.c(jA2));
        }
        rc4 rc4Var2 = this.d;
        if (rc4Var2 != null) {
            rc4Var2.q.setValue(Boolean.valueOf(z3));
        }
        rc4 rc4Var3 = this.d;
        if (rc4Var3 != null) {
            rc4Var3.m.setValue(Boolean.valueOf(!q79.c(jA2) && lo8.f(this, true)));
        }
        rc4 rc4Var4 = this.d;
        if (rc4Var4 != null) {
            if (q79.c(jA2)) {
                z4 = false;
            } else {
                z4 = false;
                if (lo8.f(this, false)) {
                    z5 = true;
                }
                rc4Var4.n.setValue(Boolean.valueOf(z5));
            }
            z5 = z4;
            rc4Var4.n.setValue(Boolean.valueOf(z5));
        } else {
            z4 = false;
        }
        rc4 rc4Var5 = this.d;
        if (rc4Var5 != null) {
            rc4Var5.o.setValue(Boolean.valueOf((q79.c(jA2) && lo8.f(this, true)) ? true : z4));
        }
        return jA2;
    }
}
