package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qq4 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ qq4(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        switch (b) {
            case 0:
                oe0 oe0Var = (oe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Number) obj3).intValue();
                fk6 fk6Var = (fk6) obj5;
                oe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(oe0Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    if (fk6Var.d != null) {
                        b33Var.b0(-1143023523);
                        gf8.D(fk6Var.d, oe0Var.b(), 8.0f, null, b33Var, 384, 8);
                    } else {
                        b33Var.b0(-1143021157);
                        c30 c30Var = uq4.a;
                        gf8.q((List) ((pj8) obj4).getValue(), oe0Var.b(), 8.0f, null, b33Var, 384, 8);
                    }
                    b33Var.q(false);
                    break;
                }
            case 1:
                oe0 oe0Var2 = (oe0) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                fk6 fk6Var2 = (fk6) obj5;
                oe0Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(oe0Var2) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else if (fk6Var2.d == null) {
                    b33Var2.b0(509331019);
                    gf8.q((List) ((pj8) obj4).getValue(), oe0Var2.b(), 12.0f, null, b33Var2, 384, 8);
                    b33Var2.q(false);
                    break;
                } else {
                    b33Var2.b0(509327341);
                    gf8.D(fk6Var2.d, oe0Var2.b(), 12.0f, null, b33Var2, 384, 8);
                    b33Var2.q(false);
                    break;
                }
            default:
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    sp8.c(((v29) obj5).b, (Map) obj4, b33Var3, 0);
                    break;
                }
        }
        return dj9Var;
    }
}
