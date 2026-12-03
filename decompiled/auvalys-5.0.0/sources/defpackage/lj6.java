package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lj6 implements m33 {
    public static final lj6 a;
    private static final tx7 descriptor;

    static {
        lj6 lj6Var = new lj6();
        a = lj6Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.model.Playlist", lj6Var, 7);
        tm6Var.l("playlistId", false);
        tm6Var.l("title", false);
        tm6Var.l("author", true);
        tm6Var.l("thumbnails", true);
        tm6Var.l("subtitle", true);
        tm6Var.l("isPodcast", true);
        tm6Var.l("count", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = nj6.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zY = false;
        String strJ = null;
        String strJ2 = null;
        fv fvVar = null;
        List list = null;
        String str = null;
        Integer num = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strJ = rf1VarS.j(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strJ2 = rf1VarS.j(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    fvVar = (fv) rf1VarS.w(tx7Var, 2, dv.a, fvVar);
                    i |= 4;
                    break;
                case 3:
                    list = (List) rf1VarS.p(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    str = (String) rf1VarS.w(tx7Var, 4, np8.a, str);
                    i |= 16;
                    break;
                case 5:
                    zY = rf1VarS.y(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    num = (Integer) rf1VarS.w(tx7Var, 6, ss3.a, num);
                    i |= 64;
                    break;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new nj6(i, strJ, strJ2, fvVar, list, str, zY, num);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        nj6 nj6Var = (nj6) obj;
        nj6Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = nj6.h;
        String str = nj6Var.a;
        Integer num = nj6Var.g;
        boolean z = nj6Var.f;
        String str2 = nj6Var.e;
        List list = nj6Var.d;
        fv fvVar = nj6Var.c;
        ep8VarA.w(tx7Var, 0, str);
        ep8VarA.w(tx7Var, 1, nj6Var.b);
        if (ep8VarA.y(tx7Var) || fvVar != null) {
            ep8VarA.r(tx7Var, 2, dv.a, fvVar);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 4, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 5, z);
        }
        if (ep8VarA.y(tx7Var) || num != null) {
            ep8VarA.r(tx7Var, 6, ss3.a, num);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = nj6.h;
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, y76.F(dv.a), g84VarArr[3].getValue(), y76.F(np8Var), ld0.a, y76.F(ss3.a)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
