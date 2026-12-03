package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c52 extends qv6 {
    public static final c52 c = new c52(h52.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        b52 b52Var = (b52) obj;
        b52Var.getClass();
        double dA = rf1Var.A(this.b, i);
        b52Var.b(b52Var.d() + 1);
        double[] dArr = b52Var.a;
        int i2 = b52Var.b;
        b52Var.b = i2 + 1;
        dArr[i2] = dA;
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        b52 b52Var = new b52();
        b52Var.a = dArr;
        b52Var.b = dArr.length;
        b52Var.b(10);
        return b52Var;
    }

    @Override // defpackage.qv6
    public final Object n() {
        return new double[0];
    }

    @Override // defpackage.qv6
    public final void o(ep8 ep8Var, Object obj, int i) {
        double[] dArr = (double[]) obj;
        ep8Var.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ep8Var.g(this.b, i2, dArr[i2]);
        }
    }
}
