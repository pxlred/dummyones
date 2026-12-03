package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class l88 implements v13 {
    public final /* synthetic */ byte X = 2;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ long j0;
    public final /* synthetic */ long k0;

    public /* synthetic */ l88(c21 c21Var, u45 u45Var, long j, long j2, ll5 ll5Var, h13 h13Var, int i) {
        this.Z = c21Var;
        this.h0 = u45Var;
        this.j0 = j;
        this.k0 = j2;
        this.Y = ll5Var;
        this.i0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.i0;
        Object obj4 = this.Y;
        Object obj5 = this.h0;
        Object obj6 = this.Z;
        switch (b) {
            case 0:
                v13 v13Var = (v13) obj6;
                ce1 ce1Var = (ce1) obj4;
                v13 v13Var2 = (v13) obj5;
                b89 b89Var = (b89) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    b33Var.b0(-168956728);
                    b33Var.b0(-942207887);
                    x32.b(ce1Var, v13Var, v13Var2, b89Var, this.j0, this.k0, b33Var, 0);
                    b33Var.q(false);
                    b33Var.q(false);
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                x32.b((ce1) obj4, (v13) obj6, (v13) obj5, (b89) obj3, this.j0, this.k0, (lf1) obj, o42.t0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                s38.e0((c21) obj6, (u45) obj5, this.j0, this.k0, (ll5) obj4, (h13) obj3, (lf1) obj, o42.t0(24585));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ l88(ce1 ce1Var, v13 v13Var, v13 v13Var2, b89 b89Var, long j, long j2, int i) {
        this.Y = ce1Var;
        this.Z = v13Var;
        this.h0 = v13Var2;
        this.i0 = b89Var;
        this.j0 = j;
        this.k0 = j2;
    }

    public /* synthetic */ l88(v13 v13Var, ce1 ce1Var, v13 v13Var2, b89 b89Var, long j, long j2) {
        this.Z = v13Var;
        this.Y = ce1Var;
        this.h0 = v13Var2;
        this.i0 = b89Var;
        this.j0 = j;
        this.k0 = j2;
    }
}
