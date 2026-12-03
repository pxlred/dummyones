package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class se4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ String Z;

    public /* synthetic */ se4(wp7 wp7Var, String str, int i, byte b) {
        this.X = b;
        this.Y = wp7Var;
        this.Z = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.Z;
        wp7 wp7Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                oz.j(wp7Var, str, lf1Var, o42.t0(9));
                break;
            default:
                oz.m(wp7Var, str, lf1Var, o42.t0(9));
                break;
        }
        return dj9Var;
    }
}
