package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t01 implements v13 {
    public final /* synthetic */ byte X = 2;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ byte h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t01(ta7 ta7Var, lj3 lj3Var, boolean z, f13 f13Var, int i) {
        this.i0 = ta7Var;
        this.j0 = lj3Var;
        this.Y = z;
        this.Z = f13Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        byte b2 = this.h0;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.j0;
        Object obj4 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(b2 | 1);
                r55.d((String) obj4, this.Y, (ll5) obj3, this.Z, (lf1) obj, iT0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(b2 | 1);
                s38.M((ta7) obj4, (lj3) obj3, this.Y, this.Z, (lf1) obj, iT02);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(1);
                gf8.G((String) obj4, this.Z, (Boolean) obj3, this.Y, (lf1) obj, iT03, this.h0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t01(String str, f13 f13Var, Boolean bool, boolean z, int i, int i2) {
        this.i0 = str;
        this.Z = f13Var;
        this.j0 = bool;
        this.Y = z;
        this.h0 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t01(String str, boolean z, ll5 ll5Var, f13 f13Var, int i) {
        this.i0 = str;
        this.Y = z;
        this.j0 = ll5Var;
        this.Z = f13Var;
        this.h0 = i;
    }
}
