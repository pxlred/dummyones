package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k38 implements m33 {
    public static final k38 a;
    private static final tx7 descriptor;

    static {
        k38 k38Var = new k38();
        a = k38Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.model.Shelf", k38Var, 6);
        tm6Var.l("title", false);
        tm6Var.l("items", false);
        tm6Var.l("more", true);
        tm6Var.l("continuation", true);
        tm6Var.l("label", true);
        tm6Var.l("thumbnails", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = m38.g;
        boolean z = true;
        int i = 0;
        String str = null;
        List list = null;
        kj4 kj4Var = null;
        String str2 = null;
        String str3 = null;
        List list2 = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) rf1VarS.w(tx7Var, 0, np8.a, str);
                    i |= 1;
                    break;
                case 1:
                    list = (List) rf1VarS.p(tx7Var, 1, (w44) g84VarArr[1].getValue(), list);
                    i |= 2;
                    break;
                case 2:
                    kj4Var = (kj4) rf1VarS.w(tx7Var, 2, ij4.a, kj4Var);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) rf1VarS.w(tx7Var, 3, np8.a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) rf1VarS.w(tx7Var, 4, np8.a, str3);
                    i |= 16;
                    break;
                case 5:
                    list2 = (List) rf1VarS.p(tx7Var, 5, (w44) g84VarArr[5].getValue(), list2);
                    i |= 32;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new m38(i, str, list, kj4Var, str2, str3, list2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        m38 m38Var = (m38) obj;
        m38Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = m38.g;
        np8 np8Var = np8.a;
        String str = m38Var.a;
        List list = m38Var.f;
        String str2 = m38Var.e;
        String str3 = m38Var.d;
        kj4 kj4Var = m38Var.c;
        ep8VarA.r(tx7Var, 0, np8Var, str);
        ep8VarA.s(tx7Var, 1, (w44) g84VarArr[1].getValue(), m38Var.b);
        if (ep8VarA.y(tx7Var) || kj4Var != null) {
            ep8VarA.r(tx7Var, 2, ij4.a, kj4Var);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 3, np8Var, str3);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 4, np8Var, str2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 5, (w44) g84VarArr[5].getValue(), list);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = m38.g;
        np8 np8Var = np8.a;
        return new w44[]{y76.F(np8Var), g84VarArr[1].getValue(), y76.F(ij4.a), y76.F(np8Var), y76.F(np8Var), g84VarArr[5].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
