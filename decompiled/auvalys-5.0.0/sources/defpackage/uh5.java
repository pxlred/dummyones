package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uh5 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ v13 Y;
    public final /* synthetic */ oh5 Z;

    public /* synthetic */ uh5(v13 v13Var, oh5 oh5Var) {
        this.X = (byte) 0;
        this.Y = v13Var;
        this.Z = oh5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        oh5 oh5Var = this.Z;
        v13 v13Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    kz7.i(v13Var, oh5Var, b33Var, 0);
                    break;
                }
            case 1:
                num.getClass();
                kz7.i(v13Var, oh5Var, lf1Var, o42.t0(1));
                break;
            default:
                num.getClass();
                kz7.i(v13Var, oh5Var, lf1Var, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ uh5(v13 v13Var, oh5 oh5Var, int i, byte b) {
        this.X = b;
        this.Y = v13Var;
        this.Z = oh5Var;
    }
}
