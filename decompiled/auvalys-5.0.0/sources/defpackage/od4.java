package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class od4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ hl3 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ f13 i0;
    public final /* synthetic */ int j0;

    public /* synthetic */ od4(hl3 hl3Var, String str, boolean z, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = hl3Var;
        this.Z = str;
        this.h0 = z;
        this.i0 = f13Var;
        this.j0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                o42.z(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                gf8.g(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }
}
