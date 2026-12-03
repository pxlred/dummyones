package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class go7 implements m33 {
    public static final go7 a;
    private static final tx7 descriptor;

    static {
        go7 go7Var = new go7();
        a = go7Var;
        tm6 tm6Var = new tm6("com.auvalys.music.playback.SavedState", go7Var, 8);
        tm6Var.l("index", false);
        tm6Var.l("mediaId", false);
        tm6Var.l("positionMs", false);
        tm6Var.l("repeatMode", false);
        tm6Var.l("shuffle", false);
        tm6Var.l("speed", true);
        tm6Var.l("pitch", true);
        tm6Var.l("savedAt", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        boolean zY = false;
        String str = null;
        long jD = 0;
        long jD2 = 0;
        float fE = 0.0f;
        float fE2 = 0.0f;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iQ = rf1VarS.q(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) rf1VarS.w(tx7Var, 1, np8.a, str);
                    i |= 2;
                    break;
                case 2:
                    jD = rf1VarS.D(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    iQ2 = rf1VarS.q(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    zY = rf1VarS.y(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    fE = rf1VarS.e(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    fE2 = rf1VarS.e(tx7Var, 6);
                    i |= 64;
                    break;
                case 7:
                    jD2 = rf1VarS.D(tx7Var, 7);
                    i |= 128;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new io7(i, iQ, str, jD, iQ2, zY, fE, fE2, jD2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        io7 io7Var = (io7) obj;
        io7Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        int i = io7Var.a;
        long j = io7Var.h;
        float f = io7Var.g;
        float f2 = io7Var.f;
        ep8VarA.n(0, i, tx7Var);
        ep8VarA.r(tx7Var, 1, np8.a, io7Var.b);
        ep8VarA.p(tx7Var, 2, io7Var.c);
        ep8VarA.n(3, io7Var.d, tx7Var);
        ep8VarA.c(tx7Var, 4, io7Var.e);
        if (ep8VarA.y(tx7Var) || Float.compare(f2, 1.0f) != 0) {
            ep8VarA.j(tx7Var, 5, f2);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f, 1.0f) != 0) {
            ep8VarA.j(tx7Var, 6, f);
        }
        if (ep8VarA.y(tx7Var) || j != System.currentTimeMillis()) {
            ep8VarA.p(tx7Var, 7, j);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        w44 w44VarF = y76.F(np8.a);
        ss3 ss3Var = ss3.a;
        qy4 qy4Var = qy4.a;
        fs2 fs2Var = fs2.a;
        return new w44[]{ss3Var, w44VarF, qy4Var, ss3Var, ld0.a, fs2Var, fs2Var, qy4Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
