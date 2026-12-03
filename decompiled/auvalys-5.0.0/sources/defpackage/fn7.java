package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class fn7 {
    public final xr5 a;
    public final int b;
    public final li5 c;
    public boolean d;

    public fn7(jx2 jx2Var, xr5 xr5Var) {
        this.a = xr5Var;
        this.c = jx2Var.l;
        this.b = jl8.f(jx2Var.o);
    }

    public static String h(jx2 jx2Var, List list) {
        String str = jx2Var.o;
        v81 v81Var = jx2Var.E;
        str.getClass();
        boolean zJ = tj5.j(str);
        pm3 pm3Var = new pm3(4);
        pm3Var.f(str);
        if (zJ) {
            pm3Var.c("video/hevc");
            pm3Var.c("video/avc");
        }
        pm3Var.g(list);
        fm3 fm3VarA = pm3Var.h().a();
        for (int i = 0; i < fm3VarA.size(); i++) {
            String str2 = (String) fm3VarA.get(i);
            if (list.contains(str2)) {
                if (zJ && v81.h(v81Var)) {
                    if (!se2.f(str2, v81Var).isEmpty()) {
                        return str2;
                    }
                } else if (!se2.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract z53 i(vc2 vc2Var, jx2 jx2Var, int i);

    public abstract ut1 j();

    public abstract jx2 k();

    public abstract boolean l();

    public boolean m() {
        return false;
    }

    public abstract void o();

    public void n() {
    }
}
