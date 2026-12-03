package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z56 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ ny3 Z;
    public final /* synthetic */ List h0;

    public /* synthetic */ z56(List list, ny3 ny3Var, List list2, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = ny3Var;
        this.h0 = list2;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        List list = this.Y;
        switch (b) {
            case 0:
                o94 o94Var = (o94) obj;
                int iIntValue = ((Number) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((b33) lf1Var).g(o94Var) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(i & 1, (i & 147) != 146)) {
                    b33Var.V();
                    break;
                } else {
                    sp5 sp5Var = (sp5) list.get(iIntValue);
                    b33Var.b0(-1221995403);
                    nc1.c(sp5Var, this.Z, this.h0, 0.0f, b33Var, 0, 56);
                    b33Var.q(false);
                    break;
                }
            default:
                o94 o94Var2 = (o94) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((b33) lf1Var2).g(o94Var2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((b33) lf1Var2).e(iIntValue3) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
                    b33Var2.V();
                    break;
                } else {
                    oc9 oc9Var = (oc9) list.get(iIntValue3);
                    b33Var2.b0(279101127);
                    nc1.i(oc9Var, this.Z, this.h0, null, null, true, false, false, b33Var2, 1572864, 440);
                    b33Var2.q(false);
                    break;
                }
        }
        return dj9Var;
    }
}
