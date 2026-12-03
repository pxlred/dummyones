package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class y6 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ bq Y;

    public /* synthetic */ y6(bq bqVar) {
        this.X = (byte) 7;
        this.Y = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        bq bqVar = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                sg0.a(bqVar, lf1Var, o42.t0(9));
                break;
            case 1:
                num.getClass();
                dt1.m(bqVar, lf1Var, o42.t0(9));
                break;
            case 2:
                num.getClass();
                dt1.d(bqVar, lf1Var, o42.t0(9));
                break;
            case 3:
                num.getClass();
                y06.e(bqVar, lf1Var, o42.t0(9));
                break;
            case 4:
                num.getClass();
                yd5.c(bqVar, lf1Var, o42.t0(9));
                break;
            case 5:
                num.getClass();
                i52.e(bqVar, lf1Var, o42.t0(9));
                break;
            case 6:
                num.getClass();
                w02.n(bqVar, lf1Var, o42.t0(9));
                break;
            default:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    yd5.c(bqVar, b33Var, 8);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ y6(bq bqVar, int i, byte b) {
        this.X = b;
        this.Y = bqVar;
    }
}
