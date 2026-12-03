package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lp4 implements m33 {
    public static final lp4 a;
    private static final tx7 descriptor;

    static {
        lp4 lp4Var = new lp4();
        a = lp4Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.live.LiveMember", lp4Var, 5);
        tm6Var.l("id", false);
        tm6Var.l("username", true);
        tm6Var.l("name", true);
        tm6Var.l("joinedAt", true);
        tm6Var.l("avatar", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        int i = 0;
        String strJ = null;
        String str = null;
        String strJ2 = null;
        String str2 = null;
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
                str = (String) rf1VarS.w(tx7Var, 1, np8.a, str);
                i |= 2;
            } else if (iF == 2) {
                strJ2 = rf1VarS.j(tx7Var, 2);
                i |= 4;
            } else if (iF == 3) {
                jD = rf1VarS.D(tx7Var, 3);
                i |= 8;
            } else {
                if (iF != 4) {
                    qi0.j(iF);
                    return null;
                }
                str2 = (String) rf1VarS.w(tx7Var, 4, np8.a, str2);
                i |= 16;
            }
        }
        rf1VarS.m(tx7Var);
        return new np4(i, jD, strJ, str, strJ2, str2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        np4 np4Var = (np4) obj;
        np4Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = np4Var.a;
        String str2 = np4Var.e;
        long j = np4Var.d;
        String str3 = np4Var.c;
        String str4 = np4Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || str4 != null) {
            ep8VarA.r(tx7Var, 1, np8.a, str4);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str3, "")) {
            ep8VarA.w(tx7Var, 2, str3);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 3, j);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 4, np8.a, str2);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{np8Var, y76.F(np8Var), np8Var, qy4.a, y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
