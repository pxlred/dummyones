package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class l35 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ s35 Y;

    public /* synthetic */ l35(s35 s35Var, int i, byte b) {
        this.X = b;
        this.Y = s35Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        s35 s35Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                s35Var.a(o42.t0(7), lf1Var);
                break;
            case 1:
                s35Var.b(o42.t0(7), lf1Var);
                break;
            case 2:
                s35Var.h(o42.t0(7), lf1Var);
                break;
            default:
                s35Var.g(o42.t0(7), lf1Var);
                break;
        }
        return dj9Var;
    }
}
