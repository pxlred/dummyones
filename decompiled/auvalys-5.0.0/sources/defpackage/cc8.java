package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cc8 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ b17 Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ zq5 h0;

    public /* synthetic */ cc8(b17 b17Var, float f, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = b17Var;
        this.Z = f;
        this.h0 = zq5Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        il5 il5Var = il5.b;
        zq5 zq5Var = this.h0;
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
                    s07.a.a(this.Y, ((Boolean) zq5Var.getValue()).booleanValue(), rr5.j0(oe0Var.a(il5Var, t.k0), 0.0f, this.Z, 0.0f, 0.0f, 13), 0L, 0L, 0.0f, b33Var, 1572864);
                    break;
                }
            case 1:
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
                    s07.a.a(this.Y, ((Boolean) zq5Var.getValue()).booleanValue(), rr5.j0(oe0Var2.a(il5Var, t.k0), 0.0f, this.Z, 0.0f, 0.0f, 13), 0L, 0L, 0.0f, b33Var2, 1572864);
                    break;
                }
            default:
                oe0 oe0Var3 = (oe0) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                oe0Var3.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).g(oe0Var3) ? 4 : 2;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    b33Var3.V();
                    break;
                } else {
                    s07.a.a(this.Y, ((Boolean) zq5Var.getValue()).booleanValue(), rr5.j0(oe0Var3.a(il5Var, t.k0), 0.0f, this.Z, 0.0f, 0.0f, 13), 0L, 0L, 0.0f, b33Var3, 1572864);
                    break;
                }
        }
        return dj9Var;
    }
}
