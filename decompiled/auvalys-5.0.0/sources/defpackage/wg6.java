package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wg6 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ aj0 Y;
    public final /* synthetic */ du6 Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ hl3 i0;

    public /* synthetic */ wg6(aj0 aj0Var, du6 du6Var, int i, hl3 hl3Var, int i2, byte b) {
        this.X = b;
        this.Y = aj0Var;
        this.Z = du6Var;
        this.h0 = i;
        this.i0 = hl3Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(1);
                xg6.c(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(1);
                xg6.a(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }
}
