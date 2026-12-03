package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zn3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;

    public /* synthetic */ zn3(int i, byte b) {
        this.X = b;
        this.Y = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Y;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                e86 e86Var = bo3.a;
                bo3.b(new xn3((String) obj2, iIntValue / i));
                break;
            case 1:
                lf1 lf1Var = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ll5 ll5VarM = l68.m(il5.b, 28.0f);
                    fk7 fk7Var = hk7.a;
                    de0.a(bi1.j(bi1.h(rr5.B(ll5VarM, fk7Var), i << 32, oz.z), 1.0f, ((k76) b33Var.k(i89.a)).d, fk7Var), b33Var, 0);
                    break;
                }
            case 2:
                ((Integer) obj2).getClass();
                ky3.j(i, o42.t0(1), (lf1) obj);
                break;
            case 3:
                ((Integer) obj2).getClass();
                sg0.C(i, o42.t0(1), (lf1) obj);
                break;
            case 4:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    sg0.x(String.valueOf(i), b33Var2, 0);
                    break;
                }
            case 5:
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    if (i > 0) {
                        b33Var3.b0(1750741804);
                        sg0.C(i, 0, b33Var3);
                    } else {
                        b33Var3.b0(-1561558741);
                    }
                    b33Var3.q(false);
                    break;
                }
            case 6:
                ((Integer) obj2).getClass();
                ju4.b(i, o42.t0(1), (lf1) obj);
                break;
            case 7:
                ((Integer) obj2).getClass();
                yq6.j(i, o42.t0(1), (lf1) obj);
                break;
            case 8:
                ((Integer) obj2).getClass();
                yq6.i(i, o42.t0(1), (lf1) obj);
                break;
            case 9:
                ((Integer) obj2).getClass();
                v62.s(i, o42.t0(1), (lf1) obj);
                break;
            default:
                ((Integer) obj2).getClass();
                l80.g(i, o42.t0(1), (lf1) obj);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ zn3(int i, int i2, byte b) {
        this.X = b;
        this.Y = i;
    }
}
