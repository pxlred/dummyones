package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r7 implements m33 {
    public static final r7 a;
    private static final tx7 descriptor;

    static {
        r7 r7Var = new r7();
        a = r7Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.account.auvalys.AccountStore.Device", r7Var, 1);
        tm6Var.l("id", false);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        String strJ = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else {
                if (iF != 0) {
                    qi0.j(iF);
                    return null;
                }
                strJ = rf1VarS.j(tx7Var, 0);
                i = 1;
            }
        }
        rf1VarS.m(tx7Var);
        return new t7(i, strJ);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        t7 t7Var = (t7) obj;
        t7Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        ep8VarA.w(tx7Var, 0, t7Var.a);
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{np8.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
