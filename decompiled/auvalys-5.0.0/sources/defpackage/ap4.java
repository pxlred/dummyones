package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ap4 implements m33 {
    public static final ap4 a;
    private static final tx7 descriptor;

    static {
        ap4 ap4Var = new ap4();
        a = ap4Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.live.LiveHostInfo", ap4Var, 2);
        tm6Var.l("username", true);
        tm6Var.l("name", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        String str = null;
        String strJ = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                str = (String) rf1VarS.w(tx7Var, 0, np8.a, str);
                i |= 1;
            } else {
                if (iF != 1) {
                    qi0.j(iF);
                    return null;
                }
                strJ = rf1VarS.j(tx7Var, 1);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new cp4(str, i, strJ);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        cp4 cp4Var = (cp4) obj;
        cp4Var.getClass();
        String str = cp4Var.b;
        String str2 = cp4Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 0, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str, "")) {
            ep8VarA.w(tx7Var, 1, str);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{y76.F(np8Var), np8Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
