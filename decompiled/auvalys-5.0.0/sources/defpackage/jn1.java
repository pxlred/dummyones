package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jn1 {
    public static final jn1 a = new jn1();
    public static final a86 b = new a86(0.0f);

    public final void a(int i, lf1 lf1Var, boolean z) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-625785232);
        byte b2 = 4;
        int i2 = (b33Var.h(z) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z2 = (i2 & 14) == 4;
            Object objP = b33Var.P();
            if (z2 || objP == kf1.a) {
                objP = new s6(z, (ek1) null);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, boolValueOf);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lh(this, z, i, b2);
        }
    }
}
