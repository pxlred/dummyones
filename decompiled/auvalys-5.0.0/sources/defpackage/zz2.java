package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zz2 implements v13 {
    public final /* synthetic */ byte X = 2;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    public /* synthetic */ zz2(zt5 zt5Var, boolean z, pj8 pj8Var, boolean z2, f13 f13Var, lx8 lx8Var, ll5 ll5Var, int i) {
        this.i0 = zt5Var;
        this.Y = z;
        this.j0 = pj8Var;
        this.Z = z2;
        this.k0 = f13Var;
        this.l0 = lx8Var;
        this.m0 = ll5Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        Object obj3 = this.m0;
        Object obj4 = this.l0;
        Object obj5 = this.k0;
        Object obj6 = this.j0;
        Object obj7 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                tt3.o((th6) obj7, (ej6) obj6, (fc5) obj5, this.Y, this.Z, (ai6) obj4, (u15) obj3, (lf1) obj, iT0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                ot5.c((zt5) obj7, this.Y, (pj8) obj6, this.Z, (f13) obj5, (lx8) obj4, (ll5) obj3, (lf1) obj, iT02);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                v62.d((String) obj7, (String) obj6, (String) obj5, this.Y, (f13) obj4, (f13) obj3, this.Z, (lf1) obj, iT03);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ zz2(th6 th6Var, ej6 ej6Var, fc5 fc5Var, boolean z, boolean z2, ai6 ai6Var, u15 u15Var, int i) {
        this.i0 = th6Var;
        this.j0 = ej6Var;
        this.k0 = fc5Var;
        this.Y = z;
        this.Z = z2;
        this.l0 = ai6Var;
        this.m0 = u15Var;
        this.h0 = i;
    }

    public /* synthetic */ zz2(String str, String str2, String str3, boolean z, f13 f13Var, f13 f13Var2, boolean z2, int i) {
        this.i0 = str;
        this.j0 = str2;
        this.k0 = str3;
        this.Y = z;
        this.l0 = f13Var;
        this.m0 = f13Var2;
        this.Z = z2;
        this.h0 = i;
    }
}
