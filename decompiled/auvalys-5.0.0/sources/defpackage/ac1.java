package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ac1 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean h0;

    public /* synthetic */ ac1(String str, boolean z, boolean z2, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = z;
        this.h0 = z2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                oe0 oe0Var = (oe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                oe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(oe0Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    gf8.r(oe0Var, this.Y, this.Z, this.h0, false, 0.0f, b33Var, iIntValue & 14, 56);
                    break;
                }
            default:
                oe0 oe0Var2 = (oe0) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                oe0Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(oe0Var2) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else {
                    gf8.D(this.Y, oe0Var2.b(), 12.0f, null, b33Var2, 384, 8);
                    if (this.Z) {
                        b33Var2.b0(-411132018);
                        gf8.a(oe0Var2, this.h0, b33Var2, iIntValue2 & 14);
                    } else {
                        b33Var2.b0(139827591);
                    }
                    b33Var2.q(false);
                    break;
                }
        }
        return dj9Var;
    }
}
