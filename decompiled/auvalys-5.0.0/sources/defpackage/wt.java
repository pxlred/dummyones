package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wt implements m33 {
    public static final wt a;
    private static final tx7 descriptor;

    static {
        wt wtVar = new wt();
        a = wtVar;
        tm6 tm6Var = new tm6("com.auvalys.engine.model.Artist", wtVar, 5);
        tm6Var.l("browseId", false);
        tm6Var.l("title", false);
        tm6Var.l("thumbnails", true);
        tm6Var.l("subtitle", true);
        tm6Var.l("isChannel", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = yt.f;
        boolean z = true;
        int i = 0;
        boolean zY = false;
        String strJ = null;
        String strJ2 = null;
        List list = null;
        String str = null;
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
                list = (List) rf1VarS.p(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
                i |= 4;
            } else if (iF == 3) {
                str = (String) rf1VarS.w(tx7Var, 3, np8.a, str);
                i |= 8;
            } else {
                if (iF != 4) {
                    qi0.j(iF);
                    return null;
                }
                zY = rf1VarS.y(tx7Var, 4);
                i |= 16;
            }
        }
        rf1VarS.m(tx7Var);
        return new yt(i, strJ, strJ2, list, str, zY);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        yt ytVar = (yt) obj;
        ytVar.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = yt.f;
        String str = ytVar.a;
        boolean z = ytVar.e;
        String str2 = ytVar.d;
        List list = ytVar.c;
        ep8VarA.w(tx7Var, 0, str);
        ep8VarA.w(tx7Var, 1, ytVar.b);
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 3, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 4, z);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = yt.f;
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, g84VarArr[2].getValue(), y76.F(np8Var), ld0.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
