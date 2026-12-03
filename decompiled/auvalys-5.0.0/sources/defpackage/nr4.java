package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nr4 implements m33 {
    public static final nr4 a;
    private static final tx7 descriptor;

    static {
        nr4 nr4Var = new nr4();
        a = nr4Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.live.LiveReport", nr4Var, 6);
        tm6Var.l("msg", false);
        tm6Var.l("count", true);
        tm6Var.l("reasons", true);
        tm6Var.l("firstAt", true);
        tm6Var.l("ch", true);
        tm6Var.l("hidden", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = pr4.g;
        int i = 0;
        int iQ = 0;
        boolean zY = false;
        yp4 yp4Var = null;
        List list = null;
        String str = null;
        long jD = 0;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    yp4Var = (yp4) rf1VarS.p(tx7Var, 0, wp4.a, yp4Var);
                    i |= 1;
                    break;
                case 1:
                    iQ = rf1VarS.q(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    list = (List) rf1VarS.p(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    jD = rf1VarS.D(tx7Var, 3);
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
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new pr4(i, yp4Var, iQ, list, jD, str, zY);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        pr4 pr4Var = (pr4) obj;
        pr4Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = pr4.g;
        wp4 wp4Var = wp4.a;
        yp4 yp4Var = pr4Var.a;
        boolean z = pr4Var.f;
        String str = pr4Var.e;
        long j = pr4Var.d;
        List list = pr4Var.c;
        int i = pr4Var.b;
        ep8VarA.s(tx7Var, 0, wp4Var, yp4Var);
        if (ep8VarA.y(tx7Var) || i != 0) {
            ep8VarA.n(1, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 3, j);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 4, np8.a, str);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 5, z);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{wp4.a, ss3.a, pr4.g[2].getValue(), qy4.a, y76.F(np8.a), ld0.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
