package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xj6 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ fk6 Y;
    public final /* synthetic */ pj8 Z;

    public /* synthetic */ xj6(fk6 fk6Var, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = fk6Var;
        this.Z = pj8Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        pj8 pj8Var = this.Z;
        fk6 fk6Var = this.Y;
        switch (b) {
            case 0:
                oe0 oe0Var = (oe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                oe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(oe0Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else if (fk6Var.d == null) {
                    b33Var.b0(904748119);
                    gf8.q((List) pj8Var.getValue(), oe0Var.b(), 8.0f, null, b33Var, 384, 8);
                    b33Var.q(false);
                    break;
                } else {
                    b33Var.b0(904744217);
                    gf8.D(fk6Var.d, oe0Var.b(), 8.0f, null, b33Var, 384, 8);
                    b33Var.q(false);
                    break;
                }
            default:
                ll5 ll5Var = (ll5) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ll5Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(ll5Var) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else if (fk6Var.d == null) {
                    b33Var2.b0(-1665882604);
                    o42.v((List) pj8Var.getValue(), ll5Var, hk7.b(10.0f), fk6Var.a, null, 0.0f, b33Var2, (iIntValue2 << 3) & 112, 48);
                    b33Var2.q(false);
                    break;
                } else {
                    b33Var2.b0(-1665885726);
                    o42.g(fk6Var.d, ll5Var, hk7.b(10.0f), fk6Var.a, false, b33Var2, (iIntValue2 << 3) & 112, 16);
                    b33Var2.q(false);
                    break;
                }
        }
        return dj9Var;
    }
}
