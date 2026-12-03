package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class l27 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ byte Y;
    public final /* synthetic */ hl3 Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ w13 l0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l27(aj0 aj0Var, du6 du6Var, x31 x31Var, int i, h13 h13Var, hl3 hl3Var, boolean z, int i2) {
        this.i0 = aj0Var;
        this.j0 = du6Var;
        this.k0 = x31Var;
        this.Y = i;
        this.l0 = h13Var;
        this.Z = hl3Var;
        this.h0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        w13 w13Var = this.l0;
        Object obj3 = this.k0;
        Object obj4 = this.j0;
        Object obj5 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(1);
                o32.i(this.Z, (String) obj5, this.h0, (ll5) obj3, (String) obj4, (f13) w13Var, (lf1) obj, iT0, this.Y);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(24577);
                am7.l((aj0) obj5, (du6) obj4, (x31) obj3, this.Y, (h13) w13Var, this.Z, this.h0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l27(hl3 hl3Var, String str, boolean z, ll5 ll5Var, String str2, f13 f13Var, int i, int i2) {
        this.Z = hl3Var;
        this.i0 = str;
        this.h0 = z;
        this.k0 = ll5Var;
        this.j0 = str2;
        this.l0 = f13Var;
        this.Y = i2;
    }
}
