package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n35 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ s35 Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ int h0;

    public /* synthetic */ n35(s35 s35Var, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = s35Var;
        this.Z = f13Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        f13 f13Var = this.Z;
        s35 s35Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                s35Var.c(f13Var, lf1Var, o42.t0(i | 1));
                break;
            default:
                s35Var.f(f13Var, lf1Var, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }
}
