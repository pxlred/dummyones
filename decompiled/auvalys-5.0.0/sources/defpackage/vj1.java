package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vj1 implements vo6 {
    public final f13 a;

    public static float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    @Override // defpackage.vo6
    public long a(qs3 qs3Var, long j, y64 y64Var, long j2) {
        return (mj7.i0(qs3Var.b + ((int) (r0 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true) & 4294967295L) | (mj7.i0(qs3Var.a + ((int) (((ms3) this.a.a()).a >> 32)), (int) (j2 >> 32), (int) (j >> 32), y64Var == y64.X) << 32);
    }

    public Object b(long j) {
        return Float.valueOf(c(j));
    }

    public long d(Object obj) {
        return Float.floatToRawIntBits(((Number) obj).floatValue());
    }

    public boolean e(long j) {
        return Math.abs(c(j)) < 0.5f;
    }

    public long f(long j, long j2) {
        return Float.floatToRawIntBits(c(j) - c(j2));
    }

    public ro g() {
        return oz.e(0.0f, 0.0f, 30);
    }

    public long h(long j) {
        return Float.floatToRawIntBits(Math.signum(c(j)));
    }

    public long i(long j, long j2) {
        return Float.floatToRawIntBits(c(j2) + c(j));
    }

    public float j(long j) {
        return Math.abs(c(j));
    }

    public long k(long j, float f) {
        return Float.floatToRawIntBits(c(j) * f);
    }

    public long l(long j) {
        float fC = c(j);
        if (!((Boolean) this.a.a()).booleanValue()) {
            return (Float.floatToRawIntBits(fC) << 32) | (4294967295L & Float.floatToRawIntBits(0.0f));
        }
        return (Float.floatToRawIntBits(fC) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public long m(long j) {
        boolean zBooleanValue = ((Boolean) this.a.a()).booleanValue();
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        float fIntBitsToFloat = 0.0f;
        if (Math.abs(Float.intBitsToFloat(i)) >= Math.abs(Float.intBitsToFloat(i2))) {
            if (zBooleanValue) {
                fIntBitsToFloat = Float.intBitsToFloat(i);
            }
        } else if (!zBooleanValue) {
            fIntBitsToFloat = Float.intBitsToFloat(i2);
        }
        return Float.floatToRawIntBits(fIntBitsToFloat);
    }
}
