package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class m99 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ca9 Y;
    public final /* synthetic */ k99 Z;
    public final /* synthetic */ int h0;

    public /* synthetic */ m99(ca9 ca9Var, k99 k99Var, int i, byte b) {
        this.X = b;
        this.Y = ca9Var;
        this.Z = k99Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        k99 k99Var = this.Z;
        ca9 ca9Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                aa9.f(ca9Var, k99Var, lf1Var, o42.t0(i | 1));
                break;
            case 1:
                aa9.b(ca9Var, k99Var, lf1Var, o42.t0(i | 1));
                break;
            default:
                aa9.n(ca9Var, k99Var, lf1Var, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }
}
