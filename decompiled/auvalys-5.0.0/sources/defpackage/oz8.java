package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class oz8 implements m33 {
    public static final oz8 a;
    private static final tx7 descriptor;

    static {
        oz8 oz8Var = new oz8();
        a = oz8Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.temu.TasteSong", oz8Var, 10);
        tm6Var.l("id", false);
        tm6Var.l("t", true);
        tm6Var.l("a", true);
        tm6Var.l("d", true);
        tm6Var.l("th", true);
        tm6Var.l("w", true);
        tm6Var.l("l", true);
        tm6Var.l("k", true);
        tm6Var.l("e", true);
        tm6Var.l("r", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = qz8.k;
        Integer num = null;
        boolean z = true;
        String str = null;
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        List list = null;
        Integer num2 = null;
        String str2 = null;
        int iQ = 0;
        String str3 = null;
        boolean zY = false;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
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
                    num2 = (Integer) rf1VarS.w(tx7Var, 3, ss3.a, num2);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) rf1VarS.w(tx7Var, 4, np8.a, str2);
                    i |= 16;
                    break;
                case 5:
                    iQ = rf1VarS.q(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    str3 = (String) rf1VarS.w(tx7Var, 6, np8.a, str3);
                    i |= 64;
                    break;
                case 7:
                    str = (String) rf1VarS.w(tx7Var, 7, np8.a, str);
                    i |= 128;
                    break;
                case 8:
                    num = (Integer) rf1VarS.w(tx7Var, 8, ss3.a, num);
                    i |= 256;
                    break;
                case 9:
                    zY = rf1VarS.y(tx7Var, 9);
                    i |= 512;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new qz8(i, strJ, strJ2, list, num2, str2, iQ, str3, str, num, zY);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        qz8 qz8Var = (qz8) obj;
        qz8Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = qz8.k;
        String str = qz8Var.a;
        boolean z = qz8Var.j;
        Integer num = qz8Var.i;
        String str2 = qz8Var.h;
        String str3 = qz8Var.g;
        int i = qz8Var.f;
        String str4 = qz8Var.e;
        Integer num2 = qz8Var.d;
        List list = qz8Var.c;
        String str5 = qz8Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str5, "")) {
            ep8VarA.w(tx7Var, 1, str5);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || num2 != null) {
            ep8VarA.r(tx7Var, 3, ss3.a, num2);
        }
        if (ep8VarA.y(tx7Var) || str4 != null) {
            ep8VarA.r(tx7Var, 4, np8.a, str4);
        }
        if (ep8VarA.y(tx7Var) || i != 1) {
            ep8VarA.n(5, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 6, np8.a, str3);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 7, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || num != null) {
            ep8VarA.r(tx7Var, 8, ss3.a, num);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 9, z);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = qz8.k;
        np8 np8Var = np8.a;
        ss3 ss3Var = ss3.a;
        return new w44[]{np8Var, np8Var, g84VarArr[2].getValue(), y76.F(ss3Var), y76.F(np8Var), ss3Var, y76.F(np8Var), y76.F(np8Var), y76.F(ss3Var), ld0.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
