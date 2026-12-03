package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zl4 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ ix0 Y;
    public final /* synthetic */ fx0 Z;

    public /* synthetic */ zl4(ix0 ix0Var, fx0 fx0Var) {
        this.Y = ix0Var;
        this.Z = fx0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        fx0 fx0Var = this.Z;
        ix0 ix0Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                ym4.m(ix0Var, fx0Var, lf1Var, o42.t0(1));
                break;
            default:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ym4.m(ix0Var, fx0Var, b33Var, 0);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ zl4(ix0 ix0Var, fx0 fx0Var, int i) {
        this.Y = ix0Var;
        this.Z = fx0Var;
    }
}
