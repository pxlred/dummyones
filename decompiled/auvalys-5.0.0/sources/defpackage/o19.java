package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o19 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;

    public /* synthetic */ o19(wp7 wp7Var, byte b) {
        this.X = b;
        this.Y = wp7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        zh0 zh0Var = kf1.a;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                rw.m(wp7Var, (lf1) obj, o42.t0(9));
                break;
            case 1:
                ((Integer) obj2).getClass();
                rw.m(wp7Var, (lf1) obj, o42.t0(9));
                break;
            case 2:
                ((Integer) obj2).getClass();
                oz.L(wp7Var, (lf1) obj, o42.t0(9));
                break;
            case 3:
                ((Integer) obj2).getClass();
                oz.J(wp7Var, (lf1) obj, o42.t0(9));
                break;
            case 4:
                ((Integer) obj2).getClass();
                oz.M(wp7Var, (lf1) obj, o42.t0(9));
                break;
            case 5:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String strI = un9.i(R.string.you_history, b33Var);
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(null, "history");
                    boolean zI = b33Var.i(wp7Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new i8(wp7Var, (byte) 25);
                        b33Var.k0(objP);
                    }
                    n62.g(strI, hl3VarF, null, 0L, false, false, (f13) objP, b33Var, 0, 508);
                    String strI2 = un9.i(R.string.you_stats_recap, b33Var);
                    hl3 hl3VarF2 = wl1.f(null, "chart");
                    boolean zI2 = b33Var.i(wp7Var);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new i8(wp7Var, (byte) 26);
                        b33Var.k0(objP2);
                    }
                    n62.g(strI2, hl3VarF2, null, 0L, false, false, (f13) objP2, b33Var, 0, 508);
                    oz.M(wp7Var, b33Var, 8);
                    sg0.v(wp7Var, b33Var, 8);
                    break;
                }
            case 6:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    String strI3 = un9.i(R.string.settings, b33Var2);
                    hl3 hl3Var = tq1.p;
                    e86 e86Var2 = di3.a;
                    hl3 hl3VarF3 = wl1.f(hl3Var, "settings");
                    boolean zI3 = b33Var2.i(wp7Var);
                    Object objP3 = b33Var2.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new i8(wp7Var, (byte) 23);
                        b33Var2.k0(objP3);
                    }
                    n62.g(strI3, hl3VarF3, null, 0L, false, false, (f13) objP3, b33Var2, 0, 508);
                    String strI4 = un9.i(R.string.you_about, b33Var2);
                    hl3 hl3VarF4 = wl1.f(null, "info");
                    boolean zI4 = b33Var2.i(wp7Var);
                    Object objP4 = b33Var2.P();
                    if (zI4 || objP4 == zh0Var) {
                        objP4 = new i8(wp7Var, (byte) 24);
                        b33Var2.k0(objP4);
                    }
                    n62.g(strI4, hl3VarF4, null, 0L, false, false, (f13) objP4, b33Var2, 0, 508);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                tt3.m0(wp7Var, (lf1) obj, o42.t0(9));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ o19(wp7 wp7Var, int i, byte b) {
        this.X = b;
        this.Y = wp7Var;
    }
}
