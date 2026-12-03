package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zx7 implements m33 {
    public static final zx7 a;
    private static final tx7 descriptor;

    static {
        zx7 zx7Var = new zx7();
        a = zx7Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.account.auvalys.ServerUser", zx7Var, 7);
        tm6Var.l("id", true);
        tm6Var.l("name", true);
        tm6Var.l("createdAt", true);
        tm6Var.l("google", true);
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
        boolean zY = false;
        String strJ = null;
        String strJ2 = null;
        String str = null;
        String str2 = null;
        long jD = 0;
        boolean z = true;
        String str3 = null;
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
                    jD = rf1VarS.D(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    zY = rf1VarS.y(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    str = (String) rf1VarS.w(tx7Var, 4, np8.a, str);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) rf1VarS.w(tx7Var, 5, np8.a, str2);
                    i |= 32;
                    break;
                case 6:
                    str3 = (String) rf1VarS.w(tx7Var, 6, np8.a, str3);
                    i |= 64;
                    break;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new by7(i, strJ, strJ2, jD, zY, str, str2, str3);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        by7 by7Var = (by7) obj;
        by7Var.getClass();
        String str = by7Var.g;
        String str2 = by7Var.f;
        String str3 = by7Var.e;
        boolean z = by7Var.d;
        long j = by7Var.c;
        String str4 = by7Var.b;
        String str5 = by7Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str5, "")) {
            ep8VarA.w(tx7Var, 0, str5);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str4, "")) {
            ep8VarA.w(tx7Var, 1, str4);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 2, j);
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
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, qy4.a, ld0.a, y76.F(np8Var), y76.F(np8Var), y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
