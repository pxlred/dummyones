package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tw6 implements m33 {
    public static final tw6 a;
    private static final tx7 descriptor;

    static {
        tw6 tw6Var = new tw6();
        a = tw6Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.profile.ProfileArtist", tw6Var, 2);
        tm6Var.l("name", true);
        tm6Var.l("thumb", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        boolean z = true;
        int i = 0;
        String strJ = null;
        String str = null;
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
                str = (String) rf1VarS.w(tx7Var, 1, np8.a, str);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new vw6(strJ, i, str);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        vw6 vw6Var = (vw6) obj;
        vw6Var.getClass();
        String str = vw6Var.b;
        String str2 = vw6Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str2, "")) {
            ep8VarA.w(tx7Var, 0, str2);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 1, np8.a, str);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        return new w44[]{np8Var, y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
