package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class p56 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ int Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ h13 h0;

    public /* synthetic */ p56(int i, boolean z, h13 h13Var, int i2) {
        this.Y = i;
        this.Z = z;
        this.h0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        h13 h13Var = this.h0;
        boolean z = this.Z;
        int i = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                a66.m(z, h13Var, lf1Var, o42.t0(i | 1));
                break;
            default:
                l80.t(i, z, h13Var, lf1Var, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ p56(boolean z, h13 h13Var, int i) {
        this.Z = z;
        this.h0 = h13Var;
        this.Y = i;
    }
}
