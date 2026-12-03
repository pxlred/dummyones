package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ia1 {
    public static final ka1 a = new ka1(rw.e, t.v0);

    public static final ka1 a(at atVar, lb0 lb0Var, lf1 lf1Var, int i) {
        if (atVar.equals(rw.e) && lb0Var.equals(t.v0)) {
            b33 b33Var = (b33) lf1Var;
            b33Var.b0(-1446604504);
            b33Var.q(false);
            return a;
        }
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.b0(-1446550657);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && b33Var2.g(atVar)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !b33Var2.g(lb0Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objP = b33Var2.P();
        if (z3 || objP == kf1.a) {
            objP = new ka1(atVar, lb0Var);
            b33Var2.k0(objP);
        }
        ka1 ka1Var = (ka1) objP;
        b33Var2.q(false);
        return ka1Var;
    }
}
