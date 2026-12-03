package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bm8 implements m33 {
    public static final bm8 a;
    private static final tx7 descriptor;

    static {
        bm8 bm8Var = new bm8();
        a = bm8Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.poster.StickerItem", bm8Var, 8);
        tm6Var.l("uid", false);
        tm6Var.l("kind", false);
        tm6Var.l("userId", true);
        tm6Var.l("x", false);
        tm6Var.l("y", false);
        tm6Var.l("size", true);
        tm6Var.l("turn", true);
        tm6Var.l("mirror", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = dm8.i;
        Object obj = null;
        int i = 0;
        boolean zY = false;
        String strJ = null;
        fm8 fm8Var = null;
        String str = null;
        float fE = 0.0f;
        float fE2 = 0.0f;
        float fE3 = 0.0f;
        float fE4 = 0.0f;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strJ = rf1VarS.j(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    fm8Var = (fm8) rf1VarS.p(tx7Var, 1, (w44) g84VarArr[1].getValue(), fm8Var);
                    i |= 2;
                    break;
                case 2:
                    str = (String) rf1VarS.w(tx7Var, 2, np8.a, str);
                    i |= 4;
                    break;
                case 3:
                    fE = rf1VarS.e(tx7Var, 3);
                    i |= 8;
                    continue;
                case 4:
                    fE2 = rf1VarS.e(tx7Var, 4);
                    i |= 16;
                    continue;
                case 5:
                    fE3 = rf1VarS.e(tx7Var, 5);
                    i |= 32;
                    continue;
                case 6:
                    fE4 = rf1VarS.e(tx7Var, 6);
                    i |= 64;
                    continue;
                case 7:
                    zY = rf1VarS.y(tx7Var, 7);
                    i |= 128;
                    continue;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new dm8(i, strJ, fm8Var, str, fE, fE2, fE3, fE4, zY);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        dm8 dm8Var = (dm8) obj;
        dm8Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = dm8.i;
        String str = dm8Var.a;
        boolean z = dm8Var.h;
        float f = dm8Var.g;
        float f2 = dm8Var.f;
        String str2 = dm8Var.c;
        ep8VarA.w(tx7Var, 0, str);
        ep8VarA.s(tx7Var, 1, (w44) g84VarArr[1].getValue(), dm8Var.b);
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 2, np8.a, str2);
        }
        ep8VarA.j(tx7Var, 3, dm8Var.d);
        ep8VarA.j(tx7Var, 4, dm8Var.e);
        if (ep8VarA.y(tx7Var) || Float.compare(f2, 1.0f) != 0) {
            ep8VarA.j(tx7Var, 5, f2);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f, 0.0f) != 0) {
            ep8VarA.j(tx7Var, 6, f);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 7, z);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = dm8.i;
        np8 np8Var = np8.a;
        fs2 fs2Var = fs2.a;
        return new w44[]{np8Var, g84VarArr[1].getValue(), y76.F(np8Var), fs2Var, fs2Var, fs2Var, fs2Var, ld0.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
