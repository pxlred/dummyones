package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class se3 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public se3(List list, List list2, String str, wp7 wp7Var, String str2, Map map) {
        this.X = (byte) 4;
        this.Y = list;
        this.Z = list2;
        this.i0 = str;
        this.h0 = wp7Var;
        this.j0 = str2;
        this.k0 = map;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        int i4;
        th6 th6Var;
        int i5;
        byte b = this.X;
        Object obj5 = kf1.a;
        dj9 dj9Var = dj9.a;
        List list = this.Y;
        Object obj6 = this.h0;
        Object obj7 = this.i0;
        Object obj8 = this.k0;
        Object obj9 = this.j0;
        Object obj10 = this.Z;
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
                    rs7 rs7Var = (rs7) list.get(iIntValue);
                    b33Var.b0(-1082200887);
                    a52.l(rs7Var, (ce3) obj10, (wp7) obj6, (ny3) obj7, (h13) obj9, (v13) obj8, b33Var, 197120);
                    b33Var.q(false);
                    break;
                }
            case 1:
                o94 o94Var2 = (o94) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                t98 t98Var = (t98) obj10;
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
                    mt4 mt4Var = (mt4) list.get(iIntValue3);
                    b33Var2.b0(-436237807);
                    boolean zO0 = tt3.o0(t98Var.get(mt4Var.a), Boolean.TRUE);
                    String str = mt4Var.b;
                    String strN = y76.N(mt4Var.c);
                    if (rp8.e0(strN)) {
                        strN = null;
                    }
                    String strL = nc1.l(mt4Var.e);
                    if (strL.length() <= 0) {
                        strL = null;
                    }
                    String strQ0 = i81.Q0(rt.J0(new String[]{strN, strL}), " • ", null, null, null, 62);
                    cp cpVar = zO0 ? (cp) obj6 : null;
                    boolean z = !zO0;
                    ce1 ce1VarY = rw.Y(-343640606, new dy1(mt4Var, (byte) 2), b33Var2);
                    ce1 ce1VarY2 = rw.Y(90556939, new sq4(zO0, (k76) obj8), b33Var2);
                    boolean zH = b33Var2.h(zO0) | b33Var2.i((Context) obj7) | b33Var2.i((th6) obj9) | b33Var2.g(t98Var) | b33Var2.i(mt4Var);
                    Object objP = b33Var2.P();
                    if (zH || objP == obj5) {
                        objP = new tq4(zO0, mt4Var, (th6) obj9, (t98) obj10, (Context) obj7);
                        b33Var2.k0(objP);
                    }
                    gf8.H(str, strQ0, null, null, z, null, null, cpVar, null, ce1VarY, ce1VarY2, null, (f13) objP, b33Var2, 805306368, 6, 2412);
                    b33Var2.q(false);
                    break;
                }
            case 2:
                Context context = (Context) obj9;
                fc5 fc5Var = (fc5) obj7;
                k35 k35Var = (k35) obj6;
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
                    k67 k67Var = (k67) list.get(iIntValue5);
                    b33Var3.b0(-2009228633);
                    boolean zI = b33Var3.i((im1) obj10) | b33Var3.i(k35Var) | b33Var3.i(fc5Var) | b33Var3.i(k67Var) | b33Var3.i(context) | b33Var3.g((f13) obj8);
                    Object objP2 = b33Var3.P();
                    if (zI || objP2 == obj5) {
                        Object wn4Var = new wn4((im1) obj10, k35Var, fc5Var, k67Var, context, (f13) obj8);
                        b33Var3.k0(wn4Var);
                        objP2 = wn4Var;
                    }
                    y12.s(k67Var, (f13) objP2, b33Var3, 0);
                    b33Var3.q(false);
                    break;
                }
            case 3:
                o94 o94Var4 = (o94) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                lf1 lf1Var4 = (lf1) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                Object obj11 = (String) obj10;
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
                    oc9 oc9Var = (oc9) list.get(iIntValue7);
                    b33Var4.b0(343039079);
                    boolean zO02 = tt3.o0(oc9Var.a, obj11);
                    wp7 wp7Var = (wp7) obj6;
                    boolean z2 = (wp7Var == null || (th6Var = wp7Var.b) == null || !th6Var.e()) ? false : true;
                    String strC = oc9Var.c();
                    if (rp8.e0(strC)) {
                        strC = null;
                    }
                    String strL2 = nc1.l(oc9Var.e);
                    if (strL2.length() <= 0) {
                        strL2 = null;
                    }
                    String strQ02 = i81.Q0(rt.J0(new String[]{strC, strL2}), " • ", null, null, null, 62);
                    ny3 ny3Var = (ny3) obj7;
                    boolean zI2 = b33Var4.i(oc9Var) | b33Var4.g(obj11) | b33Var4.i((b66) obj9) | b33Var4.i((List) obj8) | ((((i4 & 112) ^ 48) > 32 && b33Var4.e(iIntValue7)) || (i4 & 48) == 32);
                    Object objP3 = b33Var4.P();
                    if (zI2 || objP3 == obj5) {
                        objP3 = new cn6(oc9Var, (String) obj10, (b66) obj9, (List) obj8, iIntValue7, (byte) 1);
                        b33Var4.k0(objP3);
                    }
                    f13 f13Var = (f13) objP3;
                    boolean zI3 = b33Var4.i(oc9Var);
                    Object objP4 = b33Var4.P();
                    if (zI3 || objP4 == obj5) {
                        objP4 = new ow(oc9Var, (byte) 3);
                        b33Var4.k0(objP4);
                    }
                    a66.l(oc9Var, ny3Var, f13Var, (f13) objP4, null, zO02, false, false, false, null, false, strQ02, z2, false, null, b33Var4, 0, 0, 59344);
                    b33Var4.q(false);
                    break;
                }
                break;
            default:
                o94 o94Var5 = (o94) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                lf1 lf1Var5 = (lf1) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                wp7 wp7Var2 = (wp7) obj6;
                List list2 = (List) obj10;
                if ((iIntValue10 & 6) == 0) {
                    i5 = iIntValue10 | (((b33) lf1Var5).g(o94Var5) ? 4 : 2);
                } else {
                    i5 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i5 |= ((b33) lf1Var5).e(iIntValue9) ? 32 : 16;
                }
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(i5 & 1, (i5 & 147) != 146)) {
                    b33Var5.V();
                    break;
                } else {
                    v29 v29Var = (v29) list.get(iIntValue9);
                    b33Var5.b0(-2125798203);
                    qz8 qz8Var = v29Var.a;
                    oc9 oc9Var2 = (oc9) list2.get(iIntValue9);
                    boolean zO03 = tt3.o0(qz8Var.a, (String) obj7);
                    String str2 = qz8Var.b;
                    String strN2 = y76.N(qz8Var.c);
                    if (rp8.e0(strN2)) {
                        strN2 = null;
                    }
                    String strL3 = nc1.l(qz8Var.d);
                    if (strL3.length() <= 0) {
                        strL3 = null;
                    }
                    String strQ03 = i81.Q0(rt.J0(new String[]{strN2, strL3}), " • ", null, null, null, 62);
                    ll7 ll7Var = zO03 ? ll7.Y : ll7.X;
                    ce1 ce1VarY3 = rw.Y(762346213, new qq4(v29Var, (Map) obj8, (byte) 2), b33Var5);
                    ce1 ce1VarY4 = rw.Y(-2029764811, new r19(qz8Var, zO03, wp7Var2), b33Var5);
                    ce1 ce1VarY5 = rw.Y(142843358, new jg(oc9Var2, (byte) 2), b33Var5);
                    boolean zI4 = b33Var5.i(oc9Var2);
                    Object objP5 = b33Var5.P();
                    if (zI4 || objP5 == obj5) {
                        objP5 = new ow(oc9Var2, (byte) 6);
                        b33Var5.k0(objP5);
                    }
                    f13 f13Var2 = (f13) objP5;
                    boolean zH2 = b33Var5.h(zO03) | b33Var5.i(wp7Var2) | b33Var5.i(list2) | b33Var5.g((String) obj9) | ((((i5 & 112) ^ 48) > 32 && b33Var5.e(iIntValue9)) || (i5 & 48) == 32);
                    Object objP6 = b33Var5.P();
                    if (zH2 || objP6 == obj5) {
                        objP6 = new s19(zO03, wp7Var2, iIntValue9, (List) obj10, (String) obj9);
                        b33Var5.k0(objP6);
                    }
                    gf8.H(str2, strQ03, null, ll7Var, false, null, null, null, ce1VarY3, ce1VarY4, ce1VarY5, f13Var2, (f13) objP6, b33Var5, 905969664, 6, 244);
                    b33Var5.q(false);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ se3(List list, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.k0 = obj5;
    }
}
