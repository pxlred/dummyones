package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iq1 implements dc2 {
    public final float X;
    public final float Y;
    public final float Z;
    public final float h0;
    public final float i0;
    public final float j0;

    public iq1(float f, float f2, float f3, float f4) {
        int iW0;
        this.X = f;
        this.Y = f2;
        this.Z = f3;
        this.h0 = f4;
        if (!((Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) ? false : true)) {
            StringBuilder sbP = wl1.p("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ", f, ", ", f2, ", ");
            sbP.append(f3);
            sbP.append(", ");
            sbP.append(f4);
            sbP.append(".");
            st6.a(sbP.toString());
        }
        float[] fArr = new float[5];
        float f5 = (f2 - 0.0f) * 3.0f;
        float f6 = (f4 - f2) * 3.0f;
        float f7 = (1.0f - f4) * 3.0f;
        double d = f5;
        double d2 = f6;
        double d3 = f7;
        double d4 = d2 * 2.0d;
        double d5 = (d - d4) + d3;
        if (d5 == 0.0d) {
            iW0 = d2 == d3 ? 0 : mj7.W0((float) ((d4 - d3) / (d4 - (d3 * 2.0d))), fArr, 0);
        } else {
            double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
            double d7 = (-d) + d2;
            int iW02 = mj7.W0((float) ((-(d6 + d7)) / d5), fArr, 0);
            int iW03 = mj7.W0((float) ((d6 - d7) / d5), fArr, iW02) + iW02;
            if (iW03 > 1) {
                float f8 = fArr[0];
                float f9 = fArr[1];
                if (f8 > f9) {
                    fArr[0] = f9;
                    fArr[1] = f8;
                } else if (f8 == f9) {
                    iW0 = iW03 - 1;
                }
                iW0 = iW03;
            } else {
                iW0 = iW03;
            }
        }
        float f10 = (f6 - f5) * 2.0f;
        int iW04 = mj7.W0((-f10) / (((f7 - f6) * 2.0f) - f10), fArr, iW0) + iW0;
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i = 0; i < iW04; i++) {
            float f11 = fArr[i];
            float f12 = (((((((((f2 - f4) * 3.0f) + 1.0f) - 0.0f) * f11) + (((f4 - (f2 * 2.0f)) + 0.0f) * 3.0f)) * f11) + f5) * f11) + 0.0f;
            fMin = Math.min(fMin, f12);
            fMax = Math.max(fMax, f12);
        }
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fMin) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L);
        this.i0 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        this.j0 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0092 A[PHI: r3
      0x0092: PHI (r3v26 float) = (r3v5 float), (r3v16 float), (r3v21 float), (r3v30 float), (r3v35 float) binds: [B:128:0x0236, B:117:0x0206, B:92:0x01bb, B:47:0x00e5, B:22:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0162 A[PHI: r12
      0x0162: PHI (r12v39 float) = (r12v23 float), (r12v34 float) binds: [B:68:0x0160, B:81:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.dc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float e(float f) {
        float f2;
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float fMax = Math.max(f, 1.1920929E-7f);
        float f3 = this.X;
        float f4 = this.Z;
        float f5 = f4 - fMax;
        double d = 0.0f - fMax;
        float f6 = 0.0f;
        double d2 = ((d - ((f3 - fMax) * 2.0d)) + f5) * 3.0d;
        double d3 = (r7 - r5) * 3.0d;
        double d4 = ((r7 - f5) * 3.0d) + (-r5) + (1.0f - fMax);
        float f7 = Float.NaN;
        if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            double d5 = d2 / d4;
            double d6 = d3 / d4;
            double d7 = d / d4;
            double dC = fo0.c(d5, d5, d6 * 3.0d, 9.0d);
            double d8 = ((d7 * 27.0d) + ((((2.0d * d5) * d5) * d5) - ((d5 * 9.0d) * d6))) / 54.0d;
            double d9 = dC * dC * dC;
            double d10 = (d8 * d8) + d9;
            double d11 = d5 / 3.0d;
            if (d10 < 0.0d) {
                double dSqrt = Math.sqrt(-d9);
                double d12 = (-d8) / dSqrt;
                if (d12 < -1.0d) {
                    d12 = -1.0d;
                }
                if (d12 > 1.0d) {
                    d12 = 1.0d;
                }
                double dAcos = Math.acos(d12);
                double dO = x32.o((float) dSqrt) * 2.0f;
                float fCos = (float) ((Math.cos(dAcos / 3.0d) * dO) - d11);
                float f8 = fCos < 0.0f ? 0.0f : fCos;
                if (f8 > 1.0f) {
                    f8 = 1.0f;
                }
                if (Math.abs(f8 - fCos) > 1.05E-6f) {
                    f8 = Float.NaN;
                }
                if (Float.isNaN(f8)) {
                    float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dO) - d11);
                    f8 = fCos2 < 0.0f ? 0.0f : fCos2;
                    if (f8 > 1.0f) {
                        f8 = 1.0f;
                    }
                    if (Math.abs(f8 - fCos2) > 1.05E-6f) {
                        f8 = Float.NaN;
                    }
                    if (Float.isNaN(f8)) {
                        float fCos3 = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dO) - d11);
                        if (fCos3 >= 0.0f) {
                            f6 = fCos3;
                        }
                        f2 = f6 > 1.0f ? 1.0f : f6;
                        if (Math.abs(f2 - fCos3) <= 1.05E-6f) {
                        }
                    }
                } else {
                    f7 = f8;
                }
            } else if (d10 == 0.0d) {
                float f9 = -x32.o((float) d8);
                float f10 = (float) d11;
                float f11 = (f9 * 2.0f) - f10;
                float f12 = f11 < 0.0f ? 0.0f : f11;
                if (f12 > 1.0f) {
                    f12 = 1.0f;
                }
                if (Math.abs(f12 - f11) > 1.05E-6f) {
                    f12 = Float.NaN;
                }
                if (Float.isNaN(f12)) {
                    float f13 = (-f9) - f10;
                    if (f13 >= 0.0f) {
                        f6 = f13;
                    }
                    f2 = f6 > 1.0f ? 1.0f : f6;
                    if (Math.abs(f2 - f13) <= 1.05E-6f) {
                    }
                } else {
                    f7 = f12;
                }
            } else {
                double dSqrt2 = Math.sqrt(d10);
                float fO = (float) ((x32.o((float) ((-d8) + dSqrt2)) - x32.o((float) (d8 + dSqrt2))) - d11);
                if (fO >= 0.0f) {
                    f6 = fO;
                }
                f2 = f6 > 1.0f ? 1.0f : f6;
                if (Math.abs(f2 - fO) <= 1.05E-6f) {
                }
            }
        } else if (Math.abs(d2 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d3 * d3) - ((4.0d * d2) * d));
            double d13 = d2 * 2.0d;
            float f14 = (float) ((dSqrt3 - d3) / d13);
            float f15 = f14 < 0.0f ? 0.0f : f14;
            if (f15 > 1.0f) {
                f15 = 1.0f;
            }
            if (Math.abs(f15 - f14) > 1.05E-6f) {
                f15 = Float.NaN;
            }
            if (Float.isNaN(f15)) {
                float f16 = (float) (((-d3) - dSqrt3) / d13);
                if (f16 >= 0.0f) {
                    f6 = f16;
                }
                f2 = f6 > 1.0f ? 1.0f : f6;
                if (Math.abs(f2 - f16) <= 1.05E-6f) {
                }
            } else {
                f7 = f15;
            }
        } else if (Math.abs(d3 - 0.0d) >= 1.0E-7d) {
            float f17 = (float) ((-d) / d3);
            if (f17 >= 0.0f) {
                f6 = f17;
            }
            f2 = f6 > 1.0f ? 1.0f : f6;
            if (Math.abs(f2 - f17) <= 1.05E-6f) {
                f7 = f2;
            }
        }
        boolean zIsNaN = Float.isNaN(f7);
        float f18 = this.h0;
        float f19 = this.Y;
        if (zIsNaN) {
            StringBuilder sbP = wl1.p("The cubic curve with parameters (", f3, ", ", f19, ", ");
            u06.A(sbP, f4, ", ", f18, ") has no solution at ");
            sbP.append(f);
            throw new IllegalArgumentException(sbP.toString());
        }
        float f20 = ((((((f19 - f18) + 0.33333334f) * f7) + (f18 - (2.0f * f19))) * f7) + f19) * 3.0f * f7;
        float f21 = this.i0;
        if (f20 < f21) {
            f20 = f21;
        }
        float f22 = this.j0;
        return f20 > f22 ? f22 : f20;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iq1)) {
            return false;
        }
        iq1 iq1Var = (iq1) obj;
        return this.X == iq1Var.X && this.Y == iq1Var.Y && this.Z == iq1Var.Z && this.h0 == iq1Var.h0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h0) + yf9.b(this.Z, yf9.b(this.Y, Float.hashCode(this.X) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("CubicBezierEasing(a=", this.X, ", b=", this.Y, ", c=");
        sbP.append(this.Z);
        sbP.append(", d=");
        sbP.append(this.h0);
        sbP.append(")");
        return sbP.toString();
    }
}
