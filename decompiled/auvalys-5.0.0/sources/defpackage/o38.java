package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o38 extends qv6 {
    public static final o38 c = new o38(p38.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        n38 n38Var = (n38) obj;
        n38Var.getClass();
        short sL = rf1Var.l(this.b, i);
        n38Var.b(n38Var.d() + 1);
        short[] sArr = n38Var.a;
        int i2 = n38Var.b;
        n38Var.b = i2 + 1;
        sArr[i2] = sL;
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        n38 n38Var = new n38();
        n38Var.a = sArr;
        n38Var.b = sArr.length;
        n38Var.b(10);
        return n38Var;
    }

    @Override // defpackage.qv6
    public final Object n() {
        return new short[0];
    }

    @Override // defpackage.qv6
    public final void o(ep8 ep8Var, Object obj, int i) {
        short[] sArr = (short[]) obj;
        ep8Var.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            short s = sArr[i2];
            ep8Var.h(this.b, i2);
            ep8Var.u(s);
        }
    }
}
