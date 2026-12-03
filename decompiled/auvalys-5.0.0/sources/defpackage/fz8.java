package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fz8 implements m33 {
    public static final fz8 a;
    private static final tx7 descriptor;

    static {
        fz8 fz8Var = new fz8();
        a = fz8Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.temu.TasteLink", fz8Var, 2);
        tm6Var.l("n", false);
        tm6Var.l("w", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        int iQ = 0;
        String strJ = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strJ = rf1VarS.j(tx7Var, 0);
                i |= 1;
            } else {
                if (iF != 1) {
                    qi0.j(iF);
                    return null;
                }
                iQ = rf1VarS.q(tx7Var, 1);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new hz8(i, iQ, strJ);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        hz8 hz8Var = (hz8) obj;
        hz8Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = hz8Var.a;
        int i = hz8Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || i != 1) {
            ep8VarA.n(1, i, tx7Var);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{np8.a, ss3.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
