package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class hi {
    public static final float[] a;

    static {
        float f;
        float fB;
        float f2;
        float f3;
        float f4;
        float f5;
        float fB2;
        float f6;
        float f7;
        float f8;
        float[] fArr = new float[101];
        a = fArr;
        float[] fArr2 = new float[101];
        float f9 = 0.0f;
        int i = 0;
        float f10 = 0.0f;
        while (true) {
            float f11 = 1.0f;
            if (i >= 100) {
                fArr2[100] = 1.0f;
                fArr[100] = 1.0f;
                return;
            }
            float f12 = i / 100.0f;
            float f13 = 1.0f;
            while (true) {
                f = 2.0f;
                fB = wl1.B(f13, f9, 2.0f, f9);
                f2 = f11 - fB;
                f3 = fB * 3.0f * f2;
                f4 = fB * fB * fB;
                float fA = yf9.a(fB, 0.35000002f, f2 * 0.175f, f3) + f4;
                f5 = f11;
                if (Math.abs(fA - f12) < 1.0E-5d) {
                    break;
                }
                if (fA > f12) {
                    f13 = fB;
                } else {
                    f9 = fB;
                }
                f11 = f5;
            }
            float f14 = 0.5f;
            fArr[i] = (((f2 * 0.5f) + fB) * f3) + f4;
            float f15 = f5;
            while (true) {
                fB2 = wl1.B(f15, f10, f, f10);
                f6 = f5 - fB2;
                f7 = fB2 * 3.0f * f6;
                f8 = fB2 * fB2 * fB2;
                float fA2 = yf9.a(f6, f14, fB2, f7) + f8;
                if (Math.abs(fA2 - f12) >= 1.0E-5d) {
                    if (fA2 > f12) {
                        f15 = fB2;
                    } else {
                        f10 = fB2;
                    }
                    f14 = 0.5f;
                    f = 2.0f;
                }
            }
            fArr2[i] = (((fB2 * 0.35000002f) + (f6 * 0.175f)) * f7) + f8;
            i++;
        }
    }

    public static gi a(float f) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        float fA = v62.A(f, 0.0f, 1.0f);
        int i = (int) (100.0f * fA);
        if (i < 100) {
            float f4 = i / 100.0f;
            int i2 = i + 1;
            float[] fArr = a;
            float f5 = fArr[i];
            float f6 = (fArr[i2] - f5) / ((i2 / 100.0f) - f4);
            float fB = wl1.b(fA, f4, f6, f5);
            f2 = f6;
            f3 = fB;
        }
        return new gi(f3, f2);
    }
}
