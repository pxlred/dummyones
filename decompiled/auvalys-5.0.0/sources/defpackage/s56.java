package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s56 implements v13 {
    public final /* synthetic */ byte X = 2;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ byte h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s56(sp5 sp5Var, f13 f13Var, f13 f13Var2, boolean z, f13 f13Var3, int i, int i2) {
        this.i0 = sp5Var;
        this.Z = f13Var;
        this.j0 = f13Var2;
        this.Y = z;
        this.k0 = f13Var3;
        this.h0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.k0;
        Object obj4 = this.j0;
        Object obj5 = this.Z;
        Object obj6 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(1);
                a66.e((sp5) obj6, (f13) obj5, (f13) obj4, this.Y, (f13) obj3, (lf1) obj, iT0, this.h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(this.h0 | 1);
                s38.U((ta7) obj6, (v87) obj4, (lj3) obj3, this.Y, (f13) obj5, (lf1) obj, iT02);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(1);
                am7.e((String) obj6, (String) obj5, (hl3) obj4, (String) obj3, this.Y, (lf1) obj, iT03, this.h0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s56(ta7 ta7Var, v87 v87Var, lj3 lj3Var, boolean z, f13 f13Var, int i) {
        this.i0 = ta7Var;
        this.j0 = v87Var;
        this.k0 = lj3Var;
        this.Y = z;
        this.Z = f13Var;
        this.h0 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s56(String str, String str2, hl3 hl3Var, String str3, boolean z, int i, int i2) {
        this.i0 = str;
        this.Z = str2;
        this.j0 = hl3Var;
        this.k0 = str3;
        this.Y = z;
        this.h0 = i2;
    }
}
