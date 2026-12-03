package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yh9 implements Comparable {
    public final int X;

    public /* synthetic */ yh9(int i) {
        this.X = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return tt3.s0(this.X ^ Integer.MIN_VALUE, ((yh9) obj).X ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yh9) {
            return this.X == ((yh9) obj).X;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.X);
    }

    public final String toString() {
        return String.valueOf(this.X & 4294967295L);
    }
}
