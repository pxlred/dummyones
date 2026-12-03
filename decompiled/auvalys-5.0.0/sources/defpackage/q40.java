package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class q40 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ f13 Z;

    public /* synthetic */ q40(String str, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.Z;
        String str = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                y06.v(str, f13Var, lf1Var, o42.t0(1));
                break;
            case 1:
                ps7.b(str, f13Var, lf1Var, o42.t0(1));
                break;
            case 2:
                dt1.e(str, f13Var, lf1Var, o42.t0(49));
                break;
            default:
                c0a.c(str, f13Var, lf1Var, o42.t0(1));
                break;
        }
        return dj9Var;
    }
}
