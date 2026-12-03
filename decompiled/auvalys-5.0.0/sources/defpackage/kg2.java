package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kg2 implements m33 {
    public static final kg2 a;
    private static final tx7 descriptor;

    static {
        kg2 kg2Var = new kg2();
        a = kg2Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.sound.eq.EqActive.Profile", kg2Var, 1);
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
        return new mg2(i, strJ);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        mg2 mg2Var = (mg2) obj;
        mg2Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        ep8VarA.w(tx7Var, 0, mg2Var.a);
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
