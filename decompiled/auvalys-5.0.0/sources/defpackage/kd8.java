package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kd8 {
    public final xb8 a;
    public final int b;
    public final long c;

    public kd8(xb8 xb8Var, int i, long j) {
        this.a = xb8Var;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd8)) {
            return false;
        }
        kd8 kd8Var = (kd8) obj;
        return this.a.equals(kd8Var.a) && this.b == kd8Var.b && this.c == kd8Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + fo0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SongStat(song=");
        sb.append(this.a);
        sb.append(", plays=");
        sb.append(this.b);
        sb.append(", ms=");
        return u06.q(sb, this.c, ")");
    }
}
