package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t17 implements Comparable {
    public int X = -1;
    public double Y = -1.0d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        t17 t17Var = (t17) obj;
        t17Var.getClass();
        return Double.compare(this.Y, t17Var.Y);
    }
}
