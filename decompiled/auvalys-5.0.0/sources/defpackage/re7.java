package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class re7 {
    public final ha0 a;
    public final int b;
    public final ha0 c;
    public int d = 0;
    public boolean e = false;
    public boolean f = false;

    public re7(ha0 ha0Var, ha0 ha0Var2, int i) {
        this.a = ha0Var;
        this.b = i;
        this.c = ha0Var2;
    }

    public static void b(ha0 ha0Var) {
        byte b = ha0Var.l0;
        if (b == 2) {
            w02.L(b == 2);
            ha0Var.l0 = (byte) 1;
            ha0Var.v();
        }
    }

    public static boolean h(ha0 ha0Var) {
        return ha0Var.l0 != 0;
    }

    public static void l(ha0 ha0Var, long j) {
        ha0Var.r0 = true;
        if (ha0Var instanceof s79) {
            s79 s79Var = (s79) ha0Var;
            w02.L(s79Var.r0);
            s79Var.O0 = j;
        }
    }

    public final void a(ha0 ha0Var, xw1 xw1Var) {
        w02.L(this.a == ha0Var || this.c == ha0Var);
        if (h(ha0Var)) {
            if (ha0Var == xw1Var.Z) {
                xw1Var.h0 = null;
                xw1Var.Z = null;
                xw1Var.i0 = true;
            }
            b(ha0Var);
            w02.L(ha0Var.l0 == 1);
            ha0Var.Z.O();
            ha0Var.l0 = (byte) 0;
            ha0Var.m0 = null;
            ha0Var.n0 = null;
            ha0Var.r0 = false;
            ha0Var.n();
            ha0Var.u0 = null;
        }
    }

    public final int c() {
        boolean zH = h(this.a);
        ha0 ha0Var = this.c;
        return (zH ? 1 : 0) + ((ha0Var == null || !h(ha0Var)) ? 0 : 1);
    }

    public final ha0 d(hd5 hd5Var) {
        in7 in7Var;
        if (hd5Var == null || (in7Var = hd5Var.c[this.b]) == null) {
            return null;
        }
        ha0 ha0Var = this.a;
        if (ha0Var.m0 == in7Var) {
            return ha0Var;
        }
        ha0 ha0Var2 = this.c;
        if (ha0Var2 == null || ha0Var2.m0 != in7Var) {
            return null;
        }
        return ha0Var2;
    }

    public final boolean e(hd5 hd5Var, ha0 ha0Var) {
        if (ha0Var == null) {
            return true;
        }
        in7[] in7VarArr = hd5Var.c;
        int i = this.b;
        in7 in7Var = in7VarArr[i];
        in7 in7Var2 = ha0Var.m0;
        if (in7Var2 == null) {
            return true;
        }
        if (in7Var2 == in7Var) {
            if (in7Var == null || ha0Var.j()) {
                return true;
            }
            hd5 hd5Var2 = hd5Var.m;
            if (hd5Var.g.h && hd5Var2 != null && hd5Var2.e && ((ha0Var instanceof s79) || (ha0Var instanceof ri5) || ha0Var.q0 >= hd5Var2.e())) {
                return true;
            }
        }
        hd5 hd5Var3 = hd5Var.m;
        return hd5Var3 != null && hd5Var3.c[i] == ha0Var.m0;
    }

    public final boolean f() {
        int i = this.d;
        return i == 2 || i == 4 || i == 3;
    }

    public final boolean g() {
        int i = this.d;
        if (i == 0 || i == 2 || i == 4) {
            return h(this.a);
        }
        ha0 ha0Var = this.c;
        ha0Var.getClass();
        return ha0Var.l0 != 0;
    }

    public final void i(boolean z) {
        if (z) {
            if (this.e) {
                ha0 ha0Var = this.a;
                w02.L(ha0Var.l0 == 0);
                ha0Var.Z.O();
                ha0Var.t();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            ha0 ha0Var2 = this.c;
            ha0Var2.getClass();
            w02.L(ha0Var2.l0 == 0);
            ha0Var2.Z.O();
            ha0Var2.t();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int j(ha0 ha0Var, hd5 hd5Var, cd9 cd9Var, xw1 xw1Var) {
        ha0 ha0Var2;
        int i;
        if (ha0Var == null || ha0Var.l0 == 0 || (ha0Var == (ha0Var2 = this.a) && ((i = this.d) == 2 || i == 4))) {
            return 1;
        }
        if (ha0Var == this.c && this.d == 3) {
            return 1;
        }
        in7 in7Var = ha0Var.m0;
        in7[] in7VarArr = hd5Var.c;
        int i2 = this.b;
        Object[] objArr = in7Var != in7VarArr[i2];
        boolean zP = cd9Var.p(i2);
        if (!zP || objArr != false) {
            if (!ha0Var.r0) {
                rl2 rl2Var = ((rl2[]) cd9Var.h0)[i2];
                int length = rl2Var != null ? rl2Var.length() : 0;
                jx2[] jx2VarArr = new jx2[length];
                for (int i3 = 0; i3 < length; i3++) {
                    rl2Var.getClass();
                    jx2VarArr[i3] = rl2Var.c(i3);
                }
                in7 in7Var2 = hd5Var.c[i2];
                in7Var2.getClass();
                ha0Var.A(jx2VarArr, in7Var2, hd5Var.e(), hd5Var.p, hd5Var.g.a);
                return 3;
            }
            if (!ha0Var.k()) {
                return 0;
            }
            a(ha0Var, xw1Var);
            if (!zP || f()) {
                i(ha0Var == ha0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void k() {
        if (!h(this.a)) {
            i(true);
        }
        ha0 ha0Var = this.c;
        if (ha0Var == null || ha0Var.l0 != 0) {
            return;
        }
        i(false);
    }

    public final void m() {
        byte b;
        ha0 ha0Var = this.a;
        byte b2 = ha0Var.l0;
        if (b2 == 1 && this.d != 4) {
            w02.L(b2 == 1);
            ha0Var.l0 = (byte) 2;
            ha0Var.u();
            return;
        }
        ha0 ha0Var2 = this.c;
        if (ha0Var2 == null || (b = ha0Var2.l0) != 1 || this.d == 3) {
            return;
        }
        w02.L(b == 1);
        ha0Var2.l0 = (byte) 2;
        ha0Var2.u();
    }
}
