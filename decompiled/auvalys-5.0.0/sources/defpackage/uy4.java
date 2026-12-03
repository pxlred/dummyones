package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uy4 implements m33 {
    public static final uy4 a;
    private static final tx7 descriptor;

    static {
        uy4 uy4Var = new uy4();
        a = uy4Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.poster.Look", uy4Var, 7);
        tm6Var.l("grade", true);
        tm6Var.l("glow", true);
        tm6Var.l("keyLight", true);
        tm6Var.l("streak", true);
        tm6Var.l("sparkle", true);
        tm6Var.l("grain", true);
        tm6Var.l("rim", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = wy4.h;
        int i = 0;
        o53 o53Var = null;
        float fE = 0.0f;
        float fE2 = 0.0f;
        float fE3 = 0.0f;
        float fE4 = 0.0f;
        float fE5 = 0.0f;
        float fE6 = 0.0f;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    o53Var = (o53) rf1VarS.p(tx7Var, 0, (w44) g84VarArr[0].getValue(), o53Var);
                    i |= 1;
                    break;
                case 1:
                    fE = rf1VarS.e(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    fE2 = rf1VarS.e(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    fE3 = rf1VarS.e(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    fE4 = rf1VarS.e(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    fE5 = rf1VarS.e(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    fE6 = rf1VarS.e(tx7Var, 6);
                    i |= 64;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new wy4(i, o53Var, fE, fE2, fE3, fE4, fE5, fE6);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        wy4 wy4Var = (wy4) obj;
        wy4Var.getClass();
        float f = wy4Var.g;
        float f2 = wy4Var.f;
        float f3 = wy4Var.e;
        float f4 = wy4Var.d;
        float f5 = wy4Var.c;
        float f6 = wy4Var.b;
        o53 o53Var = wy4Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = wy4.h;
        if (ep8VarA.y(tx7Var) || o53Var != o53.Y) {
            ep8VarA.s(tx7Var, 0, (w44) g84VarArr[0].getValue(), o53Var);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f6, 0.15f) != 0) {
            ep8VarA.j(tx7Var, 1, f6);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f5, 0.3f) != 0) {
            ep8VarA.j(tx7Var, 2, f5);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f4, 0.0f) != 0) {
            ep8VarA.j(tx7Var, 3, f4);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f3, 0.45f) != 0) {
            ep8VarA.j(tx7Var, 4, f3);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f2, 0.0f) != 0) {
            ep8VarA.j(tx7Var, 5, f2);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f, 0.5f) != 0) {
            ep8VarA.j(tx7Var, 6, f);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        fs2 fs2Var = fs2.a;
        return new w44[]{wy4.h[0].getValue(), fs2Var, fs2Var, fs2Var, fs2Var, fs2Var, fs2Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
