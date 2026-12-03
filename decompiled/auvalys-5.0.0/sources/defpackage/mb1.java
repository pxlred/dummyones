package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mb1 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ b69 Y;
    public final /* synthetic */ ce1 Z;
    public final /* synthetic */ int h0;

    public /* synthetic */ mb1(b69 b69Var, ce1 ce1Var, int i, byte b) {
        this.X = b;
        this.Y = b69Var;
        this.Z = ce1Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        ce1 ce1Var = this.Z;
        b69 b69Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                mj7.P(b69Var, ce1Var, lf1Var, o42.t0(i | 1));
                break;
            default:
                s38.o(b69Var, ce1Var, lf1Var, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }
}
