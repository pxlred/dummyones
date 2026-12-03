package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class me3 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ String Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ ll5 h0;

    public /* synthetic */ me3(String str, f13 f13Var, ll5 ll5Var, int i) {
        this.Y = str;
        this.Z = f13Var;
        this.h0 = ll5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ll5 ll5Var = this.h0;
        f13 f13Var = this.Z;
        String str = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                a52.i(o42.t0(1), lf1Var, f13Var, ll5Var, str);
                break;
            default:
                sp8.a(o42.t0(1), lf1Var, f13Var, ll5Var, str);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ me3(String str, ll5 ll5Var, f13 f13Var, int i) {
        this.Y = str;
        this.h0 = ll5Var;
        this.Z = f13Var;
    }
}
