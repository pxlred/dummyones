package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tu0 implements m33 {
    public static final tu0 a;
    private static final tx7 descriptor;

    static {
        tu0 tu0Var = new tu0();
        a = tu0Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.poster.CardState", tu0Var, 8);
        tm6Var.l("x", false);
        tm6Var.l("y", false);
        tm6Var.l("scale", false);
        tm6Var.l("turn", true);
        tm6Var.l("tiltSide", true);
        tm6Var.l("tiltForward", true);
        tm6Var.l("lift", true);
        tm6Var.l("moved", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        int i = 0;
        boolean zY = false;
        float fE = 0.0f;
        float fE2 = 0.0f;
        float fE3 = 0.0f;
        float fE4 = 0.0f;
        float fE5 = 0.0f;
        float fE6 = 0.0f;
        float fE7 = 0.0f;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    fE = rf1VarS.e(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    fE2 = rf1VarS.e(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    fE3 = rf1VarS.e(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    fE4 = rf1VarS.e(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    fE5 = rf1VarS.e(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    fE6 = rf1VarS.e(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    fE7 = rf1VarS.e(tx7Var, 6);
                    i |= 64;
                    break;
                case 7:
                    zY = rf1VarS.y(tx7Var, 7);
                    i |= 128;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new vu0(i, fE, fE2, fE3, fE4, fE5, fE6, fE7, zY);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        vu0 vu0Var = (vu0) obj;
        vu0Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        float f = vu0Var.a;
        boolean z = vu0Var.h;
        float f2 = vu0Var.g;
        float f3 = vu0Var.f;
        float f4 = vu0Var.e;
        float f5 = vu0Var.d;
        ep8VarA.j(tx7Var, 0, f);
        ep8VarA.j(tx7Var, 1, vu0Var.b);
        ep8VarA.j(tx7Var, 2, vu0Var.c);
        if (ep8VarA.y(tx7Var) || Float.compare(f5, 0.0f) != 0) {
            ep8VarA.j(tx7Var, 3, f5);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f4, 0.0f) != 0) {
            ep8VarA.j(tx7Var, 4, f4);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f3, 0.0f) != 0) {
            ep8VarA.j(tx7Var, 5, f3);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f2, 0.5f) != 0) {
            ep8VarA.j(tx7Var, 6, f2);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 7, z);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        fs2 fs2Var = fs2.a;
        return new w44[]{fs2Var, fs2Var, fs2Var, fs2Var, fs2Var, fs2Var, fs2Var, ld0.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
