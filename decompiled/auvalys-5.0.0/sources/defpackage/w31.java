package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w31 implements AutoCloseable, im1 {
    public final zl1 X;

    public w31(zl1 zl1Var) {
        zl1Var.getClass();
        this.X = zl1Var;
    }

    @Override // defpackage.im1
    public final zl1 H() {
        return this.X;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        y12.K(this.X, null);
    }
}
