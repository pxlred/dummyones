package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zw6 implements m33 {
    public static final zw6 a;
    private static final tx7 descriptor;

    static {
        zw6 zw6Var = new zw6();
        a = zw6Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.profile.ProfileJson.Dto", zw6Var, 2);
        tm6Var.l("user", true);
        tm6Var.l("stats", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        py6 py6Var = null;
        gy6 gy6Var = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                py6Var = (py6) rf1VarS.w(tx7Var, 0, ny6.a, py6Var);
                i |= 1;
            } else {
                if (iF != 1) {
                    qi0.j(iF);
                    return null;
                }
                gy6Var = (gy6) rf1VarS.w(tx7Var, 1, ey6.a, gy6Var);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new bx6(i, py6Var, gy6Var);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        bx6 bx6Var = (bx6) obj;
        bx6Var.getClass();
        gy6 gy6Var = bx6Var.b;
        py6 py6Var = bx6Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || py6Var != null) {
            ep8VarA.r(tx7Var, 0, ny6.a, py6Var);
        }
        if (ep8VarA.y(tx7Var) || gy6Var != null) {
            ep8VarA.r(tx7Var, 1, ey6.a, gy6Var);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{y76.F(ny6.a), y76.F(ey6.a)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
