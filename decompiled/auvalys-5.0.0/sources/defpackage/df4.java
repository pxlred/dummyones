package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class df4 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ df4(dg4 dg4Var, wp7 wp7Var, pj8 pj8Var) {
        this.X = (byte) 2;
        this.h0 = dg4Var;
        this.Y = wp7Var;
        this.Z = pj8Var;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj5 = this.Z;
        Object obj6 = this.h0;
        Object obj7 = this.Y;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) obj7;
                cg4 cg4Var = (cg4) obj6;
                pj8 pj8Var = (pj8) obj5;
                int iIntValue = ((Integer) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((s84) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    b33Var.V();
                    break;
                } else {
                    oz.a(wp7Var, (ec) cg4Var.a.get(iIntValue), ((Boolean) pj8Var.getValue()).booleanValue(), b33Var, 8);
                    break;
                }
            case 1:
                wp7 wp7Var2 = (wp7) obj7;
                eg4 eg4Var = (eg4) obj6;
                pj8 pj8Var2 = (pj8) obj5;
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
                    oz.f(wp7Var2, (cu) eg4Var.a.get(iIntValue3), ((Boolean) pj8Var2.getValue()).booleanValue(), b33Var2, 8);
                    break;
                }
            case 2:
                dg4 dg4Var = (dg4) obj6;
                wp7 wp7Var3 = (wp7) obj7;
                pj8 pj8Var3 = (pj8) obj5;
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
                    zc4 zc4Var = (zc4) dg4Var.b.get(iIntValue5);
                    if (!(zc4Var instanceof ec)) {
                        if (!(zc4Var instanceof cu)) {
                            b33Var3.b0(515513747);
                            b33Var3.q(false);
                            break;
                        } else {
                            b33Var3.b0(-676108983);
                            oz.f(wp7Var3, (cu) zc4Var, ((Boolean) pj8Var3.getValue()).booleanValue(), b33Var3, 8);
                            b33Var3.q(false);
                            break;
                        }
                    } else {
                        b33Var3.b0(-676111096);
                        oz.a(wp7Var3, (ec) zc4Var, ((Boolean) pj8Var3.getValue()).booleanValue(), b33Var3, 8);
                        b33Var3.q(false);
                        break;
                    }
                }
            case 3:
                wp7 wp7Var4 = (wp7) obj7;
                fg4 fg4Var = (fg4) obj6;
                pj8 pj8Var4 = (pj8) obj5;
                int iIntValue7 = ((Integer) obj2).intValue();
                lf1 lf1Var4 = (lf1) obj3;
                int iIntValue8 = ((Integer) obj4).intValue();
                ((s84) obj).getClass();
                if ((iIntValue8 & 48) == 0) {
                    iIntValue8 |= ((b33) lf1Var4).e(iIntValue7) ? 32 : 16;
                }
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue8 & 1, (iIntValue8 & 145) != 144)) {
                    b33Var4.V();
                    break;
                } else {
                    oz.u(wp7Var4, (gk6) fg4Var.a.get(iIntValue7), ((Boolean) pj8Var4.getValue()).booleanValue(), b33Var4, 8);
                    break;
                }
            default:
                k76 k76Var = (k76) obj7;
                f13 f13Var = (f13) obj6;
                f13 f13Var2 = (f13) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                lf1 lf1Var5 = (lf1) obj3;
                int iIntValue9 = ((Integer) obj4).intValue();
                ((in) obj).getClass();
                if ((iIntValue9 & 48) == 0) {
                    iIntValue9 |= ((b33) lf1Var5).h(zBooleanValue) ? 32 : 16;
                }
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue9 & 1, (iIntValue9 & 145) != 144)) {
                    b33Var5.V();
                    break;
                } else if (!zBooleanValue) {
                    if (f13Var2 == null) {
                        b33Var5.b0(1991047318);
                        d6.j(b33Var5, l68.m(il5.b, 40.0f));
                        b33Var5.q(false);
                        break;
                    } else {
                        b33Var5.b0(1991043913);
                        hl3 hl3Var = y4a.a;
                        ps7.g(di3.a("mic", new rx9((byte) 4)), un9.i(R.string.search_recognize, b33Var5), k76Var.e, f13Var2, b33Var5, 0);
                        b33Var5.q(false);
                        break;
                    }
                } else {
                    b33Var5.b0(1991040169);
                    hl3 hl3Var2 = tq1.e;
                    e86 e86Var = di3.a;
                    ps7.g(wl1.f(hl3Var2, "close"), un9.i(R.string.search_clear, b33Var5), k76Var.e, f13Var, b33Var5, 0);
                    b33Var5.q(false);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ df4(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.h0 = obj2;
        this.Z = obj3;
    }
}
