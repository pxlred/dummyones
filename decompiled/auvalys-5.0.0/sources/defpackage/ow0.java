package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ow0 extends qv6 {
    public static final ow0 c = new ow0(zw0.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        mw0 mw0Var = (mw0) obj;
        mw0Var.getClass();
        char cG = rf1Var.g(this.b, i);
        mw0Var.b(mw0Var.d() + 1);
        char[] cArr = mw0Var.a;
        int i2 = mw0Var.b;
        mw0Var.b = i2 + 1;
        cArr[i2] = cG;
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        mw0 mw0Var = new mw0();
        mw0Var.a = cArr;
        mw0Var.b = cArr.length;
        mw0Var.b(10);
        return mw0Var;
    }

    @Override // defpackage.qv6
    public final Object n() {
        return new char[0];
    }

    @Override // defpackage.qv6
    public final void o(ep8 ep8Var, Object obj, int i) {
        char[] cArr = (char[]) obj;
        ep8Var.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            char c2 = cArr[i2];
            ep8Var.h(this.b, i2);
            ep8Var.e(c2);
        }
    }
}
