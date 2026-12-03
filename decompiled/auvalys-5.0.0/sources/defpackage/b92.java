package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class b92 {
    public static final a92 a;
    public static final a92 b;

    static {
        int i = 3;
        ek1 ek1Var = null;
        a = new a92(i, ek1Var, (byte) 0);
        b = new a92(i, ek1Var, (byte) 1);
    }

    public static ll5 a(ll5 ll5Var, gv1 gv1Var, boolean z, x13 x13Var, x13 x13Var2, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 32) != 0) {
            x13Var = a;
        }
        return ll5Var.c(new y82(gv1Var, z, x13Var, x13Var2));
    }

    public static final gv1 b(h13 h13Var, lf1 lf1Var) {
        zq5 zq5VarT = n62.T(h13Var, lf1Var);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (objP == kf1.a) {
            gv1 gv1Var = new gv1(new q8(zq5VarT, (byte) 16));
            b33Var.k0(gv1Var);
            objP = gv1Var;
        }
        return (gv1) objP;
    }

    public static final long c(long j) {
        return yr8.a(Float.isNaN(gp9.b(j)) ? 0.0f : gp9.b(j), Float.isNaN(gp9.c(j)) ? 0.0f : gp9.c(j));
    }
}
