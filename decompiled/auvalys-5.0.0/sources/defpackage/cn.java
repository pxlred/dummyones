package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cn implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ String Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ h13 h0;
    public final /* synthetic */ int i0;
    public final /* synthetic */ byte j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ w13 l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ x13 n0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cn(Object obj, ll5 ll5Var, h13 h13Var, qd qdVar, String str, h13 h13Var2, ce1 ce1Var, int i, int i2) {
        this.Z = obj;
        this.k0 = ll5Var;
        this.h0 = h13Var;
        this.m0 = qdVar;
        this.Y = str;
        this.l0 = h13Var2;
        this.n0 = ce1Var;
        this.i0 = i;
        this.j0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.i0;
        Object obj3 = this.m0;
        w13 w13Var = this.l0;
        Object obj4 = this.k0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                y76.b(this.Z, (ll5) obj4, this.h0, (qd) obj3, this.Y, (h13) w13Var, (ce1) this.n0, (lf1) obj, iT0, this.j0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                s22.c(this.Y, (List) obj4, this.Z, (x13) w13Var, this.h0, (f13) obj3, this.n0, (lf1) obj, iT02, this.j0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cn(String str, List list, Object obj, x13 x13Var, h13 h13Var, f13 f13Var, x13 x13Var2, int i, int i2) {
        this.Y = str;
        this.k0 = list;
        this.Z = obj;
        this.l0 = x13Var;
        this.h0 = h13Var;
        this.m0 = f13Var;
        this.n0 = x13Var2;
        this.i0 = i;
        this.j0 = i2;
    }
}
