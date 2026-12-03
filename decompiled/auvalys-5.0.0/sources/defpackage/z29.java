package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class z29 implements m33 {
    public static final z29 a;
    private static final tx7 descriptor;

    static {
        z29 z29Var = new z29();
        a = z29Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.temu.TemuSummary", z29Var, 2);
        tm6Var.l("key", false);
        tm6Var.l("match", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        String strJ = null;
        Integer num = null;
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
                num = (Integer) rf1VarS.w(tx7Var, 1, ss3.a, num);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new b39(i, strJ, num);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        b39 b39Var = (b39) obj;
        b39Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str = b39Var.a;
        Integer num = b39Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || num != null) {
            ep8VarA.r(tx7Var, 1, ss3.a, num);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{np8.a, y76.F(ss3.a)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
