package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jc1 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ ny3 Z;
    public final /* synthetic */ ArrayList h0;

    public /* synthetic */ jc1(List list, ny3 ny3Var, ArrayList arrayList, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = ny3Var;
        this.h0 = arrayList;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.X;
        ArrayList arrayList = this.h0;
        ny3 ny3Var = this.Z;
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
                    b33Var.b0(-1476699695);
                    nc1.c(sp5Var, this.Z, this.h0, 0.0f, b33Var, 0, 56);
                    b33Var.q(false);
                    break;
                }
            case 1:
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
                    sp5 sp5Var2 = (sp5) list.get(iIntValue3);
                    b33Var2.b0(-2057802873);
                    ps7.j(sp5Var2, ny3Var, arrayList, b33Var2, 0);
                    b33Var2.q(false);
                    break;
                }
            case 2:
                o94 o94Var3 = (o94) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                lf1 lf1Var3 = (lf1) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = iIntValue6 | (((b33) lf1Var3).g(o94Var3) ? 4 : 2);
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= ((b33) lf1Var3).e(iIntValue5) ? 32 : 16;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(i3 & 1, (i3 & 147) != 146)) {
                    b33Var3.V();
                    break;
                } else {
                    sp5 sp5Var3 = (sp5) list.get(iIntValue5);
                    b33Var3.b0(686081241);
                    ps7.j(sp5Var3, ny3Var, arrayList, b33Var3, 0);
                    b33Var3.q(false);
                    break;
                }
            default:
                o94 o94Var4 = (o94) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                lf1 lf1Var4 = (lf1) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                if ((iIntValue8 & 6) == 0) {
                    i4 = iIntValue8 | (((b33) lf1Var4).g(o94Var4) ? 4 : 2);
                } else {
                    i4 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i4 |= ((b33) lf1Var4).e(iIntValue7) ? 32 : 16;
                }
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(i4 & 1, (i4 & 147) != 146)) {
                    b33Var4.V();
                    break;
                } else {
                    sp5 sp5Var4 = (sp5) list.get(iIntValue7);
                    b33Var4.b0(-69282711);
                    ps7.j(sp5Var4, ny3Var, arrayList, b33Var4, 0);
                    b33Var4.q(false);
                    break;
                }
        }
        return dj9Var;
    }
}
