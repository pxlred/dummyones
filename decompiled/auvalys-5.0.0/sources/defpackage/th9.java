package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class th9 implements Comparable {
    public final byte X;

    public /* synthetic */ th9(byte b) {
        this.X = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return tt3.s0(this.X & 255, ((th9) obj).X & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof th9) {
            return this.X == ((th9) obj).X;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.X);
    }

    public final String toString() {
        return String.valueOf(this.X & 255);
    }
}
