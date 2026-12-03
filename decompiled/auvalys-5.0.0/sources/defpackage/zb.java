package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zb implements m33 {
    public static final zb a;
    private static final tx7 descriptor;

    static {
        zb zbVar = new zb();
        a = zbVar;
        tm6 tm6Var = new tm6("com.auvalys.engine.model.Album", zbVar, 8);
        tm6Var.l("browseId", false);
        tm6Var.l("title", false);
        tm6Var.l("artists", true);
        tm6Var.l("year", true);
        tm6Var.l("thumbnails", true);
        tm6Var.l("explicit", true);
        tm6Var.l("kind", true);
        tm6Var.l("playlistId", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = bc.i;
        Object obj = null;
        boolean z = true;
        String str = null;
        String strJ = null;
        String strJ2 = null;
        List list = null;
        Integer num = null;
        List list2 = null;
        String str2 = null;
        int i = 0;
        boolean zY = false;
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
                    list = (List) rf1VarS.p(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) rf1VarS.w(tx7Var, 3, ss3.a, num);
                    i |= 8;
                    break;
                case 4:
                    list2 = (List) rf1VarS.p(tx7Var, 4, (w44) g84VarArr[4].getValue(), list2);
                    i |= 16;
                    break;
                case 5:
                    zY = rf1VarS.y(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    str2 = (String) rf1VarS.w(tx7Var, 6, np8.a, str2);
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
        return new bc(i, strJ, strJ2, list, num, list2, zY, str2, str);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        bc bcVar = (bc) obj;
        bcVar.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = bc.i;
        String str = bcVar.a;
        String str2 = bcVar.h;
        String str3 = bcVar.g;
        boolean z = bcVar.f;
        List list = bcVar.e;
        Integer num = bcVar.d;
        List list2 = bcVar.c;
        ep8VarA.w(tx7Var, 0, str);
        ep8VarA.w(tx7Var, 1, bcVar.b);
        boolean zY = ep8VarA.y(tx7Var);
        ge2 ge2Var = ge2.X;
        if (zY || !tt3.o0(list2, ge2Var)) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), list2);
        }
        if (ep8VarA.y(tx7Var) || num != null) {
            ep8VarA.r(tx7Var, 3, ss3.a, num);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2Var)) {
            ep8VarA.s(tx7Var, 4, (w44) g84VarArr[4].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 5, z);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 6, np8.a, str3);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 7, np8.a, str2);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = bc.i;
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, g84VarArr[2].getValue(), y76.F(ss3.a), g84VarArr[4].getValue(), ld0.a, y76.F(np8Var), y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
