package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tg2 implements m33 {
    public static final tg2 a;
    private static final tx7 descriptor;

    static {
        tg2 tg2Var = new tg2();
        a = tg2Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.sound.eq.EqConfig", tg2Var, 2);
        tm6Var.l("preampDb", false);
        tm6Var.l("bands", false);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = vg2.c;
        double dA = 0.0d;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                dA = rf1VarS.A(tx7Var, 0);
                i |= 1;
            } else {
                if (iF != 1) {
                    qi0.j(iF);
                    return null;
                }
                list = (List) rf1VarS.p(tx7Var, 1, (w44) g84VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new vg2(i, dA, list);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        vg2 vg2Var = (vg2) obj;
        vg2Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = vg2.c;
        ep8VarA.g(tx7Var, 0, vg2Var.a);
        ep8VarA.s(tx7Var, 1, (w44) g84VarArr[1].getValue(), vg2Var.b);
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{h52.a, vg2.c[1].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
