package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bm6 implements m33 {
    public static final bm6 a;
    private static final tx7 descriptor;

    static {
        bm6 bm6Var = new bm6();
        a = bm6Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.playlists.PlaylistShareStore.Entry", bm6Var, 4);
        tm6Var.l("code", false);
        tm6Var.l("title", true);
        tm6Var.l("count", true);
        tm6Var.l("updated", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        int i = 0;
        int iQ = 0;
        String strJ = null;
        String strJ2 = null;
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
                iQ = rf1VarS.q(tx7Var, 2);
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
        return new dm6(i, iQ, jD, strJ, strJ2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        dm6 dm6Var = (dm6) obj;
        dm6Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = dm6Var.a;
        long j = dm6Var.d;
        int i = dm6Var.c;
        String str2 = dm6Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str2, "")) {
            ep8VarA.w(tx7Var, 1, str2);
        }
        if (ep8VarA.y(tx7Var) || i != 0) {
            ep8VarA.n(2, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 3, j);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, ss3.a, qy4.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
