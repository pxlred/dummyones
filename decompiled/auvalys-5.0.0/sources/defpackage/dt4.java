package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dt4 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ bq Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ f13 i0;
    public final /* synthetic */ v13 j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ w13 l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    public /* synthetic */ dt4(bq bqVar, String str, v13 v13Var, f13 f13Var, cp cpVar, v13 v13Var2, boolean z, Set set, v13 v13Var3, int i) {
        this.Y = bqVar;
        this.Z = str;
        this.j0 = v13Var;
        this.i0 = f13Var;
        this.m0 = cpVar;
        this.k0 = v13Var2;
        this.h0 = z;
        this.n0 = set;
        this.l0 = v13Var3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        w13 w13Var = this.l0;
        Object obj5 = this.k0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(3081);
                n72.f(this.Y, this.Z, this.j0, this.i0, (cp) obj4, (v13) obj5, this.h0, (Set) obj3, (v13) w13Var, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(9);
                ah.q(this.Y, this.Z, this.h0, (Long) obj5, this.i0, (f13) w13Var, this.j0, (f13) obj4, (x46) obj3, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ dt4(bq bqVar, String str, boolean z, Long l, f13 f13Var, f13 f13Var2, v13 v13Var, f13 f13Var3, x46 x46Var, int i) {
        this.Y = bqVar;
        this.Z = str;
        this.h0 = z;
        this.k0 = l;
        this.i0 = f13Var;
        this.l0 = f13Var2;
        this.j0 = v13Var;
        this.m0 = f13Var3;
        this.n0 = x46Var;
    }
}
