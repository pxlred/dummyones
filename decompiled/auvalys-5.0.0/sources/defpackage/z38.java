package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class z38 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ z38(zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3) {
        this.X = (byte) 3;
        this.h0 = zq5Var;
        this.Y = zq5Var2;
        this.Z = zq5Var3;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        do3 do3Var = p74.W0;
        byte b2 = 3;
        zh0 zh0Var = kf1.a;
        il5 il5Var = il5.b;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        switch (b) {
            case 0:
                List list = (List) obj6;
                k76 k76Var = (k76) obj5;
                zq5 zq5Var = (zq5) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ll5 ll5VarJ = l68.j(il5Var, 0.0f, 400.0f, 1);
                    ys ysVar = new ys(8.0f, true, new qi0((byte) 6));
                    boolean zI = b33Var.i(list) | b33Var.g(k76Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new zu7(list, k76Var, zq5Var, b2);
                        b33Var.k0(objP);
                    }
                    e32.b(ll5VarJ, null, null, false, ysVar, null, null, false, null, (h13) objP, b33Var, 24582, 494);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
            case 1:
                qh8 qh8Var = (qh8) obj6;
                wp7 wp7Var = (wp7) obj5;
                String str = (String) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    s55.k(qh8Var, wp7Var, str, b33Var2, 64);
                    break;
                } else {
                    b33Var2.V();
                    break;
                }
            case 2:
                pj8 pj8Var = (pj8) obj6;
                h13 h13Var = (h13) obj5;
                zq5 zq5Var2 = (zq5) obj4;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    String str2 = (String) zq5Var2.getValue();
                    Object objP2 = b33Var3.P();
                    if (objP2 == zh0Var) {
                        objP2 = new xq7(zq5Var2, (byte) 21);
                        b33Var3.k0(objP2);
                    }
                    s22.b(str2, (h13) objP2, null, null, un9.i(R.string.you_search, b33Var3), false, 0, null, false, null, b33Var3, 48, 4076);
                    ll5 ll5VarJ2 = l68.j(il5Var, 0.0f, 360.0f, 1);
                    boolean zG = b33Var3.g(pj8Var) | b33Var3.g(h13Var);
                    Object objP3 = b33Var3.P();
                    if (zG || objP3 == zh0Var) {
                        objP3 = new y97(pj8Var, h13Var, (byte) 29);
                        b33Var3.k0(objP3);
                    }
                    e32.b(ll5VarJ2, null, null, false, null, null, null, false, null, (h13) objP3, b33Var3, 6, 510);
                    break;
                } else {
                    b33Var3.V();
                    break;
                }
            case 3:
                zq5 zq5Var3 = (zq5) obj4;
                zq5 zq5Var4 = (zq5) obj6;
                zq5 zq5Var5 = (zq5) obj5;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    ka1 ka1VarA = ia1.a(new ys(10.0f, true, new qi0((byte) 6)), t.v0, b33Var4, 6);
                    int iHashCode = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM = b33Var4.m();
                    ll5 ll5VarB = bi1.B(b33Var4, il5Var);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, t.O0, ka1VarA);
                    nl8.B(b33Var4, t.N0, sb6VarM);
                    nl8.B(b33Var4, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var4);
                    nl8.B(b33Var4, t.M0, ll5VarB);
                    String strI = un9.i(R.string.you_transfer_from, b33Var4);
                    xb8 xb8Var = (xb8) zq5Var3.getValue();
                    Object objP4 = b33Var4.P();
                    if (objP4 == zh0Var) {
                        objP4 = new y68(zq5Var4, (byte) 18);
                        b33Var4.k0(objP4);
                    }
                    hl8.b(strI, xb8Var, (f13) objP4, b33Var4, 384);
                    String strI2 = un9.i(R.string.you_transfer_to, b33Var4);
                    xb8 xb8Var2 = (xb8) zq5Var5.getValue();
                    Object objP5 = b33Var4.P();
                    if (objP5 == zh0Var) {
                        objP5 = new y68(zq5Var4, (byte) 19);
                        b33Var4.k0(objP5);
                    }
                    hl8.b(strI2, xb8Var2, (f13) objP5, b33Var4, 384);
                    b33Var4.q(true);
                    break;
                } else {
                    b33Var4.V();
                    break;
                }
            case 4:
                Context context = (Context) obj6;
                zq5 zq5Var6 = (zq5) obj4;
                zq5 zq5Var7 = (zq5) obj5;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(1 & iIntValue5, (iIntValue5 & 17) != 16)) {
                    String str3 = (String) zq5Var6.getValue();
                    Object objP6 = b33Var5.P();
                    if (objP6 == zh0Var) {
                        objP6 = new vb(zq5Var6, zq5Var7, (byte) 8);
                        b33Var5.k0(objP6);
                    }
                    s22.b(str3, (h13) objP6, null, null, un9.i(R.string.sync_paste_hint, b33Var5), false, 0, new k54(0, 0, 7, 119), false, null, b33Var5, 12582960, 3948);
                    boolean zI2 = b33Var5.i(context);
                    Object objP7 = b33Var5.P();
                    if (zI2 || objP7 == zh0Var) {
                        objP7 = new um3(context, zq5Var6, zq5Var7, (byte) 2);
                        b33Var5.k0(objP7);
                    }
                    eh9.K((f13) objP7, null, false, null, null, null, k75.q, b33Var5, 805306368, 510);
                    Integer num = (Integer) zq5Var7.getValue();
                    if (num == null) {
                        b33Var5.b0(-1536715923);
                    } else {
                        b33Var5.b0(-1536715922);
                        z69.b(un9.i(num.intValue(), b33Var5), null, -6606441385295872L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var5.k(i89.b)).e, b33Var5, 384, 0, 131066);
                    }
                    b33Var5.q(false);
                    break;
                } else {
                    b33Var5.V();
                    break;
                }
            case 5:
                String str4 = (String) obj5;
                List list2 = (List) obj6;
                List list3 = (List) obj4;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var6 = (b33) lf1Var6;
                if (b33Var6.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    rb2 rb2Var = i89.b;
                    b89 b89Var = ((dh9) b33Var6.k(rb2Var)).b;
                    rb2 rb2Var2 = i89.a;
                    z69.b(str4, null, ((k76) b33Var6.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var6, 0, 0, 131066);
                    String strQ0 = i81.Q0(i81.b1(list2, list3), " ", null, null, null, 62);
                    d6.j(b33Var6, l68.h(il5Var, 8.0f));
                    z69.b(strQ0, null, ((k76) b33Var6.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var6.k(rb2Var)).d, b33Var6, 0, 0, 131066);
                    break;
                } else {
                    b33Var6.V();
                    break;
                }
            case 6:
                List list4 = (List) obj6;
                List<g76> list5 = (List) obj5;
                Map map = (Map) obj4;
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                qe0Var.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((b33) lf1Var7).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var7 = (b33) lf1Var7;
                if (b33Var7.S(1 & iIntValue7, (iIntValue7 & 19) != 18)) {
                    kn1 kn1VarJ = sp8.j(qe0Var.d(), qe0Var.c(), list4.size());
                    float f = kn1VarJ.c;
                    for (g76 g76Var : list5) {
                        b33Var7.b0(-1552313934);
                        int iIntValue8 = ((Number) g76Var.X).intValue();
                        String str5 = (String) g76Var.Y;
                        dy5 dy5Var = (dy5) i81.M0(iIntValue8, kn1VarJ.d);
                        if (dy5Var != null) {
                            long j = dy5Var.a;
                            h19 h19Var = (h19) list4.get(iIntValue8);
                            String str6 = h19Var.b;
                            p81 p81Var = (p81) map.get(h19Var.a);
                            List list6 = list4;
                            kn1 kn1Var = kn1VarJ;
                            sp8.b(str6, p81Var != null ? p81Var.a : a19.a(iIntValue8), (2.0f * f) + 0.0f, sg0.b0(il5Var, (Float.intBitsToFloat((int) (j >> 32)) - f) + 0.0f, (Float.intBitsToFloat((int) (j & 4294967295L)) - f) + 0.0f), null, str5, b33Var7, 0, 16);
                            b33Var7.q(false);
                            list4 = list6;
                            kn1VarJ = kn1Var;
                        } else {
                            b33Var7.q(false);
                        }
                    }
                    break;
                } else {
                    b33Var7.V();
                    break;
                }
            case 7:
                kv2 kv2Var = (kv2) obj6;
                zq5 zq5Var8 = (zq5) obj4;
                zq5 zq5Var9 = (zq5) obj5;
                lf1 lf1Var8 = (lf1) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var8 = (b33) lf1Var8;
                if (b33Var8.S(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    String str7 = (String) zq5Var8.getValue();
                    ll5 ll5VarO = bi1.o(il5Var, kv2Var);
                    String strI3 = un9.i(R.string.social_name_hint, b33Var8);
                    k54 k54Var = new k54(2, 0, 7, 118);
                    boolean z = ((Integer) zq5Var9.getValue()) != null;
                    Object objP8 = b33Var8.P();
                    if (objP8 == zh0Var) {
                        objP8 = new vb(zq5Var8, zq5Var9, (byte) 10);
                        b33Var8.k0(objP8);
                    }
                    c0a.a(str7, (h13) objP8, ll5VarO, strI3, null, z, false, k54Var, null, b33Var8, 12582960, 336);
                    Integer num2 = (Integer) zq5Var9.getValue();
                    if (num2 == null) {
                        b33Var8.b0(-302176458);
                        b33Var8.q(false);
                        break;
                    } else {
                        b33Var8.b0(-302176457);
                        z69.b(wl1.k(8.0f, num2.intValue(), b33Var8, b33Var8, il5Var), l68.f(il5Var, 1.0f), ((k76) b33Var8.k(i89.a)).m, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var8.k(i89.b)).e, b33Var8, 48, 0, 130040);
                        b33Var8.q(false);
                        break;
                    }
                } else {
                    b33Var8.V();
                    break;
                }
            case 8:
                ln9 ln9Var = (ln9) obj6;
                kv2 kv2Var2 = (kv2) obj5;
                f13 f13Var = (f13) obj4;
                lf1 lf1Var9 = (lf1) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var9 = (b33) lf1Var9;
                if (b33Var9.S(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    c0a.d(ln9Var, null, bi1.o(il5Var, kv2Var2), true, f13Var, b33Var9, 3072, 2);
                    break;
                } else {
                    b33Var9.V();
                    break;
                }
            case 9:
                ln9 ln9Var2 = (ln9) obj6;
                im1 im1Var = (im1) obj5;
                f13 f13Var2 = (f13) obj4;
                lf1 lf1Var10 = (lf1) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var10 = (b33) lf1Var10;
                if (b33Var10.S(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    String strI4 = un9.i(R.string.account_auvalys_continue, b33Var10);
                    boolean zC = ln9Var2.c();
                    boolean zB = ln9Var2.b();
                    boolean zI3 = b33Var10.i(im1Var) | b33Var10.g(ln9Var2) | b33Var10.g(f13Var2);
                    Object objP9 = b33Var10.P();
                    if (zI3 || objP9 == zh0Var) {
                        objP9 = new mn9(im1Var, ln9Var2, f13Var2);
                        b33Var10.k0(objP9);
                    }
                    oz.A(strI4, zC, zB, null, (f13) objP9, b33Var10, 0, 8);
                    String strK = wl1.k(8.0f, R.string.start_welcome_skip, b33Var10, b33Var10, il5Var);
                    boolean zG2 = b33Var10.g(ln9Var2) | b33Var10.g(f13Var2);
                    Object objP10 = b33Var10.P();
                    if (zG2 || objP10 == zh0Var) {
                        objP10 = new nn9(ln9Var2, f13Var2, (byte) 1);
                        b33Var10.k0(objP10);
                    }
                    oz.B(strK, (f13) objP10, b33Var10, 0);
                    break;
                } else {
                    b33Var10.V();
                    break;
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                k76 k76Var2 = (k76) obj5;
                ln9 ln9Var3 = (ln9) obj6;
                pj8 pj8Var2 = (pj8) obj4;
                lf1 lf1Var11 = (lf1) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var11 = (b33) lf1Var11;
                if (b33Var11.S(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    d6.j(b33Var11, l68.h(il5Var, 12.0f));
                    q7 q7Var = (q7) pj8Var2.getValue();
                    if (q7Var == null) {
                        b33Var11.b0(-1044497119);
                        b33Var11.q(false);
                    } else {
                        String str8 = q7Var.c;
                        b33Var11.b0(-1044497118);
                        el7 el7VarA = cl7.a(rw.c, t.t0, b33Var11, 48);
                        int iHashCode2 = Long.hashCode(b33Var11.U);
                        sb6 sb6VarM2 = b33Var11.m();
                        ll5 ll5VarB2 = bi1.B(b33Var11, il5Var);
                        ff1.l.getClass();
                        b33Var11.e0();
                        if (b33Var11.T) {
                            b33Var11.l(do3Var);
                        } else {
                            b33Var11.n0();
                        }
                        nl8.B(b33Var11, t.O0, el7VarA);
                        nl8.B(b33Var11, t.N0, sb6VarM2);
                        nl8.B(b33Var11, t.P0, Integer.valueOf(iHashCode2));
                        nl8.y(b33Var11);
                        nl8.B(b33Var11, t.M0, ll5VarB2);
                        String str9 = q7Var.d;
                        String str10 = q7Var.b;
                        String strJ = null;
                        if (rp8.e0(str10)) {
                            str10 = null;
                        }
                        if (str10 == null) {
                            str10 = str8;
                        }
                        dt1.f(str9, str10, l6a.o, b33Var11, 384);
                        d6.j(b33Var11, l68.o(il5Var, 12.0f));
                        if (str8 == null) {
                            b33Var11.b0(-850467829);
                        } else {
                            b33Var11.b0(-850467828);
                            strJ = un9.j(R.string.account_auvalys_signed_in_as, new Object[]{str8}, b33Var11);
                        }
                        b33Var11.q(false);
                        if (strJ == null) {
                            strJ = um2.h(b33Var11, 111115079, R.string.account_auvalys_signed_in, b33Var11, false);
                        } else {
                            b33Var11.b0(111112661);
                            b33Var11.q(false);
                        }
                        z69.b(strJ, null, k76Var2.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var11.k(i89.b)).e, b33Var11, 0, 24960, 110586);
                        wl1.v(b33Var11, true, il5Var, 28.0f, b33Var11);
                        b33Var11.q(false);
                    }
                    z69.b(un9.i(R.string.account_username_pick, b33Var11), null, k76Var2.e, hk8.h(28), ax2.l0, 0L, null, hk8.h(34), 0, false, 0, 0, null, b33Var11, 1597440, 48, 260010);
                    z69.b(wl1.k(8.0f, R.string.account_username_line, b33Var11, b33Var11, il5Var), null, k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var11.k(i89.b)).d, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var11, 0, 0, 131066);
                    d6.j(b33Var11, l68.h(il5Var, 24.0f));
                    c0a.d(ln9Var3, null, null, false, null, b33Var11, 0, 30);
                    d6.j(b33Var11, l68.h(il5Var, 16.0f));
                    break;
                } else {
                    b33Var11.V();
                    break;
                }
            default:
                List<g76> list7 = (List) obj6;
                h13 h13Var2 = (h13) obj4;
                lf1 lf1Var12 = (lf1) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((ut2) obj).getClass();
                b33 b33Var12 = (b33) lf1Var12;
                if (b33Var12.S(1 & iIntValue13, (iIntValue13 & 17) != 16)) {
                    for (g76 g76Var2 : list7) {
                        Object obj7 = g76Var2.X;
                        String strI5 = un9.i(((Number) g76Var2.Y).intValue(), b33Var12);
                        boolean zO0 = tt3.o0(obj7, obj5);
                        boolean zG3 = b33Var12.g(h13Var2) | b33Var12.i(obj7);
                        Object objP11 = b33Var12.P();
                        if (zG3 || objP11 == zh0Var) {
                            objP11 = new p22((byte) 3, h13Var2, obj7);
                            b33Var12.k0(objP11);
                        }
                        nc1.b(strI5, zO0, (f13) objP11, b33Var12, 0);
                    }
                    break;
                } else {
                    b33Var12.V();
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ z38(Object obj, zq5 zq5Var, zq5 zq5Var2, byte b) {
        this.X = b;
        this.Y = obj;
        this.h0 = zq5Var;
        this.Z = zq5Var2;
    }

    public /* synthetic */ z38(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }

    public /* synthetic */ z38(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
        this.h0 = obj3;
    }
}
