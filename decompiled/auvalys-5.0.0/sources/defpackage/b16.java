package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b16 extends i05 {
    public static final b16 d = new b16(0, 2, 1);

    @Override // defpackage.i05
    public final void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        w23 w23Var = (w23) h21Var.k(0);
        Object objK = h21Var.k(1);
        if (objK instanceof he7) {
            fe7Var.h((he7) objK);
        }
        if (r78Var.n != 0) {
            pf1.a("Can only append a slot if not current inserting");
        }
        int i = r78Var.i;
        int i2 = r78Var.j;
        int iC = r78Var.c(w23Var);
        int iF = r78Var.f(r78Var.q(iC + 1), r78Var.b);
        r78Var.i = iF;
        r78Var.j = iF;
        r78Var.w(1, iC);
        if (i >= iF) {
            i++;
            i2++;
        }
        r78Var.c[iF] = objK;
        r78Var.i = i;
        r78Var.j = i2;
    }
}
