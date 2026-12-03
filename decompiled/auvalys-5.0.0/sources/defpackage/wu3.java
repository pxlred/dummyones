package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wu3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ int l0;
    public final /* synthetic */ byte m0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wu3(wp7 wp7Var, List list, List list2, k94 k94Var, x46 x46Var, boolean z, int i, int i2) {
        this.X = (byte) 2;
        this.Z = wp7Var;
        this.Y = list;
        this.h0 = list2;
        this.i0 = k94Var;
        this.k0 = x46Var;
        this.j0 = z;
        this.l0 = i;
        this.m0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.l0;
        Object obj3 = this.k0;
        Object obj4 = this.i0;
        Object obj5 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                cv3.b(this.Y, this.Z, (h13) obj5, (ll5) obj4, this.j0, (x13) obj3, (lf1) obj, iT0, this.m0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                cv3.b(this.Y, this.Z, (h13) obj5, (ll5) obj4, this.j0, (x13) obj3, (lf1) obj, iT02, this.m0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                ah.h((wp7) this.Z, this.Y, (List) obj5, (k94) obj4, (x46) obj3, this.j0, (lf1) obj, iT03, this.m0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wu3(List list, Object obj, h13 h13Var, ll5 ll5Var, boolean z, x13 x13Var, int i, int i2, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = obj;
        this.h0 = h13Var;
        this.i0 = ll5Var;
        this.j0 = z;
        this.k0 = x13Var;
        this.l0 = i;
        this.m0 = i2;
    }
}
