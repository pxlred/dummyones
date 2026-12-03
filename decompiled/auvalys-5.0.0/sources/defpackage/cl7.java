package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class cl7 {
    public static final el7 a = new el7(rw.c, t.s0);

    public static final el7 a(xs xsVar, mb0 mb0Var, lf1 lf1Var, int i) {
        if (xsVar.equals(rw.c) && tt3.o0(mb0Var, t.s0)) {
            b33 b33Var = (b33) lf1Var;
            b33Var.b0(-1073830487);
            b33Var.q(false);
            return a;
        }
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.b0(-1073779616);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && b33Var2.g(xsVar)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !b33Var2.g(mb0Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objP = b33Var2.P();
        if (z3 || objP == kf1.a) {
            objP = new el7(xsVar, mb0Var);
            b33Var2.k0(objP);
        }
        el7 el7Var = (el7) objP;
        b33Var2.q(false);
        return el7Var;
    }
}
