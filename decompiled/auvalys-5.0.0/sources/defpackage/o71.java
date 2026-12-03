package defpackage;

import ai.onnxruntime.R;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o71 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ o71(zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = zq5Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        byte b2 = 15;
        byte b3 = 4;
        il5 il5Var = il5.b;
        zh0 zh0Var = kf1.a;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Y;
        switch (b) {
            case 0:
                fl7 fl7Var = (fl7) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                fl7Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(fl7Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    hc9 hc9Var = (hc9) zq5Var.getValue();
                    je1 je1Var = new je1(b3);
                    Object objP = b33Var.P();
                    if (objP == zh0Var) {
                        objP = new q8(zq5Var, (byte) 13);
                        b33Var.k0(objP);
                    }
                    h13 h13Var = (h13) objP;
                    Object objP2 = b33Var.P();
                    if (objP2 == zh0Var) {
                        objP2 = new gs0((byte) 23);
                        b33Var.k0(objP2);
                    }
                    o42.F(hc9Var, hc9.i0, je1Var, false, false, h13Var, (f13) objP2, true, rr5.j0(fl7Var.a(il5Var, 1.0f, true), 0.0f, 0.0f, 16.0f, 0.0f, 11), b33Var, 14380032, 0);
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    String str = (String) zq5Var.getValue();
                    Object objP3 = b33Var2.P();
                    if (objP3 == zh0Var) {
                        objP3 = new q8(zq5Var, (byte) 17);
                        b33Var2.k0(objP3);
                    }
                    s22.b(str, (h13) objP3, null, null, un9.i(R.string.sound_eq_preset_name, b33Var2), false, 0, null, false, null, b33Var2, 48, 4076);
                    break;
                }
            case 2:
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    ll5 ll5VarH0 = rr5.h0(wl1.h(il5Var, 11.8f, b33Var3, il5Var, 1.0f), 16.0f, 0.0f, 2);
                    el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.t0, b33Var3, 54);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, ll5VarH0);
                    ff1.l.getClass();
                    b33Var3.e0();
                    boolean z = b33Var3.T;
                    do3 do3Var = p74.W0;
                    if (z) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var3, ne1Var, el7VarA);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var3, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var3, ne1Var3, numValueOf);
                    nl8.y(b33Var3);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var3, ne1Var4, ll5VarB);
                    Object objP4 = b33Var3.P();
                    if (objP4 == zh0Var) {
                        objP4 = new dh2((byte) 6);
                        b33Var3.k0(objP4);
                    }
                    f13 f13Var = (f13) objP4;
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    eh9.K(f13Var, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), false, null, null, null, oz.g, b33Var3, 805306374, 508);
                    if (2.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    ll5 ll5VarB2 = rr5.B(l68.h(new e84(2.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 2.0f, true), 48.0f), hk7.a(50));
                    rb2 rb2Var = i89.a;
                    ll5 ll5VarH = bi1.h(ll5VarB2, ((k76) b33Var3.k(rb2Var)).h, oz.z);
                    Object objP5 = b33Var3.P();
                    if (objP5 == zh0Var) {
                        objP5 = new yh2(zq5Var, (byte) 1);
                        b33Var3.k0(objP5);
                    }
                    ll5 ll5VarZ = eh9.Z(ll5VarH, false, null, null, (f13) objP5, 15);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode2 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM2 = b33Var3.m();
                    ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarZ);
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, ne1Var, b85VarC);
                    nl8.B(b33Var3, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                    nl8.B(b33Var3, ne1Var4, ll5VarB3);
                    z69.b(un9.i(R.string.sound_eq_save_preset, b33Var3), null, ((k76) b33Var3.k(rb2Var)).j, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(i89.b)).k, b33Var3, 0, 0, 131066);
                    b33Var3.q(true);
                    b33Var3.q(true);
                    break;
                }
            case 3:
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    b33Var4.V();
                    break;
                } else {
                    z69.b(un9.i(((Boolean) zq5Var.getValue()).booleanValue() ? R.string.sound_eq_hide : R.string.sound_eq_show, b33Var4), null, ((k76) b33Var4.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var4.k(i89.b)).d, 0L, hk8.h(15), ax2.j0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var4, 0, 0, 131066);
                    break;
                }
            case 4:
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    b33Var5.V();
                    break;
                } else {
                    hl3 hl3Var = tq1.a;
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(hl3Var, "search");
                    String strI = un9.i(R.string.you_search, b33Var5);
                    Object objP6 = b33Var5.P();
                    if (objP6 == zh0Var) {
                        objP6 = new yh2(zq5Var, (byte) 7);
                        b33Var5.k0(objP6);
                    }
                    gf8.c(24576, 12, 0L, b33Var5, (f13) objP6, hl3VarF, strI, false);
                    break;
                }
            case 5:
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    b33Var6.V();
                    break;
                } else {
                    hl3 hl3Var2 = cd4.a;
                    hl3 hl3VarJ = cd4.j();
                    String strI2 = un9.i(R.string.playlists_new, b33Var6);
                    Object objP7 = b33Var6.P();
                    if (objP7 == zh0Var) {
                        objP7 = new ay3(zq5Var, (byte) 11);
                        b33Var6.k0(objP7);
                    }
                    gf8.g(hl3VarJ, strI2, true, (f13) objP7, b33Var6, 196992);
                    break;
                }
            case 6:
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                qe0Var.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((b33) lf1Var7).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var7 = (b33) lf1Var7;
                if (!b33Var7.S(1 & iIntValue7, (iIntValue7 & 19) != 18)) {
                    b33Var7.V();
                    break;
                } else {
                    Bitmap bitmap = (Bitmap) zq5Var.getValue();
                    if (bitmap == null) {
                        b33Var7.b0(61433293);
                        dz6.a(null, ((k76) b33Var7.k(i89.a)).h, 0.0f, 0, 0.0f, b33Var7, 0, 61);
                        b33Var7.q(false);
                        break;
                    } else {
                        b33Var7.b0(61184022);
                        float fD = qe0Var.d();
                        float fC = qe0Var.c();
                        float width = bitmap.getWidth() / bitmap.getHeight();
                        Float fValueOf = Float.valueOf(0.0f);
                        g76 g76Var = (fD <= 0.0f || fC <= 0.0f || width <= 0.0f) ? new g76(fValueOf, fValueOf) : fD / fC > width ? new g76(Float.valueOf(width * fC), Float.valueOf(fC)) : new g76(Float.valueOf(fD), Float.valueOf(fD / width));
                        o32.d(new ti(bitmap), rr5.B(l68.n(il5Var, ((Number) g76Var.X).floatValue() + 0.0f, ((Number) g76Var.Y).floatValue() + 0.0f), hk7.b(14.0f)), null, b33Var7, 48, 248);
                        b33Var7.q(false);
                        break;
                    }
                }
                break;
            case 7:
                lf1 lf1Var8 = (lf1) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var8 = (b33) lf1Var8;
                if (!b33Var8.S(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    b33Var8.V();
                    break;
                } else {
                    String str2 = (String) zq5Var.getValue();
                    Object objP8 = b33Var8.P();
                    if (objP8 == zh0Var) {
                        objP8 = new mq4(zq5Var, b2);
                        b33Var8.k0(objP8);
                    }
                    ll5 ll5VarI = l68.i(l68.f(il5Var, 1.0f), 220.0f, 420.0f);
                    long jH = hk8.h(13);
                    rb2 rb2Var2 = i89.a;
                    f72.i(str2, (h13) objP8, ll5VarI, false, new b89(((k76) b33Var8.k(rb2Var2)).e, jH, null, aw2.Z, 0L, null, 0, 0L, null, 16777180), null, null, null, null, null, false, 0, 0, hk7.b(10.0f), js5.v(0L, 0L, 0L, 0L, ((k76) b33Var8.k(rb2Var2)).h, ((k76) b33Var8.k(rb2Var2)).h, ((k76) b33Var8.k(rb2Var2)).d, 0L, 0L, b33Var8, 2147477247), b33Var8, 432, 0, 2097112);
                    break;
                }
            case 8:
                lf1 lf1Var9 = (lf1) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var9 = (b33) lf1Var9;
                if (!b33Var9.S(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    b33Var9.V();
                    break;
                } else {
                    qv3.h(d6.Z(il5Var), rw.Y(-1202867264, new oh(zq5Var, (byte) 3), b33Var9), b33Var9, 54, 0);
                    break;
                }
            case 9:
                String str3 = (String) obj;
                str3.getClass();
                zq5Var.setValue(new p27(System.nanoTime(), str3, (String) obj2, (f13) obj3));
                break;
            default:
                lf1 lf1Var10 = (lf1) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var10 = (b33) lf1Var10;
                if (!b33Var10.S(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    b33Var10.V();
                    break;
                } else {
                    hl3 hl3Var3 = tq1.a;
                    e86 e86Var2 = di3.a;
                    hl3 hl3VarF2 = wl1.f(hl3Var3, "search");
                    String strI3 = un9.i(R.string.library_search, b33Var10);
                    long j = ((k76) b33Var10.k(i89.a)).e;
                    Object objP9 = b33Var10.P();
                    if (objP9 == zh0Var) {
                        objP9 = new y68(zq5Var, (byte) 5);
                        b33Var10.k0(objP9);
                    }
                    gf8.c(24576, 4, j, b33Var10, (f13) objP9, hl3VarF2, strI3, false);
                    break;
                }
        }
        return dj9Var;
    }
}
