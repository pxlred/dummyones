package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bw implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ ce1 i0;

    public /* synthetic */ bw(wp7 wp7Var, String str, f13 f13Var, ce1 ce1Var, int i, byte b) {
        this.X = b;
        this.Y = wp7Var;
        this.Z = str;
        this.h0 = f13Var;
        this.i0 = ce1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(3081);
                mj7.f0(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(3081);
                ah.e(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }
}
