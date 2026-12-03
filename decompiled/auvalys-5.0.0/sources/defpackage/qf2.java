package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qf2 {
    public static final o22 a = new o22(24);
    public static final o22 b = new o22(25);
    public static final bh9 c = new bh9(new o22(26), new o22(27));
    public static final li8 d = rw.f0(0.0f, 400.0f, null, 5);
    public static final li8 e = rw.f0(0.0f, 400.0f, Float.valueOf(0.002f), 1);
    public static final li8 f = rw.f0(0.0f, 400.0f, null, 5);
    public static final li8 g;
    public static final li8 h;

    static {
        Map map = vv9.a;
        g = rw.f0(0.0f, 400.0f, new ms3(4294967297L), 1);
        h = rw.f0(0.0f, 400.0f, new us3(4294967297L), 1);
    }

    public static final void a(ne9 ne9Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1186853286);
        int i2 = (b33Var.g(ne9Var) ? 4 : 2) | i | (b33Var.i(f13Var) ? 32 : 16);
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            e86 e86Var = ne9Var.e;
            e86 e86Var2 = ne9Var.d;
            boolean z = e86Var.getValue() != null;
            if (tt3.o0(ne9Var.c(), e86Var2.getValue()) && !z) {
                f13Var.a();
            }
            Object objP = b33Var.P();
            Object obj = kf1.a;
            Object obj2 = objP;
            if (objP == obj) {
                boolean[] zArr = {z};
                b33Var.k0(zArr);
                obj2 = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj2;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = new Object[1];
                b33Var.k0(objP2);
            }
            Object[] objArr = (Object[]) objP2;
            if (!tt3.o0(objArr[0], e86Var2.getValue())) {
                if (!z && !zArr2[0]) {
                    f13Var.a();
                }
                objArr[0] = e86Var2.getValue();
            }
            zArr2[0] = z;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cy1(ne9Var, f13Var, i, b2);
        }
    }

    public static vf2 b(hq2 hq2Var, int i) {
        if ((i & 1) != 0) {
            Map map = vv9.a;
            hq2Var = rw.f0(0.0f, 400.0f, new us3(4294967297L), 1);
        }
        mb0 mb0Var = t.u0;
        return new vf2(new lf2((kn2) null, (i78) null, new pv0(tt3.o0(mb0Var, t.s0) ? t.k0 : tt3.o0(mb0Var, mb0Var) ? t.q0 : t.n0, new x41((Object) new o22((byte) 28), (byte) 13), hq2Var, true), (bp7) null, (dp9) null, (LinkedHashMap) null, 123));
    }

    public static vf2 c(zg9 zg9Var, float f2, int i) {
        hq2 hq2VarF0 = zg9Var;
        if ((i & 1) != 0) {
            hq2VarF0 = rw.f0(0.0f, 400.0f, null, 5);
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return new vf2(new lf2(new kn2(f2, hq2VarF0), (i78) null, (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 126));
    }

    public static zj2 d(zg9 zg9Var, float f2, int i) {
        hq2 hq2VarF0 = zg9Var;
        if ((i & 1) != 0) {
            hq2VarF0 = rw.f0(0.0f, 400.0f, null, 5);
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return new zj2(new lf2(new kn2(f2, hq2VarF0), (i78) null, (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 126));
    }

    public static vf2 e(hq2 hq2Var, float f2, int i) {
        if ((i & 1) != 0) {
            hq2Var = e;
        }
        return new vf2(new lf2((kn2) null, (i78) null, (pv0) null, new bp7(f2, ut8.a(0.5f, 0.5f), hq2Var), (dp9) null, (LinkedHashMap) null, 119));
    }

    public static zj2 f(zg9 zg9Var, float f2, int i) {
        hq2 hq2Var = zg9Var;
        if ((i & 1) != 0) {
            hq2Var = e;
        }
        return new zj2(new lf2((kn2) null, (i78) null, (pv0) null, new bp7(f2, ut8.a(0.5f, 0.5f), hq2Var), (dp9) null, (LinkedHashMap) null, 119));
    }

    public static zj2 g(hq2 hq2Var, int i) {
        mb0 mb0Var = t.u0;
        mb0 mb0Var2 = t.s0;
        if ((i & 1) != 0) {
            Map map = vv9.a;
            hq2Var = rw.f0(0.0f, 400.0f, new us3(4294967297L), 1);
        }
        mb0 mb0Var3 = (i & 2) != 0 ? mb0Var : mb0Var2;
        return new zj2(new lf2((kn2) null, (i78) null, new pv0(tt3.o0(mb0Var3, mb0Var2) ? t.k0 : tt3.o0(mb0Var3, mb0Var) ? t.q0 : t.n0, new x41((Object) new o22((byte) 23), (byte) 14), hq2Var, true), (bp7) null, (dp9) null, (LinkedHashMap) null, 123));
    }

    public static vf2 h(h13 h13Var) {
        Map map = vv9.a;
        return new vf2(new lf2((kn2) null, new i78(new mi0(h13Var, (byte) 3), rw.f0(0.0f, 400.0f, new ms3(4294967297L), 1)), (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 125));
    }

    public static zj2 i(h13 h13Var) {
        Map map = vv9.a;
        return new zj2(new lf2((kn2) null, new i78(new mi0(h13Var, (byte) 4), rw.f0(0.0f, 400.0f, new ms3(4294967297L), 1)), (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 125));
    }
}
