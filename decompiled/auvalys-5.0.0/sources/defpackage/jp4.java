package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jp4 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ String Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ short i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jp4(String str, hl3 hl3Var, boolean z, ll5 ll5Var, f13 f13Var, int i) {
        this.Y = str;
        this.j0 = hl3Var;
        this.Z = z;
        this.k0 = ll5Var;
        this.h0 = f13Var;
        this.i0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        short s = this.i0;
        Object obj3 = this.k0;
        Object obj4 = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(s | 1);
                y32.d(this.Z, this.Y, (h13) obj4, this.h0, (f13) obj3, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(s | 1);
                uq4.a(this.Y, (hl3) obj4, this.Z, (ll5) obj3, this.h0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jp4(boolean z, String str, h13 h13Var, f13 f13Var, f13 f13Var2, int i) {
        this.Z = z;
        this.Y = str;
        this.j0 = h13Var;
        this.h0 = f13Var;
        this.k0 = f13Var2;
        this.i0 = i;
    }
}
