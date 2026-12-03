package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ii9 implements Comparable {
    public final short X;

    public /* synthetic */ ii9(short s) {
        this.X = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return tt3.s0(this.X & 65535, ((ii9) obj).X & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ii9) {
            return this.X == ((ii9) obj).X;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.X);
    }

    public final String toString() {
        return String.valueOf(this.X & 65535);
    }
}
