package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ga8 implements m33 {
    public static final ga8 a;
    private static final tx7 descriptor;

    static {
        ga8 ga8Var = new ga8();
        a = ga8Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.social.SocialAccount.UserInfo", ga8Var, 6);
        tm6Var.l("id", true);
        tm6Var.l("name", true);
        tm6Var.l("username", true);
        tm6Var.l("role", true);
        tm6Var.l("createdAt", true);
        tm6Var.l("avatar", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        long jD = 0;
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
                    strJ2 = rf1VarS.j(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) rf1VarS.w(tx7Var, 2, np8.a, str);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) rf1VarS.w(tx7Var, 3, np8.a, str2);
                    i |= 8;
                    break;
                case 4:
                    jD = rf1VarS.D(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) rf1VarS.w(tx7Var, 5, np8.a, str3);
                    i |= 32;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new ia8(i, jD, strJ, strJ2, str, str2, str3);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        ia8 ia8Var = (ia8) obj;
        ia8Var.getClass();
        String str = ia8Var.f;
        long j = ia8Var.e;
        String str2 = ia8Var.d;
        String str3 = ia8Var.c;
        String str4 = ia8Var.b;
        String str5 = ia8Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str5, "")) {
            ep8VarA.w(tx7Var, 0, str5);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str4, "")) {
            ep8VarA.w(tx7Var, 1, str4);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 2, np8.a, str3);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 3, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 4, j);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 5, np8.a, str);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, y76.F(np8Var), y76.F(np8Var), qy4.a, y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
