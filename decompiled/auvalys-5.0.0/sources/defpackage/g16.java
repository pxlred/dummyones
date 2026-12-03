package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g16 extends i05 {
    public static final g16 d = new g16(0, 2, 1);

    @Override // defpackage.i05
    public final void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        int i;
        rs3 rs3Var = (rs3) h21Var.k(0);
        int iC = r78Var.c((w23) h21Var.k(1));
        if (r78Var.t >= iC) {
            pf1.a("Check failed");
        }
        o32.V(r78Var, psVar, iC);
        int i2 = r78Var.t;
        int iD = r78Var.v;
        while (iD >= 0 && !r78Var.x(iD)) {
            iD = r78Var.D(iD, r78Var.b);
        }
        int iT = iD + 1;
        int iK = 0;
        while (iT < i2) {
            if (r78Var.u(i2, iT)) {
                if (r78Var.x(iT)) {
                    iK = 0;
                }
                iT++;
            } else {
                iK += r78Var.x(iT) ? 1 : r78Var.b[(r78Var.q(iT) * 5) + 1] & 67108863;
                iT += r78Var.t(iT);
            }
        }
        while (true) {
            i = r78Var.t;
            if (i >= iC) {
                break;
            }
            if (r78Var.u(iC, i)) {
                int i3 = r78Var.t;
                if (i3 < r78Var.u && (r78Var.b[(r78Var.q(i3) * 5) + 1] & 1073741824) != 0) {
                    psVar.d(r78Var.C(r78Var.t));
                    iK = 0;
                }
                r78Var.O();
            } else {
                iK += r78Var.K();
            }
        }
        if (i != iC) {
            pf1.a("Check failed");
        }
        rs3Var.a = iK;
    }
}
