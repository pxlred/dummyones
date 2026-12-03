package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class p06 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ p06(f13 f13Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        zq5 zq5Var = this.Z;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    hl3 hl3Var = tq1.a;
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(hl3Var, "search");
                    String strI = un9.i(R.string.pages_search, b33Var);
                    Object objP = b33Var.P();
                    if (objP == zh0Var) {
                        objP = new yv4(zq5Var, (byte) 29);
                        b33Var.k0(objP);
                    }
                    a66.a(hl3VarF, strI, this.Y, (f13) objP, b33Var, 3072);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    hl3 hl3Var2 = tq1.a;
                    e86 e86Var2 = di3.a;
                    hl3 hl3VarF2 = wl1.f(hl3Var2, "search");
                    String strI2 = un9.i(R.string.pages_search, b33Var2);
                    Object objP2 = b33Var2.P();
                    if (objP2 == zh0Var) {
                        objP2 = new o56(zq5Var, (byte) 16);
                        b33Var2.k0(objP2);
                    }
                    a66.a(hl3VarF2, strI2, this.Y, (f13) objP2, b33Var2, 3072);
                    break;
                }
        }
        return dj9Var;
    }
}
