package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class di9 implements Comparable {
    public final long X;

    public /* synthetic */ di9(long j) {
        this.X = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return tt3.t0(this.X ^ Long.MIN_VALUE, ((di9) obj).X ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof di9) {
            return this.X == ((di9) obj).X;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.X);
    }

    public final String toString() {
        long j = this.X;
        if (j >= 0) {
            y76.q(10);
            String string = Long.toString(j, 10);
            string.getClass();
            return string;
        }
        long j2 = ((j >>> 1) / 10) << 1;
        long j3 = j - (j2 * 10);
        if (j3 >= 10) {
            j3 -= 10;
            j2++;
        }
        y76.q(10);
        String string2 = Long.toString(j2, 10);
        string2.getClass();
        y76.q(10);
        String string3 = Long.toString(j3, 10);
        string3.getClass();
        return string2.concat(string3);
    }
}
