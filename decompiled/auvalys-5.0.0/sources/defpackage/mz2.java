package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mz2 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ ai6 Y;
    public final /* synthetic */ th6 Z;

    public /* synthetic */ mz2(ai6 ai6Var, th6 th6Var) {
        this.Y = ai6Var;
        this.Z = th6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        th6 th6Var = this.Z;
        ai6 ai6Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                tt3.C(ai6Var, th6Var, lf1Var, o42.t0(65));
                break;
            default:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    tt3.C(ai6Var, th6Var, b33Var, 64);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ mz2(ai6 ai6Var, th6 th6Var, int i) {
        this.Y = ai6Var;
        this.Z = th6Var;
    }
}
