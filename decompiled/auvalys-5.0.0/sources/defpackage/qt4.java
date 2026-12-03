package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qt4 implements m33 {
    public static final qt4 a;
    private static final tx7 descriptor;

    static {
        qt4 qt4Var = new qt4();
        a = qt4Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.live.LiveStore.State", qt4Var, 2);
        tm6Var.l("rulesAccepted", true);
        tm6Var.l("autoAdd", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        boolean zY = false;
        boolean zY2 = false;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                zY = rf1VarS.y(tx7Var, 0);
                i |= 1;
            } else {
                if (iF != 1) {
                    qi0.j(iF);
                    return null;
                }
                zY2 = rf1VarS.y(tx7Var, 1);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new st4(i, zY, zY2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        st4 st4Var = (st4) obj;
        st4Var.getClass();
        boolean z = st4Var.b;
        boolean z2 = st4Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || z2) {
            ep8VarA.c(tx7Var, 0, z2);
        }
        if (ep8VarA.y(tx7Var) || !z) {
            ep8VarA.c(tx7Var, 1, z);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        ld0 ld0Var = ld0.a;
        return new w44[]{ld0Var, ld0Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
