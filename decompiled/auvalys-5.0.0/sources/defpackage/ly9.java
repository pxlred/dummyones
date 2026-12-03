package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ly9 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public float e;
    public float f;
    public float g;

    public ly9(float f, float f2, int i, int i2) {
        float f3 = i / 2.0f;
        this.a = f3;
        float f4 = i2 / 2.0f;
        this.b = f4;
        this.c = v62.A(f, 0.0f, Math.min(f3, f4));
        this.d = v62.A(f2, 0.0f, Math.min(f3, f4));
    }

    public final void a(float f, float f2) {
        float f3 = this.a;
        float f4 = f - f3;
        float f5 = this.b;
        float f6 = f2 - f5;
        float fAbs = Math.abs(f4);
        float fAbs2 = Math.abs(f6);
        float f7 = f4 < 0.0f ? -1.0f : 1.0f;
        float f8 = f6 < 0.0f ? -1.0f : 1.0f;
        float f9 = this.c;
        float f10 = fAbs - (f3 - f9);
        float f11 = fAbs2 - (f5 - f9);
        this.e = ((f10 <= 0.0f || f11 <= 0.0f) ? Math.max(f10, f11) : (float) Math.sqrt((f11 * f11) + (f10 * f10))) - f9;
        float f12 = this.d;
        float f13 = fAbs - (f3 - f12);
        float f14 = fAbs2 - (f5 - f12);
        if (f13 > 0.0f && f14 > 0.0f) {
            float fSqrt = (float) Math.sqrt((f14 * f14) + (f13 * f13));
            if (fSqrt < 1.0E-4f) {
                fSqrt = 1.0E-4f;
            }
            this.f = (f7 * f13) / fSqrt;
            this.g = (f8 * f14) / fSqrt;
            return;
        }
        if (f13 > f14) {
            this.f = f7;
            this.g = 0.0f;
        } else {
            this.f = 0.0f;
            this.g = f8;
        }
    }
}
