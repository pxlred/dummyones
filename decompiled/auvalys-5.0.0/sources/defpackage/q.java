package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ yz7 Y;

    public /* synthetic */ q(yz7 yz7Var, byte b) {
        this.X = b;
        this.Y = yz7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        yz7 yz7Var = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String strI = un9.i(R.string.look_licences, b33Var);
                    boolean zI = b33Var.i(yz7Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new s(yz7Var, (byte) 0);
                        b33Var.k0(objP);
                    }
                    am7.i(strI, null, null, false, (f13) objP, null, null, null, 0, 0, 0L, false, null, b33Var, 0, 0, 65518);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(null, "language");
                    boolean zI2 = b33Var2.i(yz7Var);
                    Object objP2 = b33Var2.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new s(yz7Var, (byte) 3);
                        b33Var2.k0(objP2);
                    }
                    am7.a(R.string.lyrics_tr_title, null, hl3VarF, false, null, null, (f13) objP2, b33Var2, 0, 250);
                    hl3 hl3VarF2 = wl1.f(null, "romanize");
                    boolean zI3 = b33Var2.i(yz7Var);
                    Object objP3 = b33Var2.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new s(yz7Var, (byte) 4);
                        b33Var2.k0(objP3);
                    }
                    am7.a(R.string.lyrics_open_romanization, null, hl3VarF2, false, null, null, (f13) objP3, b33Var2, 0, 250);
                    break;
                }
        }
        return dj9Var;
    }
}
