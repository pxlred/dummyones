package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class eh2 implements m33 {
    public static final eh2 a;
    private static final tx7 descriptor;

    static {
        eh2 eh2Var = new eh2();
        a = eh2Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.sound.eq.EqProfile", eh2Var, 7);
        tm6Var.l("id", false);
        tm6Var.l("name", false);
        tm6Var.l("preampDb", false);
        tm6Var.l("bands", false);
        tm6Var.l("origin", false);
        tm6Var.l("createdAt", false);
        tm6Var.l("meta", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = gh2.h;
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        double dA = 0.0d;
        long jD = 0;
        boolean z = true;
        List list = null;
        Map map = null;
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
                    dA = rf1VarS.A(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    list = (List) rf1VarS.p(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    strJ3 = rf1VarS.j(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    jD = rf1VarS.D(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    map = (Map) rf1VarS.p(tx7Var, 6, (w44) g84VarArr[6].getValue(), map);
                    i |= 64;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new gh2(i, strJ, strJ2, dA, list, strJ3, jD, map);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        gh2 gh2Var = (gh2) obj;
        gh2Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = gh2.h;
        String str = gh2Var.a;
        Map map = gh2Var.g;
        ep8VarA.w(tx7Var, 0, str);
        ep8VarA.w(tx7Var, 1, gh2Var.b);
        ep8VarA.g(tx7Var, 2, gh2Var.c);
        ep8VarA.s(tx7Var, 3, (w44) g84VarArr[3].getValue(), gh2Var.d);
        ep8VarA.w(tx7Var, 4, gh2Var.e);
        ep8VarA.p(tx7Var, 5, gh2Var.f);
        if (ep8VarA.y(tx7Var) || !tt3.o0(map, he2.X)) {
            ep8VarA.s(tx7Var, 6, (w44) g84VarArr[6].getValue(), map);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = gh2.h;
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, h52.a, g84VarArr[3].getValue(), np8Var, qy4.a, g84VarArr[6].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
