package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class cu5 {
    public static final rb2 a = new rb2(new bv4((byte) 29), (byte) 1);

    public static final void a(int i, h13 h13Var, lf1 lf1Var, int i2) {
        zb7 zb7VarU;
        au5 au5Var;
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1658275414);
        int i3 = (b33Var.g(h13Var) ? 32 : 16) | i2;
        byte b = 0;
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            zt5 zt5Var = (zt5) b33Var.k(a);
            if (zt5Var == null) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    au5Var = new au5(i, h13Var, i2, b);
                    zb7VarU.d = au5Var;
                }
                return;
            }
            zq5 zq5VarT = n62.T(h13Var, b33Var);
            Integer numValueOf = Integer.valueOf(i);
            boolean zI = b33Var.i(zt5Var) | b33Var.g(zq5VarT);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new s6(zt5Var, i, zq5VarT, (ek1) null);
                b33Var.k0(objP);
            }
            mj7.X(zt5Var, numValueOf, (v13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            au5Var = new au5(i, h13Var, i2, b2);
            zb7VarU.d = au5Var;
        }
    }
}
