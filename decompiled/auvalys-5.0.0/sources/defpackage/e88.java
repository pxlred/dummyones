package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class e88 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f88 Y;

    public /* synthetic */ e88(f88 f88Var, byte b) {
        this.X = b;
        this.Y = f88Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        f88 f88Var = this.Y;
        switch (b) {
            case 0:
                ce1 ce1Var = ah.i;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    f88Var.getClass();
                    ce1Var.d(f88Var, b33Var, 0);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    z69.b(f88Var.a.a, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b33Var2, 0, 0, 262142);
                    break;
                }
        }
        return dj9Var;
    }
}
