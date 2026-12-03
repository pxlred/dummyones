package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class te4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ aj0 Z;
    public final /* synthetic */ pj8 h0;
    public final /* synthetic */ fh4 i0;
    public final /* synthetic */ pj8 j0;
    public final /* synthetic */ pj8 k0;
    public final /* synthetic */ pj8 l0;
    public final /* synthetic */ wp7 m0;
    public final /* synthetic */ Object n0;

    public /* synthetic */ te4(Object obj, int i, aj0 aj0Var, pj8 pj8Var, fh4 fh4Var, pj8 pj8Var2, pj8 pj8Var3, pj8 pj8Var4, wp7 wp7Var, byte b) {
        this.X = b;
        this.n0 = obj;
        this.Y = i;
        this.Z = aj0Var;
        this.h0 = pj8Var;
        this.i0 = fh4Var;
        this.j0 = pj8Var2;
        this.k0 = pj8Var3;
        this.l0 = pj8Var4;
        this.m0 = wp7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.m0;
        final pj8 pj8Var = this.h0;
        Object obj2 = this.n0;
        final byte b2 = 1;
        switch (b) {
            case 0:
                cg4 cg4Var = (cg4) obj2;
                p84 p84Var = (p84) obj;
                p84Var.getClass();
                final aj0 aj0Var = this.Z;
                final byte b3 = 0;
                oz.k0(p84Var, "chips", new ce1(346850190, true, new v13() { // from class: bf4
                    @Override // defpackage.v13
                    public final Object l(Object obj3, Object obj4) {
                        byte b4 = b3;
                        dj9 dj9Var2 = dj9.a;
                        zh0 zh0Var = kf1.a;
                        pj8 pj8Var2 = pj8Var;
                        aj0 aj0Var2 = aj0Var;
                        lf1 lf1Var = (lf1) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        switch (b4) {
                            case 0:
                                b33 b33Var = (b33) lf1Var;
                                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b33Var.V();
                                    break;
                                } else {
                                    fc fcVar = (fc) pj8Var2.getValue();
                                    oe1 oe1Var = new oe1((byte) 22);
                                    boolean zI = b33Var.i(aj0Var2);
                                    Object objP = b33Var.P();
                                    if (zI || objP == zh0Var) {
                                        objP = new fw(aj0Var2, (byte) 21);
                                        b33Var.k0(objP);
                                    }
                                    oz.i(fc.Z, fcVar, oe1Var, (h13) objP, b33Var, 0);
                                    break;
                                }
                            default:
                                b33 b33Var2 = (b33) lf1Var;
                                if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b33Var2.V();
                                    break;
                                } else {
                                    eu euVar = (eu) pj8Var2.getValue();
                                    rf4 rf4Var = new rf4((byte) 0);
                                    boolean zI2 = b33Var2.i(aj0Var2);
                                    Object objP2 = b33Var2.P();
                                    if (zI2 || objP2 == zh0Var) {
                                        objP2 = new fw(aj0Var2, (byte) 29);
                                        b33Var2.k0(objP2);
                                    }
                                    oz.i(eu.Z, euVar, rf4Var, (h13) objP2, b33Var2, 0);
                                    break;
                                }
                        }
                        return dj9Var2;
                    }
                }));
                fh4 fh4Var = this.i0;
                int i = this.Y;
                pj8 pj8Var2 = this.j0;
                pj8 pj8Var3 = this.k0;
                oz.k0(p84Var, "header", new ce1(1006055287, true, new cf4(fh4Var, i, aj0Var, pj8Var2, pj8Var3, this.l0, (byte) 0)));
                if (cg4Var != null) {
                    if (i == 0) {
                        oz.k0(p84Var, "empty", new ce1(-1300779140, true, new w0(cg4Var, (byte) 20)));
                    }
                    p84.c0(p84Var, cg4Var.a.size(), new g94(cg4Var, (byte) 8), null, new ce1(288904808, true, new df4(wp7Var, cg4Var, pj8Var3, b3)), 12);
                    break;
                }
                break;
            default:
                eg4 eg4Var = (eg4) obj2;
                p84 p84Var2 = (p84) obj;
                p84Var2.getClass();
                final aj0 aj0Var2 = this.Z;
                oz.k0(p84Var2, "chips", new ce1(1506905472, true, new v13() { // from class: bf4
                    @Override // defpackage.v13
                    public final Object l(Object obj3, Object obj4) {
                        byte b4 = b2;
                        dj9 dj9Var2 = dj9.a;
                        zh0 zh0Var = kf1.a;
                        pj8 pj8Var22 = pj8Var;
                        aj0 aj0Var22 = aj0Var2;
                        lf1 lf1Var = (lf1) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        switch (b4) {
                            case 0:
                                b33 b33Var = (b33) lf1Var;
                                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b33Var.V();
                                    break;
                                } else {
                                    fc fcVar = (fc) pj8Var22.getValue();
                                    oe1 oe1Var = new oe1((byte) 22);
                                    boolean zI = b33Var.i(aj0Var22);
                                    Object objP = b33Var.P();
                                    if (zI || objP == zh0Var) {
                                        objP = new fw(aj0Var22, (byte) 21);
                                        b33Var.k0(objP);
                                    }
                                    oz.i(fc.Z, fcVar, oe1Var, (h13) objP, b33Var, 0);
                                    break;
                                }
                            default:
                                b33 b33Var2 = (b33) lf1Var;
                                if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b33Var2.V();
                                    break;
                                } else {
                                    eu euVar = (eu) pj8Var22.getValue();
                                    rf4 rf4Var = new rf4((byte) 0);
                                    boolean zI2 = b33Var2.i(aj0Var22);
                                    Object objP2 = b33Var2.P();
                                    if (zI2 || objP2 == zh0Var) {
                                        objP2 = new fw(aj0Var22, (byte) 29);
                                        b33Var2.k0(objP2);
                                    }
                                    oz.i(eu.Z, euVar, rf4Var, (h13) objP2, b33Var2, 0);
                                    break;
                                }
                        }
                        return dj9Var2;
                    }
                }));
                fh4 fh4Var2 = this.i0;
                int i2 = this.Y;
                pj8 pj8Var4 = this.j0;
                pj8 pj8Var5 = this.k0;
                oz.k0(p84Var2, "header", new ce1(467426999, true, new cf4(fh4Var2, i2, aj0Var2, pj8Var4, pj8Var5, this.l0, (byte) 1)));
                if (eg4Var != null) {
                    if (i2 == 0) {
                        oz.k0(p84Var2, "empty", new ce1(1970003794, true, new w0(eg4Var, (byte) 22)));
                    }
                    p84.c0(p84Var2, eg4Var.a.size(), new g94(eg4Var, (byte) 9), null, new ce1(-289401370, true, new df4(wp7Var, eg4Var, pj8Var5, b2)), 12);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
