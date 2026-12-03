package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ak1 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ int Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ ak1(int i, boolean z, f13 f13Var, f13 f13Var2, f13 f13Var3, String str, f13 f13Var4, int i2) {
        this.Y = i;
        this.Z = z;
        this.h0 = f13Var;
        this.j0 = f13Var2;
        this.k0 = f13Var3;
        this.i0 = str;
        this.l0 = f13Var4;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        int i = this.Y;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        Object obj5 = this.j0;
        Object obj6 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                bk1.c((String) obj6, this.Z, (uj1) obj5, (ll5) obj4, (x13) obj3, this.h0, (lf1) obj, iT0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(24577);
                o42.C(this.Y, this.Z, this.h0, (f13) obj5, (f13) obj4, (String) obj6, (f13) obj3, (lf1) obj, iT02);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                ps7.n((tr7) obj6, (ny3) obj5, (x46) obj4, (wp7) obj3, this.Z, this.h0, (lf1) obj, iT03);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ak1(tr7 tr7Var, ny3 ny3Var, x46 x46Var, wp7 wp7Var, boolean z, f13 f13Var, int i) {
        this.i0 = tr7Var;
        this.j0 = ny3Var;
        this.k0 = x46Var;
        this.l0 = wp7Var;
        this.Z = z;
        this.h0 = f13Var;
        this.Y = i;
    }

    public /* synthetic */ ak1(String str, boolean z, uj1 uj1Var, ll5 ll5Var, x13 x13Var, f13 f13Var, int i) {
        this.i0 = str;
        this.Z = z;
        this.j0 = uj1Var;
        this.k0 = ll5Var;
        this.l0 = x13Var;
        this.h0 = f13Var;
        this.Y = i;
    }
}
