package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lh5 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ xb8 Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ int i0;

    public /* synthetic */ lh5(wp7 wp7Var, xb8 xb8Var, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = wp7Var;
        this.Z = xb8Var;
        this.h0 = f13Var;
        this.i0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.i0;
        f13 f13Var = this.h0;
        xb8 xb8Var = this.Z;
        wp7 wp7Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                w02.h(wp7Var, xb8Var, f13Var, lf1Var, o42.t0(i | 1));
                break;
            default:
                w02.k(wp7Var, xb8Var, f13Var, lf1Var, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }
}
