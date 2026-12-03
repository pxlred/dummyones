package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class l12 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ f13 Z;

    public /* synthetic */ l12(int i, f13 f13Var, int i2) {
        this.X = (byte) 1;
        this.Y = i;
        this.Z = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Y;
        f13 f13Var = this.Z;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.intValue();
                kz7.e(f13Var, lf1Var, o42.t0(i | 1));
                break;
            case 1:
                num.getClass();
                s38.N(i, f13Var, lf1Var, o42.t0(1));
                break;
            default:
                num.getClass();
                s38.P(f13Var, lf1Var, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ l12(f13 f13Var, int i, byte b) {
        this.X = b;
        this.Z = f13Var;
        this.Y = i;
    }
}
