package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gv implements m33 {
    public static final gv a;
    private static final tx7 descriptor;

    static {
        gv gvVar = new gv();
        a = gvVar;
        tm6 tm6Var = new tm6("com.auvalys.music.ui.screens.pages.ArtistSnapshot", gvVar, 9);
        tm6Var.l("artist", false);
        tm6Var.l("description", true);
        tm6Var.l("shelves", true);
        tm6Var.l("shuffle", true);
        tm6Var.l("radio", true);
        tm6Var.l("channelId", true);
        tm6Var.l("subscribed", true);
        tm6Var.l("subscribers", true);
        tm6Var.l("monthlyListeners", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = iv.j;
        String str = null;
        boolean z = true;
        String str2 = null;
        int i = 0;
        yt ytVar = null;
        String str3 = null;
        List list = null;
        kj4 kj4Var = null;
        kj4 kj4Var2 = null;
        String str4 = null;
        boolean zY = false;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    ytVar = (yt) rf1VarS.p(tx7Var, 0, wt.a, ytVar);
                    i |= 1;
                    break;
                case 1:
                    str3 = (String) rf1VarS.w(tx7Var, 1, np8.a, str3);
                    i |= 2;
                    break;
                case 2:
                    list = (List) rf1VarS.p(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    kj4Var = (kj4) rf1VarS.w(tx7Var, 3, ij4.a, kj4Var);
                    i |= 8;
                    break;
                case 4:
                    kj4Var2 = (kj4) rf1VarS.w(tx7Var, 4, ij4.a, kj4Var2);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) rf1VarS.w(tx7Var, 5, np8.a, str4);
                    i |= 32;
                    break;
                case 6:
                    zY = rf1VarS.y(tx7Var, 6);
                    i |= 64;
                    break;
                case 7:
                    str2 = (String) rf1VarS.w(tx7Var, 7, np8.a, str2);
                    i |= 128;
                    break;
                case 8:
                    str = (String) rf1VarS.w(tx7Var, 8, np8.a, str);
                    i |= 256;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new iv(i, ytVar, str3, list, kj4Var, kj4Var2, str4, zY, str2, str);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        iv ivVar = (iv) obj;
        ivVar.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = iv.j;
        wt wtVar = wt.a;
        yt ytVar = ivVar.a;
        String str = ivVar.i;
        String str2 = ivVar.h;
        boolean z = ivVar.g;
        String str3 = ivVar.f;
        kj4 kj4Var = ivVar.e;
        kj4 kj4Var2 = ivVar.d;
        List list = ivVar.c;
        String str4 = ivVar.b;
        ep8VarA.s(tx7Var, 0, wtVar, ytVar);
        if (ep8VarA.y(tx7Var) || str4 != null) {
            ep8VarA.r(tx7Var, 1, np8.a, str4);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || kj4Var2 != null) {
            ep8VarA.r(tx7Var, 3, ij4.a, kj4Var2);
        }
        if (ep8VarA.y(tx7Var) || kj4Var != null) {
            ep8VarA.r(tx7Var, 4, ij4.a, kj4Var);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 5, np8.a, str3);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 6, z);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 7, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 8, np8.a, str);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = iv.j;
        np8 np8Var = np8.a;
        ij4 ij4Var = ij4.a;
        return new w44[]{wt.a, y76.F(np8Var), g84VarArr[2].getValue(), y76.F(ij4Var), y76.F(ij4Var), y76.F(np8Var), ld0.a, y76.F(np8Var), y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
