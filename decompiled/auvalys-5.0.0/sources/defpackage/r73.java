package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r73 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ String Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ f13 i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ byte k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r73(String str, ll5 ll5Var, hl3 hl3Var, boolean z, float f, f13 f13Var, int i, int i2) {
        this.Y = str;
        this.l0 = ll5Var;
        this.m0 = hl3Var;
        this.h0 = z;
        this.Z = f;
        this.i0 = f13Var;
        this.j0 = i;
        this.k0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.j0;
        Object obj3 = this.m0;
        Object obj4 = this.l0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                n62.h(this.Y, (ll5) obj4, (hl3) obj3, this.h0, this.Z, this.i0, (lf1) obj, iT0, this.k0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                f72.p(this.Y, (String) obj4, this.Z, this.h0, (h13) obj3, this.i0, (lf1) obj, iT02, this.k0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r73(String str, String str2, float f, boolean z, h13 h13Var, f13 f13Var, int i, int i2) {
        this.Y = str;
        this.l0 = str2;
        this.Z = f;
        this.h0 = z;
        this.m0 = h13Var;
        this.i0 = f13Var;
        this.j0 = i;
        this.k0 = i2;
    }
}
