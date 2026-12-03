package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class e25 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ ll5 h0;
    public final /* synthetic */ f13 i0;

    public /* synthetic */ e25(String str, long j, ll5 ll5Var, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = j;
        this.h0 = ll5Var;
        this.i0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(385);
                rr5.k(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(1);
                y12.x(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }
}
