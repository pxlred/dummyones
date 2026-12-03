package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kd6 {
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public kd6(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public static kd6 a(kd6 kd6Var, int i, int i2, long j, long j2, int i3) {
        if ((i3 & 1) != 0) {
            i = kd6Var.a;
        }
        int i4 = i;
        if ((i3 & 2) != 0) {
            i2 = kd6Var.b;
        }
        int i5 = i2;
        if ((i3 & 4) != 0) {
            j = kd6Var.c;
        }
        long j3 = j;
        if ((i3 & 8) != 0) {
            j2 = kd6Var.d;
        }
        kd6Var.getClass();
        return new kd6(i4, i5, j3, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd6)) {
            return false;
        }
        kd6 kd6Var = (kd6) obj;
        return this.a == kd6Var.a && this.b == kd6Var.b && this.c == kd6Var.c && this.d == kd6Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + wl1.c(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("Piece(charStart=", this.a, ", charEnd=", this.b, ", startMs=");
        sbU.append(this.c);
        return u06.r(sbU, ", endMs=", this.d, ")");
    }
}
