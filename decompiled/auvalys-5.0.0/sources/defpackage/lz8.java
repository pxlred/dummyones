package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lz8 implements m33 {
    public static final lz8 a;
    private static final tx7 descriptor;

    static {
        lz8 lz8Var = new lz8();
        a = lz8Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.temu.TasteSnapshot", lz8Var, 5);
        tm6Var.l("v", true);
        tm6Var.l("at", true);
        tm6Var.l("songs", true);
        tm6Var.l("artists", true);
        tm6Var.l("langs", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = nz8.f;
        int i = 0;
        int iQ = 0;
        long jD = 0;
        List list = null;
        List list2 = null;
        Map map = null;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                iQ = rf1VarS.q(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                jD = rf1VarS.D(tx7Var, 1);
                i |= 2;
            } else if (iF == 2) {
                list = (List) rf1VarS.p(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
                i |= 4;
            } else if (iF == 3) {
                list2 = (List) rf1VarS.p(tx7Var, 3, (w44) g84VarArr[3].getValue(), list2);
                i |= 8;
            } else {
                if (iF != 4) {
                    qi0.j(iF);
                    return null;
                }
                map = (Map) rf1VarS.p(tx7Var, 4, (w44) g84VarArr[4].getValue(), map);
                i |= 16;
            }
        }
        rf1VarS.m(tx7Var);
        return new nz8(i, iQ, jD, list, list2, map);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        nz8 nz8Var = (nz8) obj;
        nz8Var.getClass();
        Map map = nz8Var.e;
        List list = nz8Var.d;
        List list2 = nz8Var.c;
        long j = nz8Var.b;
        int i = nz8Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = nz8.f;
        if (ep8VarA.y(tx7Var) || i != 1) {
            ep8VarA.n(0, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 1, j);
        }
        boolean zY = ep8VarA.y(tx7Var);
        ge2 ge2Var = ge2.X;
        if (zY || !tt3.o0(list2, ge2Var)) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), list2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2Var)) {
            ep8VarA.s(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(map, he2.X)) {
            ep8VarA.s(tx7Var, 4, (w44) g84VarArr[4].getValue(), map);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = nz8.f;
        return new w44[]{ss3.a, qy4.a, g84VarArr[2].getValue(), g84VarArr[3].getValue(), g84VarArr[4].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
