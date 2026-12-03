package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t50 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ t50(zq5 zq5Var, zq5 zq5Var2, byte b) {
        this.X = b;
        this.Y = zq5Var;
        this.Z = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        zq5 zq5Var = this.Z;
        zq5 zq5Var2 = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String strI = un9.i(R.string.account_auvalys_sign_out, b33Var);
                    Object objP = b33Var.P();
                    if (objP == zh0Var) {
                        objP = new p(zq5Var2, (byte) 18);
                        b33Var.k0(objP);
                    }
                    y32.b(strI, (f13) objP, true, false, false, null, b33Var, 432, 56);
                    String strI2 = un9.i(R.string.account_auvalys_delete, b33Var);
                    Object objP2 = b33Var.P();
                    if (objP2 == zh0Var) {
                        objP2 = new p(zq5Var, (byte) 19);
                        b33Var.k0(objP2);
                    }
                    y32.b(strI2, (f13) objP2, true, false, false, null, b33Var, 432, 56);
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    Object objP3 = b33Var2.P();
                    if (objP3 == zh0Var) {
                        objP3 = new q71(zq5Var2, zq5Var, (byte) 7);
                        b33Var2.k0(objP3);
                    }
                    uq4.b((f13) objP3, b33Var2, 6);
                    break;
                }
            case 2:
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, il5Var);
                    ff1.l.getClass();
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, t.O0, ka1VarA);
                    nl8.B(b33Var3, t.N0, sb6VarM);
                    nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var3);
                    nl8.B(b33Var3, t.M0, ll5VarB);
                    String str = (String) zq5Var2.getValue();
                    Object objP4 = b33Var3.P();
                    if (objP4 == zh0Var) {
                        objP4 = new mq4(zq5Var2, (byte) 16);
                        b33Var3.k0(objP4);
                    }
                    w02.R(48, b33Var3, (h13) objP4, str, un9.i(R.string.menus_field_title, b33Var3));
                    d6.j(b33Var3, l68.h(il5Var, 10.0f));
                    String str2 = (String) zq5Var.getValue();
                    Object objP5 = b33Var3.P();
                    if (objP5 == zh0Var) {
                        objP5 = new mq4(zq5Var, (byte) 17);
                        b33Var3.k0(objP5);
                    }
                    w02.R(48, b33Var3, (h13) objP5, str2, un9.i(R.string.menus_field_artists, b33Var3));
                    b33Var3.q(true);
                    break;
                }
            case 3:
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b33Var4.V();
                    break;
                } else {
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(null, "warning");
                    rb2 rb2Var = i89.a;
                    fi3.a(hl3VarF, null, l68.m(il5Var, 40.0f), ((k76) b33Var4.k(rb2Var)).f, b33Var4, 432, 0);
                    z69.b(wl1.k(12.0f, R.string.account_offline_title, b33Var4, b33Var4, il5Var), null, ((k76) b33Var4.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, am7.q(b33Var4), b33Var4, 0, 0, 131066);
                    String strK = wl1.k(4.0f, R.string.account_offline_text, b33Var4, b33Var4, il5Var);
                    rb2 rb2Var2 = i89.b;
                    z69.b(strK, null, ((k76) b33Var4.k(rb2Var)).f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var4.k(rb2Var2)).e, b33Var4, 0, 0, 130042);
                    d6.j(b33Var4, l68.h(il5Var, 16.0f));
                    ll5 ll5VarH = bi1.h(rr5.B(l68.h(l68.o(il5Var, 180.0f), 48.0f), hk7.b(24.0f)), ((k76) b33Var4.k(rb2Var)).h, oz.z);
                    Object objP6 = b33Var4.P();
                    if (objP6 == zh0Var) {
                        objP6 = new q71(zq5Var2, zq5Var, (byte) 20);
                        b33Var4.k0(objP6);
                    }
                    ll5 ll5VarZ = eh9.Z(ll5VarH, false, null, null, (f13) objP6, 15);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode2 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM2 = b33Var4.m();
                    ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarZ);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, t.O0, b85VarC);
                    nl8.B(b33Var4, t.N0, sb6VarM2);
                    nl8.B(b33Var4, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var4);
                    nl8.B(b33Var4, t.M0, ll5VarB2);
                    z69.b(un9.i(R.string.retry, b33Var4), null, ((k76) b33Var4.k(rb2Var)).j, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(rb2Var2)).k, b33Var4, 0, 0, 131066);
                    b33Var4.q(true);
                    break;
                }
            case 4:
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    b33Var5.V();
                    break;
                } else {
                    h78 h78Var = ((u68) zq5Var2.getValue()).c;
                    Object objP7 = b33Var5.P();
                    if (objP7 == zh0Var) {
                        objP7 = new f37(zq5Var, (byte) 28);
                        b33Var5.k0(objP7);
                    }
                    f13 f13Var = (f13) objP7;
                    Object objP8 = b33Var5.P();
                    if (objP8 == zh0Var) {
                        objP8 = new f37(zq5Var, (byte) 29);
                        b33Var5.k0(objP8);
                    }
                    y12.z(h78Var, f13Var, (f13) objP8, b33Var5, 432);
                    break;
                }
            default:
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    b33Var6.V();
                    break;
                } else {
                    h78 h78Var2 = ((u68) zq5Var2.getValue()).d;
                    Object objP9 = b33Var6.P();
                    if (objP9 == zh0Var) {
                        objP9 = new y68(zq5Var, (byte) 0);
                        b33Var6.k0(objP9);
                    }
                    f13 f13Var2 = (f13) objP9;
                    Object objP10 = b33Var6.P();
                    if (objP10 == zh0Var) {
                        objP10 = new y68(zq5Var, (byte) 1);
                        b33Var6.k0(objP10);
                    }
                    y12.z(h78Var2, f13Var2, (f13) objP10, b33Var6, 432);
                    break;
                }
        }
        return dj9Var;
    }
}
