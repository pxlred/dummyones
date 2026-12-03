package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k8 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;

    public /* synthetic */ k8(wp7 wp7Var, byte b) {
        this.X = b;
        this.Y = wp7Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        byte b2 = 2;
        byte b3 = 6;
        zh0 zh0Var = kf1.a;
        wp7 wp7Var = this.Y;
        dj9 dj9Var = dj9.a;
        byte b4 = 16;
        byte b5 = 1;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    String strI = un9.i(R.string.account_new_episodes, b33Var);
                    String strI2 = un9.i(R.string.account_auto_playlist, b33Var);
                    boolean zI = b33Var.i(wp7Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new i8(wp7Var, b5);
                        b33Var.k0(objP);
                    }
                    am7.i(strI, strI2, null, false, (f13) objP, null, null, null, 0, 0, 0L, false, null, b33Var, 0, 0, 65516);
                    String strI3 = un9.i(R.string.account_episodes_later, b33Var);
                    String strI4 = un9.i(R.string.account_auto_playlist, b33Var);
                    boolean zI2 = b33Var.i(wp7Var);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new i8(wp7Var, b2);
                        b33Var.k0(objP2);
                    }
                    am7.i(strI3, strI4, null, false, (f13) objP2, null, null, null, 0, 0, 0L, false, null, b33Var, 0, 0, 65516);
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    kn8.f(wp7Var, null, b33Var2, 8);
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
                    String strI5 = un9.i(R.string.library_new_episodes, b33Var3);
                    String strX0 = rp8.x0(un9.j(R.string.library_auto_n_episodes, new Object[]{0}, b33Var3), " •");
                    boolean zI3 = b33Var3.i(wp7Var);
                    Object objP3 = b33Var3.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new i8(wp7Var, b3);
                        b33Var3.k0(objP3);
                    }
                    oz.x(strI5, strX0, null, 10.0f, (f13) objP3, null, b33Var3, 3456, 32);
                    break;
                }
            case 3:
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    b33Var4.V();
                    break;
                } else {
                    hl3 hl3Var = y4a.a;
                    hl3 hl3VarA = di3.a("mic", new rx9((byte) 4));
                    String strI6 = un9.i(R.string.search_recognize, b33Var4);
                    boolean zI4 = b33Var4.i(wp7Var);
                    Object objP4 = b33Var4.P();
                    if (zI4 || objP4 == zh0Var) {
                        objP4 = new i8(wp7Var, b4);
                        b33Var4.k0(objP4);
                    }
                    gf8.g(hl3VarA, strI6, false, (f13) objP4, b33Var4, 384);
                    break;
                }
            case 4:
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    b33Var5.V();
                    break;
                } else {
                    boolean zI5 = b33Var5.i(wp7Var);
                    Object objP5 = b33Var5.P();
                    if (zI5 || objP5 == zh0Var) {
                        objP5 = new i8(wp7Var, (byte) 19);
                        b33Var5.k0(objP5);
                    }
                    hl8.d((f13) objP5, b33Var5, 0);
                    break;
                }
            case 5:
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    b33Var6.V();
                    break;
                } else {
                    kn8.f(wp7Var, null, b33Var6, 8);
                    break;
                }
            case 6:
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var7 = (b33) lf1Var7;
                if (!b33Var7.S(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    b33Var7.V();
                    break;
                } else {
                    tt3.f(16, rw.Y(-958682555, new o19(wp7Var, (byte) 5), b33Var7), b33Var7, 54);
                    break;
                }
            case 7:
                lf1 lf1Var8 = (lf1) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var8 = (b33) lf1Var8;
                if (!b33Var8.S(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    b33Var8.V();
                    break;
                } else {
                    il5 il5Var = il5.b;
                    ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 24.0f, 0.0f, 0.0f, 13);
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var8, 0);
                    int iHashCode = Long.hashCode(b33Var8.U);
                    sb6 sb6VarM = b33Var8.m();
                    ll5 ll5VarB = bi1.B(b33Var8, ll5VarJ0);
                    ff1.l.getClass();
                    b33Var8.e0();
                    boolean z = b33Var8.T;
                    do3 do3Var = p74.W0;
                    if (z) {
                        b33Var8.l(do3Var);
                    } else {
                        b33Var8.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var8, ne1Var, ka1VarA);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var8, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var8, ne1Var3, numValueOf);
                    nl8.y(b33Var8);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var8, ne1Var4, ll5VarB);
                    n62.m(un9.i(R.string.parity_hub_account, b33Var8), rr5.j0(il5Var, 20.0f, 0.0f, 0.0f, 0.0f, 14), b33Var8, 48);
                    ll5 ll5VarH0 = rr5.h0(il5Var, 4.0f, 0.0f, 2);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var8.U);
                    sb6 sb6VarM2 = b33Var8.m();
                    ll5 ll5VarB2 = bi1.B(b33Var8, ll5VarH0);
                    b33Var8.e0();
                    if (b33Var8.T) {
                        b33Var8.l(do3Var);
                    } else {
                        b33Var8.n0();
                    }
                    nl8.B(b33Var8, ne1Var, b85VarC);
                    nl8.B(b33Var8, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var8, ne1Var3, b33Var8);
                    nl8.B(b33Var8, ne1Var4, ll5VarB2);
                    dt1.a(this.Y, null, null, b33Var8, 8, 6);
                    b33Var8.q(true);
                    b33Var8.q(true);
                    break;
                }
            default:
                lf1 lf1Var9 = (lf1) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var9 = (b33) lf1Var9;
                if (!b33Var9.S(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    b33Var9.V();
                    break;
                } else {
                    tt3.f(24, rw.Y(665537283, new o19(wp7Var, b3), b33Var9), b33Var9, 54);
                    break;
                }
        }
        return dj9Var;
    }
}
