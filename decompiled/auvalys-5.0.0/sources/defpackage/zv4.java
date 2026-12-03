package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zv4 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ pj8 Y;

    public /* synthetic */ zv4(pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = pj8Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        pj8 pj8Var = this.Y;
        switch (b) {
            case 0:
                ll5 ll5Var = (ll5) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ll5Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(ll5Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5Var);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    y76.h((List) pj8Var.getValue(), b33Var, 6);
                    b33Var.q(true);
                } else {
                    b33Var.V();
                }
                return dj9.a;
            default:
                e85 e85Var = (e85) obj;
                x75 x75Var = (x75) obj2;
                e85Var.getClass();
                x75Var.getClass();
                ud6 ud6VarS = x75Var.S(((qi1) obj3).a);
                return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new ac4(pj8Var, ud6VarS, (byte) 13));
        }
    }
}
