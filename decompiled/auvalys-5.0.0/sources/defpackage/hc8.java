package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hc8 implements x13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ String Y;
    public final /* synthetic */ boolean Z;

    public /* synthetic */ hc8(String str, boolean z) {
        this.Y = str;
        this.Z = z;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(1 & iIntValue, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    boolean z = this.Z;
                    String str = this.Y;
                    if (z) {
                        b33Var.b0(1201435953);
                        o42.j(str, null, b33Var, 0);
                    } else {
                        b33Var.b0(-1410130080);
                        z69.b(str, rr5.f0(l68.f(il5.b, 1.0f), 32.0f), ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, 48, 0, 130040);
                    }
                    b33Var.q(false);
                    break;
                }
            default:
                oe0 oe0Var = (oe0) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                oe0Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(oe0Var) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else {
                    gf8.r(oe0Var, this.Y, this.Z, true, false, 0.0f, b33Var2, (iIntValue2 & 14) | 3072, 56);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ hc8(boolean z, String str) {
        this.Z = z;
        this.Y = str;
    }
}
