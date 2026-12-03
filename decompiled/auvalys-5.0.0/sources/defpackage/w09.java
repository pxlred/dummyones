package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w09 implements m33 {
    public static final w09 a;
    private static final tx7 descriptor;

    static {
        w09 w09Var = new w09();
        a = w09Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.temu.TemuJson.ListBody", w09Var, 1);
        tm6Var.l("temu", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = y09.b;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else {
                if (iF != 0) {
                    qi0.j(iF);
                    return null;
                }
                list = (List) rf1VarS.p(tx7Var, 0, (w44) g84VarArr[0].getValue(), list);
                i = 1;
            }
        }
        rf1VarS.m(tx7Var);
        return new y09(i, list);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        y09 y09Var = (y09) obj;
        y09Var.getClass();
        List list = y09Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = y09.b;
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 0, (w44) g84VarArr[0].getValue(), list);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{y09.b[0].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
