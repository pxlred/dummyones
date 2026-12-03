package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ux4 extends qv6 {
    public static final ux4 c = new ux4(qy4.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        tx4 tx4Var = (tx4) obj;
        tx4Var.getClass();
        long jD = rf1Var.D(this.b, i);
        tx4Var.b(tx4Var.d() + 1);
        long[] jArr = tx4Var.a;
        int i2 = tx4Var.b;
        tx4Var.b = i2 + 1;
        jArr[i2] = jD;
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        tx4 tx4Var = new tx4();
        tx4Var.a = jArr;
        tx4Var.b = jArr.length;
        tx4Var.b(10);
        return tx4Var;
    }

    @Override // defpackage.qv6
    public final Object n() {
        return new long[0];
    }

    @Override // defpackage.qv6
    public final void o(ep8 ep8Var, Object obj, int i) {
        long[] jArr = (long[]) obj;
        ep8Var.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ep8Var.p(this.b, i2, jArr[i2]);
        }
    }
}
