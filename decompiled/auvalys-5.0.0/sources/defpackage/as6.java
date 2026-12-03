package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class as6 implements m33 {
    public static final as6 a;
    private static final tx7 descriptor;

    static {
        as6 as6Var = new as6();
        a = as6Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.poster.PosterVideo", as6Var, 6);
        tm6Var.l("uri", false);
        tm6Var.l("durationMs", false);
        tm6Var.l("width", false);
        tm6Var.l("height", false);
        tm6Var.l("hasAudio", false);
        tm6Var.l("startMs", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        boolean zY = false;
        String strJ = null;
        long jD = 0;
        long jD2 = 0;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strJ = rf1VarS.j(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    jD = rf1VarS.D(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iQ = rf1VarS.q(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    iQ2 = rf1VarS.q(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    zY = rf1VarS.y(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    jD2 = rf1VarS.D(tx7Var, 5);
                    i |= 32;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new cs6(i, strJ, jD, iQ, iQ2, zY, jD2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        cs6 cs6Var = (cs6) obj;
        cs6Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = cs6Var.a;
        long j = cs6Var.f;
        ep8VarA.w(tx7Var, 0, str);
        ep8VarA.p(tx7Var, 1, cs6Var.b);
        ep8VarA.n(2, cs6Var.c, tx7Var);
        ep8VarA.n(3, cs6Var.d, tx7Var);
        ep8VarA.c(tx7Var, 4, cs6Var.e);
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 5, j);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        qy4 qy4Var = qy4.a;
        ss3 ss3Var = ss3.a;
        return new w44[]{np8.a, qy4Var, ss3Var, ss3Var, ld0.a, qy4Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
