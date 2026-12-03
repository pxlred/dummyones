package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class f78 implements m33 {
    public static final f78 a;
    private static final tx7 descriptor;

    static {
        f78 f78Var = new f78();
        a = f78Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.playback.sleep.SleepWindow", f78Var, 2);
        tm6Var.l("start", true);
        tm6Var.l("end", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                iQ = rf1VarS.q(tx7Var, 0);
                i |= 1;
            } else {
                if (iF != 1) {
                    qi0.j(iF);
                    return null;
                }
                iQ2 = rf1VarS.q(tx7Var, 1);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new h78(i, iQ, iQ2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        h78 h78Var = (h78) obj;
        h78Var.getClass();
        int i = h78Var.b;
        int i2 = h78Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || i2 != 1320) {
            ep8VarA.n(0, i2, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || i != 360) {
            ep8VarA.n(1, i, tx7Var);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        ss3 ss3Var = ss3.a;
        return new w44[]{ss3Var, ss3Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
