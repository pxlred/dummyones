package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class go implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ ll5 Z;
    public final /* synthetic */ vf2 h0;
    public final /* synthetic */ zj2 i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ ce1 k0;
    public final /* synthetic */ int l0;

    public /* synthetic */ go(boolean z, ll5 ll5Var, vf2 vf2Var, zj2 zj2Var, String str, ce1 ce1Var, int i, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = ll5Var;
        this.h0 = vf2Var;
        this.i0 = zj2Var;
        this.j0 = str;
        this.k0 = ce1Var;
        this.l0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.l0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                mj7.G(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                mj7.I(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }
}
