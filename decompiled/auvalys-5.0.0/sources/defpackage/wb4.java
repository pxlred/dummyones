package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wb4 implements wq7 {
    public static final ya4 y = o32.R(new o84(2), new ov3(27));
    public final pw1 a;
    public boolean b;
    public qb4 c;
    public boolean d;
    public final b94 e;
    public final e86 f;
    public final aq5 g;
    public float h;
    public boolean i;
    public final rx1 j;
    public final boolean k;
    public p74 l;
    public final i94 m;
    public final r70 n;
    public final ga4 o;
    public final ye0 p;
    public final xa4 q;
    public final or1 r;
    public final ua4 s;
    public final zq5 t;
    public final e86 u;
    public final e86 v;
    public final zq5 w;
    public final ya4 x;

    public wb4(int i, int i2) {
        pw1 pw1Var = new pw1();
        pw1Var.a = -1;
        pw1Var.d = -1;
        this.a = pw1Var;
        this.e = new b94(i, i2, (byte) 1);
        this.f = new e86(yb4.a, js5.Z);
        this.g = new aq5();
        this.j = new rx1(new g94(this, (byte) 4));
        this.k = true;
        this.m = new i94(this, (byte) 1);
        this.n = new r70();
        this.o = new ga4();
        this.p = new ye0((byte) 1);
        this.q = new xa4(new oc((Object) this, i, (byte) 7));
        this.r = new or1((Object) this, (byte) 26);
        this.s = new ua4();
        this.t = v62.H();
        Boolean bool = Boolean.FALSE;
        this.u = n62.N(bool);
        this.v = n62.N(bool);
        this.w = v62.H();
        this.x = new ya4((byte) 0);
    }

    public static Object l(wb4 wb4Var, int i, vt8 vt8Var) {
        wb4Var.getClass();
        Object objC = wb4Var.c(fr5.X, new md3((byte) 2, i, null, wb4Var), vt8Var);
        return objC == jm1.X ? objC : dj9.a;
    }

    @Override // defpackage.wq7
    public final boolean a() {
        return this.j.a();
    }

    @Override // defpackage.wq7
    public final boolean b() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r6.j.c(r7, r8, r0) == r5) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fr5 fr5Var, v13 v13Var, ek1 ek1Var) {
        vb4 vb4Var;
        v13 v13Var2;
        if (ek1Var instanceof vb4) {
            vb4Var = (vb4) ek1Var;
            int i = vb4Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                vb4Var.l0 = i - Integer.MIN_VALUE;
            } else {
                vb4Var = new vb4(this, ek1Var);
            }
        }
        Object obj = vb4Var.j0;
        int i2 = vb4Var.l0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            v13Var2 = v13Var;
            if (this.f.getValue() == yb4.a) {
                vb4Var.h0 = fr5Var;
                vb4Var.i0 = (vt8) v13Var;
                vb4Var.l0 = 1;
                v13Var2 = v13Var;
                if (this.n.h(vb4Var) != jm1Var) {
                }
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v13 v13Var3 = (v13) vb4Var.i0;
            fr5Var = vb4Var.h0;
            x32.R(obj);
            v13Var2 = v13Var3;
        }
        vb4Var.h0 = null;
        vb4Var.i0 = null;
        vb4Var.l0 = 2;
    }

    @Override // defpackage.wq7
    public final boolean d() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // defpackage.wq7
    public final float e(float f) {
        return this.j.e(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v2, types: [dj9, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(int i, ek1 ek1Var) {
        tb4 tb4Var;
        if (ek1Var instanceof tb4) {
            tb4Var = (tb4) ek1Var;
            int i2 = tb4Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tb4Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                tb4Var = new tb4(this, ek1Var);
            }
        }
        Object obj = tb4Var.h0;
        int i3 = tb4Var.j0;
        try {
            if (i3 == 0) {
                x32.R(obj);
                this.i = true;
                ub4 ub4Var = new ub4(this, i, null);
                tb4Var.j0 = 1;
                Object objC = c(fr5.X, ub4Var, tb4Var);
                jm1 jm1Var = jm1.X;
                if (objC == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i3 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
            }
            this.i = false;
            this = dj9.a;
            return this;
        } catch (Throwable th) {
            this.i = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(qb4 qb4Var, boolean z, boolean z2) {
        float f;
        long j;
        List list = qb4Var.l;
        int i = qb4Var.o;
        int i2 = qb4Var.b;
        rb4 rb4Var = qb4Var.a;
        this.q.e = list.size();
        ya4 ya4Var = this.x;
        b94 b94Var = this.e;
        if (!z && this.b) {
            this.c = qb4Var;
            z88 z88VarC = ww6.c();
            h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
            z88 z88VarG = ww6.g(z88VarC);
            try {
                if (!(((Number) ((ro) ya4Var.Y).Y.getValue()).floatValue() == 0.0f) && rb4Var != null && rb4Var.a == b94Var.b.h() && i2 == b94Var.c.h()) {
                    ya4Var.R();
                }
                return;
            } finally {
                ww6.v(z88VarC, z88VarG, h13VarE);
            }
        }
        pw1 pw1Var = this.a;
        if (z) {
            wi0 wi0Var = pw1Var instanceof wi0 ? (wi0) pw1Var : null;
            if (wi0Var != null) {
                wi0Var.a();
            }
            this.b = true;
        }
        this.v.setValue(Boolean.valueOf(((rb4Var != null ? rb4Var.a : 0) == 0 && i2 == 0) ? false : true));
        this.u.setValue(Boolean.valueOf(qb4Var.c));
        this.h -= qb4Var.d;
        this.f.setValue(qb4Var);
        if (z2) {
            b94Var.getClass();
            if (i2 < 0.0f) {
                jq3.c("scrollOffset should be non-negative");
            }
            b94Var.c.i(i2);
        } else {
            rb4 rb4Var2 = (rb4) i81.L0(list);
            rb4 rb4Var3 = (rb4) i81.S0(list);
            if (rb4Var2 != null) {
                f = 0.0f;
                j = rb4Var2.a;
            } else {
                f = 0.0f;
                j = -1;
            }
            eh9.J0("firstVisibleItem:index", j);
            eh9.J0("lastVisibleItem:index", rb4Var3 != null ? rb4Var3.a : -1L);
            b94Var.getClass();
            b94Var.e = rb4Var != null ? rb4Var.l : null;
            if (b94Var.d || i > 0) {
                b94Var.d = true;
                if (i2 < f) {
                    jq3.c("scrollOffset should be non-negative");
                }
                b94Var.a(rb4Var != null ? rb4Var.a : 0, i2);
            }
            if (this.k) {
                int i3 = pw1Var.a;
                boolean z3 = pw1Var.c;
                if (i3 != -1 && !list.isEmpty() && i3 != pw1.a(qb4Var, z3)) {
                    pw1Var.a = -1;
                    wa4 wa4Var = pw1Var.b;
                    if (wa4Var != null) {
                        wa4Var.cancel();
                    }
                    pw1Var.b = null;
                }
                int i4 = pw1Var.d;
                if (i4 != -1 && pw1Var.e != f && i4 != i && !list.isEmpty()) {
                    int iA = pw1.a(qb4Var, pw1Var.e < f);
                    if (iA >= 0 && iA < i) {
                        pw1Var.a = iA;
                        pw1Var.b = or1.p(this.r, iA);
                    }
                }
                pw1Var.d = i;
            }
        }
        if (z) {
            ya4Var.S(qb4Var.f, qb4Var.i, qb4Var.h);
        }
    }

    public final int h() {
        return this.e.b.h();
    }

    public final int i() {
        return this.e.c.h();
    }

    public final qb4 j() {
        return (qb4) this.f.getValue();
    }

    public final void k(float f, qb4 qb4Var) {
        wa4 wa4Var;
        wa4 wa4Var2;
        if (this.k) {
            pw1 pw1Var = this.a;
            pw1Var.getClass();
            if (!qb4Var.l.isEmpty()) {
                boolean z = f < 0.0f;
                int iA = pw1.a(qb4Var, z);
                if (iA >= 0 && iA < qb4Var.o) {
                    if (iA != pw1Var.a) {
                        if (pw1Var.c != z) {
                            pw1Var.a = -1;
                            wa4 wa4Var3 = pw1Var.b;
                            if (wa4Var3 != null) {
                                wa4Var3.cancel();
                            }
                            pw1Var.b = null;
                        }
                        pw1Var.c = z;
                        pw1Var.a = iA;
                        pw1Var.b = or1.p(this.r, iA);
                    }
                    List list = qb4Var.l;
                    if (z) {
                        rb4 rb4Var = (rb4) i81.R0(list);
                        if (((rb4Var.p + rb4Var.q) + qb4Var.s) - qb4Var.n < (-f) && (wa4Var2 = pw1Var.b) != null) {
                            wa4Var2.a();
                        }
                    } else if (qb4Var.m - ((rb4) i81.J0(list)).p < f && (wa4Var = pw1Var.b) != null) {
                        wa4Var.a();
                    }
                }
            }
            pw1Var.e = f;
        }
    }

    public final void m(int i) {
        b94 b94Var = this.e;
        if (b94Var.b.h() != i || b94Var.c.h() != 0) {
            ga4 ga4Var = this.o;
            ga4Var.e();
            ga4Var.b = null;
            ga4Var.c = -1;
            Object obj = this.a;
            wi0 wi0Var = obj instanceof wi0 ? (wi0) obj : null;
            if (wi0Var != null) {
                wi0Var.e();
            }
        }
        b94Var.a(i, 0);
        b94Var.e = null;
        p74 p74Var = this.l;
        if (p74Var != null) {
            p74Var.k();
        }
    }
}
