package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ep {
    public static final g76 a;

    static {
        ge2 ge2Var = ge2.X;
        a = new g76(ge2Var, ge2Var);
    }

    public static final void a(cp cpVar, List list, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1794596951);
        int i2 = (i & 6) == 0 ? (b33Var.g(cpVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= b33Var.i(list) ? 32 : 16;
        }
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                bp bpVar = (bp) list.get(i3);
                x13 x13Var = (x13) bpVar.a;
                int i4 = bpVar.b;
                int i5 = bpVar.c;
                Object objP = b33Var.P();
                if (objP == kf1.a) {
                    objP = th.d;
                    b33Var.k0(objP);
                }
                b85 b85Var = (b85) objP;
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, il5.b);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(p74.W0);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, t.O0, b85Var);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                x13Var.d(cpVar.subSequence(i4, i5).Y, b33Var, 0);
                b33Var.q(true);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(cpVar, list, i, (byte) 3);
        }
    }
}
