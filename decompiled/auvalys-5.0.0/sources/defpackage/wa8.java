package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wa8 implements m33 {
    public static final wa8 a;
    private static final tx7 descriptor;

    static {
        wa8 wa8Var = new wa8();
        a = wa8Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.social.SocialIdentity.Stored", wa8Var, 7);
        tm6Var.l("id", false);
        tm6Var.l("name", false);
        tm6Var.l("token", false);
        tm6Var.l("createdAt", true);
        tm6Var.l("username", true);
        tm6Var.l("role", true);
        tm6Var.l("avatar", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        Object obj = null;
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        String str = null;
        String strJ4 = null;
        long jD = 0;
        boolean z = true;
        String str2 = null;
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
                    strJ2 = rf1VarS.j(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strJ3 = rf1VarS.j(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    jD = rf1VarS.D(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    str = (String) rf1VarS.w(tx7Var, 4, np8.a, str);
                    i |= 16;
                    break;
                case 5:
                    strJ4 = rf1VarS.j(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    str2 = (String) rf1VarS.w(tx7Var, 6, np8.a, str2);
                    i |= 64;
                    break;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new ya8(i, strJ, strJ2, strJ3, jD, str, strJ4, str2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        ya8 ya8Var = (ya8) obj;
        ya8Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = ya8Var.a;
        String str2 = ya8Var.g;
        String str3 = ya8Var.f;
        String str4 = ya8Var.e;
        long j = ya8Var.d;
        ep8VarA.w(tx7Var, 0, str);
        ep8VarA.w(tx7Var, 1, ya8Var.b);
        ep8VarA.w(tx7Var, 2, ya8Var.c);
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 3, j);
        }
        if (ep8VarA.y(tx7Var) || str4 != null) {
            ep8VarA.r(tx7Var, 4, np8.a, str4);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str3, "user")) {
            ep8VarA.w(tx7Var, 5, str3);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 6, np8.a, str2);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, np8Var, qy4.a, y76.F(np8Var), np8Var, y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
