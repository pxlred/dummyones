package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ij4 implements m33 {
    public static final ij4 a;
    private static final tx7 descriptor;

    static {
        ij4 ij4Var = new ij4();
        a = ij4Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.model.Link", ij4Var, 5);
        tm6Var.l("browseId", true);
        tm6Var.l("params", true);
        tm6Var.l("playlistId", true);
        tm6Var.l("videoId", true);
        tm6Var.l("pageType", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                str = (String) rf1VarS.w(tx7Var, 0, np8.a, str);
                i |= 1;
            } else if (iF == 1) {
                str2 = (String) rf1VarS.w(tx7Var, 1, np8.a, str2);
                i |= 2;
            } else if (iF == 2) {
                str3 = (String) rf1VarS.w(tx7Var, 2, np8.a, str3);
                i |= 4;
            } else if (iF == 3) {
                str4 = (String) rf1VarS.w(tx7Var, 3, np8.a, str4);
                i |= 8;
            } else {
                if (iF != 4) {
                    qi0.j(iF);
                    return null;
                }
                str5 = (String) rf1VarS.w(tx7Var, 4, np8.a, str5);
                i |= 16;
            }
        }
        rf1VarS.m(tx7Var);
        return new kj4(i, str, str2, str3, str4, str5);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        kj4 kj4Var = (kj4) obj;
        kj4Var.getClass();
        String str = kj4Var.e;
        String str2 = kj4Var.d;
        String str3 = kj4Var.c;
        String str4 = kj4Var.b;
        String str5 = kj4Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || str5 != null) {
            ep8VarA.r(tx7Var, 0, np8.a, str5);
        }
        if (ep8VarA.y(tx7Var) || str4 != null) {
            ep8VarA.r(tx7Var, 1, np8.a, str4);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 2, np8.a, str3);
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
        return new w44[]{y76.F(np8Var), y76.F(np8Var), y76.F(np8Var), y76.F(np8Var), y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
