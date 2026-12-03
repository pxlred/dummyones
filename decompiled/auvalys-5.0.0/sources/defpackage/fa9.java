package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fa9 implements Comparable {
    public final long X;

    public static long a(long j) {
        return (1 | (j - 1)) == Long.MAX_VALUE ? ta2.l(q42.C(j)) : q42.X(rl5.a(), j);
    }

    public static final long b(long j, long j2) {
        int i = rl5.b;
        if (((j2 - 1) | 1) != Long.MAX_VALUE) {
            return (1 | (j - 1)) == Long.MAX_VALUE ? q42.C(j) : q42.X(j, j2);
        }
        if (j != j2) {
            return ta2.l(q42.C(j2));
        }
        ww1 ww1Var = ta2.Y;
        return 0L;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        fa9 fa9Var = (fa9) obj;
        fa9Var.getClass();
        return ta2.c(b(this.X, fa9Var.X), 0L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fa9) {
            return this.X == ((fa9) obj).X;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.X);
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.X + ')';
    }
}
