package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hc2 {
    public static final hc2 a;
    public static final Set b;
    public static final Set c;
    public static final Set d;

    static {
        hc2 hc2Var = new hc2();
        a = hc2Var;
        py0 py0VarA = a(hc2Var, 0, null, 6);
        py0 py0VarA2 = a(hc2Var, 2, null, 6);
        py0 py0VarA3 = a(hc2Var, 4, null, 6);
        py0 py0VarA4 = a(hc2Var, 7, null, 6);
        py0 py0VarA5 = a(hc2Var, 9, null, 6);
        f17 f17Var = f17.i0;
        b = rt.i1(new py0[]{py0VarA, py0VarA2, py0VarA3, py0VarA4, py0VarA5, a(hc2Var, 9, f17Var, 4), a(hc2Var, 2, f17Var, 4), a(hc2Var, 4, f17Var, 4)});
        f17 f17Var2 = f17.n0;
        py0 py0VarA6 = a(hc2Var, 0, f17Var2, 4);
        py0 py0VarA7 = a(hc2Var, 2, f17Var2, 4);
        f17 f17Var3 = f17.m0;
        c = rt.i1(new py0[]{py0VarA6, py0VarA7, a(hc2Var, 2, f17Var3, 4), a(hc2Var, 9, f17Var2, 4), a(hc2Var, 9, f17Var3, 4), a(hc2Var, 4, f17Var2, 4)});
        f17 f17Var4 = f17.h0;
        d = rt.i1(new py0[]{new py0(7, f17Var4, 11), new py0(0, f17Var4, 4), new py0(2, f17Var4, 6), new py0(9, f17Var, 7)});
    }

    public static py0 a(hc2 hc2Var, int i, f17 f17Var, int i2) {
        if ((i2 & 2) != 0) {
            f17Var = f17.h0;
        }
        return new py0(i, f17Var, -1);
    }

    public static py0 b(py0 py0Var) {
        f17 f17Var = py0Var.b;
        int i = py0Var.a;
        py0 py0Var2 = new py0(i, f17Var, -1);
        if (c.contains(py0Var2)) {
            return py0Var2;
        }
        f17 f17VarA = f17Var.a();
        int i2 = py0Var.c;
        py0 py0Var3 = new py0(i, f17VarA, i2);
        return (i2 < 0 || !d.contains(py0Var3)) ? new py0(i, f17Var.a(), -1) : py0Var3;
    }
}
