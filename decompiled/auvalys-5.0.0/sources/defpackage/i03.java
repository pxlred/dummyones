package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class i03 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ long Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ w13 i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ i03(v13 v13Var, ce1 ce1Var, v13 v13Var2, long j, long j2) {
        this.h0 = v13Var;
        this.i0 = ce1Var;
        this.j0 = v13Var2;
        this.Y = j;
        this.Z = j2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.j0;
        w13 w13Var = this.i0;
        Object obj4 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                tt3.d0((pj8) obj4, (f13) w13Var, this.Y, (b89) obj3, this.Z, (lf1) obj, o42.t0(391));
                break;
            default:
                v13 v13Var = (v13) obj4;
                ce1 ce1Var = (ce1) w13Var;
                v13 v13Var2 = (v13) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    st3.d(z69.a.a(rr5.Q(1, b33Var)), rw.Y(969655473, new l88(v13Var, ce1Var, v13Var2, rr5.Q(9, b33Var), this.Y, this.Z), b33Var), b33Var, 56);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ i03(pj8 pj8Var, f13 f13Var, long j, b89 b89Var, long j2, int i) {
        this.h0 = pj8Var;
        this.i0 = f13Var;
        this.Y = j;
        this.j0 = b89Var;
        this.Z = j2;
    }
}
