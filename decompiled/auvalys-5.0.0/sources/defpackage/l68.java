package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class l68 {
    public static final mp2 a;
    public static final mp2 b;
    public static final mp2 c;
    public static final l1a d;
    public static final l1a e;
    public static final l1a f;
    public static final l1a g;

    static {
        d32 d32Var = d32.Y;
        a = new mp2(d32Var, 1.0f);
        d32 d32Var2 = d32.X;
        b = new mp2(d32Var2, 1.0f);
        d32 d32Var3 = d32.Z;
        c = new mp2(d32Var3, 1.0f);
        lb0 lb0Var = t.w0;
        byte b2 = 29;
        byte b3 = 0;
        new l1a(d32Var, false, new gk5(lb0Var, b2), lb0Var);
        lb0 lb0Var2 = t.v0;
        new l1a(d32Var, false, new gk5(lb0Var2, b2), lb0Var2);
        mb0 mb0Var = t.t0;
        d = new l1a(d32Var2, false, new k1a(mb0Var, b3), mb0Var);
        mb0 mb0Var2 = t.s0;
        e = new l1a(d32Var2, false, new k1a(mb0Var2, b3), mb0Var2);
        nb0 nb0Var = t.n0;
        byte b4 = 1;
        f = new l1a(d32Var3, false, new k1a(nb0Var, b4), nb0Var);
        nb0 nb0Var2 = t.j0;
        g = new l1a(d32Var3, false, new k1a(nb0Var2, b4), nb0Var2);
    }

    public static final ll5 a(ll5 ll5Var, float f2, float f3) {
        return ll5Var.c(new uj9(f2, f3));
    }

    public static /* synthetic */ ll5 b(ll5 ll5Var, float f2, int i) {
        float f3 = (i & 1) != 0 ? Float.NaN : 40.0f;
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return a(ll5Var, f3, f2);
    }

    public static final ll5 c(ll5 ll5Var, float f2) {
        return ll5Var.c(f2 == 1.0f ? b : new mp2(d32.X, f2));
    }

    public static ll5 e(ll5 ll5Var) {
        return ll5Var.c(c);
    }

    public static final ll5 f(ll5 ll5Var, float f2) {
        return ll5Var.c(f2 == 1.0f ? a : new mp2(d32.Y, f2));
    }

    public static /* synthetic */ ll5 g(ll5 ll5Var) {
        return f(ll5Var, 1.0f);
    }

    public static final ll5 h(ll5 ll5Var, float f2) {
        return ll5Var.c(new k68(0.0f, f2, 0.0f, f2, 5));
    }

    public static final ll5 i(ll5 ll5Var, float f2, float f3) {
        return ll5Var.c(new k68(0.0f, f2, 0.0f, f3, 5));
    }

    public static /* synthetic */ ll5 j(ll5 ll5Var, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i & 2) != 0) {
            f3 = Float.NaN;
        }
        return i(ll5Var, f2, f3);
    }

    public static final ll5 k(ll5 ll5Var, float f2) {
        return ll5Var.c(new k68(f2, f2, f2, f2, false));
    }

    public static ll5 l(ll5 ll5Var, float f2, float f3, float f4, float f5, int i) {
        return ll5Var.c(new k68(f2, (i & 2) != 0 ? Float.NaN : f3, (i & 4) != 0 ? Float.NaN : f4, (i & 8) != 0 ? Float.NaN : f5, false));
    }

    public static final ll5 m(ll5 ll5Var, float f2) {
        return ll5Var.c(new k68(f2, f2, f2, f2, true));
    }

    public static final ll5 n(ll5 ll5Var, float f2, float f3) {
        return ll5Var.c(new k68(f2, f3, f2, f3, true));
    }

    public static final ll5 o(ll5 ll5Var, float f2) {
        return ll5Var.c(new k68(f2, 0.0f, f2, 0.0f, 10));
    }

    public static final ll5 p(ll5 ll5Var, float f2, float f3) {
        return ll5Var.c(new k68(f2, 0.0f, f3, 0.0f, 10));
    }

    public static /* synthetic */ ll5 q(ll5 ll5Var, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i & 2) != 0) {
            f3 = Float.NaN;
        }
        return p(ll5Var, f2, f3);
    }

    public static ll5 r(ll5 ll5Var) {
        l1a l1aVar;
        mb0 mb0Var = t.t0;
        if (tt3.o0(mb0Var, mb0Var)) {
            l1aVar = d;
        } else if (tt3.o0(mb0Var, t.s0)) {
            l1aVar = e;
        } else {
            l1aVar = new l1a(d32.X, false, new k1a(mb0Var, (byte) 0), mb0Var);
        }
        return ll5Var.c(l1aVar);
    }

    public static ll5 s(ll5 ll5Var) {
        l1a l1aVar;
        nb0 nb0Var = t.n0;
        if (nb0Var.equals(nb0Var)) {
            l1aVar = f;
        } else if (nb0Var.equals(t.j0)) {
            l1aVar = g;
        } else {
            l1aVar = new l1a(d32.Z, false, new k1a(nb0Var, (byte) 1), nb0Var);
        }
        return ll5Var.c(l1aVar);
    }
}
