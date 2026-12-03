package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dk7 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        m52.g(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public dk7(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final float a() {
        return this.d - this.b;
    }

    public final float b() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dk7)) {
            return false;
        }
        dk7 dk7Var = (dk7) obj;
        return Float.compare(this.a, dk7Var.a) == 0 && Float.compare(this.b, dk7Var.b) == 0 && Float.compare(this.c, dk7Var.c) == 0 && Float.compare(this.d, dk7Var.d) == 0 && sd0.J(this.e, dk7Var.e) && sd0.J(this.f, dk7Var.f) && sd0.J(this.g, dk7Var.g) && sd0.J(this.h, dk7Var.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + wl1.c(this.g, wl1.c(this.f, wl1.c(this.e, yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String strR = t32.R(this.a);
        String strR2 = t32.R(this.b);
        String strR3 = t32.R(this.c);
        String strR4 = t32.R(this.d);
        StringBuilder sb = new StringBuilder();
        sb.append(strR);
        sb.append(", ");
        sb.append(strR2);
        sb.append(", ");
        sb.append(strR3);
        String strS = u06.s(sb, ", ", strR4);
        long j = this.e;
        long j2 = this.f;
        boolean zJ = sd0.J(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (zJ && sd0.J(j2, j3) && sd0.J(j3, j4)) {
            int i = (int) (j >> 32);
            int i2 = (int) (j & 4294967295L);
            if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
                return u06.o("RoundRect(rect=", strS, ", radius=", t32.R(Float.intBitsToFloat(i)), ")");
            }
            String strR5 = t32.R(Float.intBitsToFloat(i));
            return u06.s(um2.o("RoundRect(rect=", strS, ", x=", strR5, ", y="), t32.R(Float.intBitsToFloat(i2)), ")");
        }
        String strS0 = sd0.s0(j);
        String strS02 = sd0.s0(j2);
        String strS03 = sd0.s0(j3);
        String strS04 = sd0.s0(j4);
        StringBuilder sbO = um2.o("RoundRect(rect=", strS, ", topLeft=", strS0, ", topRight=");
        um2.v(sbO, strS02, ", bottomRight=", strS03, ", bottomLeft=");
        return u06.s(sbO, strS04, ")");
    }
}
