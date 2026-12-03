package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class er2 {
    public static final float[] J = {0.86f, 0.84f, 0.76f, 0.62f, 0.43f, 0.2f, 0.0f};
    public static final float K = (float) Math.sin(0.20000000298023224d);
    public static final float L = (float) Math.cos(0.20000000298023224d);
    public static final int[] M = {21, 17, 24, 19, 22};
    public static final float[] N = {0.22f, -1.0f, 0.04f, -0.78f, 0.26f, -0.52f, 0.22f, -0.28f, 0.2f, -0.08f, 0.09f, 0.0f, 0.0f, 0.0f, -0.22f, 0.0f, -0.26f, -0.28f, -0.09f, -0.52f, 0.0f, -0.68f, 0.15f, -0.84f, 0.22f, -1.0f};
    public static final int[] O = {26, 31, 23, 35, 28, 33, 25, 30, 36, 27, 32, 24, 34, 29, 37, 22};
    public float A;
    public float B;
    public float C;
    public float[] D;
    public int E;
    public final int[][] F;
    public final float G;
    public final float H;
    public final int I;
    public final yq2 a;
    public final boolean b;
    public final ar2 c;
    public final int d;
    public final int e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public float k;
    public final int[] l;
    public final float[] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final boolean[] q;
    public final boolean[] r;
    public int s;
    public final float[] t;
    public final float[] u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    public er2(yq2 yq2Var, boolean z) {
        int[] iArr;
        int i;
        yq2Var.getClass();
        this.a = yq2Var;
        this.b = z;
        ar2 ar2Var = new ar2();
        this.c = ar2Var;
        int length = yq2Var.e.length / 3;
        this.d = length;
        this.e = yq2Var.H;
        this.f = new float[length];
        this.g = new float[length];
        this.h = new float[length];
        int i2 = length - 1;
        this.i = new float[Math.max(1, i2)];
        this.j = new float[Math.max(1, i2)];
        this.k = 1.0f;
        this.l = new int[length];
        this.m = new float[14];
        this.n = new float[14];
        this.o = new float[14];
        this.p = new float[14];
        this.q = new boolean[14];
        this.r = new boolean[14];
        this.t = new float[length];
        this.u = new float[length];
        this.w = 1.0f;
        this.C = 1.0f;
        int i3 = 0;
        this.D = ar2Var.a[0];
        int length2 = yq2Var.g.length;
        int[][] iArr2 = new int[length2][];
        int i4 = 0;
        while (i4 < length2) {
            float[] fArr = this.a.g[i4].h;
            if (fArr == null) {
                iArr = null;
            } else {
                int length3 = fArr.length / 3;
                int i5 = i3;
                int i6 = i5;
                while (i5 < length3) {
                    if (fArr[(i5 * 3) + 1] > fArr[(i6 * 3) + 1]) {
                        i6 = i5;
                    }
                    i5++;
                }
                int[] iArr3 = new int[length3];
                int i7 = i3;
                while (i7 < length3) {
                    if (i7 == i6) {
                        i = this.e;
                    } else {
                        int i8 = this.d;
                        int i9 = i3;
                        for (int i10 = i9; i10 < i8; i10++) {
                            int i11 = i7 * 3;
                            if (Math.abs(this.a.e[i10 * 3] - fArr[i11]) < Math.abs(this.a.e[i9 * 3] - fArr[i11])) {
                                i9 = i10;
                            }
                        }
                        i = i9;
                    }
                    iArr3[i7] = i;
                    i7++;
                    i3 = 0;
                }
                iArr = iArr3;
            }
            iArr2[i4] = iArr;
            i4++;
            i3 = 0;
        }
        this.F = iArr2;
        boolean z2 = this.b;
        yq2 yq2Var2 = this.a;
        this.G = z2 ? yq2Var2.o : yq2Var2.o * 0.2f;
        this.H = z2 ? yq2Var2.p : yq2Var2.p * 0.45f;
        this.I = z2 ? yq2Var2.I.length : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x08e6  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0a14  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0a6c  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0832 A[EDGE_INSN: B:251:0x0832->B:168:0x0832 BREAK  A[LOOP:0: B:48:0x0253->B:167:0x07c1], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x026a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ar2 a(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        float fN;
        float f7;
        float f8;
        float fA;
        boolean z2;
        float f9;
        float f10;
        int i;
        int i2;
        float f11;
        float f12;
        int length;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z3;
        float f13;
        int i7;
        int i8;
        int i9;
        int i10;
        byte b;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        boolean z4;
        boolean[] zArr;
        br2 br2Var;
        float f14;
        float f15;
        char c;
        float f16;
        int[] iArr;
        int i16;
        int[] iArr2;
        int i17;
        float f17;
        byte b2;
        float f18;
        float f19;
        int i18;
        int i19;
        float[] fArr4;
        int i20;
        float f20;
        int i21;
        float f21;
        int i22;
        ar2 ar2Var;
        float f22;
        float f23;
        float f24;
        float f25;
        boolean z5;
        int i23;
        boolean[] zArr2;
        int i24;
        float[] fArr5;
        int[] iArr3;
        float f26;
        br2 br2Var2;
        float f27;
        float fN2;
        er2 er2Var = this;
        float f28 = f;
        ar2 ar2Var2 = er2Var.c;
        ar2Var2.e = 0;
        ar2Var2.D = 0;
        er2Var.e(f2, f3);
        double d = f28;
        float fFloor = (f28 - ((float) Math.floor(d))) * 60.0f;
        float fFloor2 = f28 - ((float) Math.floor(d));
        yq2 yq2Var = er2Var.a;
        byte b3 = yq2Var.t;
        float[] fArr6 = yq2Var.e;
        boolean z6 = er2Var.b;
        if (!z && z6 && yq2Var.q > 0.0f) {
            f6 = 0.14f;
            int i25 = (int) (fFloor / 1.5f);
            int i26 = i25 % 40;
            f5 = 60.0f;
            if (n62.K(i26, b3 + 500) < yq2Var.q) {
                float fK = fFloor - ((n62.K(i26, b3 + 501) * 0.88f) + (i25 * 1.5f));
                if (0.0f <= fK && fK <= 0.62f) {
                    if (fK < 0.2f) {
                        fN2 = v62.N(fK / 0.2f);
                    } else if (fK < 0.34f) {
                        float f29 = 1.0f - ((fK - 0.2f) / 0.14f);
                        fN2 = 1.0f - (1.0f - (f29 * f29));
                    } else {
                        f27 = 0.0f;
                        float f30 = fK < 0.2f ? (fK - 0.2f) / 0.42000002f : -1.0f;
                        fN = fK >= 0.2f ? v62.N(fK / 0.2f) : 1.0f - v62.N(v62.A((fK - 0.2f) / 0.42000002f, 0.0f, 1.0f));
                        f7 = f27;
                        f8 = f30;
                    }
                    f27 = fN2 * 0.075f;
                    if (fK < 0.2f) {
                    }
                    if (fK >= 0.2f) {
                    }
                    f7 = f27;
                    f8 = f30;
                }
            }
            fA = (z6 || yq2Var.m <= 0.0f) ? 0.0f : v62.A(f4, 0.0f, 1.0f);
            z2 = z6;
            f9 = 0.04f;
            f10 = er2Var.H;
            if (fA <= 0.0f) {
                float fW = n62.w(fFloor2, f10 * 1.7f, b3 + 900);
                float fW2 = n62.w(fFloor2, f10 * 0.55f, b3 + 901);
                float fG0 = v62.g0(0.3f, 0.85f, n62.w(fFloor2, f10 * 0.42f, b3 + 902));
                float f31 = fG0 * 0.1f;
                float f32 = fN * 0.1f;
                float f33 = fN;
                ar2Var2.l = v62.A((fW2 * 0.07f) + (fW * 0.12f) + f31 + f32 + 0.8f, 0.5f, 1.0f);
                ar2Var2.m = (f33 * 0.012f) + (fG0 * 0.012f) + (0.025f * fW2) + 1.0f;
                ar2Var2.n = v62.A((fW * f6) + f31 + f32 + 0.8f, 0.5f, 1.0f);
                ar2Var2.o = (0.06f * f33) + (0.05f * fG0) + (fW2 * 0.04f) + (fW * 0.05f) + 1.0f;
                ar2Var2.p = v62.A((f33 * 0.12f) + (fG0 * 0.12f) + (n62.w(fFloor2, f10 * 2.6f, b3 + 903) * 0.18f) + 0.78f, 0.4f, 1.0f);
                ar2Var2.q = (fG0 * 0.08f) + (n62.w(fFloor2, f10 * 2.0f, b3 + 905) * 0.12f) + f32 + 1.0f;
                ar2Var2.r = v62.A((fW * 0.08f) + (fW2 * 0.2f) + 0.72f, 0.4f, 1.0f);
                ar2Var2.s = n62.w(fFloor2, f10 * 0.12f, b3 + 904) * 0.34f;
            } else {
                ar2Var2.l = 0.0f;
                ar2Var2.m = 1.0f;
                ar2Var2.n = 0.0f;
                ar2Var2.o = 1.0f;
                ar2Var2.p = 0.0f;
                ar2Var2.q = 1.0f;
                ar2Var2.r = 0.0f;
                ar2Var2.s = 0.0f;
            }
            i = er2Var.I;
            i2 = 1;
            if (i <= 1) {
                float f34 = yq2Var.F;
                float f35 = i;
                float f36 = ((yq2Var.G / f35) + (fFloor2 * f34)) - (f34 * 0.31f);
                float fFloor3 = (f36 - ((float) Math.floor(f36))) * f35;
                int iMin = Math.min((int) Math.floor(fFloor3), i - 1);
                ar2Var2.t = iMin;
                int i27 = iMin + 1;
                if (i27 == i) {
                    i27 = 0;
                }
                ar2Var2.u = i27;
                float fN3 = v62.N(fFloor3 - iMin);
                ar2Var2.v = fN3;
                f11 = 1.0f;
                ar2Var2.w = v62.N(Math.abs(1.0f - (fN3 * 2.0f)));
            } else {
                f11 = 1.0f;
                ar2Var2.t = 0;
                ar2Var2.u = 0;
                ar2Var2.v = 0.0f;
                ar2Var2.w = 1.0f;
            }
            f12 = er2Var.G;
            er2Var.C = (n62.w(fFloor2, 2.1f * f10, b3 + 95) * f12 * 0.035f) + f11;
            length = yq2Var.g.length;
            i3 = 0;
            while (true) {
                i4 = er2Var.d;
                i5 = i2;
                i6 = er2Var.e;
                float f37 = 0.35f;
                if (i3 < length) {
                    break;
                }
                br2 br2Var3 = yq2Var.g[i3];
                float f38 = f12;
                float f39 = f28 - (br2Var3.g / f5);
                int i28 = length;
                float f40 = (i3 == 0 ? 1.0f : 0.45f / i3) * f7;
                int i29 = i3;
                float fFloor4 = f39 - ((float) Math.floor(f39));
                float fW3 = n62.w(fFloor4, 0.23f * f10, b3 + 77) * 0.065f * f38;
                er2Var.k = (n62.w(fFloor4, f10 * 0.62f, b3 + 99) * f38 * f9) + 1.0f;
                int i30 = 0;
                while (true) {
                    fArr = er2Var.h;
                    fArr2 = er2Var.g;
                    fArr3 = er2Var.f;
                    if (i30 >= i4) {
                        break;
                    }
                    float f41 = fArr6[(i30 * 3) + 1];
                    int i31 = (i30 * 31) + b3;
                    float fW4 = n62.w(fFloor4, 1.15f * f10 * (i30 == i6 ? 1.0f : 1.25f), i31);
                    float fW5 = n62.w(fFloor4, 1.9f * f10 * (i30 == i6 ? 1.0f : 1.4f), i31 + 7);
                    float fW6 = n62.w(fFloor4, 3.2f * f10, i31 + 13);
                    if (fW6 < 0.0f) {
                        fW6 = 0.0f;
                    }
                    fArr3[i30] = ((0.17f * f38 * fW4) + fW3) * f41;
                    fArr[i30] = f38 * 0.6f * fW4;
                    if (i30 == i6) {
                        fArr2[i30] = (f38 * 0.07f * fW6 * fW6) + (((fW5 * 0.55f) - 0.35f) * f38 * 0.1f) + f40;
                    } else {
                        fArr2[i30] = (0.056f * f38 * fW6 * fW6) + (((Math.abs(fW5) * fW5 * 0.6f) + fW5) * 0.7f * f38 * (f41 - er2Var.g(i30)));
                    }
                    fArr2[i30] = Math.min(fArr2[i30], ((er2Var.y - 2.0f) / (((f38 * 0.035f) + 1.0f) * er2Var.z)) - f41);
                    i30++;
                    fFloor4 = fFloor4;
                }
                int i32 = 0;
                for (int i33 = i4 - 1; i32 < i33; i33 = i33) {
                    int i34 = i32 + 1;
                    er2Var.i[i32] = (fArr3[i32] + fArr3[i34]) * 0.42f;
                    er2Var.j[i32] = (fArr2[i32] + fArr2[i34]) * 0.22f;
                    i32 = i34;
                }
                float[][] fArr7 = ar2Var2.a;
                int i35 = ar2Var2.e;
                er2Var.D = fArr7[i35];
                ar2Var2.c[i35] = i29;
                ar2Var2.d[i35] = 1.0f;
                er2Var.E = 0;
                int[] iArr4 = er2Var.F[i29];
                boolean[] zArr3 = er2Var.r;
                if (iArr4 != null) {
                    float[] fArr8 = br2Var3.h;
                    fArr8.getClass();
                    c = 2;
                    float[] fArr9 = br2Var3.i;
                    fArr9.getClass();
                    er2Var.s = 0;
                    int length2 = fArr8.length / 3;
                    int i36 = 0;
                    while (i36 < length2) {
                        if (i36 > 0) {
                            int i37 = i36 - 1;
                            int i38 = iArr4[i37];
                            int i39 = iArr4[i36];
                            int i40 = i37 * 2;
                            float f42 = ((fArr3[i38] + fArr3[i39]) * 0.36f) + fArr9[i40];
                            float f43 = ((fArr2[i38] + fArr2[i39]) * 0.12f) + fArr9[i40 + 1];
                            i24 = i36;
                            fArr5 = fArr8;
                            z5 = z2;
                            i23 = length2;
                            zArr2 = zArr3;
                            iArr3 = iArr4;
                            br2Var2 = br2Var3;
                            f26 = f10;
                            er2Var.f(f42, f43, 0.0f, 0.0f, 1);
                        } else {
                            z5 = z2;
                            i23 = length2;
                            zArr2 = zArr3;
                            i24 = i36;
                            fArr5 = fArr8;
                            iArr3 = iArr4;
                            f26 = f10;
                            br2Var2 = br2Var3;
                        }
                        int i41 = iArr3[i24];
                        int i42 = i24 * 3;
                        float f44 = fArr5[i42 + 1];
                        float f45 = f44 / fArr6[(i41 * 3) + 1];
                        float f46 = fArr5[i42 + 2] + fArr[i41];
                        float f47 = f8;
                        float fSqrt = 1.0f / ((float) Math.sqrt((f46 * f46) + 1.0f));
                        float f48 = (fArr3[i41] * f45) + fArr5[i42];
                        float f49 = fArr2[i41] * f45;
                        float f50 = i41 == i6 ? 0.8f : 0.6f;
                        er2Var = this;
                        er2Var.f(f48, (f49 * f50) + f44, f46 * fSqrt, fSqrt, 0);
                        zArr2[er2Var.s - 1] = i41 == i6 ? i5 : false;
                        i36 = i24 + 1;
                        f8 = f47;
                        br2Var3 = br2Var2;
                        length2 = i23;
                        zArr3 = zArr2;
                        fArr8 = fArr5;
                        f10 = f26;
                        iArr4 = iArr3;
                        z2 = z5;
                        f9 = 0.04f;
                    }
                    z4 = z2;
                    zArr = zArr3;
                    br2Var = br2Var3;
                    f14 = f10;
                    f15 = f8;
                    f16 = 0.4f;
                } else {
                    z4 = z2;
                    zArr = zArr3;
                    br2Var = br2Var3;
                    f14 = f10;
                    f15 = f8;
                    c = 2;
                    f16 = 0.4f;
                    int i43 = i29 == 0 ? i5 : 0;
                    float[] fArr10 = yq2Var.f;
                    float f51 = br2Var.b;
                    float f52 = br2Var.f;
                    float f53 = br2Var.c;
                    float f54 = br2Var.d;
                    int i44 = 0;
                    int i45 = 0;
                    while (true) {
                        iArr = er2Var.l;
                        if (i44 >= i4) {
                            break;
                        }
                        if (i43 != 0 || i44 == i6) {
                            i21 = i44;
                            f21 = f52;
                        } else {
                            i21 = i44;
                            f21 = f52;
                            if (((br2Var.e >> i21) & 1) == i5) {
                            }
                            i44 = i21 + 1;
                            f52 = f21;
                            i5 = 1;
                        }
                        iArr[i45] = i21;
                        i45++;
                        i44 = i21 + 1;
                        f52 = f21;
                        i5 = 1;
                    }
                    float f55 = f52;
                    er2Var.s = 0;
                    int i46 = 0;
                    while (i46 < i45) {
                        int i47 = iArr[i46];
                        if (i46 > 0) {
                            int i48 = iArr[i46 - 1];
                            if (i47 > i6) {
                                i48 = i47 - 1;
                            }
                            int i49 = i48 * 2;
                            int i50 = i46;
                            float f56 = (er2Var.i[i48] * f51) + (fArr10[i49] * f51);
                            float f57 = (er2Var.j[i48] * f53) + (fArr10[i49 + 1] * f53) + f54;
                            i16 = i45;
                            f17 = fFloor;
                            i19 = i4;
                            iArr2 = iArr;
                            b2 = b3;
                            f18 = f37;
                            i18 = i50;
                            i17 = i43;
                            f19 = f55;
                            fArr4 = fArr10;
                            i20 = i47;
                            er2Var.f(f56, f57, 0.0f, 0.0f, 1);
                        } else {
                            i16 = i45;
                            iArr2 = iArr;
                            i17 = i43;
                            f17 = fFloor;
                            b2 = b3;
                            f18 = f37;
                            f19 = f55;
                            i18 = i46;
                            i19 = i4;
                            fArr4 = fArr10;
                            i20 = i47;
                        }
                        int i51 = i20 * 3;
                        float f58 = fArr6[i51];
                        float fB = fArr6[i51 + 1];
                        if (i20 == i6 || f19 >= 1.0f) {
                            f20 = f18;
                        } else {
                            float fG = er2Var.g(i20);
                            float[] fArr11 = yq2Var.f;
                            boolean z7 = i20 > 0;
                            f20 = f18;
                            float f59 = (z7 && (i20 < i19 + (-1))) ? (fArr11[(i20 - 1) * 2] + fArr11[i20 * 2]) * 0.5f : z7 ? fArr11[(i20 - 1) * 2] : fArr11[i20 * 2];
                            fB = wl1.b(fB, fG, f19, fG);
                            f58 = (((0.65f * f19) + f20) * (f58 - f59)) + f59;
                        }
                        float f60 = fArr6[i51 + 2] + fArr[i20] + 0.0f;
                        float fSqrt2 = 1.0f / ((float) Math.sqrt((f60 * f60) + 1.0f));
                        float f61 = (f58 * f51) + (fArr3[i20] * f51);
                        float f62 = (fArr2[i20] * f53) + (fB * f53) + f54;
                        er2Var.f(f61, f62, f60 * fSqrt2, fSqrt2, 0);
                        zArr[er2Var.s - 1] = i20 == i6;
                        if (i17 != 0) {
                            er2Var.t[i20] = f61;
                            er2Var.u[i20] = f62;
                            if (i20 == i6) {
                                er2Var.v = f61;
                                er2Var.w = f62;
                            }
                        }
                        i46 = i18 + 1;
                        f37 = f20;
                        i4 = i19;
                        i45 = i16;
                        fArr10 = fArr4;
                        fFloor = f17;
                        b3 = b2;
                        iArr = iArr2;
                        f55 = f19;
                        i43 = i17;
                    }
                }
                float f63 = fFloor;
                byte b4 = b3;
                float f64 = br2Var.b;
                float f65 = br2Var.c;
                float f66 = br2Var.d;
                float f67 = yq2Var.b;
                float f68 = er2Var.k * f67;
                float f69 = yq2Var.c;
                float f70 = (f69 + 1.0f) * f68 * f64;
                float f71 = (1.0f - f69) * (-f68) * f64;
                float f72 = (yq2Var.d * f65) + f66;
                float f73 = f67 * f69 * f16 * f64;
                float f74 = f72 - f66;
                er2Var.D[0] = er2Var.c(f73);
                er2Var.D[1] = er2Var.d(f66);
                float fB2 = wl1.b(f70, f73, 0.58f, f73);
                float f75 = K;
                float f76 = f75 * 0.58f * f74;
                float f77 = f76 + f70;
                float f78 = L;
                float f79 = f72 - ((f78 * 0.58f) * f74);
                float f80 = f70;
                boolean z8 = false;
                er2Var.b(fB2, f66, f77, f79, f80, f72);
                int i52 = er2Var.s;
                float f81 = 0.0f;
                float f82 = 0.0f;
                float f83 = f72;
                char c2 = c;
                int i53 = 0;
                while (i53 < i52) {
                    float f84 = er2Var.m[i53];
                    boolean z9 = z8;
                    float f85 = er2Var.n[i53];
                    float f86 = f84 - f80;
                    float f87 = f85 - f83;
                    float f88 = (f87 * f87) + (f86 * f86);
                    int i54 = i52;
                    float f89 = f83;
                    float fSqrt3 = (float) Math.sqrt(f88);
                    if (er2Var.q[i53]) {
                        float f90 = zArr[i53] ? yq2Var.u : yq2Var.v;
                        float[] fArr12 = er2Var.o;
                        float f91 = fArr12[i53];
                        float[] fArr13 = er2Var.p;
                        float f92 = (f91 / fArr13[i53]) * f16;
                        float fA2 = v62.A(f90 - f92, 0.04f, 0.9f);
                        float fA3 = v62.A(f90 + f92, 0.04f, 0.9f);
                        float f93 = -fArr12[i53];
                        float f94 = -fArr13[i53];
                        ar2Var = ar2Var2;
                        double d2 = fA2;
                        float fCos = (float) Math.cos(d2);
                        float fSin = (float) Math.sin(d2);
                        float f95 = (((f93 * fCos) - (f94 * fSin)) * 0.42f * fSqrt3) + f84;
                        float f96 = (((fCos * f94) + (fSin * f93)) * 0.42f * fSqrt3) + f85;
                        if (c2 == c) {
                            float f97 = f80 - ((f75 * 0.45f) * f87);
                            float f98 = (f78 * 0.45f * f87) + f89;
                            i22 = i53;
                            f23 = fA3;
                            f24 = f94;
                            f25 = f84;
                            f22 = f85;
                            b(f97, f98, f95, f96, f25, f22);
                        } else {
                            i22 = i53;
                            f23 = fA3;
                            f24 = f94;
                            f22 = f85;
                            float f99 = f80 - (fSqrt3 * 0.22f);
                            f25 = f84;
                            b(f99, f89, f95, f96, f25, f22);
                        }
                        float f100 = f25;
                        double d3 = f23;
                        float fCos2 = (float) Math.cos(d3);
                        float fSin2 = (float) Math.sin(d3);
                        f80 = f100;
                        f82 = (f24 * fCos2) + ((-f93) * fSin2);
                        f81 = (f24 * fSin2) + (f93 * fCos2);
                        c2 = 0;
                    } else {
                        i22 = i53;
                        ar2Var = ar2Var2;
                        f80 = f84;
                        b((f81 * 0.36f * fSqrt3) + f80, f89 + (f82 * 0.36f * fSqrt3), (fSqrt3 * 0.22f) + f84, f85, f80, f85);
                        f22 = f85;
                        c2 = 1;
                    }
                    i53 = i22 + 1;
                    er2Var = this;
                    z8 = z9;
                    f83 = f22;
                    i52 = i54;
                    ar2Var2 = ar2Var;
                    c = 2;
                }
                float f101 = f71 - f80;
                float f102 = f72 - f83;
                float fSqrt4 = (float) Math.sqrt((f102 * f102) + (f101 * f101));
                float f103 = (f82 * 0.36f * fSqrt4) + f83;
                float f104 = f83 - f72;
                b((f81 * 0.36f * fSqrt4) + f80, f103, (f75 * 0.45f * f104) + f71, (f78 * 0.45f * f104) + f72, f71, f72);
                er2Var = this;
                er2Var.b(f71 - f76, f79, wl1.b(f71, f73, 0.58f, f73), f66, f73, f66);
                int[] iArr5 = ar2Var2.b;
                int i55 = ar2Var2.e;
                iArr5[i55] = er2Var.E;
                ar2Var2.e = i55 + 1;
                i3 = i29 + 1;
                f28 = f;
                f8 = f15;
                i2 = 1;
                f12 = f38;
                length = i28;
                f10 = f14;
                z2 = z4;
                fFloor = f63;
                b3 = b4;
                f9 = 0.04f;
            }
            z3 = z2;
            float f105 = f10;
            f13 = f8;
            float f106 = fFloor;
            float f107 = 0.35f;
            float f108 = 0.0f;
            float f109 = 1.0f;
            if (0.0f <= f13 || f13 > 1.0f || (i15 = ar2Var2.e) >= 5) {
                i7 = i6;
            } else {
                float f110 = 1.0f - f13;
                float fA4 = yf9.a(f110, 0.45f, 0.55f, 0.17f * f110);
                float f111 = (fA4 * 0.25f) + (f13 * 0.12f) + er2Var.w;
                float[] fArr14 = ar2Var2.a[i15];
                er2Var.D = fArr14;
                ar2Var2.c[i15] = 0;
                ar2Var2.d[i15] = 1.0f;
                er2Var.E = 0;
                float f112 = er2Var.v;
                float f113 = f111 - fA4;
                float f114 = fA4 * 0.36f;
                float f115 = f113 + fA4;
                float f116 = 0.0f * fA4;
                float f117 = f112 + f116;
                float f118 = (f116 * 0.58f) + f112;
                fArr14[0] = er2Var.c(f117);
                er2Var.D[i5] = er2Var.d(f115);
                float f119 = f114 * 0.25f;
                float f120 = f115 - (fA4 * 0.42f);
                float f121 = f114 * 1.25f;
                i7 = i6;
                er2Var.b(f118 + f119, f120, f112 + f121, f113, f112, f113);
                er2Var = this;
                er2Var.b(f112 - f121, f113, f118 - f119, f120, f117, f115);
                int[] iArr6 = ar2Var2.b;
                int i56 = ar2Var2.e;
                iArr6[i56] = er2Var.E;
                ar2Var2.e = i56 + 1;
            }
            int i57 = 0;
            ar2Var2.k = 0;
            if (z3 && (i12 = yq2Var.z) > 0) {
                byte b5 = yq2Var.t;
                i13 = 0;
                while (i13 < i12) {
                    int[] iArr7 = M;
                    int i58 = iArr7[(i13 + b5) % iArr7.length];
                    float f122 = f5 / i58;
                    float fK2 = (n62.K(i13, b5 + 600) * f122) + f106;
                    int i59 = (int) (fK2 / f122);
                    int i60 = i59 % i58;
                    float fC = wl1.C(i59, f122, fK2, 1.35f);
                    if (fC > f109 || n62.K(i60, b5 + 610 + i13) > 0.82f) {
                        i14 = i12;
                    } else {
                        float fK3 = n62.K(i60, b5 + 620 + i13);
                        float f123 = f108;
                        int i61 = i57;
                        while (i61 < i4) {
                            int i62 = i5;
                            if (i4 == i62 || i61 != i7) {
                                f123 += fArr6[(i61 * 3) + 1];
                            }
                            i61++;
                            i5 = i62;
                        }
                        int i63 = i5;
                        float f124 = f108;
                        int i64 = 0;
                        int i65 = 0;
                        while (true) {
                            if (i64 >= i4) {
                                i64 = i65;
                                break;
                            }
                            if (i4 <= i63 || i64 != i7) {
                                float f125 = (fArr6[(i64 * 3) + 1] / f123) + f124;
                                if (fK3 <= f125) {
                                    break;
                                }
                                f124 = f125;
                                i65 = i64;
                            }
                            i64++;
                            i63 = 1;
                        }
                        float fG02 = v62.g0(f108, 0.22f, fC);
                        int i66 = i64 * 3;
                        float f126 = fArr6[i66];
                        float f127 = f109 - fG02;
                        float f128 = ((er2Var.t[i64] - f126) * f127) + f126;
                        float f129 = fArr6[i66 + 1];
                        float fB3 = wl1.b(er2Var.u[i64], f129, f127, f129);
                        float f130 = f109 - fC;
                        float f131 = f109 - (f130 * f130);
                        float fJ = n62.J(i60, b5 + 630 + i13);
                        i14 = i12;
                        float fSin3 = (((float) Math.sin((n62.K(i60, b5 + 640) + (fC * 1.4f)) * 6.2831855f)) * 0.035f) + (fJ * 0.1f * f131) + f128;
                        float fA5 = yf9.a(f127, f107, f109, yf9.a(f130, 0.45f, 0.55f, ((n62.K(i60, b5 + 650 + i13) * 0.5f) + 0.75f) * 0.15f));
                        float fMin = Math.min((f131 * 0.36f) + fB3, ((er2Var.y - 2.0f) / er2Var.z) - fA5);
                        float f132 = (1.6f - (fC * 0.6f)) * (fC < 0.1f ? fC / 0.1f : 1.0f) * f130 * 0.9f;
                        if (f132 > 0.02f) {
                            float f133 = er2Var.z;
                            float f134 = fA5 * f133;
                            if (f134 < 2.0f) {
                                i5 = 1;
                            } else {
                                int i67 = ar2Var2.k;
                                ar2Var2.f[i67] = (fSin3 * f133) + er2Var.x;
                                ar2Var2.g[i67] = er2Var.y - (fMin * f133);
                                ar2Var2.h[i67] = f134;
                                ar2Var2.i[i67] = (0.25f * fJ) + ((fSin3 - f128) * 1.2f);
                                ar2Var2.j[i67] = v62.A(f132, 0.0f, 1.0f);
                                i5 = 1;
                                ar2Var2.k = i67 + 1;
                            }
                        }
                    }
                    i13++;
                    i12 = i14;
                    f108 = 0.0f;
                    f107 = 0.35f;
                    i57 = 0;
                    f109 = 1.0f;
                }
            }
            if (z3 && yq2Var.r > 0) {
                byte b6 = yq2Var.t;
                int i68 = yq2Var.s;
                i8 = yq2Var.x;
                if (i8 == 0) {
                    i8 = i68;
                }
                float f135 = yq2Var.b;
                float f136 = (er2Var.y - 3.0f) / er2Var.z;
                i9 = yq2Var.r;
                i10 = 0;
                while (i10 < i9) {
                    int[] iArr8 = O;
                    int i69 = iArr8[((i10 * 5) + b6) % iArr8.length];
                    float f137 = f5 / i69;
                    float fK4 = (n62.K(i10, b6 + 800) * f137) + f106;
                    int i70 = (int) (fK4 / f137);
                    int i71 = i70 % i69;
                    int i72 = (i10 * 7) + b6 + 810;
                    float f138 = f135;
                    float fK5 = (fK4 - (i70 * f137)) / (f137 * ((n62.K(i71, i72 + 5) * 0.2f) + 0.8f));
                    if (fK5 > 1.0f || n62.K(i71, i72) > 0.86f) {
                        b = b6;
                        i11 = i9;
                    } else {
                        float fJ2 = n62.J(i71, i72 + 1);
                        float f139 = fJ2 * f138 * 0.8f;
                        float fK6 = (1.0f - ((fJ2 * 0.55f) * fJ2)) * ((n62.K(i71, i72 + 2) * 0.5f) + 0.3f);
                        float fK7 = ((n62.K(i71, i72 + 3) * 0.95f) + 0.55f) * yq2Var.y;
                        float fK8 = ((n62.K(i71, i72 + 4) * 0.75f) + 0.55f) * 0.52f;
                        float f140 = 1.0f - fK5;
                        float f141 = 1.0f - (f140 * f140);
                        i11 = i9;
                        b = b6;
                        float fSin4 = (((float) Math.sin((n62.K(i71, i72 + 6) + (1.3f * fK5)) * 6.2831855f)) * 0.045f) + (fJ2 * 0.22f * f141) + f139 + (n62.w(fFloor2, f105 * 0.35f, b6 + 850) * 0.1f * f141);
                        float fMin2 = Math.min((fK8 * f141) + fK6, f136);
                        float fI = yf9.i(fK5, 0.68f, 1.0f, 0.024f * fK7) * er2Var.z;
                        if (fI >= 0.45f) {
                            float fSin5 = (2.0f - fK5) * (fK5 < 0.08f ? fK5 / 0.08f : 1.0f) * f140 * 0.5f * ((((float) Math.sin((n62.K(i71, i72 + 7) + (fK5 * 2.6f)) * 6.2831855f)) * 0.22f) + 0.78f);
                            int i73 = ar2Var2.D;
                            int i74 = fK7 > 1.2f ? i5 : 0;
                            float f142 = i74 != 0 ? (3.4f * fI) + 1.0f : fI + 1.0f;
                            ar2Var2.x[i73] = v62.A((er2Var.z * fSin4) + er2Var.x, f142, er2Var.B - f142);
                            ar2Var2.y[i73] = v62.A(er2Var.y - (er2Var.z * fMin2), f142, er2Var.A - f142);
                            ar2Var2.z[i73] = fI;
                            ar2Var2.A[i73] = v62.A(fSin5, 0.0f, 1.0f);
                            ar2Var2.B[i73] = v62.v(v62.N(Math.min(1.0f, fK5 * 1.4f)), i8, i68);
                            ar2Var2.C[i73] = i74 != 0 ? fSin5 * 0.34f : 0.0f;
                            ar2Var2.D = i73 + 1;
                        }
                    }
                    i10++;
                    f135 = f138;
                    i9 = i11;
                    b6 = b;
                }
            }
            return ar2Var2;
        }
        f5 = 60.0f;
        f6 = 0.14f;
        fN = 0.0f;
        f7 = 0.0f;
        f8 = -1.0f;
        if (z6) {
        }
        z2 = z6;
        f9 = 0.04f;
        f10 = er2Var.H;
        if (fA <= 0.0f) {
        }
        i = er2Var.I;
        i2 = 1;
        if (i <= 1) {
        }
        f12 = er2Var.G;
        er2Var.C = (n62.w(fFloor2, 2.1f * f10, b3 + 95) * f12 * 0.035f) + f11;
        length = yq2Var.g.length;
        i3 = 0;
        while (true) {
            i4 = er2Var.d;
            i5 = i2;
            i6 = er2Var.e;
            float f372 = 0.35f;
            if (i3 < length) {
            }
            float f1012 = f71 - f80;
            float f1022 = f72 - f83;
            float fSqrt42 = (float) Math.sqrt((f1022 * f1022) + (f1012 * f1012));
            float f1032 = (f82 * 0.36f * fSqrt42) + f83;
            float f1042 = f83 - f72;
            b((f81 * 0.36f * fSqrt42) + f80, f1032, (f75 * 0.45f * f1042) + f71, (f78 * 0.45f * f1042) + f72, f71, f72);
            er2Var = this;
            er2Var.b(f71 - f76, f79, wl1.b(f71, f73, 0.58f, f73), f66, f73, f66);
            int[] iArr52 = ar2Var2.b;
            int i552 = ar2Var2.e;
            iArr52[i552] = er2Var.E;
            ar2Var2.e = i552 + 1;
            i3 = i29 + 1;
            f28 = f;
            f8 = f15;
            i2 = 1;
            f12 = f38;
            length = i28;
            f10 = f14;
            z2 = z4;
            fFloor = f63;
            b3 = b4;
            f9 = 0.04f;
        }
        z3 = z2;
        float f1052 = f10;
        f13 = f8;
        float f1062 = fFloor;
        float f1072 = 0.35f;
        float f1082 = 0.0f;
        float f1092 = 1.0f;
        if (0.0f <= f13) {
            i7 = i6;
        }
        int i572 = 0;
        ar2Var2.k = 0;
        if (z3) {
            byte b52 = yq2Var.t;
            i13 = 0;
            while (i13 < i12) {
            }
        }
        if (z3) {
            byte b62 = yq2Var.t;
            int i682 = yq2Var.s;
            i8 = yq2Var.x;
            if (i8 == 0) {
            }
            float f1352 = yq2Var.b;
            float f1362 = (er2Var.y - 3.0f) / er2Var.z;
            i9 = yq2Var.r;
            i10 = 0;
            while (i10 < i9) {
            }
        }
        return ar2Var2;
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        int i = this.E * 6;
        this.D[i + 2] = c(f);
        this.D[i + 3] = d(f2);
        this.D[i + 4] = c(f3);
        this.D[i + 5] = d(f4);
        this.D[i + 6] = c(f5);
        this.D[i + 7] = d(f6);
        this.E++;
    }

    public final float c(float f) {
        return ((f + 0.0f) * this.z) + this.x;
    }

    public final float d(float f) {
        return this.y - ((f * this.z) * this.C);
    }

    public final void e(float f, float f2) {
        this.z = Math.min(0.9f * f2, 1.1f * f) * this.a.a;
        this.x = 0.5f * f;
        this.y = 0.95f * f2;
        this.A = f2;
        this.B = f;
    }

    public final void f(float f, float f2, float f3, float f4, int i) {
        int i2 = this.s;
        this.m[i2] = f;
        this.n[i2] = f2;
        this.o[i2] = f3;
        this.p[i2] = f4;
        this.q[i2] = i == 0;
        this.r[i2] = false;
        this.s = i2 + 1;
    }

    public final float g(int i) {
        float[] fArr = this.a.f;
        float f = i > 0 ? fArr[((i - 1) * 2) + 1] : -1.0f;
        float f2 = i < this.d + (-1) ? fArr[(i * 2) + 1] : -1.0f;
        return f < 0.0f ? f2 : f2 < 0.0f ? f : (f + f2) * 0.5f;
    }
}
