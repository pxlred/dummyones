package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class my1 implements Comparable {
    public final boolean X;
    public final boolean Y;

    public my1(int i, jx2 jx2Var) {
        this.X = (jx2Var.e & 1) != 0;
        this.Y = ha0.l(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        my1 my1Var = (my1) obj;
        return ad1.a.d(this.Y, my1Var.Y).d(this.X, my1Var.X).f();
    }
}
