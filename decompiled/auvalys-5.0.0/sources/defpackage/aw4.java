package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class aw4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ fv Y;
    public final /* synthetic */ wp7 Z;

    public /* synthetic */ aw4(fv fvVar, wp7 wp7Var, byte b) {
        this.X = b;
        this.Y = fvVar;
        this.Z = wp7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = kf1.a;
        f13 f13Var = null;
        wp7 wp7Var = this.Z;
        fv fvVar = this.Y;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String str = fvVar.a;
                    String str2 = fvVar.b;
                    if (str2 == null) {
                        b33Var.b0(-658751762);
                    } else {
                        b33Var.b0(-658751761);
                        boolean zI = b33Var.i(wp7Var) | b33Var.g(str2);
                        Object objP = b33Var.P();
                        if (zI || objP == obj3) {
                            objP = new bw4(wp7Var, str2, (byte) 0);
                            b33Var.k0(objP);
                        }
                        f13Var = (f13) objP;
                    }
                    b33Var.q(false);
                    dt1.e(str, f13Var, b33Var, 48);
                    break;
                }
            default:
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    String str3 = fvVar.a;
                    String str4 = fvVar.b;
                    if (str4 == null) {
                        b33Var2.b0(1877858670);
                    } else {
                        b33Var2.b0(1877858671);
                        boolean zI2 = b33Var2.i(wp7Var) | b33Var2.g(str4);
                        Object objP2 = b33Var2.P();
                        if (zI2 || objP2 == obj3) {
                            objP2 = new bw4(wp7Var, str4, (byte) 1);
                            b33Var2.k0(objP2);
                        }
                        f13Var = (f13) objP2;
                    }
                    b33Var2.q(false);
                    dt1.e(str3, f13Var, b33Var2, 48);
                    break;
                }
        }
        return dj9Var;
    }
}
