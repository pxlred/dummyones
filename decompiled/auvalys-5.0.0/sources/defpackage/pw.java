package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pw implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ wp7 Z;
    public final /* synthetic */ String h0;
    public final /* synthetic */ List i0;

    public pw(List list, List list2, String str, wp7 wp7Var) {
        this.X = (byte) 2;
        this.Y = list;
        this.i0 = list2;
        this.h0 = str;
        this.Z = wp7Var;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        byte b = this.X;
        String str = this.h0;
        List list = this.i0;
        dj9 dj9Var = dj9.a;
        List list2 = this.Y;
        Object obj5 = kf1.a;
        boolean z = true;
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
                    oc9 oc9Var = (oc9) list2.get(iIntValue);
                    b33Var.b0(1551920181);
                    wp7 wp7Var = this.Z;
                    ny3 ny3Var = wp7Var.c;
                    boolean zI = b33Var.i(oc9Var);
                    Object obj6 = this.h0;
                    boolean zG = zI | b33Var.g(obj6) | b33Var.i(wp7Var);
                    Object obj7 = this.i0;
                    boolean zI2 = b33Var.i(obj7) | zG;
                    Object objP = b33Var.P();
                    if (zI2 || objP == obj5) {
                        Object nwVar = new nw(oc9Var, obj6, wp7Var, obj7, (byte) 0);
                        b33Var.k0(nwVar);
                        objP = nwVar;
                    }
                    f13 f13Var = (f13) objP;
                    boolean zI3 = b33Var.i(oc9Var);
                    Object objP2 = b33Var.P();
                    if (zI3 || objP2 == obj5) {
                        objP2 = new ow(oc9Var, (byte) 0);
                        b33Var.k0(objP2);
                    }
                    a66.l(oc9Var, ny3Var, f13Var, (f13) objP2, null, tt3.o0(oc9Var.a, obj6), false, false, false, null, false, null, wp7Var.b.e(), false, null, b33Var, 0, 0, 61392);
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
                    oc9 oc9Var2 = (oc9) list2.get(iIntValue3);
                    b33Var2.b0(967446431);
                    wp7 wp7Var2 = this.Z;
                    ny3 ny3Var2 = wp7Var2.c;
                    boolean zO0 = tt3.o0(oc9Var2.a, str);
                    boolean zE = wp7Var2.b.e();
                    boolean zG2 = ((((i2 & 112) ^ 48) > 32 && b33Var2.e(iIntValue3)) || (i2 & 48) == 32) | b33Var2.g(str) | b33Var2.i(oc9Var2) | b33Var2.i(wp7Var2) | b33Var2.i(list);
                    Object objP3 = b33Var2.P();
                    if (zG2 || objP3 == obj5) {
                        objP3 = new qw(oc9Var2, this.h0, wp7Var2, this.i0, iIntValue3, (byte) 0);
                        b33Var2.k0(objP3);
                    }
                    f13 f13Var2 = (f13) objP3;
                    boolean zI4 = b33Var2.i(oc9Var2);
                    Object objP4 = b33Var2.P();
                    if (zI4 || objP4 == obj5) {
                        objP4 = new ow(oc9Var2, (byte) 1);
                        b33Var2.k0(objP4);
                    }
                    a66.l(oc9Var2, ny3Var2, f13Var2, (f13) objP4, null, zO0, false, true, false, null, false, null, zE, false, null, b33Var2, 12582912, 0, 61264);
                    b33Var2.q(false);
                    break;
                }
                break;
            default:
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
                    di8 di8Var = (di8) list2.get(iIntValue5);
                    b33Var3.b0(1481387205);
                    ql7 ql7Var = (ql7) i81.M0(iIntValue5, list);
                    if (ql7Var == null) {
                        ql7Var = ol7.a;
                    }
                    nl7 nl7Var = ql7Var instanceof nl7 ? (nl7) ql7Var : null;
                    boolean z2 = tt3.o0(nl7Var != null ? nl7Var.a.a : null, str) && str != null;
                    boolean zG3 = b33Var3.g(str) | b33Var3.i(ql7Var);
                    wp7 wp7Var3 = this.Z;
                    boolean zI5 = zG3 | b33Var3.i(wp7Var3) | b33Var3.i(list);
                    if ((((i3 & 112) ^ 48) <= 32 || !b33Var3.e(iIntValue5)) && (i3 & 48) != 32) {
                        z = false;
                    }
                    boolean z3 = zI5 | z;
                    Object objP5 = b33Var3.P();
                    if (z3 || objP5 == obj5) {
                        Object qwVar = new qw(ql7Var, this.h0, wp7Var3, this.i0, iIntValue5, (byte) 2);
                        b33Var3.k0(qwVar);
                        objP5 = qwVar;
                    }
                    f13 f13Var3 = (f13) objP5;
                    boolean zI6 = b33Var3.i(ql7Var);
                    Object objP6 = b33Var3.P();
                    if (zI6 || objP6 == obj5) {
                        objP6 = new lr(ql7Var, (byte) 7);
                        b33Var3.k0(objP6);
                    }
                    s55.m(di8Var, ql7Var, z2, f13Var3, (f13) objP6, b33Var3, 0);
                    b33Var3.q(false);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ pw(List list, wp7 wp7Var, String str, List list2, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = wp7Var;
        this.h0 = str;
        this.i0 = list2;
    }
}
