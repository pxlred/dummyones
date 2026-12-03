package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pg2 implements m33 {
    public static final pg2 a;
    private static final tx7 descriptor;

    static {
        pg2 pg2Var = new pg2();
        a = pg2Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.sound.eq.EqBand", pg2Var, 5);
        tm6Var.l("type", true);
        tm6Var.l("freqHz", false);
        tm6Var.l("gainDb", true);
        tm6Var.l("q", true);
        tm6Var.l("enabled", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = rg2.f;
        int i = 0;
        boolean zY = false;
        rp2 rp2Var = null;
        double dA = 0.0d;
        double dA2 = 0.0d;
        double dA3 = 0.0d;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                rp2Var = (rp2) rf1VarS.p(tx7Var, 0, (w44) g84VarArr[0].getValue(), rp2Var);
                i |= 1;
            } else if (iF == 1) {
                dA = rf1VarS.A(tx7Var, 1);
                i |= 2;
            } else if (iF == 2) {
                dA2 = rf1VarS.A(tx7Var, 2);
                i |= 4;
            } else if (iF == 3) {
                dA3 = rf1VarS.A(tx7Var, 3);
                i |= 8;
            } else {
                if (iF != 4) {
                    qi0.j(iF);
                    return null;
                }
                zY = rf1VarS.y(tx7Var, 4);
                i |= 16;
            }
        }
        rf1VarS.m(tx7Var);
        return new rg2(i, rp2Var, dA, dA2, dA3, zY);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        rg2 rg2Var = (rg2) obj;
        rg2Var.getClass();
        rp2 rp2Var = rg2Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = rg2.f;
        if (ep8VarA.y(tx7Var) || rp2Var != rp2.Y) {
            ep8VarA.s(tx7Var, 0, (w44) g84VarArr[0].getValue(), rp2Var);
        }
        double d = rg2Var.b;
        boolean z = rg2Var.e;
        double d2 = rg2Var.d;
        double d3 = rg2Var.c;
        ep8VarA.g(tx7Var, 1, d);
        if (ep8VarA.y(tx7Var) || Double.compare(d3, 0.0d) != 0) {
            ep8VarA.g(tx7Var, 2, d3);
        }
        if (ep8VarA.y(tx7Var) || Double.compare(d2, 1.3d) != 0) {
            ep8VarA.g(tx7Var, 3, d2);
        }
        if (ep8VarA.y(tx7Var) || !z) {
            ep8VarA.c(tx7Var, 4, z);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        h52 h52Var = h52.a;
        return new w44[]{rg2.f[0].getValue(), h52Var, h52Var, h52Var, ld0.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
