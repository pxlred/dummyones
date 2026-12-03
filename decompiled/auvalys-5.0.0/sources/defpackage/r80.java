package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r80 implements m33 {
    public static final r80 a;
    private static final tx7 descriptor;

    static {
        r80 r80Var = new r80();
        a = r80Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.account.auvalys.BackupInfo", r80Var, 4);
        tm6Var.l("id", true);
        tm6Var.l("at", true);
        tm6Var.l("size", true);
        tm6Var.l("sha256", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        int i = 0;
        String strJ = null;
        String str = null;
        long jD = 0;
        long jD2 = 0;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strJ = rf1VarS.j(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                jD = rf1VarS.D(tx7Var, 1);
                i |= 2;
            } else if (iF == 2) {
                jD2 = rf1VarS.D(tx7Var, 2);
                i |= 4;
            } else {
                if (iF != 3) {
                    qi0.j(iF);
                    return null;
                }
                str = (String) rf1VarS.w(tx7Var, 3, np8.a, str);
                i |= 8;
            }
        }
        rf1VarS.m(tx7Var);
        return new t80(i, jD, jD2, strJ, str);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        t80 t80Var = (t80) obj;
        t80Var.getClass();
        String str = t80Var.d;
        long j = t80Var.c;
        long j2 = t80Var.b;
        String str2 = t80Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str2, "")) {
            ep8VarA.w(tx7Var, 0, str2);
        }
        if (ep8VarA.y(tx7Var) || j2 != 0) {
            ep8VarA.p(tx7Var, 1, j2);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 2, j);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 3, np8.a, str);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        w44 w44VarF = y76.F(np8Var);
        qy4 qy4Var = qy4.a;
        return new w44[]{np8Var, qy4Var, qy4Var, w44VarF};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
