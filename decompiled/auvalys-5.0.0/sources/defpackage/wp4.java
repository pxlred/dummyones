package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wp4 implements m33 {
    public static final wp4 a;
    private static final tx7 descriptor;

    static {
        wp4 wp4Var = new wp4();
        a = wp4Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.live.LiveMsg", wp4Var, 7);
        tm6Var.l("id", false);
        tm6Var.l("at", true);
        tm6Var.l("user", true);
        tm6Var.l("text", true);
        tm6Var.l("reply", true);
        tm6Var.l("invite", true);
        tm6Var.l("edited", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        Object obj = null;
        int i = 0;
        String strJ = null;
        vl4 vl4Var = null;
        String strJ2 = null;
        mr4 mr4Var = null;
        gp4 gp4Var = null;
        long jD = 0;
        boolean z = true;
        Long l = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strJ = rf1VarS.j(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    jD = rf1VarS.D(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    vl4Var = (vl4) rf1VarS.p(tx7Var, 2, tl4.a, vl4Var);
                    i |= 4;
                    break;
                case 3:
                    strJ2 = rf1VarS.j(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    mr4Var = (mr4) rf1VarS.w(tx7Var, 4, kr4.a, mr4Var);
                    i |= 16;
                    break;
                case 5:
                    gp4Var = (gp4) rf1VarS.w(tx7Var, 5, ep4.a, gp4Var);
                    i |= 32;
                    break;
                case 6:
                    l = (Long) rf1VarS.w(tx7Var, 6, qy4.a, l);
                    i |= 64;
                    break;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new yp4(i, strJ, jD, vl4Var, strJ2, mr4Var, gp4Var, l);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        yp4 yp4Var = (yp4) obj;
        yp4Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = yp4Var.a;
        Long l = yp4Var.g;
        gp4 gp4Var = yp4Var.f;
        mr4 mr4Var = yp4Var.e;
        String str2 = yp4Var.d;
        vl4 vl4Var = yp4Var.c;
        long j = yp4Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 1, j);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(vl4Var, new vl4())) {
            ep8VarA.s(tx7Var, 2, tl4.a, vl4Var);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str2, "")) {
            ep8VarA.w(tx7Var, 3, str2);
        }
        if (ep8VarA.y(tx7Var) || mr4Var != null) {
            ep8VarA.r(tx7Var, 4, kr4.a, mr4Var);
        }
        if (ep8VarA.y(tx7Var) || gp4Var != null) {
            ep8VarA.r(tx7Var, 5, ep4.a, gp4Var);
        }
        if (ep8VarA.y(tx7Var) || l != null) {
            ep8VarA.r(tx7Var, 6, qy4.a, l);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        qy4 qy4Var = qy4.a;
        w44 w44VarF = y76.F(kr4.a);
        w44 w44VarF2 = y76.F(ep4.a);
        w44 w44VarF3 = y76.F(qy4Var);
        np8 np8Var = np8.a;
        return new w44[]{np8Var, qy4Var, tl4.a, np8Var, w44VarF, w44VarF2, w44VarF3};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
