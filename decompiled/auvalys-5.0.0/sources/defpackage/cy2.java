package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cy2 {
    public static final cy2 k;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float[] g;
    public final float h;
    public final float i;
    public final float j;

    static {
        float[] fArr = rr5.k;
        float fPow = (float) (((Math.pow(0.5689655172413793d, 3.0d) * 100.0d) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = rr5.i;
        float f = fArr[0];
        float[] fArr3 = fArr2[0];
        float f2 = fArr3[0] * f;
        float f3 = fArr[1];
        float f4 = (fArr3[1] * f3) + f2;
        float f5 = fArr[2];
        float f6 = (fArr3[2] * f5) + f4;
        float[] fArr4 = fArr2[1];
        float f7 = (fArr4[2] * f5) + (fArr4[1] * f3) + (fArr4[0] * f);
        float[] fArr5 = fArr2[2];
        float f8 = (f5 * fArr5[2]) + (f3 * fArr5[1]) + (f * fArr5[0]);
        float fI = yf9.i((float) Math.exp(((-fPow) - 42.0f) / 92.0f), 0.2777778f, 1.0f, 1.0f);
        double d = fI;
        if (d > 1.0d) {
            fI = 1.0f;
        } else if (d < 0.0d) {
            fI = 0.0f;
        }
        float f9 = 1.0f / ((5.0f * fPow) + 1.0f);
        float f10 = f9 * f9 * f9 * f9;
        float f11 = 1.0f - f10;
        float fCbrt = (0.1f * f11 * f11 * ((float) Math.cbrt(fPow * 5.0d))) + (f10 * fPow);
        float fPow2 = ((float) (Math.pow(0.5689655172413793d, 3.0d) * 100.0d)) / fArr[1];
        double d2 = fPow2;
        float fSqrt = ((float) Math.sqrt(d2)) + 1.48f;
        float fPow3 = 0.725f / ((float) Math.pow(d2, 0.20000000298023224d));
        float[] fArr6 = {(float) Math.pow(((r7[0] * fCbrt) * f6) / 100.0f, 0.41999998688697815d), (float) Math.pow(((r7[1] * fCbrt) * f7) / 100.0f, 0.41999998688697815d), (float) Math.pow(((r7[2] * fCbrt) * f8) / 100.0f, 0.41999998688697815d)};
        float f12 = fArr6[0];
        float f13 = (f12 * 400.0f) / (f12 + 27.13f);
        float f14 = fArr6[1];
        float f15 = (f14 * 400.0f) / (f14 + 27.13f);
        float f16 = fArr6[2];
        float[] fArr7 = {f13, f15, (400.0f * f16) / (f16 + 27.13f)};
        k = new cy2(fPow2, yf9.a(fArr7[2], 0.05f, (fArr7[0] * 2.0f) + fArr7[1], fPow3), fPow3, fPow3, 0.69000006f, 1.0f, new float[]{(((100.0f / f6) * fI) + 1.0f) - fI, (((100.0f / f7) * fI) + 1.0f) - fI, (((100.0f / f8) * fI) + 1.0f) - fI}, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public cy2(float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, float f7, float f8, float f9) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = fArr;
        this.h = f7;
        this.i = f8;
        this.j = f9;
    }
}
