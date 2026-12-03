package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ev4 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public ev4(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ev4)) {
            return false;
        }
        ev4 ev4Var = (ev4) obj;
        return this.a == ev4Var.a && this.b == ev4Var.b && this.c == ev4Var.c && this.d == ev4Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + fo0.d(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("LocalCounts(liked=", this.a, ", library=", this.b, ", ownPlaylists=");
        sbU.append(this.c);
        sbU.append(", plays=");
        sbU.append(this.d);
        sbU.append(")");
        return sbU.toString();
    }
}
