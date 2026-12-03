package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class h5a implements m33 {
    public static final h5a a;
    private static final tx7 descriptor;

    static {
        h5a h5aVar = new h5a();
        a = h5aVar;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.account.YtSession.Data", h5aVar, 8);
        tm6Var.l("cookie", false);
        tm6Var.l("visitorData", true);
        tm6Var.l("dataSyncId", true);
        tm6Var.l("authUser", true);
        tm6Var.l("name", true);
        tm6Var.l("email", true);
        tm6Var.l("handle", true);
        tm6Var.l("avatarUrl", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iQ = 0;
        String strJ = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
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
                    str = (String) rf1VarS.w(tx7Var, 1, np8.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) rf1VarS.w(tx7Var, 2, np8.a, str2);
                    i |= 4;
                    break;
                case 3:
                    iQ = rf1VarS.q(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) rf1VarS.w(tx7Var, 4, np8.a, str3);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) rf1VarS.w(tx7Var, 5, np8.a, str4);
                    i |= 32;
                    break;
                case 6:
                    str5 = (String) rf1VarS.w(tx7Var, 6, np8.a, str5);
                    i |= 64;
                    break;
                case 7:
                    str6 = (String) rf1VarS.w(tx7Var, 7, np8.a, str6);
                    i |= 128;
                    break;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new j5a(i, strJ, str, str2, iQ, str3, str4, str5, str6);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        j5a j5aVar = (j5a) obj;
        j5aVar.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = j5aVar.a;
        String str2 = j5aVar.h;
        String str3 = j5aVar.g;
        String str4 = j5aVar.f;
        String str5 = j5aVar.e;
        int i = j5aVar.d;
        String str6 = j5aVar.c;
        String str7 = j5aVar.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || str7 != null) {
            ep8VarA.r(tx7Var, 1, np8.a, str7);
        }
        if (ep8VarA.y(tx7Var) || str6 != null) {
            ep8VarA.r(tx7Var, 2, np8.a, str6);
        }
        if (ep8VarA.y(tx7Var) || i != 0) {
            ep8VarA.n(3, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || str5 != null) {
            ep8VarA.r(tx7Var, 4, np8.a, str5);
        }
        if (ep8VarA.y(tx7Var) || str4 != null) {
            ep8VarA.r(tx7Var, 5, np8.a, str4);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 6, np8.a, str3);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 7, np8.a, str2);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{np8Var, y76.F(np8Var), y76.F(np8Var), ss3.a, y76.F(np8Var), y76.F(np8Var), y76.F(np8Var), y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
