package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class j03 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ long Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ j03(long j, boolean z, f13 f13Var, int i) {
        this.Y = j;
        this.Z = z;
        this.h0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(393);
                tt3.v((th6) obj3, this.Y, this.Z, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(1);
                f72.j(this.Y, this.Z, (f13) obj3, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ j03(th6 th6Var, long j, boolean z, int i) {
        this.h0 = th6Var;
        this.Y = j;
        this.Z = z;
    }
}
