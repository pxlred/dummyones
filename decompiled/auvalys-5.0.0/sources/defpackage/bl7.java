package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class bl7 {
    public static final rb2 a = new rb2(new e87((byte) 19), (byte) 0);

    public static final void a(bq bqVar, th6 th6Var, ce1 ce1Var, lf1 lf1Var, int i) {
        bqVar.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1951298189);
        byte b = 16;
        int i2 = (b33Var.i(bqVar) ? 4 : 2) | i | (b33Var.i(th6Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            boolean z = (i2 & 112) == 32 || b33Var.i(th6Var);
            Object objP = b33Var.P();
            ek1 ek1Var = null;
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new hr(th6Var, ek1Var, b);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, th6Var);
            boolean z2 = (i2 & 14) == 4 || b33Var.g(bqVar);
            Object objP2 = b33Var.P();
            if (z2 || objP2 == zh0Var) {
                a76 a76VarE = bqVar.a().E();
                ss2 ss2Var = new ss2(w02.U(w22.p(t32.r(a76VarE.a, new String[]{"song"}, new r46((byte) 8)), t32.r(a76VarE.a, new String[]{"song"}, new r46((byte) 9)), bqVar.a().p().a(), new vd3(4, null, (byte) 2)), w32.a), new dd(3, null, (byte) 9), (byte) 1);
                b33Var.k0(ss2Var);
                objP2 = ss2Var;
            }
            st3.d(a.a((dl7) m52.m((js2) objP2, dl7.e, b33Var, 48, 6).getValue()), ce1Var, b33Var, 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4(bqVar, th6Var, ce1Var, i);
        }
    }
}
