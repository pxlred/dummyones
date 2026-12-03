package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vn2 {
    public static final double J = Math.log(2.0d);
    public final jd1 A;
    public final jd1 B;
    public final hs3 C;
    public final jd1 D;
    public final float[] E;
    public final float[] F;
    public double G;
    public double H;
    public final qy2 I;
    public final int a;
    public final double b;
    public final double c;
    public final kt1 d;
    public final kt1 e;
    public long f;
    public final short g;
    public final short h;
    public final ds2 i;
    public final float[] j;
    public final int[] k;
    public final byte l;
    public final float[] m;
    public final float[] n;
    public int o;
    public final jd1 p;
    public final qy2 q;
    public final short r;
    public final short s;
    public final ds2 t;
    public final float[] u;
    public final float[] v;
    public final double[] w;
    public final double x;
    public final int y;
    public final int z;

    public vn2(int i) {
        int iB;
        this.a = i;
        double d = i;
        int iL0 = k75.l0(d / 11025.0d);
        iL0 = iL0 < 1 ? 1 : iL0;
        double d2 = d / iL0;
        this.b = d2;
        double d3 = d2 / 2.0d;
        this.c = d3;
        this.d = new kt1(iL0);
        this.e = new kt1(2);
        this.g = (short) 1024;
        this.h = (short) 256;
        ds2 ds2Var = new ds2(1024);
        this.i = ds2Var;
        int i2 = ds2Var.b;
        this.j = new float[i2];
        this.l = (byte) 40;
        this.m = new float[40];
        this.n = new float[40];
        this.p = new jd1(16384, (byte) 1);
        final byte b = 0;
        this.q = new qy2(1024, 256, new h13(this) { // from class: tn2
            public final /* synthetic */ vn2 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:63:0x019d A[PHI: r7
              0x019d: PHI (r7v11 int) = (r7v10 int), (r7v10 int), (r7v13 int), (r7v13 int) binds: [B:55:0x0142, B:56:0x0144, B:59:0x015b, B:61:0x0161] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // defpackage.h13
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object b(Object obj) {
                float f;
                float f2;
                byte b2 = b;
                dj9 dj9Var = dj9.a;
                int i3 = 0;
                vn2 vn2Var = this.Y;
                switch (b2) {
                    case 0:
                        float[] fArr = (float[]) obj;
                        fArr.getClass();
                        float[] fArr2 = vn2Var.n;
                        float[] fArr3 = vn2Var.m;
                        ds2 ds2Var2 = vn2Var.i;
                        float[] fArr4 = vn2Var.j;
                        ds2Var2.a(fArr, fArr4);
                        Arrays.fill(fArr3, 0, fArr3.length, 0.0f);
                        int length = fArr4.length;
                        for (int i4 = 0; i4 < length; i4++) {
                            int i5 = vn2Var.k[i4];
                            if (i5 >= 0) {
                                fArr3[i5] = fArr3[i5] + fArr4[i4];
                            }
                        }
                        byte b3 = vn2Var.l;
                        float f3 = 0.0f;
                        for (int i6 = 0; i6 < b3; i6++) {
                            float fLog = (float) Math.log(fArr3[i6] + 1.0f);
                            if (vn2Var.o > 0) {
                                float f4 = fLog - fArr2[i6];
                                if (f4 > 0.0f) {
                                    f3 += f4;
                                }
                            }
                            fArr2[i6] = fLog;
                        }
                        vn2Var.p.b(f3);
                        vn2Var.o++;
                        return dj9Var;
                    default:
                        float[] fArr5 = (float[]) obj;
                        fArr5.getClass();
                        jd1 jd1Var = vn2Var.A;
                        int i7 = vn2Var.z;
                        int i8 = vn2Var.y;
                        float[] fArr6 = vn2Var.E;
                        float[] fArr7 = vn2Var.v;
                        float[] fArr8 = vn2Var.F;
                        ds2 ds2Var3 = vn2Var.t;
                        float[] fArr9 = vn2Var.u;
                        ds2Var3.a(fArr5, fArr9);
                        double[] dArr = vn2Var.w;
                        double d4 = 0.0d;
                        dArr[0] = 0.0d;
                        int length2 = fArr9.length;
                        float f5 = 0.0f;
                        while (i3 < length2) {
                            jd1 jd1Var2 = jd1Var;
                            float fSqrt = (float) Math.sqrt(fArr9[i3]);
                            fArr7[i3] = fSqrt;
                            int i9 = i3 + 1;
                            double[] dArr2 = dArr;
                            dj9 dj9Var2 = dj9Var;
                            dArr2[i9] = dArr[i3] + fSqrt;
                            d4 += fArr9[i3];
                            if (i3 <= i7 && i8 <= i3 && fSqrt > f5) {
                                f5 = fSqrt;
                            }
                            dArr = dArr2;
                            i3 = i9;
                            dj9Var = dj9Var2;
                            jd1Var = jd1Var2;
                        }
                        double[] dArr3 = dArr;
                        jd1 jd1Var3 = jd1Var;
                        dj9 dj9Var3 = dj9Var;
                        hs3 hs3Var = vn2Var.C;
                        int i10 = jd1Var3.Y;
                        int i11 = hs3Var.b;
                        int[] iArrCopyOf = hs3Var.a;
                        if (i11 == iArrCopyOf.length) {
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                            hs3Var.a = iArrCopyOf;
                        }
                        int i12 = hs3Var.b;
                        hs3Var.b = i12 + 1;
                        iArrCopyOf[i12] = i10;
                        vn2Var.D.b((float) d4);
                        if (f5 > 0.0f) {
                            float f6 = f5 * 0.001f;
                            int i13 = 0;
                            if (i8 <= i7) {
                                while (true) {
                                    float f7 = fArr7[i8];
                                    if (f7 > f6) {
                                        if (f7 > fArr7[i8 - 1]) {
                                            if (f7 >= fArr7[i8 + 1]) {
                                                int i14 = i8 - 10;
                                                if (i14 < 0) {
                                                    i14 = 0;
                                                }
                                                int i15 = i8 + 11;
                                                int length3 = fArr7.length;
                                                if (i15 > length3) {
                                                    i15 = length3;
                                                }
                                                if (f7 >= ((float) ((dArr3[i15] - dArr3[i14]) / (i15 - i14))) * 2.0f) {
                                                    float fLog2 = (float) Math.log(r4 + 1.0E-12f);
                                                    float fLog3 = (float) Math.log(f7 + 1.0E-12f);
                                                    float fLog4 = (float) Math.log(fArr7[r5] + 1.0E-12f);
                                                    float f8 = (fLog2 - (2.0f * fLog3)) + fLog4;
                                                    float fA = f8 < 0.0f ? v62.A(((fLog2 - fLog4) * 0.5f) / f8, -0.5f, 0.5f) : 0.0f;
                                                    float f9 = (float) ((i8 + fA) * vn2Var.x);
                                                    float fExp = (float) Math.exp(fLog3 - (((fLog2 - fLog4) * 0.25f) * fA));
                                                    if (i13 < fArr6.length) {
                                                        fArr6[i13] = f9;
                                                        fArr8[i13] = fExp;
                                                        i13++;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (i8 != i7) {
                                        i8++;
                                    }
                                }
                            }
                            int i16 = 48;
                            if (i13 > 48) {
                                float[] fArrCopyOf = Arrays.copyOf(fArr8, i13);
                                if (fArrCopyOf.length > 1) {
                                    Arrays.sort(fArrCopyOf);
                                }
                                f = fArrCopyOf[i13 - 48];
                            } else {
                                f = 0.0f;
                            }
                            int i17 = 0;
                            int i18 = 0;
                            while (i17 < i13) {
                                if (fArr8[i17] < f || i18 >= i16) {
                                    f2 = f;
                                } else {
                                    jd1Var3.b(fArr6[i17]);
                                    vn2Var.B.b(fArr8[i17]);
                                    i18++;
                                    float f10 = fArr6[i17];
                                    if (80.0f <= f10 && f10 <= 1600.0f) {
                                        double dLog = ((Math.log(f10 / 440.0d) * 12.0d) / vn2.J) - Math.round(r12);
                                        double d5 = fArr8[i17];
                                        f2 = f;
                                        double d6 = dLog * 6.283185307179586d;
                                        vn2Var.G = (Math.cos(d6) * d5) + vn2Var.G;
                                        vn2Var.H = (Math.sin(d6) * d5) + vn2Var.H;
                                    }
                                }
                                i17++;
                                f = f2;
                                i16 = 48;
                            }
                        }
                        return dj9Var3;
                }
            }
        });
        this.r = (short) 2048;
        this.s = (short) 512;
        ds2 ds2Var2 = new ds2(2048);
        this.t = ds2Var2;
        int i3 = ds2Var2.b;
        this.u = new float[i3];
        this.v = new float[i3];
        this.w = new double[i3 + 1];
        double d4 = d3 / 2048.0d;
        this.x = d4;
        int i4 = (int) (34.0d / d4);
        this.y = i4 >= 2 ? i4 : 2;
        int i5 = (int) (2150.0d / d4);
        int i6 = i3 - 3;
        this.z = i5 > i6 ? i6 : i5;
        this.A = new jd1(65536, (byte) 1);
        this.B = new jd1(65536, (byte) 1);
        hs3 hs3Var = new hs3();
        hs3Var.a = new int[1024];
        this.C = hs3Var;
        this.D = new jd1(4096, (byte) 1);
        this.E = new float[1024];
        this.F = new float[1024];
        final byte b2 = 1;
        this.I = new qy2(2048, 512, new h13(this) { // from class: tn2
            public final /* synthetic */ vn2 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:63:0x019d A[PHI: r7
              0x019d: PHI (r7v11 int) = (r7v10 int), (r7v10 int), (r7v13 int), (r7v13 int) binds: [B:55:0x0142, B:56:0x0144, B:59:0x015b, B:61:0x0161] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // defpackage.h13
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object b(Object obj) {
                float f;
                float f2;
                byte b22 = b2;
                dj9 dj9Var = dj9.a;
                int i32 = 0;
                vn2 vn2Var = this.Y;
                switch (b22) {
                    case 0:
                        float[] fArr = (float[]) obj;
                        fArr.getClass();
                        float[] fArr2 = vn2Var.n;
                        float[] fArr3 = vn2Var.m;
                        ds2 ds2Var22 = vn2Var.i;
                        float[] fArr4 = vn2Var.j;
                        ds2Var22.a(fArr, fArr4);
                        Arrays.fill(fArr3, 0, fArr3.length, 0.0f);
                        int length = fArr4.length;
                        for (int i42 = 0; i42 < length; i42++) {
                            int i52 = vn2Var.k[i42];
                            if (i52 >= 0) {
                                fArr3[i52] = fArr3[i52] + fArr4[i42];
                            }
                        }
                        byte b3 = vn2Var.l;
                        float f3 = 0.0f;
                        for (int i62 = 0; i62 < b3; i62++) {
                            float fLog = (float) Math.log(fArr3[i62] + 1.0f);
                            if (vn2Var.o > 0) {
                                float f4 = fLog - fArr2[i62];
                                if (f4 > 0.0f) {
                                    f3 += f4;
                                }
                            }
                            fArr2[i62] = fLog;
                        }
                        vn2Var.p.b(f3);
                        vn2Var.o++;
                        return dj9Var;
                    default:
                        float[] fArr5 = (float[]) obj;
                        fArr5.getClass();
                        jd1 jd1Var = vn2Var.A;
                        int i7 = vn2Var.z;
                        int i8 = vn2Var.y;
                        float[] fArr6 = vn2Var.E;
                        float[] fArr7 = vn2Var.v;
                        float[] fArr8 = vn2Var.F;
                        ds2 ds2Var3 = vn2Var.t;
                        float[] fArr9 = vn2Var.u;
                        ds2Var3.a(fArr5, fArr9);
                        double[] dArr = vn2Var.w;
                        double d42 = 0.0d;
                        dArr[0] = 0.0d;
                        int length2 = fArr9.length;
                        float f5 = 0.0f;
                        while (i32 < length2) {
                            jd1 jd1Var2 = jd1Var;
                            float fSqrt = (float) Math.sqrt(fArr9[i32]);
                            fArr7[i32] = fSqrt;
                            int i9 = i32 + 1;
                            double[] dArr2 = dArr;
                            dj9 dj9Var2 = dj9Var;
                            dArr2[i9] = dArr[i32] + fSqrt;
                            d42 += fArr9[i32];
                            if (i32 <= i7 && i8 <= i32 && fSqrt > f5) {
                                f5 = fSqrt;
                            }
                            dArr = dArr2;
                            i32 = i9;
                            dj9Var = dj9Var2;
                            jd1Var = jd1Var2;
                        }
                        double[] dArr3 = dArr;
                        jd1 jd1Var3 = jd1Var;
                        dj9 dj9Var3 = dj9Var;
                        hs3 hs3Var2 = vn2Var.C;
                        int i10 = jd1Var3.Y;
                        int i11 = hs3Var2.b;
                        int[] iArrCopyOf = hs3Var2.a;
                        if (i11 == iArrCopyOf.length) {
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                            hs3Var2.a = iArrCopyOf;
                        }
                        int i12 = hs3Var2.b;
                        hs3Var2.b = i12 + 1;
                        iArrCopyOf[i12] = i10;
                        vn2Var.D.b((float) d42);
                        if (f5 > 0.0f) {
                            float f6 = f5 * 0.001f;
                            int i13 = 0;
                            if (i8 <= i7) {
                                while (true) {
                                    float f7 = fArr7[i8];
                                    if (f7 > f6) {
                                        if (f7 > fArr7[i8 - 1]) {
                                            if (f7 >= fArr7[i8 + 1]) {
                                                int i14 = i8 - 10;
                                                if (i14 < 0) {
                                                    i14 = 0;
                                                }
                                                int i15 = i8 + 11;
                                                int length3 = fArr7.length;
                                                if (i15 > length3) {
                                                    i15 = length3;
                                                }
                                                if (f7 >= ((float) ((dArr3[i15] - dArr3[i14]) / (i15 - i14))) * 2.0f) {
                                                    float fLog2 = (float) Math.log(r4 + 1.0E-12f);
                                                    float fLog3 = (float) Math.log(f7 + 1.0E-12f);
                                                    float fLog4 = (float) Math.log(fArr7[r5] + 1.0E-12f);
                                                    float f8 = (fLog2 - (2.0f * fLog3)) + fLog4;
                                                    float fA = f8 < 0.0f ? v62.A(((fLog2 - fLog4) * 0.5f) / f8, -0.5f, 0.5f) : 0.0f;
                                                    float f9 = (float) ((i8 + fA) * vn2Var.x);
                                                    float fExp = (float) Math.exp(fLog3 - (((fLog2 - fLog4) * 0.25f) * fA));
                                                    if (i13 < fArr6.length) {
                                                        fArr6[i13] = f9;
                                                        fArr8[i13] = fExp;
                                                        i13++;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (i8 != i7) {
                                        i8++;
                                    }
                                }
                            }
                            int i16 = 48;
                            if (i13 > 48) {
                                float[] fArrCopyOf = Arrays.copyOf(fArr8, i13);
                                if (fArrCopyOf.length > 1) {
                                    Arrays.sort(fArrCopyOf);
                                }
                                f = fArrCopyOf[i13 - 48];
                            } else {
                                f = 0.0f;
                            }
                            int i17 = 0;
                            int i18 = 0;
                            while (i17 < i13) {
                                if (fArr8[i17] < f || i18 >= i16) {
                                    f2 = f;
                                } else {
                                    jd1Var3.b(fArr6[i17]);
                                    vn2Var.B.b(fArr8[i17]);
                                    i18++;
                                    float f10 = fArr6[i17];
                                    if (80.0f <= f10 && f10 <= 1600.0f) {
                                        double dLog = ((Math.log(f10 / 440.0d) * 12.0d) / vn2.J) - Math.round(r12);
                                        double d5 = fArr8[i17];
                                        f2 = f;
                                        double d6 = dLog * 6.283185307179586d;
                                        vn2Var.G = (Math.cos(d6) * d5) + vn2Var.G;
                                        vn2Var.H = (Math.sin(d6) * d5) + vn2Var.H;
                                    }
                                }
                                i17++;
                                f = f2;
                                i16 = 48;
                            }
                        }
                        return dj9Var3;
                }
            }
        });
        double dMin = Math.min(5000.0d, d2 * 0.47d);
        int[] iArr = new int[i2];
        for (int i7 = 0; i7 < i2; i7++) {
            double d5 = (i7 * this.b) / this.g;
            if (d5 < 50.0d || d5 > dMin) {
                iB = -1;
            } else {
                double dLog = Math.log(d5 / 50.0d) / Math.log(dMin / 50.0d);
                byte b3 = this.l;
                iB = v62.B((int) (dLog * b3), 0, b3 - 1);
            }
            iArr[i7] = iB;
        }
        this.k = iArr;
    }
}
