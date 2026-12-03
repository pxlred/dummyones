package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c16 extends i05 {
    public static final c16 d = new c16(0, 2, 1);

    @Override // defpackage.i05
    public final void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        rs3 rs3Var = (rs3) h21Var.k(1);
        int i = rs3Var != null ? rs3Var.a : 0;
        ov0 ov0Var = (ov0) h21Var.k(0);
        if (i > 0) {
            psVar = new my5(psVar, i);
        }
        ov0Var.s0(psVar, r78Var, fe7Var, g26Var != null ? new ya4(g26Var, r78Var) : null);
    }
}
