package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pd4 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ pd4(ce1 ce1Var, boolean z, boolean z2) {
        this.h0 = ce1Var;
        this.Y = z;
        this.Z = z2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.Z;
        Object obj4 = this.h0;
        boolean z2 = this.Y;
        switch (b) {
            case 0:
                ce1 ce1Var = (ce1) obj4;
                oe0 oe0Var = (oe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                oe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(oe0Var) ? (byte) 4 : (byte) 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    ce1Var.d(oe0Var.b(), b33Var, 0);
                    if (z2) {
                        b33Var.b0(-823871316);
                        gf8.a(oe0Var, z, b33Var, iIntValue & 14);
                    } else {
                        b33Var.b0(229813163);
                    }
                    b33Var.q(false);
                    break;
                }
            default:
                wp7 wp7Var = (wp7) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    tt3.f(24, rw.Y(-404210878, new vl7(b, wp7Var, z2, z), b33Var2), b33Var2, 54);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ pd4(boolean z, wp7 wp7Var, boolean z2) {
        this.Y = z;
        this.h0 = wp7Var;
        this.Z = z2;
    }
}
