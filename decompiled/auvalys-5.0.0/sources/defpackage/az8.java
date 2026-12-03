package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class az8 implements m33 {
    public static final az8 a;
    private static final tx7 descriptor;

    static {
        az8 az8Var = new az8();
        a = az8Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.temu.TasteArtist", az8Var, 3);
        tm6Var.l("n", false);
        tm6Var.l("w", true);
        tm6Var.l("nb", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = cz8.d;
        boolean z = true;
        int i = 0;
        int iQ = 0;
        String strJ = null;
        List list = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strJ = rf1VarS.j(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                iQ = rf1VarS.q(tx7Var, 1);
                i |= 2;
            } else {
                if (iF != 2) {
                    qi0.j(iF);
                    return null;
                }
                list = (List) rf1VarS.p(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
                i |= 4;
            }
        }
        rf1VarS.m(tx7Var);
        return new cz8(i, strJ, iQ, list);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        cz8 cz8Var = (cz8) obj;
        cz8Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = cz8.d;
        String str = cz8Var.a;
        List list = cz8Var.c;
        int i = cz8Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || i != 1) {
            ep8VarA.n(1, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{np8.a, ss3.a, cz8.d[2].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
