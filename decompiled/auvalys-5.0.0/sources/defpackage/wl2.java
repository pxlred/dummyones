package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wl2 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ x46 Y;

    public /* synthetic */ wl2(x46 x46Var, int i) {
        this.X = (byte) 4;
        this.Y = x46Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        dj9 dj9Var = dj9.a;
        x46 x46Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ah.m(x46Var, b33Var, 0);
                    break;
                }
            case 1:
                int iIntValue2 = num.intValue();
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    ll5 ll5VarE0 = rr5.e0(il5Var, x46Var);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarE0);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, b85VarC);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB);
                    gf8.v(8, 6, b33Var2, null);
                    b33Var2.q(true);
                    break;
                }
            case 2:
                int iIntValue3 = num.intValue();
                b33 b33Var3 = (b33) lf1Var;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    ah.m(x46Var, b33Var3, 0);
                    break;
                }
            case 3:
                int iIntValue4 = num.intValue();
                b33 b33Var4 = (b33) lf1Var;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b33Var4.V();
                    break;
                } else {
                    ll5 ll5VarE02 = rr5.e0(il5Var, x46Var);
                    b85 b85VarC2 = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM2 = b33Var4.m();
                    ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarE02);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, t.O0, b85VarC2);
                    nl8.B(b33Var4, t.N0, sb6VarM2);
                    nl8.B(b33Var4, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var4);
                    nl8.B(b33Var4, t.M0, ll5VarB2);
                    gf8.v(8, 6, b33Var4, null);
                    b33Var4.q(true);
                    break;
                }
            default:
                num.getClass();
                ah.m(x46Var, lf1Var, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ wl2(x46 x46Var, byte b) {
        this.X = b;
        this.Y = x46Var;
    }
}
