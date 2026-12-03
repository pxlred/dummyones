package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fa7 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ta7 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ byte i0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fa7(ta7 ta7Var, String str, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = ta7Var;
        this.Z = str;
        this.h0 = f13Var;
        this.i0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = this.i0;
        f13 f13Var = this.h0;
        String str = this.Z;
        ta7 ta7Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                l6a.i(ta7Var, str, f13Var, lf1Var, o42.t0(b2 | 1));
                break;
            default:
                l6a.k(ta7Var, str, f13Var, lf1Var, o42.t0(b2 | 1));
                break;
        }
        return dj9Var;
    }
}
