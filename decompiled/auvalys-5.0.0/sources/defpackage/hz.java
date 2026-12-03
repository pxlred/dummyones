package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hz implements m33 {
    public static final hz a;
    private static final tx7 descriptor;

    static {
        hz hzVar = new hz();
        a = hzVar;
        tm6 tm6Var = new tm6("com.auvalys.engine.model.AudioFormat", hzVar, 8);
        tm6Var.l("itag", false);
        tm6Var.l("mimeType", false);
        tm6Var.l("bitrate", false);
        tm6Var.l("url", false);
        tm6Var.l("contentLength", false);
        tm6Var.l("sampleRate", false);
        tm6Var.l("channels", false);
        tm6Var.l("quality", false);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        String strJ = null;
        String strJ2 = null;
        Long l = null;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iQ = rf1VarS.q(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strJ = rf1VarS.j(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iQ2 = rf1VarS.q(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strJ2 = rf1VarS.j(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    l = (Long) rf1VarS.w(tx7Var, 4, qy4.a, l);
                    i |= 16;
                    break;
                case 5:
                    num = (Integer) rf1VarS.w(tx7Var, 5, ss3.a, num);
                    i |= 32;
                    break;
                case 6:
                    num2 = (Integer) rf1VarS.w(tx7Var, 6, ss3.a, num2);
                    i |= 64;
                    break;
                case 7:
                    str = (String) rf1VarS.w(tx7Var, 7, np8.a, str);
                    i |= 128;
                    break;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new jz(i, iQ, strJ, iQ2, strJ2, l, num, num2, str);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        jz jzVar = (jz) obj;
        jzVar.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        ep8VarA.n(0, jzVar.a, tx7Var);
        ep8VarA.w(tx7Var, 1, jzVar.b);
        ep8VarA.n(2, jzVar.c, tx7Var);
        ep8VarA.w(tx7Var, 3, jzVar.d);
        ep8VarA.r(tx7Var, 4, qy4.a, jzVar.e);
        ss3 ss3Var = ss3.a;
        ep8VarA.r(tx7Var, 5, ss3Var, jzVar.f);
        ep8VarA.r(tx7Var, 6, ss3Var, jzVar.g);
        ep8VarA.r(tx7Var, 7, np8.a, jzVar.h);
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        ss3 ss3Var = ss3.a;
        np8 np8Var = np8.a;
        return new w44[]{ss3Var, np8Var, ss3Var, np8Var, y76.F(qy4.a), y76.F(ss3Var), y76.F(ss3Var), y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
