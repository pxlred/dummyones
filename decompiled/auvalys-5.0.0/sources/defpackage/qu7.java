package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qu7 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ pv7 Y;
    public final /* synthetic */ hw7 Z;
    public final /* synthetic */ ce1 h0;

    public /* synthetic */ qu7(pv7 pv7Var, hw7 hw7Var, ce1 ce1Var) {
        this.Y = pv7Var;
        this.Z = hw7Var;
        this.h0 = ce1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ce1 ce1Var = this.h0;
        hw7 hw7Var = this.Z;
        pv7 pv7Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    st3.d(iw7.a.a(hw7Var), rw.Y(1199015344, new lb1(ce1Var, pv7Var), b33Var), b33Var, 56);
                    break;
                }
            default:
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    s38.n(pv7Var, rw.Y(201187952, new qu7(hw7Var, ce1Var, pv7Var), b33Var2), b33Var2, 48);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ qu7(hw7 hw7Var, ce1 ce1Var, pv7 pv7Var) {
        this.Z = hw7Var;
        this.h0 = ce1Var;
        this.Y = pv7Var;
    }
}
