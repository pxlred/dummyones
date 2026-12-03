package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lb2 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ b91 Y;
    public final /* synthetic */ en5 Z;
    public final /* synthetic */ u08 h0;
    public final /* synthetic */ rh9 i0;
    public final /* synthetic */ v13 j0;

    public /* synthetic */ lb2(b91 b91Var, en5 en5Var, u08 u08Var, rh9 rh9Var, v13 v13Var, int i) {
        this.X = (byte) 2;
        this.Y = b91Var;
        this.Z = en5Var;
        this.h0 = u08Var;
        this.i0 = rh9Var;
        this.j0 = v13Var;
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
                    j75.a(this.Y, this.Z, this.h0, this.i0, this.j0, b33Var, 0);
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    b91 b91VarE = this.Y;
                    if (b91VarE == null) {
                        b91VarE = f91.e(0L, 0L, 0L, k75.f(79, 55, 139), 0L, 0L, 0L, 0L, k75.f(74, 68, 88), 0L, 0L, 0L, k75.f(99, 59, 72), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, k75.f(140, 29, 24), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -33558793, 65535);
                    }
                    b91 b91Var = b91VarE;
                    en5 en5Var = this.Z;
                    if (en5Var == null) {
                        en5Var = cn5.a;
                    }
                    en5 en5Var2 = en5Var;
                    u08 u08Var = this.h0;
                    if (u08Var == null) {
                        u08Var = new u08();
                    }
                    u08 u08Var2 = u08Var;
                    rh9 rh9Var = this.i0;
                    if (rh9Var == null) {
                        rh9Var = new rh9();
                    }
                    j75.b(b91Var, en5Var2, u08Var2, rh9Var, this.j0, b33Var2, 0);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                j75.a(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ lb2(b91 b91Var, en5 en5Var, u08 u08Var, rh9 rh9Var, v13 v13Var, byte b) {
        this.X = b;
        this.Y = b91Var;
        this.Z = en5Var;
        this.h0 = u08Var;
        this.i0 = rh9Var;
        this.j0 = v13Var;
    }
}
