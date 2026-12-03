package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sl5 implements m33 {
    public static final sl5 a;
    private static final tx7 descriptor;

    static {
        sl5 sl5Var = new sl5();
        a = sl5Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.model.Mood", sl5Var, 3);
        tm6Var.l("title", false);
        tm6Var.l("link", false);
        tm6Var.l("color", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        String strJ = null;
        kj4 kj4Var = null;
        Long l = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strJ = rf1VarS.j(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                kj4Var = (kj4) rf1VarS.p(tx7Var, 1, ij4.a, kj4Var);
                i |= 2;
            } else {
                if (iF != 2) {
                    qi0.j(iF);
                    return null;
                }
                l = (Long) rf1VarS.w(tx7Var, 2, qy4.a, l);
                i |= 4;
            }
        }
        rf1VarS.m(tx7Var);
        return new ul5(i, strJ, kj4Var, l);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        ul5 ul5Var = (ul5) obj;
        ul5Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = ul5Var.a;
        Long l = ul5Var.c;
        ep8VarA.w(tx7Var, 0, str);
        ep8VarA.s(tx7Var, 1, ij4.a, ul5Var.b);
        if (ep8VarA.y(tx7Var) || l != null) {
            ep8VarA.r(tx7Var, 2, qy4.a, l);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{np8.a, ij4.a, y76.F(qy4.a)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
