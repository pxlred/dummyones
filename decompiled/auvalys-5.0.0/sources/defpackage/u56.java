package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u56 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Map Y;

    public /* synthetic */ u56(Map map, byte b) {
        this.X = b;
        this.Y = map;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        Map map = this.Y;
        lf1 lf1Var = (lf1) obj2;
        ((Integer) obj3).getClass();
        switch (b) {
            case 0:
                b33 b33Var = (b33) lf1Var;
                b33Var.b0(-24967146);
                String str = (String) map.get(obj);
                if (str == null) {
                    str = "";
                }
                b33Var.q(false);
                return str;
            case 1:
                b33 b33Var2 = (b33) lf1Var;
                b33Var2.b0(-974181266);
                String strI = un9.i(((Number) q65.h0(obj, map)).intValue(), b33Var2);
                b33Var2.q(false);
                return strI;
            default:
                b33 b33Var3 = (b33) lf1Var;
                b33Var3.b0(281027130);
                String strI2 = un9.i(((Number) q65.h0(obj, map)).intValue(), b33Var3);
                b33Var3.q(false);
                return strI2;
        }
    }
}
