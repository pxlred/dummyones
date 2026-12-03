package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class c03 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ bq Y;
    public final /* synthetic */ fc5 Z;
    public final /* synthetic */ ai6 h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ h13 j0;

    public /* synthetic */ c03(bq bqVar, fc5 fc5Var, ai6 ai6Var, boolean z, h13 h13Var, int i) {
        this.Y = bqVar;
        this.Z = fc5Var;
        this.h0 = ai6Var;
        this.i0 = z;
        this.j0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    fc5 fc5Var = this.Z;
                    if (fc5Var != null) {
                        b33Var.b0(-183877391);
                        tt3.y(this.Y, fc5Var, this.h0, this.i0, this.j0, b33Var, 8);
                    } else {
                        b33Var.b0(-1405189539);
                    }
                    b33Var.q(false);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                tt3.y(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj, o42.t0(9));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ c03(fc5 fc5Var, bq bqVar, ai6 ai6Var, boolean z, h13 h13Var) {
        this.Z = fc5Var;
        this.Y = bqVar;
        this.h0 = ai6Var;
        this.i0 = z;
        this.j0 = h13Var;
    }
}
