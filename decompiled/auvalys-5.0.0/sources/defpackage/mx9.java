package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mx9 implements Comparable {
    public final int X;
    public final ix9 Y;

    public mx9(int i, ix9 ix9Var) {
        this.X = i;
        this.Y = ix9Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.X, ((mx9) obj).X);
    }
}
