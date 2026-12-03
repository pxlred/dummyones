package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bm2 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ ArrayList Z;

    public /* synthetic */ bm2(ArrayList arrayList, wp7 wp7Var) {
        this.X = (byte) 0;
        this.Z = arrayList;
        this.Y = wp7Var;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.X;
        ArrayList arrayList = this.Z;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.Y;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((o94) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    b33Var.V();
                    break;
                } else {
                    ArrayList arrayList2 = this.Z;
                    nc1.c((sp5) arrayList2.get(iIntValue), wp7Var.c, arrayList2, 1.7777778f, b33Var, 24576, 40);
                    break;
                }
            case 1:
                int iIntValue3 = ((Integer) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((s84) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= ((b33) lf1Var2).e(iIntValue3) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    b33Var2.V();
                    break;
                } else {
                    oz.f(wp7Var, (cu) arrayList.get(iIntValue3), false, b33Var2, 392);
                    break;
                }
            default:
                int iIntValue5 = ((Integer) obj2).intValue();
                lf1 lf1Var3 = (lf1) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((s84) obj).getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= ((b33) lf1Var3).e(iIntValue5) ? 32 : 16;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    b33Var3.V();
                    break;
                } else {
                    oz.a(wp7Var, (ec) arrayList.get(iIntValue5), false, b33Var3, 392);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ bm2(wp7 wp7Var, ArrayList arrayList, byte b) {
        this.X = b;
        this.Y = wp7Var;
        this.Z = arrayList;
    }
}
