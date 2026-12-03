package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q16 extends i05 {
    public static final q16 d = new q16(0, 3, 1);

    @Override // defpackage.i05
    public final void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        ya4 ya4Var;
        o78 o78Var = (o78) h21Var.k(1);
        w23 w23Var = (w23) h21Var.k(0);
        qq2 qq2Var = (qq2) h21Var.k(2);
        r78 r78VarF = o78Var.f();
        if (g26Var != null) {
            try {
                ya4Var = new ya4(g26Var, r78Var);
            } catch (Throwable th) {
                r78VarF.e(false);
                throw th;
            }
        } else {
            ya4Var = null;
        }
        if (!qq2Var.g.X()) {
            pf1.a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        qq2Var.f.W(psVar, r78VarF, fe7Var, ya4Var);
        r78VarF.e(true);
        r78Var.d();
        w23Var.getClass();
        r78Var.z(o78Var, o78Var.a(w23Var));
        r78Var.j();
    }
}
