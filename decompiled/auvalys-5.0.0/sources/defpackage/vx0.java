package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vx0 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ ll5 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ vx0(ll5 ll5Var, xe xeVar, int i, boolean z, xu2 xu2Var, boolean z2, int i2) {
        this.Y = ll5Var;
        this.j0 = xeVar;
        this.Z = i;
        this.h0 = z;
        this.k0 = xu2Var;
        this.i0 = z2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.k0;
        Object obj4 = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(this.Z | 1);
                rw.e(this.h0, (h13) obj4, this.Y, this.i0, (ux0) obj3, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(1);
                aa9.d(this.Y, (xe) obj4, this.Z, this.h0, (xu2) obj3, this.i0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ vx0(boolean z, h13 h13Var, ll5 ll5Var, boolean z2, ux0 ux0Var, int i) {
        this.h0 = z;
        this.j0 = h13Var;
        this.Y = ll5Var;
        this.i0 = z2;
        this.k0 = ux0Var;
        this.Z = i;
    }
}
