package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class l11 implements m33 {
    public static final l11 a;
    private static final tx7 descriptor;

    static {
        l11 l11Var = new l11();
        a = l11Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.chord.ChordStore.StoredUser", l11Var, 6);
        tm6Var.l("transpose", true);
        tm6Var.l("capo", true);
        tm6Var.l("simplify", true);
        tm6Var.l("edits", true);
        tm6Var.l("version", true);
        tm6Var.l("capoManual", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = o11.g;
        boolean z = true;
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        List list = null;
        String strJ = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iQ = rf1VarS.q(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    iQ2 = rf1VarS.q(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    zY = rf1VarS.y(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    list = (List) rf1VarS.p(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    strJ = rf1VarS.j(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    zY2 = rf1VarS.y(tx7Var, 5);
                    i |= 32;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new o11(i, iQ, iQ2, zY, list, strJ, zY2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        o11 o11Var = (o11) obj;
        o11Var.getClass();
        boolean z = o11Var.f;
        String str = o11Var.e;
        List list = o11Var.d;
        boolean z2 = o11Var.c;
        int i = o11Var.b;
        int i2 = o11Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = o11.g;
        if (ep8VarA.y(tx7Var) || i2 != 0) {
            ep8VarA.n(0, i2, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || i != 0) {
            ep8VarA.n(1, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || z2) {
            ep8VarA.c(tx7Var, 2, z2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str, "")) {
            ep8VarA.w(tx7Var, 4, str);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 5, z);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = o11.g;
        ss3 ss3Var = ss3.a;
        ld0 ld0Var = ld0.a;
        return new w44[]{ss3Var, ss3Var, ld0Var, g84VarArr[3].getValue(), np8.a, ld0Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
