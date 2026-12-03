package androidx.compose.animation.core;

import androidx.collection.FloatFloatPair;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.ColorKt;
import coil3.util.LifecyclesKt;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class CubicBezierEasing implements Easing {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float max;
    public final float min;

    public CubicBezierEasing(float f, float f2, float f3, float f4) {
        int iWriteValidRootInUnitRange;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) ? false : true)) {
            StringBuilder sbM = IntIntPair$$ExternalSyntheticOutline0.m("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ", f, ", ", f2, ", ");
            sbM.append(f3);
            sbM.append(", ");
            sbM.append(f4);
            sbM.append(".");
            PreconditionsKt.throwIllegalArgumentException(sbM.toString());
        }
        float[] fArr = new float[5];
        float f5 = (f2 - CropImageView.DEFAULT_ASPECT_RATIO) * 3.0f;
        float f6 = (f4 - f2) * 3.0f;
        float f7 = (1.0f - f4) * 3.0f;
        double d = f5;
        double d2 = f6;
        double d3 = f7;
        double d4 = d2 * 2.0d;
        double d5 = (d - d4) + d3;
        if (d5 == 0.0d) {
            iWriteValidRootInUnitRange = d2 == d3 ? 0 : ColorKt.writeValidRootInUnitRange((float) ((d4 - d3) / (d4 - (d3 * 2.0d))), fArr, 0);
        } else {
            double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
            double d7 = (-d) + d2;
            int iWriteValidRootInUnitRange2 = ColorKt.writeValidRootInUnitRange((float) ((-(d6 + d7)) / d5), fArr, 0);
            int iWriteValidRootInUnitRange3 = ColorKt.writeValidRootInUnitRange((float) ((d6 - d7) / d5), fArr, iWriteValidRootInUnitRange2) + iWriteValidRootInUnitRange2;
            if (iWriteValidRootInUnitRange3 > 1) {
                float f8 = fArr[0];
                float f9 = fArr[1];
                if (f8 > f9) {
                    fArr[0] = f9;
                    fArr[1] = f8;
                } else if (f8 == f9) {
                    iWriteValidRootInUnitRange = iWriteValidRootInUnitRange3 - 1;
                }
                iWriteValidRootInUnitRange = iWriteValidRootInUnitRange3;
            } else {
                iWriteValidRootInUnitRange = iWriteValidRootInUnitRange3;
            }
        }
        float f10 = (f6 - f5) * 2.0f;
        int iWriteValidRootInUnitRange4 = ColorKt.writeValidRootInUnitRange((-f10) / (((f7 - f6) * 2.0f) - f10), fArr, iWriteValidRootInUnitRange) + iWriteValidRootInUnitRange;
        float fMin = Math.min(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        float fMax = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        for (int i = 0; i < iWriteValidRootInUnitRange4; i++) {
            float f11 = fArr[i];
            float f12 = (((((((((f2 - f4) * 3.0f) + 1.0f) - CropImageView.DEFAULT_ASPECT_RATIO) * f11) + (((f4 - (f2 * 2.0f)) + CropImageView.DEFAULT_ASPECT_RATIO) * 3.0f)) * f11) + f5) * f11) + CropImageView.DEFAULT_ASPECT_RATIO;
            fMin = Math.min(fMin, f12);
            fMax = Math.max(fMax, f12);
        }
        long jM0constructorimpl = FloatFloatPair.m0constructorimpl(fMin, fMax);
        this.min = Float.intBitsToFloat((int) (jM0constructorimpl >> 32));
        this.max = Float.intBitsToFloat((int) (jM0constructorimpl & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CubicBezierEasing)) {
            return false;
        }
        CubicBezierEasing cubicBezierEasing = (CubicBezierEasing) obj;
        return this.a == cubicBezierEasing.a && this.b == cubicBezierEasing.b && this.c == cubicBezierEasing.c && this.d == cubicBezierEasing.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + IntIntPair$$ExternalSyntheticOutline0.m(this.c, IntIntPair$$ExternalSyntheticOutline0.m(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = IntIntPair$$ExternalSyntheticOutline0.m("CubicBezierEasing(a=", this.a, ", b=", this.b, ", c=");
        sbM.append(this.c);
        sbM.append(", d=");
        sbM.append(this.d);
        sbM.append(")");
        return sbM.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0092 A[PHI: r3
      0x0092: PHI (r3v27 float) = (r3v5 float), (r3v16 float), (r3v21 float), (r3v31 float), (r3v36 float) binds: [B:128:0x0236, B:117:0x0206, B:92:0x01bb, B:47:0x00e5, B:22:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0162 A[PHI: r12
      0x0162: PHI (r12v39 float) = (r12v23 float), (r12v34 float) binds: [B:68:0x0160, B:81:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.animation.core.Easing
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float transform(float f) {
        float f2;
        if (f <= CropImageView.DEFAULT_ASPECT_RATIO || f >= 1.0f) {
            return f;
        }
        float fMax = Math.max(f, 1.1920929E-7f);
        float f3 = CropImageView.DEFAULT_ASPECT_RATIO - fMax;
        float f4 = this.a;
        float f5 = this.c;
        float f6 = f5 - fMax;
        double d = f3;
        float f7 = 0.0f;
        double d2 = ((d - ((f4 - fMax) * 2.0d)) + f6) * 3.0d;
        double d3 = (r7 - f3) * 3.0d;
        double d4 = ((r7 - f6) * 3.0d) + (-f3) + (1.0f - fMax);
        float f8 = Float.NaN;
        if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            double d5 = d2 / d4;
            double d6 = d3 / d4;
            double d7 = d / d4;
            double dM = IntIntPair$$ExternalSyntheticOutline0.m(d5, d5, d6 * 3.0d, 9.0d);
            double d8 = ((d7 * 27.0d) + ((((2.0d * d5) * d5) * d5) - ((d5 * 9.0d) * d6))) / 54.0d;
            double d9 = dM * dM * dM;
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
                double dFastCbrt = LifecyclesKt.fastCbrt((float) dSqrt) * 2.0f;
                float fCos = (float) ((Math.cos(dAcos / 3.0d) * dFastCbrt) - d11);
                float f9 = fCos < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : fCos;
                if (f9 > 1.0f) {
                    f9 = 1.0f;
                }
                if (Math.abs(f9 - fCos) > 1.05E-6f) {
                    f9 = Float.NaN;
                }
                if (Float.isNaN(f9)) {
                    float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dFastCbrt) - d11);
                    f9 = fCos2 < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : fCos2;
                    if (f9 > 1.0f) {
                        f9 = 1.0f;
                    }
                    if (Math.abs(f9 - fCos2) > 1.05E-6f) {
                        f9 = Float.NaN;
                    }
                    if (Float.isNaN(f9)) {
                        float fCos3 = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dFastCbrt) - d11);
                        if (fCos3 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                            f7 = fCos3;
                        }
                        f2 = f7 > 1.0f ? 1.0f : f7;
                        if (Math.abs(f2 - fCos3) <= 1.05E-6f) {
                        }
                    }
                } else {
                    f8 = f9;
                }
            } else if (d10 == 0.0d) {
                float f10 = -LifecyclesKt.fastCbrt((float) d8);
                float f11 = (float) d11;
                float f12 = (f10 * 2.0f) - f11;
                float f13 = f12 < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : f12;
                if (f13 > 1.0f) {
                    f13 = 1.0f;
                }
                if (Math.abs(f13 - f12) > 1.05E-6f) {
                    f13 = Float.NaN;
                }
                if (Float.isNaN(f13)) {
                    float f14 = (-f10) - f11;
                    if (f14 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                        f7 = f14;
                    }
                    f2 = f7 > 1.0f ? 1.0f : f7;
                    if (Math.abs(f2 - f14) <= 1.05E-6f) {
                    }
                } else {
                    f8 = f13;
                }
            } else {
                double dSqrt2 = Math.sqrt(d10);
                float fFastCbrt = (float) ((LifecyclesKt.fastCbrt((float) ((-d8) + dSqrt2)) - LifecyclesKt.fastCbrt((float) (d8 + dSqrt2))) - d11);
                if (fFastCbrt >= CropImageView.DEFAULT_ASPECT_RATIO) {
                    f7 = fFastCbrt;
                }
                f2 = f7 > 1.0f ? 1.0f : f7;
                if (Math.abs(f2 - fFastCbrt) <= 1.05E-6f) {
                }
            }
        } else if (Math.abs(d2 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d3 * d3) - ((4.0d * d2) * d));
            double d13 = d2 * 2.0d;
            float f15 = (float) ((dSqrt3 - d3) / d13);
            float f16 = f15 < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : f15;
            if (f16 > 1.0f) {
                f16 = 1.0f;
            }
            if (Math.abs(f16 - f15) > 1.05E-6f) {
                f16 = Float.NaN;
            }
            if (Float.isNaN(f16)) {
                float f17 = (float) (((-d3) - dSqrt3) / d13);
                if (f17 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                    f7 = f17;
                }
                f2 = f7 > 1.0f ? 1.0f : f7;
                if (Math.abs(f2 - f17) <= 1.05E-6f) {
                }
            } else {
                f8 = f16;
            }
        } else if (Math.abs(d3 - 0.0d) >= 1.0E-7d) {
            float f18 = (float) ((-d) / d3);
            if (f18 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                f7 = f18;
            }
            f2 = f7 > 1.0f ? 1.0f : f7;
            if (Math.abs(f2 - f18) <= 1.05E-6f) {
                f8 = f2;
            }
        }
        boolean zIsNaN = Float.isNaN(f8);
        float f19 = this.d;
        float f20 = this.b;
        if (!zIsNaN) {
            float f21 = ((((((f20 - f19) + 0.33333334f) * f8) + (f19 - (2.0f * f20))) * f8) + f20) * 3.0f * f8;
            float f22 = this.min;
            if (f21 < f22) {
                f21 = f22;
            }
            float f23 = this.max;
            return f21 > f23 ? f23 : f21;
        }
        StringBuilder sbM = IntIntPair$$ExternalSyntheticOutline0.m("The cubic curve with parameters (", f4, ", ", f20, ", ");
        sbM.append(f5);
        sbM.append(", ");
        sbM.append(f19);
        sbM.append(") has no solution at ");
        sbM.append(f);
        throw new IllegalArgumentException(sbM.toString());
    }
}
