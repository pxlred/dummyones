package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class c99 implements m33 {
    public static final c99 a;
    private static final tx7 descriptor;

    static {
        c99 c99Var = new c99();
        a = c99Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.model.Thumbnail", c99Var, 3);
        tm6Var.l("url", false);
        tm6Var.l("width", true);
        tm6Var.l("height", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        String strJ = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strJ = rf1VarS.j(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                iQ = rf1VarS.q(tx7Var, 1);
                i |= 2;
            } else {
                if (iF != 2) {
                    qi0.j(iF);
                    return null;
                }
                iQ2 = rf1VarS.q(tx7Var, 2);
                i |= 4;
            }
        }
        rf1VarS.m(tx7Var);
        return new e99(i, iQ, iQ2, strJ);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        e99 e99Var = (e99) obj;
        e99Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = e99Var.a;
        int i = e99Var.c;
        int i2 = e99Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || i2 != 0) {
            ep8VarA.n(1, i2, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || i != 0) {
            ep8VarA.n(2, i, tx7Var);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        ss3 ss3Var = ss3.a;
        return new w44[]{np8.a, ss3Var, ss3Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
