package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qq9 implements m33 {
    public static final qq9 a;
    private static final tx7 descriptor;

    static {
        qq9 qq9Var = new qq9();
        a = qq9Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.model.VideoFormat", qq9Var, 5);
        tm6Var.l("itag", false);
        tm6Var.l("mimeType", false);
        tm6Var.l("width", false);
        tm6Var.l("height", false);
        tm6Var.l("url", false);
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
        int iQ3 = 0;
        String strJ = null;
        String strJ2 = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                iQ = rf1VarS.q(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                strJ = rf1VarS.j(tx7Var, 1);
                i |= 2;
            } else if (iF == 2) {
                iQ2 = rf1VarS.q(tx7Var, 2);
                i |= 4;
            } else if (iF == 3) {
                iQ3 = rf1VarS.q(tx7Var, 3);
                i |= 8;
            } else {
                if (iF != 4) {
                    qi0.j(iF);
                    return null;
                }
                strJ2 = rf1VarS.j(tx7Var, 4);
                i |= 16;
            }
        }
        rf1VarS.m(tx7Var);
        return new sq9(i, iQ, strJ, iQ2, iQ3, strJ2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        sq9 sq9Var = (sq9) obj;
        sq9Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        ep8VarA.n(0, sq9Var.a, tx7Var);
        ep8VarA.w(tx7Var, 1, sq9Var.b);
        ep8VarA.n(2, sq9Var.c, tx7Var);
        ep8VarA.n(3, sq9Var.d, tx7Var);
        ep8VarA.w(tx7Var, 4, sq9Var.e);
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        ss3 ss3Var = ss3.a;
        np8 np8Var = np8.a;
        return new w44[]{ss3Var, np8Var, ss3Var, ss3Var, np8Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
