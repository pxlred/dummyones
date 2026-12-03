package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ma7 implements x13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ long Y;
    public final /* synthetic */ b89 Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ ma7(long j, b89 b89Var, v13 v13Var) {
        this.Y = j;
        this.Z = b89Var;
        this.h0 = v13Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = 0;
        Object obj4 = this.h0;
        switch (b) {
            case 0:
                List list = (List) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ut2) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(1 & iIntValue, (iIntValue & 17) != 16)) {
                    for (Object obj5 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            r55.l0();
                            throw null;
                        }
                        String strM = (String) obj5;
                        if (i != 0) {
                            strM = u06.m("  ·  ", strM);
                        }
                        z69.b(strM, null, this.Y, 0L, null, 0L, null, 0L, 0, false, 1, 0, this.Z, b33Var, 0, 27648, 106490);
                        i = i2;
                    }
                } else {
                    b33Var.V();
                }
                return dj9Var;
            default:
                v13 v13Var = (v13) obj4;
                ll5 ll5Var = (ll5) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(ll5Var) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5Var);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(p74.W0);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, b85VarC);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB);
                    nl8.d(this.Y, this.Z, v13Var, b33Var2, 0);
                    b33Var2.q(true);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
        }
    }

    public /* synthetic */ ma7(List list, long j, b89 b89Var) {
        this.h0 = list;
        this.Y = j;
        this.Z = b89Var;
    }
}
