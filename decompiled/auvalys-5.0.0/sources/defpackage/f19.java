package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class f19 implements m33 {
    public static final f19 a;
    private static final tx7 descriptor;

    static {
        f19 f19Var = new f19();
        a = f19Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.temu.TemuMemberInfo", f19Var, 5);
        tm6Var.l("id", false);
        tm6Var.l("name", true);
        tm6Var.l("joinedAt", true);
        tm6Var.l("tasteAt", true);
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
        Long l = null;
        String str = null;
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
                l = (Long) rf1VarS.w(tx7Var, 3, qy4.a, l);
                i |= 8;
            } else {
                if (iF != 4) {
                    qi0.j(iF);
                    return null;
                }
                str = (String) rf1VarS.w(tx7Var, 4, np8.a, str);
                i |= 16;
            }
        }
        rf1VarS.m(tx7Var);
        return new h19(i, strJ, strJ2, jD, l, str);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        h19 h19Var = (h19) obj;
        h19Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = h19Var.a;
        String str2 = h19Var.e;
        Long l = h19Var.d;
        long j = h19Var.c;
        String str3 = h19Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str3, "")) {
            ep8VarA.w(tx7Var, 1, str3);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 2, j);
        }
        if (ep8VarA.y(tx7Var) || l != null) {
            ep8VarA.r(tx7Var, 3, qy4.a, l);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 4, np8.a, str2);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        qy4 qy4Var = qy4.a;
        return new w44[]{np8Var, np8Var, qy4Var, y76.F(qy4Var), y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
