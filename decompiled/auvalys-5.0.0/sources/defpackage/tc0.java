package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc0 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ tc0(int i, ux0 ux0Var, f13 f13Var, ll5 ll5Var, tb9 tb9Var, boolean z) {
        this.i0 = ll5Var;
        this.Y = z;
        this.j0 = tb9Var;
        this.k0 = ux0Var;
        this.Z = f13Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        int i = this.h0;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.k0;
        Object obj4 = this.j0;
        Object obj5 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                r55.n((String) obj5, this.Z, this.Y, (f13) obj4, (x13) obj3, (lf1) obj, iT0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                rw.f(iT02, (ux0) obj3, (lf1) obj, this.Z, (ll5) obj5, (tb9) obj4, this.Y);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                aa9.m(this.Y, this.Z, (g99) obj5, (p08) obj4, (ce1) obj3, (lf1) obj, iT03);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT04 = o42.t0(196609);
                int i2 = this.h0;
                boolean z = this.Y;
                f13 f13Var = this.Z;
                aa9.l((ll5) obj5, i2, (ca9) obj4, z ? 1 : 0, (g99) obj3, f13Var, (lf1) obj, iT04);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tc0(ll5 ll5Var, int i, ca9 ca9Var, int i2, g99 g99Var, f13 f13Var, int i3) {
        this.i0 = ll5Var;
        this.h0 = i;
        this.j0 = ca9Var;
        this.Y = i2;
        this.k0 = g99Var;
        this.Z = f13Var;
    }

    public /* synthetic */ tc0(String str, f13 f13Var, boolean z, f13 f13Var2, x13 x13Var, int i) {
        this.i0 = str;
        this.Z = f13Var;
        this.Y = z;
        this.j0 = f13Var2;
        this.k0 = x13Var;
        this.h0 = i;
    }

    public /* synthetic */ tc0(boolean z, f13 f13Var, g99 g99Var, p08 p08Var, ce1 ce1Var, int i) {
        this.Y = z;
        this.Z = f13Var;
        this.i0 = g99Var;
        this.j0 = p08Var;
        this.k0 = ce1Var;
        this.h0 = i;
    }
}
