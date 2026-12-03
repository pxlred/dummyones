package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class iz3 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;

    public /* synthetic */ iz3(String str, String str2, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = str2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                int i = 2;
                ll5 ll5Var = (ll5) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ll5Var.getClass();
                if ((iIntValue & 6) == 0) {
                    if (((b33) lf1Var).g(ll5Var)) {
                        i = 4;
                    }
                    iIntValue |= i;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    o42.g(this.Y, ll5Var, hk7.a, this.Z, true, b33Var, ((iIntValue << 3) & 112) | 24576, 0);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                int i2 = 2;
                ll5 ll5Var2 = (ll5) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ll5Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    if (((b33) lf1Var2).g(ll5Var2)) {
                        i2 = 4;
                    }
                    iIntValue2 |= i2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    o42.g(this.Y, ll5Var2, hk7.b(10.0f), this.Z, false, b33Var2, (iIntValue2 << 3) & 112, 16);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 2:
                ll5 ll5Var3 = (ll5) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ll5Var3.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).g(ll5Var3) ? 4 : 2;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    o42.g(this.Y, ll5Var3, hk7.b(10.0f), this.Z, false, b33Var3, (iIntValue3 << 3) & 112, 16);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ((Integer) obj3).intValue();
                b33 b33Var4 = (b33) ((lf1) obj2);
                b33Var4.b0(2120205898);
                String str = zBooleanValue ? this.Y : this.Z;
                b33Var4.q(false);
                return str;
        }
    }
}
