package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class as2 extends qv6 {
    public static final as2 c = new as2(fs2.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        zr2 zr2Var = (zr2) obj;
        zr2Var.getClass();
        float fE = rf1Var.e(this.b, i);
        zr2Var.b(zr2Var.d() + 1);
        float[] fArr = zr2Var.a;
        int i2 = zr2Var.b;
        zr2Var.b = i2 + 1;
        fArr[i2] = fE;
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        zr2 zr2Var = new zr2();
        zr2Var.a = fArr;
        zr2Var.b = fArr.length;
        zr2Var.b(10);
        return zr2Var;
    }

    @Override // defpackage.qv6
    public final Object n() {
        return new float[0];
    }

    @Override // defpackage.qv6
    public final void o(ep8 ep8Var, Object obj, int i) {
        float[] fArr = (float[]) obj;
        ep8Var.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ep8Var.j(this.b, i2, fArr[i2]);
        }
    }
}
