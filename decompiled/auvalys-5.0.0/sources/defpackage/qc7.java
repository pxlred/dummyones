package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qc7 {
    public static final qc7 e = new qc7(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public qc7(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static qc7 b(qc7 qc7Var, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = qc7Var.a;
        }
        float f4 = qc7Var.b;
        if ((i & 4) != 0) {
            f2 = qc7Var.c;
        }
        if ((i & 8) != 0) {
            f3 = qc7Var.d;
        }
        return new qc7(f, f4, f2, f3);
    }

    public final boolean a(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (fIntBitsToFloat >= this.a) & (fIntBitsToFloat < this.c) & (fIntBitsToFloat2 >= this.b) & (fIntBitsToFloat2 < this.d);
    }

    public final long c() {
        float f = this.c;
        float f2 = this.a;
        float fB = wl1.B(f, f2, 2.0f, f2);
        float f3 = this.b;
        float fB2 = wl1.B(this.d, f3, 2.0f, f3);
        return (Float.floatToRawIntBits(fB) << 32) | (Float.floatToRawIntBits(fB2) & 4294967295L);
    }

    public final long d() {
        float f = this.c - this.a;
        float f2 = this.d - this.b;
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public final long e() {
        return (Float.floatToRawIntBits(this.a) << 32) | (Float.floatToRawIntBits(this.b) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc7)) {
            return false;
        }
        qc7 qc7Var = (qc7) obj;
        return Float.compare(this.a, qc7Var.a) == 0 && Float.compare(this.b, qc7Var.b) == 0 && Float.compare(this.c, qc7Var.c) == 0 && Float.compare(this.d, qc7Var.d) == 0;
    }

    public final qc7 f(qc7 qc7Var) {
        return new qc7(Math.max(this.a, qc7Var.a), Math.max(this.b, qc7Var.b), Math.min(this.c, qc7Var.c), Math.min(this.d, qc7Var.d));
    }

    public final boolean g() {
        return (this.a >= this.c) | (this.b >= this.d);
    }

    public final boolean h(qc7 qc7Var) {
        return (this.a < qc7Var.c) & (qc7Var.a < this.c) & (this.b < qc7Var.d) & (qc7Var.b < this.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final qc7 i(float f, float f2) {
        return new qc7(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final qc7 j(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new qc7(Float.intBitsToFloat(i) + this.a, Float.intBitsToFloat(i2) + this.b, Float.intBitsToFloat(i) + this.c, Float.intBitsToFloat(i2) + this.d);
    }

    public final String toString() {
        String strR = t32.R(this.a);
        String strR2 = t32.R(this.b);
        return um2.l(um2.o("Rect.fromLTRB(", strR, ", ", strR2, ", "), t32.R(this.c), ", ", t32.R(this.d), ")");
    }
}
