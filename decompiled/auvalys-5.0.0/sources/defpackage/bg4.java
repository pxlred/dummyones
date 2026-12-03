package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bg4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ u02 Y;
    public final /* synthetic */ aj0 Z;

    public /* synthetic */ bg4(u02 u02Var, aj0 aj0Var, int i, byte b) {
        this.X = b;
        this.Y = u02Var;
        this.Z = aj0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        aj0 aj0Var = this.Z;
        u02 u02Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                u02Var.h(aj0Var, lf1Var, o42.t0(49));
                break;
            case 1:
                u02Var.e(aj0Var, lf1Var, o42.t0(49));
                break;
            case 2:
                u02Var.f(aj0Var, lf1Var, o42.t0(49));
                break;
            case 3:
                u02Var.g(aj0Var, lf1Var, o42.t0(49));
                break;
            default:
                u02Var.d(aj0Var, lf1Var, o42.t0(49));
                break;
        }
        return dj9Var;
    }
}
