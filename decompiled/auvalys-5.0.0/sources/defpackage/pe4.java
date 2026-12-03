package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pe4 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ya4 Y;
    public final /* synthetic */ wq7 Z;
    public final /* synthetic */ float h0;

    public /* synthetic */ pe4(ya4 ya4Var, wq7 wq7Var, float f, byte b) {
        this.X = b;
        this.Y = ya4Var;
        this.Z = wq7Var;
        this.h0 = f;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        float f = this.h0;
        wq7 wq7Var = this.Z;
        ya4 ya4Var = this.Y;
        switch (b) {
            case 0:
                wb4 wb4Var = (wb4) wq7Var;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    boolean zG = b33Var.g(wb4Var) | b33Var.d(f);
                    Object objP = b33Var.P();
                    if (zG || objP == zh0Var) {
                        objP = new lb3(wb4Var, f, (byte) 2);
                        b33Var.k0(objP);
                    }
                    oz.p(ya4Var, (f13) objP, b33Var, 0);
                    break;
                }
            case 1:
                wb4 wb4Var2 = (wb4) wq7Var;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    boolean zG2 = b33Var2.g(wb4Var2) | b33Var2.d(f);
                    Object objP2 = b33Var2.P();
                    if (zG2 || objP2 == zh0Var) {
                        objP2 = new lb3(wb4Var2, f, (byte) 1);
                        b33Var2.k0(objP2);
                    }
                    oz.p(ya4Var, (f13) objP2, b33Var2, 0);
                    break;
                }
            default:
                k94 k94Var = (k94) wq7Var;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((s84) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    boolean zG3 = b33Var3.g(k94Var) | b33Var3.d(f);
                    Object objP3 = b33Var3.P();
                    if (zG3 || objP3 == zh0Var) {
                        objP3 = new qz2(k94Var, f, (byte) 1);
                        b33Var3.k0(objP3);
                    }
                    oz.p(ya4Var, (f13) objP3, b33Var3, 0);
                    break;
                }
        }
        return dj9Var;
    }
}
