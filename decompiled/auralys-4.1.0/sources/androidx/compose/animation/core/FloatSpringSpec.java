package androidx.compose.animation.core;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class FloatSpringSpec implements FloatAnimationSpec {
    public final SpringSimulation spring;
    public final float visibilityThreshold;

    public FloatSpringSpec(float f, float f2, float f3) {
        this.visibilityThreshold = f3;
        SpringSimulation springSimulation = new SpringSimulation();
        springSimulation.finalPosition = 1.0f;
        springSimulation.naturalFreq = Math.sqrt(50.0d);
        springSimulation.dampingRatio = 1.0f;
        if (f < CropImageView.DEFAULT_ASPECT_RATIO) {
            PreconditionsKt.throwIllegalArgumentException("Damping ratio must be non-negative");
        }
        springSimulation.dampingRatio = f;
        double d = springSimulation.naturalFreq;
        if (((float) (d * d)) <= CropImageView.DEFAULT_ASPECT_RATIO) {
            PreconditionsKt.throwIllegalArgumentException("Spring stiffness constant must be positive.");
        }
        springSimulation.naturalFreq = Math.sqrt(f2);
        this.spring = springSimulation;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0220 A[ADDED_TO_REGION] */
    @Override // androidx.compose.animation.core.FloatAnimationSpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long getDurationNanos(float f, float f2, float f3) {
        double d;
        double dLog;
        int i;
        long j;
        double d2;
        double d3;
        SpringSimulation springSimulation = this.spring;
        double d4 = springSimulation.naturalFreq;
        float f4 = (float) (d4 * d4);
        float f5 = springSimulation.dampingRatio;
        float f6 = this.visibilityThreshold;
        float f7 = (f - f2) / f6;
        float f8 = f3 / f6;
        if (f5 == CropImageView.DEFAULT_ASPECT_RATIO) {
            j = 9223372036854L;
        } else {
            double d5 = f4;
            double d6 = f5;
            double d7 = f8;
            double d8 = f7;
            double dSqrt = Math.sqrt(d5) * d6 * 2.0d;
            double d9 = (dSqrt * dSqrt) - (d5 * 4.0d);
            double dSqrt2 = d9 < 0.0d ? 0.0d : Math.sqrt(d9);
            double d10 = -dSqrt;
            double d11 = (d10 + dSqrt2) * 0.5d;
            double dSqrt3 = (d9 < 0.0d ? Math.sqrt(Math.abs(d9)) : 0.0d) * 0.5d;
            double d12 = (d10 - dSqrt2) * 0.5d;
            if (d8 == 0.0d && d7 == 0.0d) {
                j = 0;
            } else {
                if (d8 < 0.0d) {
                    d7 = -d7;
                }
                double d13 = d7;
                double dAbs = Math.abs(d8);
                double dAbs2 = Double.MAX_VALUE;
                if (d6 > 1.0d) {
                    double d14 = d11 - d12;
                    double d15 = ((d11 * dAbs) - d13) / d14;
                    double d16 = dAbs - d15;
                    dLog = Math.log(Math.abs(1.0d / d16)) / d11;
                    double dLog2 = Math.log(Math.abs(1.0d / d15)) / d12;
                    if ((Double.doubleToRawLongBits(dLog) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        dLog = dLog2;
                    } else if ((Double.doubleToRawLongBits(dLog2) & Long.MAX_VALUE) < 9218868437227405312L) {
                        dLog = Math.max(dLog, dLog2);
                    }
                    double d17 = d16 * d11;
                    double dLog3 = Math.log(d17 / ((-d15) * d12)) / (d12 - d11);
                    if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                        d2 = -1.0d;
                        d3 = d15 * d12;
                        if (Math.abs((Math.exp(d12 * dLog) * d3) + (Math.exp(d11 * dLog) * d17)) >= 1.0E-4d) {
                            int i2 = 0;
                            while (dAbs2 > 0.001d && i2 < 100) {
                                i2++;
                                double d18 = d11 * dLog;
                                double d19 = d12 * dLog;
                                double dExp = dLog - ((((Math.exp(d19) * d15) + (Math.exp(d18) * d16)) + d2) / ((Math.exp(d19) * d3) + (Math.exp(d18) * d17)));
                                dAbs2 = Math.abs(dLog - dExp);
                                dLog = dExp;
                            }
                        }
                    } else {
                        if (dLog3 > 0.0d) {
                            if ((-((Math.exp(dLog3 * d12) * d15) + (Math.exp(d11 * dLog3) * d16))) < 1.0d) {
                                if (d15 > 0.0d && d16 < 0.0d) {
                                    dLog = 0.0d;
                                }
                                d2 = -1.0d;
                                d3 = d15 * d12;
                                if (Math.abs((Math.exp(d12 * dLog) * d3) + (Math.exp(d11 * dLog) * d17)) >= 1.0E-4d) {
                                }
                            }
                        }
                        dLog = Math.log((-((d15 * d12) * d12)) / (d17 * d11)) / d14;
                        d2 = 1.0d;
                        d3 = d15 * d12;
                        if (Math.abs((Math.exp(d12 * dLog) * d3) + (Math.exp(d11 * dLog) * d17)) >= 1.0E-4d) {
                        }
                    }
                } else if (d6 < 1.0d) {
                    double dM = IntIntPair$$ExternalSyntheticOutline0.m(d11, dAbs, d13, dSqrt3);
                    dLog = Math.log(1.0d / Math.sqrt((dM * dM) + (dAbs * dAbs))) / d11;
                } else {
                    double d20 = d11 * dAbs;
                    double d21 = d13 - d20;
                    double dLog4 = Math.log(Math.abs(1.0d / dAbs)) / d11;
                    double dLog5 = Math.log(Math.abs(1.0d / d21));
                    double dLog6 = dLog5;
                    for (int i3 = 0; i3 < 6; i3++) {
                        dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d11));
                    }
                    double d22 = dLog6 / d11;
                    if ((Double.doubleToRawLongBits(dLog4) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        dLog4 = d22;
                    } else if ((Double.doubleToRawLongBits(d22) & Long.MAX_VALUE) < 9218868437227405312L) {
                        dLog4 = Math.max(dLog4, d22);
                    }
                    double d23 = (-(d20 + d21)) / (d11 * d21);
                    double d24 = d11 * d23;
                    double dExp2 = (Math.exp(d24) * d21 * d23) + (Math.exp(d24) * dAbs);
                    if (Double.isNaN(d23) || d23 <= 0.0d) {
                        d = -1.0d;
                        dLog = dLog4;
                        i = 0;
                        while (dAbs2 > 0.001d && i < 100) {
                            i++;
                            double d25 = d11 * dLog;
                            double dExp3 = dLog - (((Math.exp(d25) * ((d21 * dLog) + dAbs)) + d) / (Math.exp(d25) * (((d25 + 1.0d) * d21) + d20)));
                            dAbs2 = Math.abs(dLog - dExp3);
                            dLog = dExp3;
                        }
                        break;
                    }
                    if (d23 <= 0.0d || (-dExp2) >= 1.0d) {
                        dLog4 = (-(2.0d / d11)) - (dAbs / d21);
                        d = 1.0d;
                        dLog = dLog4;
                        i = 0;
                        while (dAbs2 > 0.001d) {
                            i++;
                            double d252 = d11 * dLog;
                            double dExp32 = dLog - (((Math.exp(d252) * ((d21 * dLog) + dAbs)) + d) / (Math.exp(d252) * (((d252 + 1.0d) * d21) + d20)));
                            dAbs2 = Math.abs(dLog - dExp32);
                            dLog = dExp32;
                        }
                    } else {
                        dLog4 = (d21 >= 0.0d || dAbs <= 0.0d) ? dLog4 : 0.0d;
                        d = -1.0d;
                        dLog = dLog4;
                        i = 0;
                        while (dAbs2 > 0.001d) {
                        }
                    }
                }
                j = (long) (dLog * 1000.0d);
            }
        }
        return j * 1000000;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float getEndVelocity(float f, float f2, float f3) {
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float getValueFromNanos(float f, float f2, float f3, long j) {
        SpringSimulation springSimulation = this.spring;
        springSimulation.finalPosition = f2;
        return Float.intBitsToFloat((int) (springSimulation.m20updateValuesIJZedt4$animation_core(f, f3, j / 1000000) >> 32));
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float getVelocityFromNanos(float f, float f2, float f3, long j) {
        SpringSimulation springSimulation = this.spring;
        springSimulation.finalPosition = f2;
        return Float.intBitsToFloat((int) (springSimulation.m20updateValuesIJZedt4$animation_core(f, f3, j / 1000000) & 4294967295L));
    }

    public /* synthetic */ FloatSpringSpec(float f, float f2) {
        this(f, f2, 0.01f);
    }
}
