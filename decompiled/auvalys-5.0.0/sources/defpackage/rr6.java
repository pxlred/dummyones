package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rr6 implements m33 {
    public static final rr6 a;
    private static final tx7 descriptor;

    static {
        rr6 rr6Var = new rr6();
        a = rr6Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.poster.PosterSong", rr6Var, 5);
        tm6Var.l("id", false);
        tm6Var.l("title", false);
        tm6Var.l("artist", false);
        tm6Var.l("coverUrl", true);
        tm6Var.l("durationSec", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        String str = null;
        Integer num = null;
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
                strJ3 = rf1VarS.j(tx7Var, 2);
                i |= 4;
            } else if (iF == 3) {
                str = (String) rf1VarS.w(tx7Var, 3, np8.a, str);
                i |= 8;
            } else {
                if (iF != 4) {
                    qi0.j(iF);
                    return null;
                }
                num = (Integer) rf1VarS.w(tx7Var, 4, ss3.a, num);
                i |= 16;
            }
        }
        rf1VarS.m(tx7Var);
        return new tr6(i, strJ, strJ2, strJ3, str, num);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        tr6 tr6Var = (tr6) obj;
        tr6Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = tr6Var.a;
        Integer num = tr6Var.e;
        String str2 = tr6Var.d;
        ep8VarA.w(tx7Var, 0, str);
        ep8VarA.w(tx7Var, 1, tr6Var.b);
        ep8VarA.w(tx7Var, 2, tr6Var.c);
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 3, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || num != null) {
            ep8VarA.r(tx7Var, 4, ss3.a, num);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, np8Var, y76.F(np8Var), y76.F(ss3.a)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
