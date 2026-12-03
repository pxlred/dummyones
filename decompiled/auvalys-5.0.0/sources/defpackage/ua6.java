package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ua6 implements m33 {
    public static final ua6 a;
    private static final tx7 descriptor;

    static {
        ua6 ua6Var = new ua6();
        a = ua6Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.account.auvalys.PendingLogin", ua6Var, 3);
        tm6Var.l("state", false);
        tm6Var.l("verifier", false);
        tm6Var.l("at", false);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        long jD = 0;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strJ = rf1VarS.j(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                strJ2 = rf1VarS.j(tx7Var, 1);
                i |= 2;
            } else {
                if (iF != 2) {
                    qi0.j(iF);
                    return null;
                }
                jD = rf1VarS.D(tx7Var, 2);
                i |= 4;
            }
        }
        rf1VarS.m(tx7Var);
        return new wa6(i, jD, strJ, strJ2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        wa6 wa6Var = (wa6) obj;
        wa6Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        ep8VarA.w(tx7Var, 0, wa6Var.a);
        ep8VarA.w(tx7Var, 1, wa6Var.b);
        ep8VarA.p(tx7Var, 2, wa6Var.c);
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, qy4.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
