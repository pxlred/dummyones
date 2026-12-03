package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n84 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;

    public /* synthetic */ n84(h13 h13Var, byte b) {
        this.X = b;
        this.Y = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                break;
            case 1:
                h13Var.b(new fn3(((Integer) obj).intValue(), (Integer) obj2));
                break;
            default:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.b0(2073988255);
                    List<g76> list = i32.a;
                    ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                    for (g76 g76Var : list) {
                        String str = (String) g76Var.X;
                        String str2 = (String) g76Var.Y;
                        boolean zG = b33Var.g(h13Var) | b33Var.g(str2);
                        Object objP = b33Var.P();
                        if (zG || objP == kf1.a) {
                            objP = new r03(h13Var, str2);
                            b33Var.k0(objP);
                        }
                        arrayList.add(new g76(str, (f13) objP));
                    }
                    b33Var.q(false);
                    ps7.v(arrayList, b33Var, 0);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
