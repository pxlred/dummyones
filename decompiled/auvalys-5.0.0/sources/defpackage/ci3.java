package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ci3 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ w13 m0;

    public /* synthetic */ ci3(ll5 ll5Var, f13 f13Var, boolean z, p08 p08Var, bi3 bi3Var, aq5 aq5Var, v13 v13Var, int i) {
        this.i0 = ll5Var;
        this.Z = f13Var;
        this.Y = z;
        this.j0 = p08Var;
        this.k0 = bi3Var;
        this.l0 = aq5Var;
        this.m0 = v13Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        w13 w13Var = this.m0;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        Object obj5 = this.j0;
        Object obj6 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                int iT0 = o42.t0(i | 1);
                ah.g((ll5) obj6, this.Z, this.Y, (p08) obj5, (bi3) obj4, (aq5) obj3, (v13) w13Var, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                o42.y((th6) obj6, (bq) obj5, (fc5) obj4, this.Y, (ah5) obj3, this.Z, (h13) w13Var, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ci3(th6 th6Var, bq bqVar, fc5 fc5Var, boolean z, ah5 ah5Var, f13 f13Var, h13 h13Var, int i) {
        this.i0 = th6Var;
        this.j0 = bqVar;
        this.k0 = fc5Var;
        this.Y = z;
        this.l0 = ah5Var;
        this.Z = f13Var;
        this.m0 = h13Var;
        this.h0 = i;
    }
}
