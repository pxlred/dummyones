package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class v66 implements wq7 {
    public final zq5 A;
    public final zq5 B;
    public final e86 C;
    public final e86 D;
    public final e86 E;
    public final e86 F;
    public boolean a;
    public n66 b;
    public final e86 c;
    public final x36 d;
    public int e;
    public int f;
    public long g;
    public long h;
    public float i;
    public float j;
    public final rx1 k;
    public final boolean l;
    public final e86 m;
    public r02 n;
    public int o;
    public final aq5 p;
    public final b86 q;
    public final b86 r;
    public final j12 s;
    public final xa4 t;
    public final f66 u;
    public final ye0 v;
    public final r70 w;
    public final e86 x;
    public final i94 y;
    public final ua4 z;

    public v66(float f, int i) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            jq3.a("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        this.c = n62.N(new dy5(0L));
        this.d = new x36(i, f, this);
        this.e = i;
        this.g = Long.MAX_VALUE;
        final byte b = 0;
        this.k = new rx1(new h13(this) { // from class: r66
            public final /* synthetic */ v66 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00ab  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Long] */
            @Override // defpackage.h13
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object b(Object obj) {
                n66 n66Var;
                byte b2 = b;
                n66 n66Var2 = null;
                v66 v66Var = this.Y;
                switch (b2) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jS = t32.s(v66Var);
                        float f2 = v66Var.i + fFloatValue;
                        long jN0 = k75.n0(f2);
                        v66Var.i = f2 - jN0;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j = jS + jN0;
                            long jC = v62.C(j, v66Var.h, v66Var.g);
                            ?? r0 = j != jC;
                            long j2 = jC - jS;
                            float f3 = j2;
                            v66Var.j = f3;
                            if (Math.abs(j2) != 0) {
                                v66Var.E.setValue(Boolean.valueOf(f3 > 0.0f));
                                v66Var.F.setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i2 = (int) j2;
                            int i3 = -i2;
                            n66 n66VarH = ((n66) v66Var.m.getValue()).h(i3);
                            if (n66VarH == null || (n66Var = v66Var.b) == null) {
                                n66Var2 = n66VarH;
                                if (n66Var2 == null) {
                                    v66Var.h(n66Var2, v66Var.a, true);
                                    v62.U(v66Var.A);
                                } else {
                                    x36 x36Var = v66Var.d;
                                    v66 v66Var2 = (v66) x36Var.b;
                                    a86 a86Var = (a86) x36Var.d;
                                    a86Var.i(a86Var.h() + (v66Var2.p() != 0 ? i2 / v66Var2.p() : 0.0f));
                                    p74 p74Var = (p74) v66Var.x.getValue();
                                    if (p74Var != null) {
                                        p74Var.k();
                                    }
                                }
                                if (r0 != false) {
                                    ValueOf = Long.valueOf(j2);
                                }
                                fFloatValue = ValueOf.floatValue();
                            } else {
                                n66 n66VarH2 = n66Var.h(i3);
                                if (n66VarH2 != null) {
                                    v66Var.b = n66VarH2;
                                    n66Var2 = n66VarH;
                                }
                                if (n66Var2 == null) {
                                }
                                if (r0 != false) {
                                }
                                fFloatValue = ValueOf.floatValue();
                            }
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        va4 va4Var = (va4) obj;
                        z88 z88VarC = ww6.c();
                        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
                        z88 z88VarG = ww6.g(z88VarC);
                        try {
                            va4Var.a(v66Var.e);
                            ww6.v(z88VarC, z88VarG, h13VarE);
                            return dj9.a;
                        } catch (Throwable th) {
                            ww6.v(z88VarC, z88VarG, h13VarE);
                            throw th;
                        }
                }
            }
        });
        final byte b2 = 1;
        this.l = true;
        this.m = new e86(w66.b, js5.Z);
        this.n = w66.a;
        this.p = new aq5();
        this.q = new b86(-1);
        this.r = new b86(i);
        s57 s57Var = s57.J0;
        v03 v03Var = new v03(this, (byte) 4);
        z44 z44Var = o98.a;
        this.s = new j12(v03Var, s57Var);
        new ny(0);
        g98.h().g();
        jx5.a.getClass();
        xa4 xa4Var = new xa4(new h13(this) { // from class: r66
            public final /* synthetic */ v66 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00ab  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Long] */
            @Override // defpackage.h13
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object b(Object obj) {
                n66 n66Var;
                byte b22 = b2;
                n66 n66Var2 = null;
                v66 v66Var = this.Y;
                switch (b22) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jS = t32.s(v66Var);
                        float f2 = v66Var.i + fFloatValue;
                        long jN0 = k75.n0(f2);
                        v66Var.i = f2 - jN0;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j = jS + jN0;
                            long jC = v62.C(j, v66Var.h, v66Var.g);
                            ?? r0 = j != jC;
                            long j2 = jC - jS;
                            float f3 = j2;
                            v66Var.j = f3;
                            if (Math.abs(j2) != 0) {
                                v66Var.E.setValue(Boolean.valueOf(f3 > 0.0f));
                                v66Var.F.setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i2 = (int) j2;
                            int i3 = -i2;
                            n66 n66VarH = ((n66) v66Var.m.getValue()).h(i3);
                            if (n66VarH == null || (n66Var = v66Var.b) == null) {
                                n66Var2 = n66VarH;
                                if (n66Var2 == null) {
                                    v66Var.h(n66Var2, v66Var.a, true);
                                    v62.U(v66Var.A);
                                } else {
                                    x36 x36Var = v66Var.d;
                                    v66 v66Var2 = (v66) x36Var.b;
                                    a86 a86Var = (a86) x36Var.d;
                                    a86Var.i(a86Var.h() + (v66Var2.p() != 0 ? i2 / v66Var2.p() : 0.0f));
                                    p74 p74Var = (p74) v66Var.x.getValue();
                                    if (p74Var != null) {
                                        p74Var.k();
                                    }
                                }
                                if (r0 != false) {
                                    ValueOf = Long.valueOf(j2);
                                }
                                fFloatValue = ValueOf.floatValue();
                            } else {
                                n66 n66VarH2 = n66Var.h(i3);
                                if (n66VarH2 != null) {
                                    v66Var.b = n66VarH2;
                                    n66Var2 = n66VarH;
                                }
                                if (n66Var2 == null) {
                                }
                                if (r0 != false) {
                                }
                                fFloatValue = ValueOf.floatValue();
                            }
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        va4 va4Var = (va4) obj;
                        z88 z88VarC = ww6.c();
                        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
                        z88 z88VarG = ww6.g(z88VarC);
                        try {
                            va4Var.a(v66Var.e);
                            ww6.v(z88VarC, z88VarG, h13VarE);
                            return dj9.a;
                        } catch (Throwable th) {
                            ww6.v(z88VarC, z88VarG, h13VarE);
                            throw th;
                        }
                }
            }
        });
        this.t = xa4Var;
        this.u = new f66(new cj4(this), xa4Var, new v03(this, (byte) 5));
        this.v = new ye0((byte) 1);
        this.w = new r70();
        this.x = n62.N(null);
        this.y = new i94(this, (byte) 2);
        ri1.b(0, 0, 0, 0, 15);
        this.z = new ua4();
        this.A = v62.H();
        this.B = v62.H();
        Boolean bool = Boolean.FALSE;
        this.C = n62.N(bool);
        this.D = n62.N(bool);
        this.E = n62.N(bool);
        this.F = n62.N(bool);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        if (r9.c(r7, r8, r0) == r5) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object s(v66 v66Var, fr5 fr5Var, v13 v13Var, ek1 ek1Var) {
        u66 u66Var;
        v13 v13Var2;
        if (ek1Var instanceof u66) {
            u66Var = (u66) ek1Var;
            int i = u66Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                u66Var.m0 = i - Integer.MIN_VALUE;
            } else {
                u66Var = new u66(v66Var, ek1Var);
            }
        }
        Object obj = u66Var.k0;
        int i2 = u66Var.m0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            u66Var.h0 = v66Var;
            u66Var.i0 = fr5Var;
            u66Var.j0 = (vt8) v13Var;
            u66Var.m0 = 1;
            v13Var2 = v13Var;
            if (v66Var.i(u66Var) != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v66Var = u66Var.h0;
            x32.R(obj);
            v66Var.q.i(-1);
            return dj9.a;
        }
        v13 v13Var3 = (v13) u66Var.j0;
        fr5Var = u66Var.i0;
        v66Var = u66Var.h0;
        x32.R(obj);
        v13Var2 = v13Var3;
        if (!v66Var.k.a()) {
            v66Var.r.i(v66Var.k());
        }
        rx1 rx1Var = v66Var.k;
        u66Var.h0 = v66Var;
        u66Var.i0 = null;
        u66Var.j0 = null;
        u66Var.m0 = 2;
    }

    public static Object t(v66 v66Var, int i, vt8 vt8Var) {
        v66Var.getClass();
        Object objC = v66Var.c(fr5.X, new ea0((byte) 3, i, null, v66Var), vt8Var);
        return objC == jm1.X ? objC : dj9.a;
    }

    @Override // defpackage.wq7
    public final boolean a() {
        return this.k.a();
    }

    @Override // defpackage.wq7
    public final boolean b() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    @Override // defpackage.wq7
    public final Object c(fr5 fr5Var, v13 v13Var, ek1 ek1Var) {
        return s(this, fr5Var, v13Var, ek1Var);
    }

    @Override // defpackage.wq7
    public final boolean d() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    @Override // defpackage.wq7
    public final float e(float f) {
        return this.k.e(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(int i, li8 li8Var, fk1 fk1Var) {
        s66 s66Var;
        int i2;
        float f;
        li8 li8Var2;
        if (fk1Var instanceof s66) {
            s66Var = (s66) fk1Var;
            int i3 = s66Var.l0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                s66Var.l0 = i3 - Integer.MIN_VALUE;
            } else {
                s66Var = new s66(this, fk1Var);
            }
        }
        s66 s66Var2 = s66Var;
        Object obj = s66Var2.j0;
        int i4 = s66Var2.l0;
        dj9 dj9Var = dj9.a;
        Object obj2 = jm1.X;
        if (i4 == 0) {
            x32.R(obj);
            if ((i != k() || l() != 0.0f) && n() != 0) {
                s66Var2.i0 = li8Var;
                s66Var2.h0 = i;
                s66Var2.l0 = 1;
                if (i(s66Var2) != obj2) {
                    i2 = i;
                    f = 0.0f;
                    li8Var2 = li8Var;
                }
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = s66Var2.h0;
        li8 li8Var3 = s66Var2.i0;
        x32.R(obj);
        f = 0.0f;
        li8Var2 = li8Var3;
        v13 t66Var = new t66(this, j(i2), p() * f, li8Var2, null);
        s66Var2.i0 = null;
        s66Var2.l0 = 2;
        return c(fr5.X, t66Var, s66Var2) == obj2 ? obj2 : dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0115 A[Catch: all -> 0x012c, TryCatch #0 {all -> 0x012c, blocks: (B:46:0x00c3, B:49:0x00cc, B:52:0x00d9, B:54:0x00e5, B:62:0x011b, B:60:0x0115, B:57:0x00fd), top: B:78:0x00c3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(n66 n66Var, boolean z, boolean z2) {
        List list = n66Var.a;
        int i = n66Var.l;
        f85 f85Var = n66Var.i;
        f85 f85Var2 = n66Var.j;
        float f = n66Var.k;
        this.t.e = list.size();
        int i2 = n66Var.b;
        this.o = n66Var.c + i2;
        if (!z && this.a) {
            this.b = n66Var;
            return;
        }
        boolean z3 = true;
        if (z) {
            this.a = true;
        }
        f66 f66Var = this.u;
        boolean z4 = this.l;
        x36 x36Var = this.d;
        if (z2) {
            ((a86) x36Var.d).i(f);
        } else {
            x36Var.getClass();
            x36Var.e = f85Var2 != null ? f85Var2.d : null;
            if (x36Var.a || !list.isEmpty()) {
                x36Var.a = true;
                int i3 = f85Var2 != null ? f85Var2.a : 0;
                ((b86) x36Var.c).i(i3);
                ((pa4) x36Var.f).a(i3);
                ((a86) x36Var.d).i(f);
            }
            if (z4) {
                z44 z44Var = f66Var.c;
                z44Var.Z = n66Var;
                z44Var.h0 = f66Var.b;
                f66Var.a.k(z44Var);
            }
        }
        this.m.setValue(n66Var);
        this.C.setValue(Boolean.valueOf(n66Var.m));
        if ((f85Var != null ? f85Var.a : 0) == 0 && i == 0) {
            z3 = false;
        }
        this.D.setValue(Boolean.valueOf(z3));
        if (f85Var != null) {
            this.e = f85Var.a;
        }
        this.f = i;
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        if (z4) {
            try {
                if (n66Var.h < n() && Math.abs(this.j) > 0.5f) {
                    float f2 = this.j;
                    if (m().e == q26.X) {
                        if (Math.signum(f2) != Math.signum(-Float.intBitsToFloat((int) (q() & 4294967295L)))) {
                            if (r()) {
                            }
                        }
                        float f3 = this.j;
                        z44 z44Var2 = f66Var.c;
                        z44Var2.Z = n66Var;
                        z44Var2.h0 = f66Var.b;
                        f66Var.a.j(z44Var2, -f3);
                    } else {
                        if (Math.signum(f2) == Math.signum(-Float.intBitsToFloat((int) (q() >> 32)))) {
                        }
                        float f32 = this.j;
                        z44 z44Var22 = f66Var.c;
                        z44Var22.Z = n66Var;
                        z44Var22.h0 = f66Var.b;
                        f66Var.a.j(z44Var22, -f32);
                    }
                }
            } finally {
                ww6.v(z88VarC, z88VarG, h13VarE);
            }
        }
        this.g = w66.a(n66Var, n());
        n();
        int i4 = (int) (n66Var.e == q26.Y ? n66Var.i() >> 32 : n66Var.i() & 4294967295L);
        long jB = v62.B(n66Var.n.D(i4, i2, -n66Var.f, n66Var.d), 0, i4);
        long j = this.g;
        if (jB > j) {
            jB = j;
        }
        this.h = jB;
    }

    public final Object i(fk1 fk1Var) {
        Object objH;
        return (this.m.getValue() == w66.b && (objH = this.w.h(fk1Var)) == jm1.X) ? objH : dj9.a;
    }

    public final int j(int i) {
        if (n() > 0) {
            return v62.B(i, 0, n() - 1);
        }
        return 0;
    }

    public final int k() {
        return ((b86) this.d.c).h();
    }

    public final float l() {
        return ((a86) this.d.d).h();
    }

    public final n66 m() {
        return (n66) this.m.getValue();
    }

    public abstract int n();

    public final int o() {
        return ((n66) this.m.getValue()).b;
    }

    public final int p() {
        return ((n66) this.m.getValue()).c + o();
    }

    public final long q() {
        return ((dy5) this.c.getValue()).a;
    }

    public final boolean r() {
        return ((int) Float.intBitsToFloat((int) (q() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (q() & 4294967295L))) == 0;
    }

    public final void u(float f, int i, boolean z) {
        x36 x36Var = this.d;
        b86 b86Var = (b86) x36Var.c;
        a86 a86Var = (a86) x36Var.d;
        if (b86Var.h() != i || a86Var.h() != f) {
            this.u.e();
        }
        ((b86) x36Var.c).i(i);
        ((pa4) x36Var.f).a(i);
        a86Var.i(f);
        x36Var.e = null;
        if (!z) {
            v62.U(this.B);
            return;
        }
        p74 p74Var = (p74) this.x.getValue();
        if (p74Var != null) {
            p74Var.k();
        }
    }
}
