package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b26 extends i05 {
    public static final b26 d = new b26(1, 0, 2);

    @Override // defpackage.i05
    public final void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        int iJ = h21Var.j(0);
        int i = r78Var.v;
        int iM = r78Var.M(r78Var.q(i), r78Var.b);
        int iF = r78Var.f(r78Var.q(i + 1), r78Var.b);
        for (int iMax = Math.max(iM, iF - iJ); iMax < iF; iMax++) {
            Object obj = r78Var.c[r78Var.g(iMax)];
            if (obj instanceof he7) {
                fe7Var.e((he7) obj);
            } else if (obj instanceof zb7) {
                ((zb7) obj).d();
            }
        }
        if (iJ <= 0) {
            pf1.a("Check failed");
        }
        int i2 = r78Var.v;
        int iM2 = r78Var.M(r78Var.q(i2), r78Var.b);
        int iF2 = r78Var.f(r78Var.q(i2 + 1), r78Var.b) - iJ;
        if (iF2 < iM2) {
            pf1.a("Check failed");
        }
        r78Var.I(iF2, iJ, i2);
        int i3 = r78Var.i;
        if (i3 >= iM2) {
            r78Var.i = i3 - iJ;
        }
    }
}
