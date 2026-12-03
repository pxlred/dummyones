package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tt9 {
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public tt9(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt9)) {
            return false;
        }
        tt9 tt9Var = (tt9) obj;
        return this.a == tt9Var.a && this.b == tt9Var.b && this.c == tt9Var.c && this.d == tt9Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + wl1.c(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("VideoWord(charStart=", this.a, ", charEnd=", this.b, ", startMs=");
        sbU.append(this.c);
        return u06.r(sbU, ", endMs=", this.d, ")");
    }
}
