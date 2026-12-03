package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yj1 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ ll5 Y;
    public final /* synthetic */ byte Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ w13 i0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yj1(f13 f13Var, ll5 ll5Var, ce1 ce1Var, int i, int i2) {
        this.h0 = f13Var;
        this.Y = ll5Var;
        this.i0 = ce1Var;
        this.Z = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        w13 w13Var = this.i0;
        Object obj3 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(1);
                bk1.b(this.Y, (uj1) obj3, (h13) w13Var, (lf1) obj, iT0, this.Z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(385);
                tt3.u((f13) obj3, this.Y, (ce1) w13Var, (lf1) obj, iT02, this.Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(1 | this.Z);
                eh9.A((ta7) obj3, this.Y, (f13) w13Var, (lf1) obj, iT03);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yj1(ll5 ll5Var, uj1 uj1Var, h13 h13Var, int i, int i2) {
        this.Y = ll5Var;
        this.h0 = uj1Var;
        this.i0 = h13Var;
        this.Z = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yj1(ta7 ta7Var, ll5 ll5Var, f13 f13Var, int i) {
        this.h0 = ta7Var;
        this.Y = ll5Var;
        this.i0 = f13Var;
        this.Z = i;
    }
}
