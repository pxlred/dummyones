package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class j75 {
    public static final rb2 a = new rb2(new bv4((byte) 20), (byte) 1);
    public static final rb2 b = new rb2(new bv4((byte) 21), (byte) 1);

    public static final void a(b91 b91Var, en5 en5Var, u08 u08Var, rh9 rh9Var, v13 v13Var, lf1 lf1Var, int i) {
        b91 b91Var2;
        en5 en5Var2;
        rh9 rh9Var2;
        u08 u08Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1317329884);
        int i2 = i | (b33Var.g(b91Var) ? 4 : 2) | (b33Var.g(en5Var) ? 32 : 16) | (b33Var.g(u08Var) ? 256 : 128) | (b33Var.g(rh9Var) ? 2048 : 1024) | (b33Var.i(v13Var) ? 16384 : 8192);
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            rb2 rb2Var = a;
            if (((Boolean) b33Var.k(rb2Var)).booleanValue()) {
                b33Var.b0(1458663246);
                rb2 rb2Var2 = b;
                if (b91Var == null) {
                    b33Var.b0(-1061323065);
                    b91Var2 = ((h75) b33Var.k(rb2Var2)).a;
                    b33Var.q(false);
                } else {
                    b33Var.b0(-1061323964);
                    b33Var.q(false);
                    b91Var2 = b91Var;
                }
                if (en5Var == null) {
                    b33Var.b0(-1061320824);
                    en5Var2 = ((h75) b33Var.k(rb2Var2)).d;
                    b33Var.q(false);
                } else {
                    b33Var.b0(-1061321754);
                    b33Var.q(false);
                    en5Var2 = en5Var;
                }
                if (rh9Var == null) {
                    b33Var.b0(-1061318682);
                    rh9 rh9Var3 = ((h75) b33Var.k(rb2Var2)).b;
                    b33Var.q(false);
                    rh9Var2 = rh9Var3;
                } else {
                    b33Var.b0(-1061319550);
                    b33Var.q(false);
                    rh9Var2 = rh9Var;
                }
                if (u08Var == null) {
                    b33Var.b0(-1061316862);
                    u08 u08Var3 = ((h75) b33Var.k(rb2Var2)).c;
                    b33Var.q(false);
                    u08Var2 = u08Var3;
                } else {
                    b33Var.b0(-1061317606);
                    b33Var.q(false);
                    u08Var2 = u08Var;
                }
                b(b91Var2, en5Var2, u08Var2, rh9Var2, v13Var, b33Var, i2 & 57344);
                b33Var.q(false);
            } else {
                b33Var.b0(1458990389);
                st3.d(rb2Var.a(Boolean.TRUE), rw.Y(1535649272, new lb2(b91Var, en5Var, u08Var, rh9Var, v13Var, (byte) 1), b33Var), b33Var, 56);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lb2(b91Var, en5Var, u08Var, rh9Var, v13Var, i);
        }
    }

    public static final void b(b91 b91Var, en5 en5Var, u08 u08Var, rh9 rh9Var, v13 v13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(904511636);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(b91Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(en5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(u08Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.g(rh9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.i(v13Var) ? 16384 : 8192;
        }
        byte b2 = 0;
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            b33Var.X();
            if ((i & 1) != 0 && !b33Var.B()) {
                b33Var.V();
            }
            b33Var.r();
            h75 h75Var = new h75(b91Var, rh9Var, u08Var, en5Var);
            xi7 xi7VarA = li7.a(false, 0.0f, 0L, null, 255);
            long j = b91Var.a;
            boolean zF = b33Var.f(j);
            Object objP = b33Var.P();
            if (zF || objP == kf1.a) {
                objP = new t79(j, p81.c(j, 0.4f));
                b33Var.k0(objP);
            }
            st3.e(new zz6[]{b.a(h75Var), bp3.a.a(xi7VarA), u79.a.a((t79) objP)}, rw.Y(-1750539308, new i75(rh9Var, v13Var, b2), b33Var), b33Var, 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new sb(b91Var, en5Var, u08Var, rh9Var, v13Var, i, (byte) 8);
        }
    }

    public static final void c(b91 b91Var, u08 u08Var, rh9 rh9Var, v13 v13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-449719819);
        int i2 = (b33Var.g(b91Var) ? 4 : 2) | i | (b33Var.g(u08Var) ? 32 : 16) | (b33Var.g(rh9Var) ? 256 : 128);
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(v13Var) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            b33Var.X();
            if ((i & 1) != 0 && !b33Var.B()) {
                b33Var.V();
            }
            b33Var.r();
            int i3 = i2 & 14;
            int i4 = i2 << 3;
            b(b91Var, ((h75) b33Var.k(b)).d, u08Var, rh9Var, v13Var, b33Var, i3 | (i4 & 896) | (i4 & 7168) | (i4 & 57344));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ri2((byte) 3, i, b91Var, u08Var, rh9Var, v13Var);
        }
    }
}
