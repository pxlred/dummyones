package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class td4 implements v13 {
    public final /* synthetic */ byte X = 3;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ td4(bq bqVar, h13 h13Var, boolean z, f13 f13Var, f13 f13Var2, int i, int i2) {
        this.Y = bqVar;
        this.j0 = h13Var;
        this.Z = z;
        this.k0 = f13Var;
        this.l0 = f13Var2;
        this.h0 = i;
        this.i0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        Object obj5 = this.j0;
        Object obj6 = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                o42.g((String) obj6, (ll5) obj4, (p08) obj3, (String) obj5, this.Z, (lf1) obj, iT0, this.i0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                a66.i((fl7) obj5, (String) obj6, (hl3) obj4, this.Z, (f13) obj3, (lf1) obj, iT02, this.i0);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                v62.e((bq) obj5, (String) obj6, this.Z, (f13) obj4, (h13) obj3, (lf1) obj, iT03, this.i0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT04 = o42.t0(i | 1);
                v62.a((bq) obj6, (h13) obj5, this.Z, (f13) obj4, (f13) obj3, (lf1) obj, iT04, this.i0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ td4(bq bqVar, String str, boolean z, f13 f13Var, h13 h13Var, int i, int i2) {
        this.j0 = bqVar;
        this.Y = str;
        this.Z = z;
        this.k0 = f13Var;
        this.l0 = h13Var;
        this.h0 = i;
        this.i0 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ td4(fl7 fl7Var, String str, hl3 hl3Var, boolean z, f13 f13Var, int i, int i2) {
        this.j0 = fl7Var;
        this.Y = str;
        this.k0 = hl3Var;
        this.Z = z;
        this.l0 = f13Var;
        this.h0 = i;
        this.i0 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ td4(String str, ll5 ll5Var, p08 p08Var, String str2, boolean z, int i, int i2) {
        this.Y = str;
        this.k0 = ll5Var;
        this.l0 = p08Var;
        this.j0 = str2;
        this.Z = z;
        this.h0 = i;
        this.i0 = i2;
    }
}
