package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cv implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ cv(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.Y = z;
        this.k0 = obj5;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        ny3 ny3Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj5 = this.k0;
        Object obj6 = this.j0;
        Object obj7 = this.i0;
        Object obj8 = this.h0;
        Object obj9 = this.Z;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj9;
                String str = (String) obj8;
                ny3 ny3Var2 = (ny3) obj7;
                b66 b66Var = (b66) obj6;
                pj8 pj8Var = (pj8) obj5;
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
                    oc9 oc9Var = (oc9) arrayList.get(iIntValue);
                    String str2 = oc9Var.a;
                    boolean zO0 = tt3.o0(str2, str);
                    boolean zContains = ((s65) pj8Var.getValue()).a.contains(str2);
                    boolean zContains2 = ((s65) pj8Var.getValue()).c.contains(str2);
                    boolean zI = b33Var.i(oc9Var) | b33Var.g(str) | b33Var.i(b66Var) | b33Var.i(ny3Var2) | b33Var.i(arrayList);
                    Object objP = b33Var.P();
                    zh0 zh0Var = kf1.a;
                    if (zI || objP == zh0Var) {
                        ny3Var = ny3Var2;
                        qh qhVar = new qh((Object) oc9Var, (Object) str, (Object) b66Var, (Object) ny3Var, (Object) arrayList, (byte) 1);
                        b33Var.k0(qhVar);
                        objP = qhVar;
                    } else {
                        ny3Var = ny3Var2;
                    }
                    f13 f13Var = (f13) objP;
                    boolean zI2 = b33Var.i(oc9Var);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new su(oc9Var, (byte) 0);
                        b33Var.k0(objP2);
                    }
                    a66.l(oc9Var, ny3Var, f13Var, (f13) objP2, null, zO0, zContains, false, zContains2, null, false, null, this.Y, false, null, b33Var, 0, 0, 61072);
                    break;
                }
            default:
                ai6 ai6Var = (ai6) obj9;
                th6 th6Var = (th6) obj8;
                fc5 fc5Var = (fc5) obj7;
                bq bqVar = (bq) obj6;
                h13 h13Var = (h13) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((in) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= ((b33) lf1Var2).h(zBooleanValue) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    b33Var2.V();
                    break;
                } else if (!zBooleanValue) {
                    if (fc5Var == null) {
                        b33Var2.b0(-1116208507);
                        d6.j(b33Var2, l68.o(il5.b, 0.0f));
                        b33Var2.q(false);
                        break;
                    } else {
                        b33Var2.b0(-1116305227);
                        tt3.y(bqVar, fc5Var, ai6Var, this.Y, h13Var, b33Var2, 8);
                        b33Var2.q(false);
                        break;
                    }
                } else {
                    b33Var2.b0(-1116403001);
                    tt3.C(ai6Var, th6Var, b33Var2, 64);
                    b33Var2.q(false);
                    break;
                }
        }
        return dj9Var;
    }
}
