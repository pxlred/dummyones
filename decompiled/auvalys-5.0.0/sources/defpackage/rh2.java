package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rh2 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ f13 h0;

    public /* synthetic */ rh2(String str, f13 f13Var, f13 f13Var2, int i, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = f13Var;
        this.h0 = f13Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.h0;
        f13 f13Var2 = this.Z;
        String str = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                mi2.d(str, f13Var2, f13Var, lf1Var, o42.t0(49));
                break;
            default:
                j18.j(str, f13Var2, f13Var, lf1Var, o42.t0(1));
                break;
        }
        return dj9Var;
    }
}
