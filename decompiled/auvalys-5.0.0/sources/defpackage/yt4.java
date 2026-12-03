package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yt4 implements m33 {
    public static final yt4 a;
    private static final tx7 descriptor;

    static {
        yt4 yt4Var = new yt4();
        a = yt4Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.live.LiveSuggestion", yt4Var, 4);
        tm6Var.l("id", false);
        tm6Var.l("song", false);
        tm6Var.l("by", true);
        tm6Var.l("at", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        int i = 0;
        String strJ = null;
        mt4 mt4Var = null;
        du4 du4Var = null;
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
                mt4Var = (mt4) rf1VarS.p(tx7Var, 1, kt4.a, mt4Var);
                i |= 2;
            } else if (iF == 2) {
                du4Var = (du4) rf1VarS.p(tx7Var, 2, bu4.a, du4Var);
                i |= 4;
            } else {
                if (iF != 3) {
                    qi0.j(iF);
                    return null;
                }
                jD = rf1VarS.D(tx7Var, 3);
                i |= 8;
            }
        }
        rf1VarS.m(tx7Var);
        return new au4(i, strJ, mt4Var, du4Var, jD);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        au4 au4Var = (au4) obj;
        au4Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = au4Var.a;
        long j = au4Var.d;
        du4 du4Var = au4Var.c;
        ep8VarA.w(tx7Var, 0, str);
        ep8VarA.s(tx7Var, 1, kt4.a, au4Var.b);
        if (ep8VarA.y(tx7Var) || !tt3.o0(du4Var, new du4())) {
            ep8VarA.s(tx7Var, 2, bu4.a, du4Var);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 3, j);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{np8.a, kt4.a, bu4.a, qy4.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
