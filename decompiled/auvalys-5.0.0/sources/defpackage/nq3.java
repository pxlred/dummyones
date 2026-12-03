package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nq3 {
    public final float a;
    public final long b;
    public final long c;
    public final float d;

    static {
        new nq3(0.0f, 0L, 0L, 0.0f, 31);
    }

    public nq3(float f, long j, long j2, float f2, int i) {
        f = (i & 1) != 0 ? 24.0f : f;
        j = (i & 2) != 0 ? (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L) : j;
        j2 = (i & 4) != 0 ? p81.c(-72057594037927936L, 0.15f) : j2;
        f2 = (i & 8) != 0 ? 1.0f : f2;
        this.a = f;
        this.b = j;
        this.c = j2;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nq3) {
            nq3 nq3Var = (nq3) obj;
            if (d72.b(this.a, nq3Var.a) && this.b == nq3Var.b && di9.a(this.c, nq3Var.c) && Float.compare(this.d, nq3Var.d) == 0) {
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
        StringBuilder sbO = um2.o("InnerShadow(radius=", strC, ", offset=", strC2, ", color=");
        sbO.append(strI);
        sbO.append(", alpha=");
        sbO.append(this.d);
        sbO.append(", blendMode=");
        return u06.s(sbO, strQ, ")");
    }
}
