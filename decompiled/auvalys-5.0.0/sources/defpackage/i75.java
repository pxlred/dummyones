package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class i75 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ rh9 Y;
    public final /* synthetic */ v13 Z;

    public /* synthetic */ i75(rh9 rh9Var, v13 v13Var, byte b) {
        this.X = b;
        this.Y = rh9Var;
        this.Z = v13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        v13 v13Var = this.Z;
        rh9 rh9Var = this.Y;
        byte b2 = 1;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    pt6.a(rw.Y(-241536773, new i75(rh9Var, v13Var, b2), b33Var), b33Var, 6);
                    break;
                }
            default:
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    z69.a(rh9Var.j, v13Var, b33Var2, 0);
                    break;
                }
        }
        return dj9Var;
    }
}
