package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bi9 extends qv6 {
    public static final bi9 c = new bi9(ci9.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        return ((zh9) obj).X.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        ai9 ai9Var = (ai9) obj;
        ai9Var.getClass();
        int iK = rf1Var.b(this.b, i).k();
        ai9Var.b(ai9Var.d() + 1);
        int[] iArr = ai9Var.a;
        int i2 = ai9Var.b;
        ai9Var.b = i2 + 1;
        iArr[i2] = iK;
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        int[] iArr = ((zh9) obj).X;
        ai9 ai9Var = new ai9();
        ai9Var.a = iArr;
        ai9Var.b = iArr.length;
        ai9Var.b(10);
        return ai9Var;
    }

    @Override // defpackage.qv6
    public final Object n() {
        return new zh9(new int[0]);
    }

    @Override // defpackage.qv6
    public final void o(ep8 ep8Var, Object obj, int i) {
        int[] iArr = ((zh9) obj).X;
        ep8Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ep8Var.l(this.b, i2).m(iArr[i2]);
        }
    }
}
