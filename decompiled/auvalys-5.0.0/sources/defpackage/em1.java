package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class em1 extends b1 {
    public static final zh0 Z = new zh0(19);
    public final String Y;

    public em1(String str) {
        super(Z);
        this.Y = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof em1) && this.Y.equals(((em1) obj).Y);
    }

    public final int hashCode() {
        return this.Y.hashCode();
    }

    public final String toString() {
        return "CoroutineName(" + this.Y + ')';
    }
}
