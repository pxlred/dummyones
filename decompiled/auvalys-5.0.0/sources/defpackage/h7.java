package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class h7 implements m33 {
    public static final h7 a;
    private static final tx7 descriptor;

    static {
        h7 h7Var = new h7();
        a = h7Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.account.auvalys.AccountJson.AuthDto", h7Var, 7);
        tm6Var.l("user", true);
        tm6Var.l("token", true);
        tm6Var.l("created", true);
        tm6Var.l("merged", true);
        tm6Var.l("email", true);
        tm6Var.l("idToken", true);
        tm6Var.l("picture", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        boolean zY = false;
        boolean zY2 = false;
        by7 by7Var = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    by7Var = (by7) rf1VarS.w(tx7Var, 0, zx7.a, by7Var);
                    i |= 1;
                    break;
                case 1:
                    str = (String) rf1VarS.w(tx7Var, 1, np8.a, str);
                    i |= 2;
                    break;
                case 2:
                    zY = rf1VarS.y(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    zY2 = rf1VarS.y(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) rf1VarS.w(tx7Var, 4, np8.a, str2);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) rf1VarS.w(tx7Var, 5, np8.a, str3);
                    i |= 32;
                    break;
                case 6:
                    str4 = (String) rf1VarS.w(tx7Var, 6, np8.a, str4);
                    i |= 64;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new j7(i, by7Var, str, zY, zY2, str2, str3, str4);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        j7 j7Var = (j7) obj;
        j7Var.getClass();
        String str = j7Var.g;
        String str2 = j7Var.f;
        String str3 = j7Var.e;
        boolean z = j7Var.d;
        boolean z2 = j7Var.c;
        String str4 = j7Var.b;
        by7 by7Var = j7Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || by7Var != null) {
            ep8VarA.r(tx7Var, 0, zx7.a, by7Var);
        }
        if (ep8VarA.y(tx7Var) || str4 != null) {
            ep8VarA.r(tx7Var, 1, np8.a, str4);
        }
        if (ep8VarA.y(tx7Var) || z2) {
            ep8VarA.c(tx7Var, 2, z2);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 3, z);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 4, np8.a, str3);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 5, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 6, np8.a, str);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        w44 w44VarF = y76.F(zx7.a);
        np8 np8Var = np8.a;
        w44 w44VarF2 = y76.F(np8Var);
        w44 w44VarF3 = y76.F(np8Var);
        w44 w44VarF4 = y76.F(np8Var);
        w44 w44VarF5 = y76.F(np8Var);
        ld0 ld0Var = ld0.a;
        return new w44[]{w44VarF, w44VarF2, ld0Var, ld0Var, w44VarF3, w44VarF4, w44VarF5};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
