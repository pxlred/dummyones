package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yl6 implements m33 {
    public static final yl6 a;
    private static final tx7 descriptor;

    static {
        yl6 yl6Var = new yl6();
        a = yl6Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.playlists.PlaylistShareStore.Data", yl6Var, 2);
        tm6Var.l("user", true);
        tm6Var.l("entries", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = am6.c;
        boolean z = true;
        int i = 0;
        String strJ = null;
        Map map = null;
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
                map = (Map) rf1VarS.p(tx7Var, 1, (w44) g84VarArr[1].getValue(), map);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new am6(i, strJ, map);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        am6 am6Var = (am6) obj;
        am6Var.getClass();
        Map map = am6Var.b;
        String str = am6Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = am6.c;
        if (ep8VarA.y(tx7Var) || !tt3.o0(str, "")) {
            ep8VarA.w(tx7Var, 0, str);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(map, he2.X)) {
            ep8VarA.s(tx7Var, 1, (w44) g84VarArr[1].getValue(), map);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{np8.a, am6.c[1].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
