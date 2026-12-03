package defpackage;

import ai.onnxruntime.R;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c9 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ wp7 Z;

    public /* synthetic */ c9(byte b, wp7 wp7Var, List list) {
        this.X = b;
        this.Y = list;
        this.Z = wp7Var;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b = this.X;
        byte b2 = 7;
        Object obj5 = kf1.a;
        dj9 dj9Var = dj9.a;
        List list = this.Y;
        wp7 wp7Var = this.Z;
        switch (b) {
            case 0:
                s84 s84Var = (s84) obj;
                int iIntValue = ((Number) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((b33) lf1Var).g(s84Var) ? 4 : 2);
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
                    b33Var.b0(1200328495);
                    boolean zI = b33Var.i(wp7Var) | b33Var.i(sp5Var);
                    Object objP = b33Var.P();
                    if (zI || objP == obj5) {
                        objP = new x8(wp7Var, sp5Var, (byte) 0);
                        b33Var.k0(objP);
                    }
                    f13 f13Var = (f13) objP;
                    boolean zI2 = b33Var.i(sp5Var);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == obj5) {
                        objP2 = new y8(sp5Var, (byte) 0);
                        b33Var.k0(objP2);
                    }
                    a66.e(sp5Var, f13Var, (f13) objP2, false, null, b33Var, 0, 24);
                    b33Var.q(false);
                    break;
                }
            case 1:
                o94 o94Var = (o94) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((b33) lf1Var2).g(o94Var) ? 4 : 2);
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
                    vo1 vo1Var = (vo1) list.get(iIntValue3);
                    b33Var2.b0(-1136645149);
                    boolean zI3 = b33Var2.i(wp7Var) | b33Var2.i(vo1Var);
                    Object objP3 = b33Var2.P();
                    if (zI3 || objP3 == obj5) {
                        objP3 = new w8(wp7Var, vo1Var, (byte) 2);
                        b33Var2.k0(objP3);
                    }
                    sd0.g(vo1Var, (f13) objP3, b33Var2, 8);
                    b33Var2.q(false);
                    break;
                }
            case 2:
                o94 o94Var2 = (o94) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                lf1 lf1Var3 = (lf1) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = iIntValue6 | (((b33) lf1Var3).g(o94Var2) ? 4 : 2);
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
                    m38 m38Var = (m38) list.get(iIntValue5);
                    b33Var3.b0(656615901);
                    ah.b(wp7Var, m38Var, b33Var3, 8);
                    b33Var3.q(false);
                    break;
                }
            case 3:
                o94 o94Var3 = (o94) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                lf1 lf1Var4 = (lf1) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                if ((iIntValue8 & 6) == 0) {
                    i4 = iIntValue8 | (((b33) lf1Var4).g(o94Var3) ? 4 : 2);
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
                    bu buVar = (bu) list.get(iIntValue7);
                    b33Var4.b0(-909216661);
                    String str = buVar.b;
                    String str2 = buVar.c;
                    boolean zI4 = b33Var4.i(wp7Var) | b33Var4.i(buVar);
                    Object objP4 = b33Var4.P();
                    if (zI4 || objP4 == obj5) {
                        objP4 = new w8(wp7Var, buVar, (byte) 7);
                        b33Var4.k0(objP4);
                    }
                    oz.x(str, null, str2, 8.0f, (f13) objP4, null, b33Var4, 3120, 32);
                    b33Var4.q(false);
                    break;
                }
            case 4:
                o94 o94Var4 = (o94) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                lf1 lf1Var5 = (lf1) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                if ((iIntValue10 & 6) == 0) {
                    i5 = iIntValue10 | (((b33) lf1Var5).g(o94Var4) ? 4 : 2);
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
                    od odVar = (od) list.get(iIntValue9);
                    b33Var5.b0(1588330686);
                    String str3 = odVar.b;
                    int i7 = odVar.d;
                    String strH = un9.h(R.plurals.library_n_songs, i7, new Object[]{Integer.valueOf(i7)}, b33Var5);
                    ce1 ce1VarY = rw.Y(-1612866442, new dy1(odVar, b2), b33Var5);
                    ll5 ll5VarO = l68.o(il5.b, 148.0f);
                    boolean zI5 = b33Var5.i(wp7Var) | b33Var5.g(odVar);
                    Object objP5 = b33Var5.P();
                    if (zI5 || objP5 == obj5) {
                        objP5 = new w8(wp7Var, odVar, (byte) 9);
                        b33Var5.k0(objP5);
                    }
                    o42.o(str3, strH, ce1VarY, ll5VarO, null, null, (f13) objP5, null, b33Var5, 3456, 368);
                    b33Var5.q(false);
                    break;
                }
            default:
                o94 o94Var5 = (o94) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                lf1 lf1Var6 = (lf1) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                if ((iIntValue12 & 6) == 0) {
                    i6 = iIntValue12 | (((b33) lf1Var6).g(o94Var5) ? 4 : 2);
                } else {
                    i6 = iIntValue12;
                }
                if ((iIntValue12 & 48) == 0) {
                    i6 |= ((b33) lf1Var6).e(iIntValue11) ? 32 : 16;
                }
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(i6 & 1, (i6 & 147) != 146)) {
                    b33Var6.V();
                    break;
                } else {
                    kh8 kh8Var = (kh8) list.get(iIntValue11);
                    b33Var6.b0(1249001156);
                    boolean zI6 = b33Var6.i(wp7Var) | b33Var6.i(kh8Var);
                    Object objP6 = b33Var6.P();
                    if (zI6 || objP6 == obj5) {
                        objP6 = new w8(wp7Var, kh8Var, (byte) 18);
                        b33Var6.k0(objP6);
                    }
                    r55.o(kh8Var, (f13) objP6, b33Var6, 0);
                    b33Var6.q(false);
                    break;
                }
        }
        return dj9Var;
    }
}
