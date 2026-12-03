package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ki2 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ List h0;

    public /* synthetic */ ki2(List list, boolean z, List list2, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = z;
        this.h0 = list2;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        List list = this.h0;
        boolean z = this.Z;
        List list2 = this.Y;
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
                    pg0 pg0Var = (pg0) list2.get(iIntValue);
                    b33Var.b0(553916867);
                    String strI = un9.i(pg0Var.a, b33Var);
                    boolean z2 = z && mi2.l(rt.e1(pg0Var.b), list);
                    boolean zI = b33Var.i(pg0Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new lr(pg0Var, (byte) 1);
                        b33Var.k0(objP);
                    }
                    mi2.f(strI, z2, (f13) objP, b33Var, 0);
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
                    oh2 oh2Var = (oh2) list2.get(iIntValue3);
                    b33Var2.b0(1245410757);
                    String str = oh2Var.a;
                    boolean z3 = z && mi2.l(oh2Var.b, list);
                    boolean zI2 = b33Var2.i(oh2Var);
                    Object objP2 = b33Var2.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new lr(oh2Var, (byte) 2);
                        b33Var2.k0(objP2);
                    }
                    mi2.f(str, z3, (f13) objP2, b33Var2, 0);
                    b33Var2.q(false);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
