package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u69 implements m33 {
    public static final u69 a;
    private static final tx7 descriptor;

    static {
        u69 u69Var = new u69();
        a = u69Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.poster.TextItem", u69Var, 8);
        tm6Var.l("uid", false);
        tm6Var.l("text", false);
        tm6Var.l("style", true);
        tm6Var.l("color", true);
        tm6Var.l("x", false);
        tm6Var.l("y", false);
        tm6Var.l("size", true);
        tm6Var.l("turn", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = w69.i;
        Object obj = null;
        int i = 0;
        int iQ = 0;
        String strJ = null;
        String strJ2 = null;
        a89 a89Var = null;
        float fE = 0.0f;
        float fE2 = 0.0f;
        float fE3 = 0.0f;
        float fE4 = 0.0f;
        boolean z = true;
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
                    a89Var = (a89) rf1VarS.p(tx7Var, 2, (w44) g84VarArr[2].getValue(), a89Var);
                    i |= 4;
                    break;
                case 3:
                    iQ = rf1VarS.q(tx7Var, 3);
                    i |= 8;
                    continue;
                case 4:
                    fE = rf1VarS.e(tx7Var, 4);
                    i |= 16;
                    continue;
                case 5:
                    fE2 = rf1VarS.e(tx7Var, 5);
                    i |= 32;
                    continue;
                case 6:
                    fE3 = rf1VarS.e(tx7Var, 6);
                    i |= 64;
                    continue;
                case 7:
                    fE4 = rf1VarS.e(tx7Var, 7);
                    i |= 128;
                    continue;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new w69(i, strJ, strJ2, a89Var, iQ, fE, fE2, fE3, fE4);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        w69 w69Var = (w69) obj;
        w69Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = w69.i;
        String str = w69Var.a;
        float f = w69Var.h;
        float f2 = w69Var.g;
        int i = w69Var.d;
        a89 a89Var = w69Var.c;
        ep8VarA.w(tx7Var, 0, str);
        ep8VarA.w(tx7Var, 1, w69Var.b);
        if (ep8VarA.y(tx7Var) || a89Var != a89.Y) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), a89Var);
        }
        if (ep8VarA.y(tx7Var) || i != -1) {
            ep8VarA.n(3, i, tx7Var);
        }
        ep8VarA.j(tx7Var, 4, w69Var.e);
        ep8VarA.j(tx7Var, 5, w69Var.f);
        if (ep8VarA.y(tx7Var) || Float.compare(f2, 1.0f) != 0) {
            ep8VarA.j(tx7Var, 6, f2);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f, 0.0f) != 0) {
            ep8VarA.j(tx7Var, 7, f);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = w69.i;
        np8 np8Var = np8.a;
        fs2 fs2Var = fs2.a;
        return new w44[]{np8Var, np8Var, g84VarArr[2].getValue(), ss3.a, fs2Var, fs2Var, fs2Var, fs2Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
