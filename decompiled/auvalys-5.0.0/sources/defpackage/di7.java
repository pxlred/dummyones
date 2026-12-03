package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class di7 extends h91 {
    public static final w57 r = new w57(4);
    public final yx9 d;
    public final float e;
    public final float f;
    public final nd9 g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final e52 k;
    public final zh7 l;
    public final ai7 m;
    public final e52 n;
    public final zh7 o;
    public final ai7 p;
    public final boolean q;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x022d  */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r44v1 */
    /* JADX WARN: Type inference failed for: r44v2 */
    /* JADX WARN: Type inference failed for: r44v3 */
    /* JADX WARN: Type inference failed for: r9v2, types: [zh7] */
    /* JADX WARN: Type inference failed for: r9v4, types: [zh7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public di7(String str, float[] fArr, yx9 yx9Var, float[] fArr2, e52 e52Var, e52 e52Var2, float f, float f2, nd9 nd9Var, int i) {
        ?? r44;
        ?? r26;
        int i2;
        float f3;
        float[] fArr3;
        float f4;
        double d;
        boolean z;
        super(12884901888L, i, str);
        this.d = yx9Var;
        this.e = f;
        this.f = f2;
        this.g = nd9Var;
        this.k = e52Var;
        final byte b = 0;
        this.l = new h13(this) { // from class: zh7
            public final /* synthetic */ di7 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.h13
            public final Object b(Object obj) {
                double dZ;
                byte b2 = b;
                di7 di7Var = this.Y;
                Double d2 = (Double) obj;
                switch (b2) {
                    case 0:
                        dZ = v62.z(di7Var.k.c(d2.doubleValue()), di7Var.e, di7Var.f);
                        break;
                    default:
                        dZ = di7Var.n.c(v62.z(d2.doubleValue(), di7Var.e, di7Var.f));
                        break;
                }
                return Double.valueOf(dZ);
            }
        };
        this.m = new ai7(this, b);
        this.n = e52Var2;
        final byte b2 = 1;
        this.o = new h13(this) { // from class: zh7
            public final /* synthetic */ di7 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.h13
            public final Object b(Object obj) {
                double dZ;
                byte b22 = b2;
                di7 di7Var = this.Y;
                Double d2 = (Double) obj;
                switch (b22) {
                    case 0:
                        dZ = v62.z(di7Var.k.c(d2.doubleValue()), di7Var.e, di7Var.f);
                        break;
                    default:
                        dZ = di7Var.n.c(v62.z(d2.doubleValue(), di7Var.e, di7Var.f));
                        break;
                }
                return Double.valueOf(dZ);
            }
        };
        this.p = new ai7(this, b2);
        if (fArr.length != 6 && fArr.length != 9) {
            qi0.n("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
            throw null;
        }
        if (f >= f2) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
        }
        float[] fArr4 = new float[6];
        if (fArr.length == 9) {
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = f5 + f6 + fArr[2];
            fArr4[0] = f5 / f7;
            fArr4[1] = f6 / f7;
            float f8 = fArr[3];
            float f9 = fArr[4];
            float f10 = f8 + f9 + fArr[5];
            fArr4[2] = f8 / f10;
            fArr4[3] = f9 / f10;
            float f11 = fArr[6];
            float f12 = fArr[7];
            float f13 = f11 + f12 + fArr[8];
            fArr4[4] = f11 / f13;
            fArr4[5] = f12 / f13;
        } else {
            System.arraycopy(fArr, 0, fArr4, 0, 6);
        }
        this.h = fArr4;
        if (fArr2 == null) {
            float f14 = fArr4[0];
            float f15 = fArr4[1];
            float f16 = fArr4[2];
            float f17 = fArr4[3];
            float f18 = fArr4[4];
            float f19 = fArr4[5];
            f3 = 1.0f;
            float f20 = yx9Var.a;
            r44 = 0;
            float f21 = yx9Var.b;
            float f22 = 1.0f - f14;
            float f23 = f22 / f15;
            float f24 = 1.0f - f16;
            float f25 = 1.0f - f18;
            float f26 = (1.0f - f20) / f21;
            float f27 = f14 / f15;
            float f28 = f20 / f21;
            float f29 = (f16 / f17) - f27;
            float f30 = f28 - f27;
            float f31 = (f24 / f17) - f23;
            float f32 = ((f26 - f23) * f29) - (f30 * f31);
            float f33 = ((f25 / f19) - f23) * f29;
            r26 = 1;
            float f34 = (f18 / f19) - f27;
            float f35 = f33 - (f31 * f34);
            i2 = 6;
            float f36 = f32 / f35;
            float fC = wl1.C(f36, f34, f30, f29);
            float f37 = (1.0f - fC) - f36;
            float f38 = f37 / f15;
            float f39 = fC / f17;
            float f40 = f36 / f19;
            fArr3 = new float[]{f14 * f38, f37, (f22 - f15) * f38, f16 * f39, fC, (f24 - f17) * f39, f18 * f40, f36, (f25 - f19) * f40};
            this.i = fArr3;
        } else {
            r44 = 0;
            r26 = 1;
            i2 = 6;
            f3 = 1.0f;
            if (fArr2.length != 9) {
                qi0.n(u06.k(fArr2.length, "Transform must have 9 entries! Has "));
                throw null;
            }
            this.i = fArr2;
            fArr3 = fArr2;
        }
        this.j = y06.T(fArr3);
        float fM = y32.m(fArr4);
        float[] fArr5 = l91.a;
        if (fM / y32.m(l91.b) > 0.9f) {
            float[] fArr6 = l91.a;
            float f41 = fArr4[r44];
            float f42 = fArr6[r44];
            float f43 = fArr4[r26];
            float f44 = fArr6[r26];
            float f45 = fArr4[2];
            float f46 = fArr6[2];
            float f47 = fArr4[3];
            float f48 = fArr6[3];
            float f49 = fArr4[4];
            float f50 = fArr6[4];
            float f51 = fArr4[5];
            float f52 = fArr6[5];
            float f53 = f51 - f52;
            f4 = 0.0f;
            float[] fArr7 = new float[i2];
            fArr7[r44] = f41 - f42;
            fArr7[r26] = f43 - f44;
            fArr7[2] = f45 - f46;
            fArr7[3] = f47 - f48;
            fArr7[4] = f49 - f50;
            fArr7[5] = f53;
            float f54 = fArr7[r44];
            float f55 = fArr7[r26];
            if (((f44 - f52) * f54) - ((f42 - f50) * f55) >= 0.0f && ((f42 - f46) * f55) - ((f44 - f48) * f54) >= 0.0f) {
                float f56 = fArr7[2];
                float f57 = fArr7[3];
                if (((f48 - f44) * f56) - ((f46 - f42) * f57) >= 0.0f && ((f46 - f50) * f57) - ((f48 - f52) * f56) >= 0.0f) {
                    float f58 = fArr7[4];
                    float f59 = fArr7[5];
                    if (((f52 - f48) * f58) - ((f50 - f46) * f59) < 0.0f || ((f50 - f42) * f59) - ((f52 - f44) * f58) < 0.0f) {
                    }
                }
            }
            if (i != 0) {
                float[] fArr8 = l91.a;
                if (fArr4 != fArr8) {
                    for (int i3 = r44; i3 < 6; i3++) {
                        if (Float.compare(fArr4[i3], fArr8[i3]) != 0 && Math.abs(fArr4[i3] - fArr8[i3]) > 0.001f) {
                            break;
                        }
                    }
                    if (y06.C(yx9Var, rw.B)) {
                        float[] fArr9 = l91.a;
                        di7 di7Var = l91.e;
                        while (d <= 1.0d) {
                        }
                        z = r26;
                    }
                    z = r44;
                    break;
                }
                if (y06.C(yx9Var, rw.B) && f == f4 && f2 == f3) {
                    float[] fArr92 = l91.a;
                    di7 di7Var2 = l91.e;
                    for (d = 0.0d; d <= 1.0d; d += 0.00392156862745098d) {
                        if (Math.abs(e52Var.c(d) - di7Var2.k.c(d)) <= 0.001d && Math.abs(e52Var2.c(d) - di7Var2.n.c(d)) <= 0.001d) {
                        }
                    }
                    z = r26;
                }
                z = r44;
                break;
            }
            z = r26;
            this.q = z;
        }
        f4 = 0.0f;
        int i4 = (f > f4 ? 1 : (f == f4 ? 0 : -1));
        if (i != 0) {
        }
        this.q = z;
    }

    @Override // defpackage.h91
    public final float a(int i) {
        return this.f;
    }

    @Override // defpackage.h91
    public final float b(int i) {
        return this.e;
    }

    @Override // defpackage.h91
    public final boolean c() {
        return this.q;
    }

    @Override // defpackage.h91
    public final long d(float f, float f2, float f3) {
        double d = f;
        ai7 ai7Var = this.p;
        float fC = (float) ai7Var.c(d);
        float fC2 = (float) ai7Var.c(f2);
        float fC3 = (float) ai7Var.c(f3);
        float[] fArr = this.i;
        if (fArr.length < 9) {
            return 0L;
        }
        float f4 = (fArr[6] * fC3) + (fArr[3] * fC2) + (fArr[0] * fC);
        float f5 = (fArr[7] * fC3) + (fArr[4] * fC2) + (fArr[1] * fC);
        return (Float.floatToRawIntBits(f4) << 32) | (4294967295L & Float.floatToRawIntBits(f5));
    }

    @Override // defpackage.h91
    public final float e(float f, float f2, float f3) {
        double d = f;
        ai7 ai7Var = this.p;
        float fC = (float) ai7Var.c(d);
        float fC2 = (float) ai7Var.c(f2);
        float fC3 = (float) ai7Var.c(f3);
        float[] fArr = this.i;
        return (fArr[8] * fC3) + (fArr[5] * fC2) + (fArr[2] * fC);
    }

    @Override // defpackage.h91
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || di7.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        di7 di7Var = (di7) obj;
        if (Float.compare(di7Var.e, this.e) != 0 || Float.compare(di7Var.f, this.f) != 0 || !tt3.o0(this.d, di7Var.d) || !Arrays.equals(this.h, di7Var.h)) {
            return false;
        }
        nd9 nd9Var = di7Var.g;
        nd9 nd9Var2 = this.g;
        if (nd9Var2 != null) {
            return tt3.o0(nd9Var2, nd9Var);
        }
        if (nd9Var == null) {
            return true;
        }
        if (tt3.o0(this.k, di7Var.k)) {
            return tt3.o0(this.n, di7Var.n);
        }
        return false;
    }

    @Override // defpackage.h91
    public final long f(float f, float f2, float f3, float f4, h91 h91Var) {
        float[] fArr = this.j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        ai7 ai7Var = this.m;
        return k75.d((float) ai7Var.c(f5), (float) ai7Var.c(f6), (float) ai7Var.c(f7), f4, h91Var);
    }

    @Override // defpackage.h91
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        nd9 nd9Var = this.g;
        int iHashCode2 = iFloatToIntBits2 + (nd9Var != null ? nd9Var.hashCode() : 0);
        if (nd9Var != null) {
            return iHashCode2;
        }
        return this.n.hashCode() + ((this.k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public di7(String str, float[] fArr, yx9 yx9Var, final nd9 nd9Var, int i) {
        double d;
        e52 e52Var;
        e52 e52Var2;
        double d2 = nd9Var.a;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = d2 == -3.0d;
        double d3 = nd9Var.g;
        double d4 = nd9Var.f;
        if (z) {
            d = -3.0d;
            final byte b3 = 4;
            e52Var = new e52() { // from class: ci7
                @Override // defpackage.e52
                public final double c(double d5) {
                    byte b4 = b3;
                    nd9 nd9Var2 = nd9Var;
                    switch (b4) {
                        case 0:
                            float[] fArr2 = l91.a;
                            return l91.a(nd9Var2, d5);
                        case 1:
                            float[] fArr3 = l91.a;
                            return l91.c(nd9Var2, d5);
                        case 2:
                            double d6 = nd9Var2.b;
                            return d5 >= nd9Var2.e ? Math.pow((d6 * d5) + nd9Var2.c, nd9Var2.a) : nd9Var2.d * d5;
                        case 3:
                            double d7 = nd9Var2.b;
                            double d8 = nd9Var2.c;
                            double d9 = nd9Var2.d;
                            return d5 >= nd9Var2.e ? Math.pow((d7 * d5) + d8, nd9Var2.a) + nd9Var2.f : (d9 * d5) + nd9Var2.g;
                        case 4:
                            float[] fArr4 = l91.a;
                            return l91.b(nd9Var2, d5);
                        case 5:
                            float[] fArr5 = l91.a;
                            return l91.d(nd9Var2, d5);
                        case 6:
                            double d10 = nd9Var2.b;
                            double d11 = nd9Var2.c;
                            double d12 = nd9Var2.d;
                            return d5 >= nd9Var2.e * d12 ? (Math.pow(d5, 1.0d / nd9Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = nd9Var2.b;
                            double d14 = nd9Var2.c;
                            double d15 = nd9Var2.d;
                            return d5 >= nd9Var2.e * d15 ? (Math.pow(d5 - nd9Var2.f, 1.0d / nd9Var2.a) - d14) / d13 : (d5 - nd9Var2.g) / d15;
                    }
                }
            };
        } else {
            d = -3.0d;
            if (d2 == -2.0d) {
                final byte b4 = 5;
                e52Var = new e52() { // from class: ci7
                    @Override // defpackage.e52
                    public final double c(double d5) {
                        byte b42 = b4;
                        nd9 nd9Var2 = nd9Var;
                        switch (b42) {
                            case 0:
                                float[] fArr2 = l91.a;
                                return l91.a(nd9Var2, d5);
                            case 1:
                                float[] fArr3 = l91.a;
                                return l91.c(nd9Var2, d5);
                            case 2:
                                double d6 = nd9Var2.b;
                                return d5 >= nd9Var2.e ? Math.pow((d6 * d5) + nd9Var2.c, nd9Var2.a) : nd9Var2.d * d5;
                            case 3:
                                double d7 = nd9Var2.b;
                                double d8 = nd9Var2.c;
                                double d9 = nd9Var2.d;
                                return d5 >= nd9Var2.e ? Math.pow((d7 * d5) + d8, nd9Var2.a) + nd9Var2.f : (d9 * d5) + nd9Var2.g;
                            case 4:
                                float[] fArr4 = l91.a;
                                return l91.b(nd9Var2, d5);
                            case 5:
                                float[] fArr5 = l91.a;
                                return l91.d(nd9Var2, d5);
                            case 6:
                                double d10 = nd9Var2.b;
                                double d11 = nd9Var2.c;
                                double d12 = nd9Var2.d;
                                return d5 >= nd9Var2.e * d12 ? (Math.pow(d5, 1.0d / nd9Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = nd9Var2.b;
                                double d14 = nd9Var2.c;
                                double d15 = nd9Var2.d;
                                return d5 >= nd9Var2.e * d15 ? (Math.pow(d5 - nd9Var2.f, 1.0d / nd9Var2.a) - d14) / d13 : (d5 - nd9Var2.g) / d15;
                        }
                    }
                };
            } else if (d4 == 0.0d && d3 == 0.0d) {
                final byte b5 = 6;
                e52Var = new e52() { // from class: ci7
                    @Override // defpackage.e52
                    public final double c(double d5) {
                        byte b42 = b5;
                        nd9 nd9Var2 = nd9Var;
                        switch (b42) {
                            case 0:
                                float[] fArr2 = l91.a;
                                return l91.a(nd9Var2, d5);
                            case 1:
                                float[] fArr3 = l91.a;
                                return l91.c(nd9Var2, d5);
                            case 2:
                                double d6 = nd9Var2.b;
                                return d5 >= nd9Var2.e ? Math.pow((d6 * d5) + nd9Var2.c, nd9Var2.a) : nd9Var2.d * d5;
                            case 3:
                                double d7 = nd9Var2.b;
                                double d8 = nd9Var2.c;
                                double d9 = nd9Var2.d;
                                return d5 >= nd9Var2.e ? Math.pow((d7 * d5) + d8, nd9Var2.a) + nd9Var2.f : (d9 * d5) + nd9Var2.g;
                            case 4:
                                float[] fArr4 = l91.a;
                                return l91.b(nd9Var2, d5);
                            case 5:
                                float[] fArr5 = l91.a;
                                return l91.d(nd9Var2, d5);
                            case 6:
                                double d10 = nd9Var2.b;
                                double d11 = nd9Var2.c;
                                double d12 = nd9Var2.d;
                                return d5 >= nd9Var2.e * d12 ? (Math.pow(d5, 1.0d / nd9Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = nd9Var2.b;
                                double d14 = nd9Var2.c;
                                double d15 = nd9Var2.d;
                                return d5 >= nd9Var2.e * d15 ? (Math.pow(d5 - nd9Var2.f, 1.0d / nd9Var2.a) - d14) / d13 : (d5 - nd9Var2.g) / d15;
                        }
                    }
                };
            } else {
                final byte b6 = 7;
                e52Var = new e52() { // from class: ci7
                    @Override // defpackage.e52
                    public final double c(double d5) {
                        byte b42 = b6;
                        nd9 nd9Var2 = nd9Var;
                        switch (b42) {
                            case 0:
                                float[] fArr2 = l91.a;
                                return l91.a(nd9Var2, d5);
                            case 1:
                                float[] fArr3 = l91.a;
                                return l91.c(nd9Var2, d5);
                            case 2:
                                double d6 = nd9Var2.b;
                                return d5 >= nd9Var2.e ? Math.pow((d6 * d5) + nd9Var2.c, nd9Var2.a) : nd9Var2.d * d5;
                            case 3:
                                double d7 = nd9Var2.b;
                                double d8 = nd9Var2.c;
                                double d9 = nd9Var2.d;
                                return d5 >= nd9Var2.e ? Math.pow((d7 * d5) + d8, nd9Var2.a) + nd9Var2.f : (d9 * d5) + nd9Var2.g;
                            case 4:
                                float[] fArr4 = l91.a;
                                return l91.b(nd9Var2, d5);
                            case 5:
                                float[] fArr5 = l91.a;
                                return l91.d(nd9Var2, d5);
                            case 6:
                                double d10 = nd9Var2.b;
                                double d11 = nd9Var2.c;
                                double d12 = nd9Var2.d;
                                return d5 >= nd9Var2.e * d12 ? (Math.pow(d5, 1.0d / nd9Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = nd9Var2.b;
                                double d14 = nd9Var2.c;
                                double d15 = nd9Var2.d;
                                return d5 >= nd9Var2.e * d15 ? (Math.pow(d5 - nd9Var2.f, 1.0d / nd9Var2.a) - d14) / d13 : (d5 - nd9Var2.g) / d15;
                        }
                    }
                };
            }
        }
        if (d2 == d) {
            e52Var2 = new e52() { // from class: ci7
                @Override // defpackage.e52
                public final double c(double d5) {
                    byte b42 = b;
                    nd9 nd9Var2 = nd9Var;
                    switch (b42) {
                        case 0:
                            float[] fArr2 = l91.a;
                            return l91.a(nd9Var2, d5);
                        case 1:
                            float[] fArr3 = l91.a;
                            return l91.c(nd9Var2, d5);
                        case 2:
                            double d6 = nd9Var2.b;
                            return d5 >= nd9Var2.e ? Math.pow((d6 * d5) + nd9Var2.c, nd9Var2.a) : nd9Var2.d * d5;
                        case 3:
                            double d7 = nd9Var2.b;
                            double d8 = nd9Var2.c;
                            double d9 = nd9Var2.d;
                            return d5 >= nd9Var2.e ? Math.pow((d7 * d5) + d8, nd9Var2.a) + nd9Var2.f : (d9 * d5) + nd9Var2.g;
                        case 4:
                            float[] fArr4 = l91.a;
                            return l91.b(nd9Var2, d5);
                        case 5:
                            float[] fArr5 = l91.a;
                            return l91.d(nd9Var2, d5);
                        case 6:
                            double d10 = nd9Var2.b;
                            double d11 = nd9Var2.c;
                            double d12 = nd9Var2.d;
                            return d5 >= nd9Var2.e * d12 ? (Math.pow(d5, 1.0d / nd9Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = nd9Var2.b;
                            double d14 = nd9Var2.c;
                            double d15 = nd9Var2.d;
                            return d5 >= nd9Var2.e * d15 ? (Math.pow(d5 - nd9Var2.f, 1.0d / nd9Var2.a) - d14) / d13 : (d5 - nd9Var2.g) / d15;
                    }
                }
            };
        } else if (d2 == -2.0d) {
            e52Var2 = new e52() { // from class: ci7
                @Override // defpackage.e52
                public final double c(double d5) {
                    byte b42 = b2;
                    nd9 nd9Var2 = nd9Var;
                    switch (b42) {
                        case 0:
                            float[] fArr2 = l91.a;
                            return l91.a(nd9Var2, d5);
                        case 1:
                            float[] fArr3 = l91.a;
                            return l91.c(nd9Var2, d5);
                        case 2:
                            double d6 = nd9Var2.b;
                            return d5 >= nd9Var2.e ? Math.pow((d6 * d5) + nd9Var2.c, nd9Var2.a) : nd9Var2.d * d5;
                        case 3:
                            double d7 = nd9Var2.b;
                            double d8 = nd9Var2.c;
                            double d9 = nd9Var2.d;
                            return d5 >= nd9Var2.e ? Math.pow((d7 * d5) + d8, nd9Var2.a) + nd9Var2.f : (d9 * d5) + nd9Var2.g;
                        case 4:
                            float[] fArr4 = l91.a;
                            return l91.b(nd9Var2, d5);
                        case 5:
                            float[] fArr5 = l91.a;
                            return l91.d(nd9Var2, d5);
                        case 6:
                            double d10 = nd9Var2.b;
                            double d11 = nd9Var2.c;
                            double d12 = nd9Var2.d;
                            return d5 >= nd9Var2.e * d12 ? (Math.pow(d5, 1.0d / nd9Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = nd9Var2.b;
                            double d14 = nd9Var2.c;
                            double d15 = nd9Var2.d;
                            return d5 >= nd9Var2.e * d15 ? (Math.pow(d5 - nd9Var2.f, 1.0d / nd9Var2.a) - d14) / d13 : (d5 - nd9Var2.g) / d15;
                    }
                }
            };
        } else if (d4 == 0.0d && d3 == 0.0d) {
            final byte b7 = 2;
            e52Var2 = new e52() { // from class: ci7
                @Override // defpackage.e52
                public final double c(double d5) {
                    byte b42 = b7;
                    nd9 nd9Var2 = nd9Var;
                    switch (b42) {
                        case 0:
                            float[] fArr2 = l91.a;
                            return l91.a(nd9Var2, d5);
                        case 1:
                            float[] fArr3 = l91.a;
                            return l91.c(nd9Var2, d5);
                        case 2:
                            double d6 = nd9Var2.b;
                            return d5 >= nd9Var2.e ? Math.pow((d6 * d5) + nd9Var2.c, nd9Var2.a) : nd9Var2.d * d5;
                        case 3:
                            double d7 = nd9Var2.b;
                            double d8 = nd9Var2.c;
                            double d9 = nd9Var2.d;
                            return d5 >= nd9Var2.e ? Math.pow((d7 * d5) + d8, nd9Var2.a) + nd9Var2.f : (d9 * d5) + nd9Var2.g;
                        case 4:
                            float[] fArr4 = l91.a;
                            return l91.b(nd9Var2, d5);
                        case 5:
                            float[] fArr5 = l91.a;
                            return l91.d(nd9Var2, d5);
                        case 6:
                            double d10 = nd9Var2.b;
                            double d11 = nd9Var2.c;
                            double d12 = nd9Var2.d;
                            return d5 >= nd9Var2.e * d12 ? (Math.pow(d5, 1.0d / nd9Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = nd9Var2.b;
                            double d14 = nd9Var2.c;
                            double d15 = nd9Var2.d;
                            return d5 >= nd9Var2.e * d15 ? (Math.pow(d5 - nd9Var2.f, 1.0d / nd9Var2.a) - d14) / d13 : (d5 - nd9Var2.g) / d15;
                    }
                }
            };
        } else {
            final byte b8 = 3;
            e52Var2 = new e52() { // from class: ci7
                @Override // defpackage.e52
                public final double c(double d5) {
                    byte b42 = b8;
                    nd9 nd9Var2 = nd9Var;
                    switch (b42) {
                        case 0:
                            float[] fArr2 = l91.a;
                            return l91.a(nd9Var2, d5);
                        case 1:
                            float[] fArr3 = l91.a;
                            return l91.c(nd9Var2, d5);
                        case 2:
                            double d6 = nd9Var2.b;
                            return d5 >= nd9Var2.e ? Math.pow((d6 * d5) + nd9Var2.c, nd9Var2.a) : nd9Var2.d * d5;
                        case 3:
                            double d7 = nd9Var2.b;
                            double d8 = nd9Var2.c;
                            double d9 = nd9Var2.d;
                            return d5 >= nd9Var2.e ? Math.pow((d7 * d5) + d8, nd9Var2.a) + nd9Var2.f : (d9 * d5) + nd9Var2.g;
                        case 4:
                            float[] fArr4 = l91.a;
                            return l91.b(nd9Var2, d5);
                        case 5:
                            float[] fArr5 = l91.a;
                            return l91.d(nd9Var2, d5);
                        case 6:
                            double d10 = nd9Var2.b;
                            double d11 = nd9Var2.c;
                            double d12 = nd9Var2.d;
                            return d5 >= nd9Var2.e * d12 ? (Math.pow(d5, 1.0d / nd9Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = nd9Var2.b;
                            double d14 = nd9Var2.c;
                            double d15 = nd9Var2.d;
                            return d5 >= nd9Var2.e * d15 ? (Math.pow(d5 - nd9Var2.f, 1.0d / nd9Var2.a) - d14) / d13 : (d5 - nd9Var2.g) / d15;
                    }
                }
            };
        }
        this(str, fArr, yx9Var, null, e52Var, e52Var2, 0.0f, 1.0f, nd9Var, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public di7(String str, float[] fArr, yx9 yx9Var, final double d, float f, float f2, int i) {
        e52 e52Var;
        e52 e52Var2 = r;
        if (d == 1.0d) {
            e52Var = e52Var2;
        } else {
            final byte b = 0;
            e52Var = new e52() { // from class: bi7
                @Override // defpackage.e52
                public final double c(double d2) {
                    switch (b) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        if (d != 1.0d) {
            final byte b2 = 1;
            e52Var2 = new e52() { // from class: bi7
                @Override // defpackage.e52
                public final double c(double d2) {
                    switch (b2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        e52 e52Var3 = e52Var2;
        this(str, fArr, yx9Var, null, e52Var, e52Var3, f, f2, new nd9(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
