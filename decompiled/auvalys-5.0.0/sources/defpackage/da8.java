package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class da8 implements m33 {
    public static final da8 a;
    private static final tx7 descriptor;

    static {
        da8 da8Var = new da8();
        a = da8Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.social.SocialAccount.UserDto", da8Var, 5);
        tm6Var.l("id", true);
        tm6Var.l("name", true);
        tm6Var.l("createdAt", true);
        tm6Var.l("username", true);
        tm6Var.l("role", true);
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
            } else if (iF == 2) {
                jD = rf1VarS.D(tx7Var, 2);
                i |= 4;
            } else if (iF == 3) {
                str = (String) rf1VarS.w(tx7Var, 3, np8.a, str);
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
        return new fa8(i, jD, strJ, strJ2, str, str2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        fa8 fa8Var = (fa8) obj;
        fa8Var.getClass();
        String str = fa8Var.e;
        String str2 = fa8Var.d;
        long j = fa8Var.c;
        String str3 = fa8Var.b;
        String str4 = fa8Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str4, "")) {
            ep8VarA.w(tx7Var, 0, str4);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str3, "")) {
            ep8VarA.w(tx7Var, 1, str3);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 2, j);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 3, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 4, np8.a, str);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, qy4.a, y76.F(np8Var), y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
