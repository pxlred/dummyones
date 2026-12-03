package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rd4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ oe0 Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ int h0;

    public /* synthetic */ rd4(oe0 oe0Var, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = oe0Var;
        this.Z = f13Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        f13 f13Var = this.Z;
        oe0 oe0Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                o42.h(oe0Var, f13Var, lf1Var, o42.t0(i | 1));
                break;
            case 1:
                dt1.i(oe0Var, f13Var, lf1Var, o42.t0(i | 1));
                break;
            default:
                gf8.b(oe0Var, f13Var, lf1Var, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }
}
