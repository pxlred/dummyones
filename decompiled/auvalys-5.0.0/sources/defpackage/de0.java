package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class de0 {
    public static final tq5 a = b(true);
    public static final tq5 b = b(false);
    public static final fe0 c = new fe0(t.j0, false);
    public static final th d = th.e;

    public static final void a(ll5 ll5Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-211209833);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            int iHashCode = Long.hashCode(b33Var.U);
            ll5 ll5VarB = bi1.B(b33Var, ll5Var);
            sb6 sb6VarM = b33Var.m();
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, d);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new m8(ll5Var, i, b2);
        }
    }

    public static final tq5 b(boolean z) {
        tq5 tq5Var = new tq5(9);
        nb0 nb0Var = t.j0;
        tq5Var.m(nb0Var, new fe0(nb0Var, z));
        nb0 nb0Var2 = t.k0;
        tq5Var.m(nb0Var2, new fe0(nb0Var2, z));
        nb0 nb0Var3 = t.l0;
        tq5Var.m(nb0Var3, new fe0(nb0Var3, z));
        nb0 nb0Var4 = t.m0;
        tq5Var.m(nb0Var4, new fe0(nb0Var4, z));
        nb0 nb0Var5 = t.n0;
        tq5Var.m(nb0Var5, new fe0(nb0Var5, z));
        nb0 nb0Var6 = t.o0;
        tq5Var.m(nb0Var6, new fe0(nb0Var6, z));
        nb0 nb0Var7 = t.p0;
        tq5Var.m(nb0Var7, new fe0(nb0Var7, z));
        nb0 nb0Var8 = t.q0;
        tq5Var.m(nb0Var8, new fe0(nb0Var8, z));
        nb0 nb0Var9 = t.r0;
        tq5Var.m(nb0Var9, new fe0(nb0Var9, z));
        return tq5Var;
    }

    public static final b85 c(qd qdVar, boolean z) {
        b85 b85Var = (b85) (z ? a : b).g(qdVar);
        return b85Var == null ? new fe0(qdVar, z) : b85Var;
    }

    public static final void d(td6 td6Var, ud6 ud6Var, x75 x75Var, y64 y64Var, int i, int i2, qd qdVar) {
        nb0 nb0Var;
        Object objZ = x75Var.Z();
        ce0 ce0Var = objZ instanceof ce0 ? (ce0) objZ : null;
        td6.z(td6Var, ud6Var, ((ce0Var == null || (nb0Var = ce0Var.s0) == null) ? qdVar : nb0Var).a((ud6Var.X << 32) | (ud6Var.Y & 4294967295L), (i << 32) | (i2 & 4294967295L), y64Var));
    }
}
