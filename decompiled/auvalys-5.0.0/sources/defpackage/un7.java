package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class un7 implements m33 {
    public static final un7 a;
    private static final tx7 descriptor;

    static {
        un7 un7Var = new un7();
        a = un7Var;
        tm6 tm6Var = new tm6("com.auvalys.music.playback.SavedFeed", un7Var, 4);
        tm6Var.l("kind", false);
        tm6Var.l("seedId", true);
        tm6Var.l("playlistId", true);
        tm6Var.l("continuation", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        String strJ = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strJ = rf1VarS.j(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                str = (String) rf1VarS.w(tx7Var, 1, np8.a, str);
                i |= 2;
            } else if (iF == 2) {
                str2 = (String) rf1VarS.w(tx7Var, 2, np8.a, str2);
                i |= 4;
            } else {
                if (iF != 3) {
                    qi0.j(iF);
                    return null;
                }
                str3 = (String) rf1VarS.w(tx7Var, 3, np8.a, str3);
                i |= 8;
            }
        }
        rf1VarS.m(tx7Var);
        return new wn7(i, strJ, str, str2, str3);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        wn7 wn7Var = (wn7) obj;
        wn7Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = wn7Var.a;
        String str2 = wn7Var.d;
        String str3 = wn7Var.c;
        String str4 = wn7Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || str4 != null) {
            ep8VarA.r(tx7Var, 1, np8.a, str4);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 2, np8.a, str3);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 3, np8.a, str2);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{np8Var, y76.F(np8Var), y76.F(np8Var), y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
