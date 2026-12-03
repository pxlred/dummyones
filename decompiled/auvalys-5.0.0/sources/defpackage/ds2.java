package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ds2 {
    public final short a;
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final float[] k;
    public final float[] l;

    /* JADX WARN: Multi-variable type inference failed */
    public ds2(int i) {
        this.a = i;
        if (i < 8 || ((i - 1) & i) != 0) {
            qi0.m(u06.k(i, "size must be a power of two, was "));
            throw null;
        }
        int i2 = i / 2;
        this.b = i2 + 1;
        this.c = i2;
        this.d = Integer.numberOfTrailingZeros(i2);
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = Integer.reverse(i3) >>> (32 - this.d);
        }
        this.e = iArr;
        int i4 = this.c / 2;
        float[] fArr = new float[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            fArr[i5] = (float) Math.cos((i5 * 6.283185307179586d) / this.c);
        }
        this.f = fArr;
        int i6 = this.c / 2;
        float[] fArr2 = new float[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            fArr2[i7] = (float) (-Math.sin((i7 * 6.283185307179586d) / this.c));
        }
        this.g = fArr2;
        int i8 = this.b;
        float[] fArr3 = new float[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            fArr3[i9] = (float) Math.cos((i9 * 6.283185307179586d) / this.a);
        }
        this.h = fArr3;
        int i10 = this.b;
        float[] fArr4 = new float[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            fArr4[i11] = (float) Math.sin((i11 * 6.283185307179586d) / this.a);
        }
        this.i = fArr4;
        int i12 = this.c;
        this.j = new float[i12];
        this.k = new float[i12];
        int i13 = this.a;
        float[] fArr5 = new float[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            fArr5[i14] = (float) (0.5d - (Math.cos((i14 * 6.283185307179586d) / this.a) * 0.5d));
        }
        this.l = fArr5;
    }

    public final void a(float[] fArr, float[] fArr2) {
        float[] fArr3;
        float[] fArr4;
        int i;
        int i2;
        fArr2.getClass();
        int i3 = 0;
        while (true) {
            fArr3 = this.k;
            fArr4 = this.j;
            i = 1;
            i2 = this.c;
            if (i3 >= i2) {
                break;
            }
            int i4 = this.e[i3];
            int i5 = i3 * 2;
            float f = fArr[i5];
            float[] fArr5 = this.l;
            fArr4[i4] = f * fArr5[i5];
            int i6 = i5 + 1;
            fArr3[i4] = fArr[i6] * fArr5[i6];
            i3++;
        }
        while (i < i2) {
            int i7 = i * 2;
            int i8 = i2 / i7;
            for (int i9 = 0; i9 < i2; i9 += i7) {
                int i10 = 0;
                for (int i11 = 0; i11 < i; i11++) {
                    float f2 = this.f[i10];
                    float f3 = this.g[i10];
                    int i12 = i9 + i11;
                    int i13 = i12 + i;
                    float f4 = fArr4[i13];
                    float f5 = fArr3[i13];
                    float f6 = (f4 * f2) - (f5 * f3);
                    float f7 = (f5 * f2) + (f4 * f3);
                    fArr4[i13] = fArr4[i12] - f6;
                    fArr3[i13] = fArr3[i12] - f7;
                    fArr4[i12] = fArr4[i12] + f6;
                    fArr3[i12] = fArr3[i12] + f7;
                    i10 += i8;
                }
            }
            i = i7;
        }
        if (i2 < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            int i15 = i14 == i2 ? 0 : i14;
            int i16 = i14 == 0 ? 0 : i2 - i14;
            float f8 = fArr4[i15];
            float f9 = fArr3[i15];
            float f10 = fArr4[i16];
            float f11 = fArr3[i16];
            float f12 = (f8 + f10) * 0.5f;
            float f13 = (f9 - f11) * 0.5f;
            float f14 = (f9 + f11) * 0.5f;
            float f15 = (f10 - f8) * 0.5f;
            float f16 = this.h[i14];
            float f17 = this.i[i14];
            float f18 = (f17 * f15) + (f16 * f14) + f12;
            float f19 = ((f16 * f15) + f13) - (f17 * f14);
            fArr2[i14] = (f19 * f19) + (f18 * f18);
            if (i14 == i2) {
                return;
            } else {
                i14++;
            }
        }
    }
}
