package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f08 {
    public static final f08 e = new f08(0.0f, 31, 0, 0);
    public final float a;
    public final long b;
    public final long c;
    public final float d;

    public f08(float f, int i, long j, long j2) {
        j = (i & 2) != 0 ? (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(4.0f) & 4294967295L) : j;
        j2 = (i & 4) != 0 ? p81.c(-72057594037927936L, 0.1f) : j2;
        f = (i & 8) != 0 ? 1.0f : f;
        this.a = 24.0f;
        this.b = j;
        this.c = j2;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f08) {
            f08 f08Var = (f08) obj;
            if (d72.b(this.a, f08Var.a) && this.b == f08Var.b && di9.a(this.c, f08Var.c) && Float.compare(this.d, f08Var.d) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(3) + yf9.b(this.d, wl1.c(this.c, wl1.c(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strC = d72.c(this.a);
        String strC2 = g72.c(this.b);
        String strI = p81.i(this.c);
        String strQ = ah.Q(3);
        StringBuilder sbO = um2.o("Shadow(radius=", strC, ", offset=", strC2, ", color=");
        sbO.append(strI);
        sbO.append(", alpha=");
        sbO.append(this.d);
        sbO.append(", blendMode=");
        return u06.s(sbO, strQ, ")");
    }
}
