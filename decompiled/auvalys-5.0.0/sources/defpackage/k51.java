package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k51 implements m33 {
    public static final k51 a;
    private static final tx7 descriptor;

    static {
        k51 k51Var = new k51();
        a = k51Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.account.auvalys.CloudMarks", k51Var, 5);
        tm6Var.l("library", true);
        tm6Var.l("playlists", true);
        tm6Var.l("saved", true);
        tm6Var.l("settings", true);
        tm6Var.l("plays", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        String strJ4 = null;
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
                strJ3 = rf1VarS.j(tx7Var, 2);
                i |= 4;
            } else if (iF == 3) {
                strJ4 = rf1VarS.j(tx7Var, 3);
                i |= 8;
            } else {
                if (iF != 4) {
                    qi0.j(iF);
                    return null;
                }
                jD = rf1VarS.D(tx7Var, 4);
                i |= 16;
            }
        }
        rf1VarS.m(tx7Var);
        return new m51(i, jD, strJ, strJ2, strJ3, strJ4);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        m51 m51Var = (m51) obj;
        m51Var.getClass();
        long j = m51Var.e;
        String str = m51Var.d;
        String str2 = m51Var.c;
        String str3 = m51Var.b;
        String str4 = m51Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str4, "")) {
            ep8VarA.w(tx7Var, 0, str4);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str3, "")) {
            ep8VarA.w(tx7Var, 1, str3);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str2, "")) {
            ep8VarA.w(tx7Var, 2, str2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str, "")) {
            ep8VarA.w(tx7Var, 3, str);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 4, j);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, np8Var, np8Var, qy4.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
