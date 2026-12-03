package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gr2 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ int k0;
    public final /* synthetic */ byte l0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gr2(String str, boolean z, boolean z2, hl3 hl3Var, f13 f13Var, int i, int i2) {
        this.X = (byte) 2;
        this.Y = str;
        this.Z = z;
        this.j0 = z2;
        this.h0 = hl3Var;
        this.i0 = f13Var;
        this.k0 = i;
        this.l0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.k0;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        Object obj5 = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                lr2.a((fr2) obj5, this.Z, (ll5) obj4, (xq2) obj3, this.j0, (lf1) obj, iT0, this.l0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                lr2.a((fr2) obj5, this.Z, (ll5) obj4, (xq2) obj3, this.j0, (lf1) obj, iT02, this.l0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                oz.A((String) obj5, this.Z, this.j0, (hl3) obj4, (f13) obj3, (lf1) obj, iT03, this.l0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gr2(fr2 fr2Var, boolean z, ll5 ll5Var, xq2 xq2Var, boolean z2, int i, int i2, byte b) {
        this.X = b;
        this.Y = fr2Var;
        this.Z = z;
        this.h0 = ll5Var;
        this.i0 = xq2Var;
        this.j0 = z2;
        this.k0 = i;
        this.l0 = i2;
    }
}
