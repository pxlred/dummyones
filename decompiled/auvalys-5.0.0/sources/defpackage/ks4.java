package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ks4 implements m33 {
    public static final ks4 a;
    private static final tx7 descriptor;

    static {
        ks4 ks4Var = new ks4();
        a = ks4Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.live.LiveRoomListing", ks4Var, 6);
        tm6Var.l("id", false);
        tm6Var.l("code", true);
        tm6Var.l("name", true);
        tm6Var.l("host", true);
        tm6Var.l("members", true);
        tm6Var.l("song", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        int iQ = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        cp4 cp4Var = null;
        mt4 mt4Var = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strJ = rf1VarS.j(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strJ2 = rf1VarS.j(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strJ3 = rf1VarS.j(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    cp4Var = (cp4) rf1VarS.p(tx7Var, 3, ap4.a, cp4Var);
                    i |= 8;
                    break;
                case 4:
                    iQ = rf1VarS.q(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    mt4Var = (mt4) rf1VarS.w(tx7Var, 5, kt4.a, mt4Var);
                    i |= 32;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new ms4(i, strJ, strJ2, strJ3, cp4Var, iQ, mt4Var);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        ms4 ms4Var = (ms4) obj;
        ms4Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = ms4Var.a;
        mt4 mt4Var = ms4Var.f;
        int i = ms4Var.e;
        cp4 cp4Var = ms4Var.d;
        String str2 = ms4Var.c;
        String str3 = ms4Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str3, "")) {
            ep8VarA.w(tx7Var, 1, str3);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str2, "")) {
            ep8VarA.w(tx7Var, 2, str2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(cp4Var, new cp4())) {
            ep8VarA.s(tx7Var, 3, ap4.a, cp4Var);
        }
        if (ep8VarA.y(tx7Var) || i != 0) {
            ep8VarA.n(4, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || mt4Var != null) {
            ep8VarA.r(tx7Var, 5, kt4.a, mt4Var);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        w44 w44VarF = y76.F(kt4.a);
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, np8Var, ap4.a, ss3.a, w44VarF};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
