package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class oh implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ oh(zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        il5 il5Var = il5.b;
        byte b2 = 6;
        zh0 zh0Var = kf1.a;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    Object objP = b33Var.P();
                    if (objP == zh0Var) {
                        objP = new a6((byte) 28);
                        b33Var.k0(objP);
                    }
                    bi1.b(nw7.b(il5Var, false, (h13) objP), (v13) zq5Var.getValue(), b33Var, 0);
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
                    String str = (String) zq5Var.getValue();
                    Object objP2 = b33Var2.P();
                    if (objP2 == zh0Var) {
                        objP2 = new q8(zq5Var, (byte) 19);
                        b33Var2.k0(objP2);
                    }
                    mj7.N(str, (h13) objP2, b33Var2, 48);
                    break;
                }
            case 2:
                oc9 oc9Var = (oc9) obj;
                qc7 qc7Var = (qc7) obj2;
                oc9Var.getClass();
                qc7Var.getClass();
                zq5Var.setValue(new g76(oc9Var, qc7Var));
                break;
            case 3:
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    dg2 dg2Var = hk6.i0;
                    dg2Var.getClass();
                    u1 u1Var = new u1(dg2Var, (byte) 0);
                    while (u1Var.hasNext()) {
                        hk6 hk6Var = (hk6) u1Var.next();
                        String strI = un9.i(hk6Var == hk6.Z ? R.string.backup_export_csv : R.string.backup_export_m3u, b33Var3);
                        boolean zE = b33Var3.e(hk6Var.ordinal());
                        Object objP3 = b33Var3.P();
                        if (zE || objP3 == zh0Var) {
                            objP3 = new sf6(hk6Var, zq5Var, b2);
                            b33Var3.k0(objP3);
                        }
                        qv3.a(strI, (f13) objP3, null, null, Boolean.valueOf(hk6Var == ((hk6) zq5Var.getValue())), false, false, false, 0L, null, null, null, b33Var3, 0, 0, 4076);
                    }
                    break;
                }
            case 4:
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b33Var4.V();
                    break;
                } else {
                    String str2 = (String) zq5Var.getValue();
                    fk7 fk7VarB = hk7.b(16.0f);
                    k54 k54Var = new k54(3, 0, 0, 126);
                    r49 r49VarV = js5.v(-3671307979849728L, -3671307979849728L, p81.c(-68948110730067968L, 0.4f), p81.c(-68948110730067968L, 0.4f), -4294967296L, p81.c(-4294967296L, 0.6f), p81.c(-4294967296L, 0.18f), 0L, 0L, b33Var4, 2147477196);
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    Object objP4 = b33Var4.P();
                    if (objP4 == zh0Var) {
                        objP4 = new mq4(zq5Var, (byte) 24);
                        b33Var4.k0(objP4);
                    }
                    f72.i(str2, (h13) objP4, ll5VarF, false, null, null, s55.h, null, k54Var, null, false, 3, 0, fk7VarB, r49VarV, b33Var4, 12583344, 100859904, 1802104);
                    break;
                }
            case 5:
                Integer num = (Integer) obj;
                num.getClass();
                Integer num2 = (Integer) obj2;
                num2.getClass();
                zq5Var.setValue(new g76(num, num2));
                break;
            case 6:
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    b33Var5.V();
                    break;
                } else {
                    String str3 = (String) zq5Var.getValue();
                    Object objP5 = b33Var5.P();
                    if (objP5 == zh0Var) {
                        objP5 = new xq7(zq5Var, (byte) 20);
                        b33Var5.k0(objP5);
                    }
                    mj7.N(str3, (h13) objP5, b33Var5, 48);
                    break;
                }
            case 7:
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    b33Var6.V();
                    break;
                } else {
                    Object objP6 = b33Var6.P();
                    if (objP6 == zh0Var) {
                        objP6 = new gf9(zq5Var, (byte) 0);
                        b33Var6.k0(objP6);
                    }
                    yd5.e((f13) objP6, b33Var6, 6);
                    break;
                }
            default:
                lf1 lf1Var7 = (lf1) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                b33 b33Var7 = (b33) lf1Var7;
                if (!b33Var7.S(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    b33Var7.V();
                    break;
                } else {
                    Object objP7 = b33Var7.P();
                    if (objP7 == zh0Var) {
                        objP7 = new xm8(zq5Var, (byte) 29);
                        b33Var7.k0(objP7);
                    }
                    yd5.e((f13) objP7, b33Var7, 6);
                    break;
                }
        }
        return dj9Var;
    }
}
