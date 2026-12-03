package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g08 {
    public static final g08 d = new g08(-72057594037927936L, 0, 0.0f);
    public final long a;
    public final long b;
    public final float c;

    public g08(long j, long j2, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g08)) {
            return false;
        }
        g08 g08Var = (g08) obj;
        return di9.a(this.a, g08Var.a) && dy5.c(this.b, g08Var.b) && this.c == g08Var.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + wl1.c(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Shadow(color=", p81.i(this.a), ", offset=", dy5.h(this.b), ", blurRadius=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
