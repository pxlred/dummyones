package defpackage;

import ai.onnxruntime.R;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fe3 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ wp7 Z;

    public /* synthetic */ fe3(wp7 wp7Var, List list) {
        this.X = (byte) 1;
        this.Y = list;
        this.Z = wp7Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        zh0 zh0Var = kf1.a;
        wp7 wp7Var = this.Z;
        dj9 dj9Var = dj9.a;
        List list = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(null, "mic");
                    String strI = un9.i(R.string.home_recognize, b33Var);
                    boolean zI = b33Var.i(wp7Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new i8(wp7Var, (byte) 5);
                        b33Var.k0(objP);
                    }
                    gf8.g(hl3VarF, strI, false, (f13) objP, b33Var, 384);
                    hl3 hl3VarF2 = wl1.f(tq1.k, "shuffle");
                    String strI2 = un9.i(R.string.home_shuffle, b33Var);
                    boolean zI2 = b33Var.i(wp7Var) | b33Var.i(list);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new by1(wp7Var, list, (byte) 21);
                        b33Var.k0(objP2);
                    }
                    gf8.g(hl3VarF2, strI2, false, (f13) objP2, b33Var, 384);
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
                    z46 z46VarI = rr5.i(10.0f, 2);
                    ys ysVar = new ys(2.0f, true, new qi0((byte) 6));
                    boolean zI3 = b33Var2.i(list) | b33Var2.i(wp7Var);
                    Object objP3 = b33Var2.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new t8((byte) 2, wp7Var, list);
                        b33Var2.k0(objP3);
                    }
                    e32.c(null, null, z46VarI, ysVar, null, null, false, null, (h13) objP3, b33Var2, 24960, 491);
                    break;
                }
            default:
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    il5 il5Var = il5.b;
                    ll5 ll5VarB = bi1.B(b33Var3, il5Var);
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
                    nl8.B(b33Var3, ne1Var, ka1VarA);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var3, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var3, ne1Var3, numValueOf);
                    nl8.y(b33Var3);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var3, ne1Var4, ll5VarB);
                    ll5 ll5VarH0 = rr5.h0(il5Var, 16.0f, 0.0f, 2);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM2 = b33Var3.m();
                    ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarH0);
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, ne1Var, b85VarC);
                    nl8.B(b33Var3, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                    nl8.B(b33Var3, ne1Var4, ll5VarB2);
                    am7.d(un9.i(R.string.settings_part_account, b33Var3), b33Var3, 0);
                    b33Var3.q(true);
                    wp7 wp7Var2 = this.Z;
                    dt1.a(wp7Var2, null, rw.Y(-1992813278, new ke3(wp7Var2, list), b33Var3), b33Var3, 392, 2);
                    b33Var3.q(true);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ fe3(byte b, wp7 wp7Var, List list) {
        this.X = b;
        this.Z = wp7Var;
        this.Y = list;
    }
}
