package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o16 extends i05 {
    public static final o16 e;
    public static final o16 f;
    public static final o16 g;
    public static final o16 h;
    public final /* synthetic */ byte d;

    static {
        int i = 1;
        e = new o16(i, 2, (byte) 0);
        int i2 = 1;
        f = new o16(i2, i2, (byte) 1);
        g = new o16(i, 2, (byte) 2);
        int i3 = 1;
        h = new o16(i3, i3, (byte) 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o16(int i, int i2, byte b) {
        super(i, i2, (byte) 1);
        this.d = b;
    }

    @Override // defpackage.i05
    public final void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        switch (this.d) {
            case 0:
                Object objA = ((f13) h21Var.k(0)).a();
                w23 w23Var = (w23) h21Var.k(1);
                int iJ = h21Var.j(0);
                w23Var.getClass();
                r78Var.T(r78Var.c(w23Var), objA);
                psVar.j(iJ, objA);
                psVar.d(objA);
                break;
            case 1:
                w23 w23Var2 = (w23) h21Var.k(0);
                int iJ2 = h21Var.j(0);
                psVar.i();
                w23Var2.getClass();
                psVar.a(iJ2, r78Var.C(r78Var.c(w23Var2)));
                break;
            case 2:
                Object objK = h21Var.k(0);
                w23 w23Var3 = (w23) h21Var.k(1);
                int iJ3 = h21Var.j(0);
                if (objK instanceof he7) {
                    fe7Var.h((he7) objK);
                }
                Object objJ = r78Var.J(r78Var.c(w23Var3), iJ3, objK);
                if (!(objJ instanceof he7)) {
                    if (objJ instanceof zb7) {
                        ((zb7) objJ).d();
                        break;
                    }
                } else {
                    fe7Var.e((he7) objJ);
                    break;
                }
                break;
            default:
                Object objK2 = h21Var.k(0);
                int iJ4 = h21Var.j(0);
                if (objK2 instanceof he7) {
                    fe7Var.h((he7) objK2);
                }
                Object objJ2 = r78Var.J(r78Var.t, iJ4, objK2);
                if (!(objJ2 instanceof he7)) {
                    if (objJ2 instanceof zb7) {
                        ((zb7) objJ2).d();
                        break;
                    }
                } else {
                    fe7Var.e((he7) objJ2);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.i05
    public w23 b(h21 h21Var) {
        switch (this.d) {
            case 0:
                return (w23) h21Var.k(1);
            case 1:
                return (w23) h21Var.k(0);
            default:
                return super.b(h21Var);
        }
    }
}
