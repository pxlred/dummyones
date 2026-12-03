package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qe4 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ aj0 Y;
    public final /* synthetic */ pj8 Z;

    public /* synthetic */ qe4(aj0 aj0Var, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = aj0Var;
        this.Z = pj8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        pj8 pj8Var = this.Z;
        aj0 aj0Var = this.Y;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ym6 ym6Var = (ym6) pj8Var.getValue();
                    oe1 oe1Var = new oe1((byte) 25);
                    boolean zI = b33Var.i(aj0Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new fw(aj0Var, (byte) 24);
                        b33Var.k0(objP);
                    }
                    oz.i(ym6.Z, ym6Var, oe1Var, (h13) objP, b33Var, 0);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    zb8 zb8Var = (zb8) pj8Var.getValue();
                    rf4 rf4Var = new rf4((byte) 1);
                    boolean zI2 = b33Var2.i(aj0Var);
                    Object objP2 = b33Var2.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new sf4(aj0Var, objArr == true ? 1 : 0);
                        b33Var2.k0(objP2);
                    }
                    oz.i(zb8.j0, zb8Var, rf4Var, (h13) objP2, b33Var2, 0);
                    break;
                } else {
                    b33Var2.V();
                    break;
                }
            default:
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    l89.a.a(un9.i(R.string.look_shade, b33Var3), b33Var3, 48);
                    il5 il5Var = il5.b;
                    ll5 ll5VarH = wl1.h(il5Var, 12.0f, b33Var3, il5Var, 1.0f);
                    el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.s0, b33Var3, 6);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, ll5VarH);
                    ff1.l.getClass();
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(p74.W0);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, t.O0, el7VarA);
                    nl8.B(b33Var3, t.N0, sb6VarM);
                    nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var3);
                    nl8.B(b33Var3, t.M0, ll5VarB);
                    b33Var3.b0(990497947);
                    for (g76 g76Var : r55.Z(new g76(zz7.X, Integer.valueOf(R.string.look_shade_off)), new g76(zz7.Y, Integer.valueOf(R.string.look_shade_soft)), new g76(zz7.Z, Integer.valueOf(R.string.look_shade_strong)))) {
                        zz7 zz7Var = (zz7) g76Var.X;
                        String strI = un9.i(((Number) g76Var.Y).intValue(), b33Var3);
                        boolean z = ((zz7) pj8Var.getValue()) == zz7Var;
                        e84 e84Var = new e84(1.0f, true);
                        boolean zI3 = b33Var3.i(aj0Var) | b33Var3.e(zz7Var.ordinal());
                        Object objP3 = b33Var3.P();
                        if (zI3 || objP3 == zh0Var) {
                            objP3 = new w78(aj0Var, zz7Var, (byte) 18);
                            b33Var3.k0(objP3);
                        }
                        tt3.P(zz7Var, strI, z, e84Var, (f13) objP3, b33Var3, 0);
                    }
                    b33Var3.q(false);
                    b33Var3.q(true);
                    break;
                } else {
                    b33Var3.V();
                    break;
                }
        }
        return dj9Var;
    }
}
