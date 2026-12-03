package defpackage;

import ai.onnxruntime.R;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;

    public /* synthetic */ o(Context context, byte b) {
        this.X = b;
        this.Y = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        Context context = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String strI = un9.i(R.string.look_telegram, b33Var);
                    hl3 hl3Var = (hl3) se0.a.getValue();
                    boolean zI = b33Var.i(context);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new l(context, (byte) 0);
                        b33Var.k0(objP);
                    }
                    am7.i(strI, null, hl3Var, false, (f13) objP, "@ryuzinetshh", null, null, 0, 0, 0L, false, null, b33Var, 1572864, 0, 65450);
                    String strI2 = un9.i(R.string.look_tiktok, b33Var);
                    hl3 hl3Var2 = (hl3) se0.b.getValue();
                    boolean zI2 = b33Var.i(context);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new l(context, (byte) 1);
                        b33Var.k0(objP2);
                    }
                    am7.i(strI2, null, hl3Var2, false, (f13) objP2, "@dappxml29", null, null, 0, 0, 0L, false, null, b33Var, 1572864, 0, 65450);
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
                    hl3 hl3VarF = wl1.f(null, "link");
                    boolean zI3 = b33Var2.i(context);
                    Object objP3 = b33Var2.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new l(context, (byte) 8);
                        b33Var2.k0(objP3);
                    }
                    am7.a(R.string.settings_links_row, null, hl3VarF, false, null, null, (f13) objP3, b33Var2, 0, 250);
                    break;
                }
        }
        return dj9Var;
    }
}
