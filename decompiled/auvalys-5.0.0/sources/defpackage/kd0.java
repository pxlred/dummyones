package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kd0 extends qv6 {
    public static final kd0 c = new kd0(ld0.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        jd0 jd0Var = (jd0) obj;
        jd0Var.getClass();
        boolean zY = rf1Var.y(this.b, i);
        jd0Var.b(jd0Var.d() + 1);
        boolean[] zArr = jd0Var.a;
        int i2 = jd0Var.b;
        jd0Var.b = i2 + 1;
        zArr[i2] = zY;
    }
}
