package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ub9 {
    public static wb9 a(double d, double d2) {
        g93 g93Var;
        vb9 vb9Var = new vb9(d, d2);
        int i = 100;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                g93Var = new g93(rr5.o0(vb9Var.a, vb9Var.b, i2));
                break;
            }
            int i3 = (i2 + i) / 2;
            int i4 = i3 + 1;
            boolean z = vb9Var.a(i3) < vb9Var.a(i4);
            if (vb9Var.a(i3) >= vb9Var.b - 0.01d) {
                if (Math.abs(i2 - 50) < Math.abs(i - 50)) {
                    i = i3;
                } else {
                    if (i2 == i3) {
                        g93Var = new g93(rr5.o0(vb9Var.a, vb9Var.b, i2));
                        break;
                    }
                    i2 = i3;
                }
            } else if (z) {
                i2 = i4;
            } else {
                i = i3;
            }
        }
        return new wb9(d, d2, g93Var);
    }
}
