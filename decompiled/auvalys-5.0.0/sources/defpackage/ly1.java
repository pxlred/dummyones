package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ly1 extends ry1 implements Comparable {
    public final int i0;
    public final int j0;

    public ly1(int i, sc9 sc9Var, int i2, oy1 oy1Var, int i3) {
        super(i, sc9Var, i2);
        this.i0 = ha0.l(i3, oy1Var.B0) ? 1 : 0;
        this.j0 = this.h0.b();
    }

    @Override // defpackage.ry1
    public final int a() {
        return this.i0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.j0, ((ly1) obj).j0);
    }
}
