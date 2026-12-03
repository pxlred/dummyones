package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class z40 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ ll5 h0;
    public final /* synthetic */ int i0;
    public final /* synthetic */ byte j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ w13 l0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ z40(oe0 oe0Var, boolean z, float f, ll5 ll5Var, ce1 ce1Var, int i, int i2) {
        this.k0 = oe0Var;
        this.Y = z;
        this.Z = f;
        this.h0 = ll5Var;
        this.l0 = ce1Var;
        this.i0 = i;
        this.j0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.i0;
        w13 w13Var = this.l0;
        Object obj3 = this.k0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                y06.h(this.h0, this.Z, (f50) obj3, this.Y, (f13) w13Var, (lf1) obj, iT0, this.j0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                gf8.h((oe0) obj3, this.Y, this.Z, this.h0, (ce1) w13Var, (lf1) obj, iT02, this.j0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ z40(ll5 ll5Var, float f, f50 f50Var, boolean z, f13 f13Var, int i, int i2) {
        this.h0 = ll5Var;
        this.Z = f;
        this.k0 = f50Var;
        this.Y = z;
        this.l0 = f13Var;
        this.i0 = i;
        this.j0 = i2;
    }
}
