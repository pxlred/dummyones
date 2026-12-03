package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zb3 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ce3 Y;
    public final /* synthetic */ ny3 Z;
    public final /* synthetic */ v13 h0;

    public /* synthetic */ zb3(ce3 ce3Var, ny3 ny3Var, v13 v13Var, byte b) {
        this.X = b;
        this.Y = ce3Var;
        this.Z = ny3Var;
        this.h0 = v13Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                kz2 kz2Var = (kz2) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kz2Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(kz2Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    s38.z(kz2Var, this.Y, this.Z, this.h0, b33Var, iIntValue & 14);
                    break;
                }
            default:
                sp5 sp5Var = (sp5) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                sp5Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((b33) lf1Var2).g(sp5Var) : ((b33) lf1Var2).i(sp5Var) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else {
                    s38.v(sp5Var, this.Y, this.Z, this.h0, b33Var2, iIntValue2 & 14);
                    break;
                }
        }
        return dj9Var;
    }
}
