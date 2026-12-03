package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ly0 implements m33 {
    public static final ly0 a;
    private static final tx7 descriptor;

    static {
        ly0 ly0Var = new ly0();
        a = ly0Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.model.Chip", ly0Var, 2);
        tm6Var.l("title", false);
        tm6Var.l("link", false);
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
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strJ = rf1VarS.j(tx7Var, 0);
                i |= 1;
            } else {
                if (iF != 1) {
                    qi0.j(iF);
                    return null;
                }
                kj4Var = (kj4) rf1VarS.p(tx7Var, 1, ij4.a, kj4Var);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new ny0(i, strJ, kj4Var);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        ny0 ny0Var = (ny0) obj;
        ny0Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        ep8VarA.w(tx7Var, 0, ny0Var.a);
        ep8VarA.s(tx7Var, 1, ij4.a, ny0Var.b);
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{np8.a, ij4.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
