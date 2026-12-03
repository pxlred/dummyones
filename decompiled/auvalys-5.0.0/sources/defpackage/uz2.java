package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uz2 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ int i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ uz2(ej6 ej6Var, th6 th6Var, boolean z, boolean z2, boolean z3, int i) {
        this.j0 = ej6Var;
        this.k0 = th6Var;
        this.Y = z;
        this.Z = z2;
        this.h0 = z3;
        this.i0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.i0;
        Object obj3 = this.k0;
        Object obj4 = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                tt3.R((ej6) obj4, (th6) obj3, this.Y, this.Z, this.h0, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                s38.O((String) obj4, this.Y, this.Z, this.h0, (f13) obj3, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ uz2(String str, boolean z, boolean z2, boolean z3, f13 f13Var, int i) {
        this.j0 = str;
        this.Y = z;
        this.Z = z2;
        this.h0 = z3;
        this.k0 = f13Var;
        this.i0 = i;
    }
}
