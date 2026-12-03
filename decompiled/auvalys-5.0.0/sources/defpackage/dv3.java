package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dv3 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ float Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ int i0;
    public final /* synthetic */ w13 j0;

    public /* synthetic */ dv3(float f, boolean z, h13 h13Var, f13 f13Var, int i) {
        this.Y = f;
        this.Z = z;
        this.j0 = h13Var;
        this.h0 = f13Var;
        this.i0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.i0;
        w13 w13Var = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                qv3.e(this.Z, this.h0, this.Y, (ce1) w13Var, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).intValue();
                int iT02 = o42.t0(i | 1);
                f72.o(this.Y, this.Z, (h13) w13Var, this.h0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ dv3(boolean z, f13 f13Var, float f, ce1 ce1Var, int i) {
        this.Z = z;
        this.h0 = f13Var;
        this.Y = f;
        this.j0 = ce1Var;
        this.i0 = i;
    }
}
