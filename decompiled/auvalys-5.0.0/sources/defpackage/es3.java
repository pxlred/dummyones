package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class es3 extends qv6 {
    public static final es3 c = new es3(ss3.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        ds3 ds3Var = (ds3) obj;
        ds3Var.getClass();
        int iQ = rf1Var.q(this.b, i);
        ds3Var.b(ds3Var.d() + 1);
        int[] iArr = ds3Var.a;
        int i2 = ds3Var.b;
        ds3Var.b = i2 + 1;
        iArr[i2] = iQ;
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        ds3 ds3Var = new ds3();
        ds3Var.a = iArr;
        ds3Var.b = iArr.length;
        ds3Var.b(10);
        return ds3Var;
    }

    @Override // defpackage.qv6
    public final Object n() {
        return new int[0];
    }

    @Override // defpackage.qv6
    public final void o(ep8 ep8Var, Object obj, int i) {
        int[] iArr = (int[]) obj;
        ep8Var.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ep8Var.n(i2, iArr[i2], this.b);
        }
    }
}
