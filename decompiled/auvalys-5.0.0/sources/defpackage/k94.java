package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k94 implements wq7 {
    public static final ya4 u = o32.R(new o84(1), new ov3(23));
    public boolean a;
    public x84 b;
    public final b94 c;
    public float f;
    public p74 i;
    public final e86 r;
    public final e86 s;
    public final ya4 t;
    public final e86 d = new e86(m94.a, js5.Z);
    public final aq5 e = new aq5();
    public final rx1 g = new rx1(new g94(this, 0));
    public final boolean h = true;
    public final i94 j = new i94(this, (byte) 0);
    public final r70 k = new r70();
    public final ga4 l = new ga4();
    public final ye0 m = new ye0((byte) 1);
    public final sw8 n = new sw8(new zv(this, 5));
    public final ua4 o = new ua4();
    public final zq5 p = v62.H();
    public final zq5 q = v62.H();

    public k94(int i, int i2) {
        this.c = new b94(i, i2, (byte) 0);
        Boolean bool = Boolean.FALSE;
        this.r = n62.N(bool);
        this.s = n62.N(bool);
        this.t = new ya4((byte) 0);
    }

    @Override // defpackage.wq7
    public final boolean a() {
        return this.g.a();
    }

    @Override // defpackage.wq7
    public final boolean b() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r6.g.c(r7, r8, r0) == r5) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fr5 fr5Var, v13 v13Var, ek1 ek1Var) {
        j94 j94Var;
        v13 v13Var2;
        if (ek1Var instanceof j94) {
            j94Var = (j94) ek1Var;
            int i = j94Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                j94Var.l0 = i - Integer.MIN_VALUE;
            } else {
                j94Var = new j94(this, ek1Var);
            }
        }
        Object obj = j94Var.j0;
        int i2 = j94Var.l0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            v13Var2 = v13Var;
            if (this.d.getValue() == m94.a) {
                j94Var.h0 = fr5Var;
                j94Var.i0 = (vt8) v13Var;
                j94Var.l0 = 1;
                v13Var2 = v13Var;
                if (this.k.h(j94Var) != jm1Var) {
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
            v13 v13Var3 = (v13) j94Var.i0;
            fr5Var = j94Var.h0;
            x32.R(obj);
            v13Var2 = v13Var3;
        }
        j94Var.h0 = null;
        j94Var.i0 = null;
        j94Var.l0 = 2;
    }

    @Override // defpackage.wq7
    public final boolean d() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    @Override // defpackage.wq7
    public final float e(float f) {
        return this.g.e(f);
    }

    public final void f(x84 x84Var, boolean z, boolean z2) {
        y84 y84Var;
        y84 y84Var2;
        y84 y84Var3;
        xa4 xa4Var = x84Var.n;
        z84 z84Var = x84Var.a;
        int i = x84Var.b;
        if (xa4Var != null) {
            xa4Var.e = x84Var.p.size();
        }
        b94 b94Var = this.c;
        ya4 ya4Var = this.t;
        Object obj = null;
        obj = null;
        if (!z && this.a) {
            this.b = x84Var;
            z88 z88VarC = ww6.c();
            h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
            z88 z88VarG = ww6.g(z88VarC);
            try {
                if ((((Number) ((ro) ya4Var.Y).Y.getValue()).floatValue() == 0.0f ? 1 : 0) == 0 && i == b94Var.c.h() && z84Var != null && (y84Var3 = (y84) rt.K0(z84Var.b)) != null && y84Var3.a == b94Var.b.h()) {
                    ya4Var.R();
                }
                return;
            } finally {
                ww6.v(z88VarC, z88VarG, h13VarE);
            }
        }
        if (z) {
            k84 k84VarJ = j();
            if (!(k84VarJ instanceof k84)) {
                k84VarJ = null;
            }
            if (k84VarJ != null) {
                k84VarJ.a();
            }
            this.a = true;
        }
        this.f -= x84Var.d;
        this.d.setValue(x84Var);
        this.s.setValue(Boolean.valueOf(((z84Var != null ? z84Var.a : 0) == 0 && i == 0) ? false : true));
        this.r.setValue(Boolean.valueOf(x84Var.c));
        if (z2) {
            b94Var.getClass();
            if (i < 0.0f) {
                jq3.c("scrollOffset should be non-negative");
            }
            b94Var.c.i(i);
        } else {
            b94Var.getClass();
            if (z84Var != null && (y84Var2 = (y84) rt.K0(z84Var.b)) != null) {
                obj = y84Var2.b;
            }
            b94Var.e = obj;
            if (b94Var.d || x84Var.s > 0) {
                b94Var.d = true;
                if (i < 0.0f) {
                    jq3.c("scrollOffset should be non-negative (" + i + ")");
                }
                if (z84Var != null && (y84Var = (y84) rt.K0(z84Var.b)) != null) {
                    i = y84Var.a;
                }
                b94Var.a(i, i);
            }
            k84 k84VarJ2 = j();
            if (k84VarJ2 != null && this.h) {
                h94 h94Var = (h94) this.n.getValue();
                yq3 yq3Var = k84VarJ2.b;
                yq3Var.Y = x84Var;
                yq3Var.Z = h94Var;
                k84VarJ2.a.k(yq3Var);
            }
        }
        if (z) {
            ya4Var.S(x84Var.f, x84Var.i, x84Var.h);
        }
    }

    public final int g() {
        return this.c.b.h();
    }

    public final int h() {
        return this.c.c.h();
    }

    public final x84 i() {
        return (x84) this.d.getValue();
    }

    public final k84 j() {
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            k84 k84Var = ((x84) this.d.getValue()).o;
            if (k84Var == null) {
                return null;
            }
            return k84Var;
        } finally {
            ww6.v(z88VarC, z88VarG, h13VarE);
        }
    }

    public final void k(int i) {
        b94 b94Var = this.c;
        if (b94Var.b.h() != i || b94Var.c.h() != 0) {
            ga4 ga4Var = this.l;
            ga4Var.e();
            ga4Var.b = null;
            ga4Var.c = -1;
            k84 k84VarJ = j();
            k84 k84Var = k84VarJ instanceof wi0 ? k84VarJ : null;
            if (k84Var != null) {
                k84Var.e();
            }
        }
        b94Var.a(i, 0);
        b94Var.e = null;
        p74 p74Var = this.i;
        if (p74Var != null) {
            p74Var.k();
        }
    }
}
