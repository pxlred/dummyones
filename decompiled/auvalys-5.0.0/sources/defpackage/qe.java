package defpackage;

import ai.onnxruntime.OrtSession;
import android.graphics.Bitmap;
import android.graphics.Color;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qe extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Bitmap j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qe(Bitmap bitmap, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = bitmap;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 2:
                ((qe) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((qe) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Bitmap bitmap = this.j0;
        switch (b) {
            case 0:
                return new qe(bitmap, ek1Var, (byte) 0);
            case 1:
                return new qe(bitmap, ek1Var, (byte) 1);
            case 2:
                return new qe(bitmap, ek1Var, (byte) 2);
            case 3:
                return new qe(bitmap, ek1Var, (byte) 3);
            case 4:
                return new qe(bitmap, ek1Var, (byte) 4);
            case 5:
                return new qe(bitmap, ek1Var, (byte) 5);
            case 6:
                return new qe(bitmap, ek1Var, (byte) 6);
            default:
                return new qe(bitmap, ek1Var, (byte) 7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0246  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ee eeVar;
        long j;
        int i;
        int i2;
        int i3;
        float f;
        long j2;
        long j3;
        int[] iArr;
        float fAbs;
        float f2;
        d87 d87Var;
        m87 m87Var;
        float[] fArr;
        float f3;
        float f4;
        float f5;
        int i4 = 4;
        float f6 = 0.5f;
        int i5 = 3;
        int i6 = 255;
        int i7 = 0;
        switch (this.i0) {
            case 0:
                x32.R(obj);
                Bitmap bitmap = this.j0;
                ee eeVar2 = ee.d;
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width <= 0 || height <= 0) {
                    eeVar = eeVar2;
                } else {
                    int i8 = width * height;
                    int[] iArr2 = new int[i8];
                    bitmap.getPixels(iArr2, 0, width, 0, 0, width, height);
                    float[] fArr2 = new float[3];
                    char c = 2;
                    int iZ = m52.z(0, i8 - 1, 2);
                    float f7 = -1.0f;
                    if (iZ >= 0) {
                        j = 0;
                        int i9 = 0;
                        int i10 = 0;
                        int i11 = 0;
                        int i12 = 0;
                        f = -1.0f;
                        j2 = 0;
                        j3 = 0;
                        while (true) {
                            int i13 = iArr2[i9];
                            char c2 = c;
                            float f8 = f6;
                            if ((i13 >>> 24) >= 128) {
                                int i14 = (i13 >> 16) & 255;
                                eeVar = eeVar2;
                                int i15 = (i13 >> 8) & 255;
                                int i16 = i13 & 255;
                                float f9 = f7;
                                iArr = iArr2;
                                j2 += i14;
                                j3 += i15;
                                j += i16;
                                i10++;
                                Color.RGBToHSV(i14, i15, i16, fArr2);
                                float f10 = fArr2[1];
                                float f11 = fArr2[c2];
                                if (f10 <= 0.3f || 0.45f > f11 || f11 > 0.95f) {
                                    f7 = f9;
                                    if (f10 > 0.25f && 0.15f <= f11 && f11 <= f8) {
                                        fAbs = (1.0f - Math.abs(f11 - 0.32f)) * f10;
                                        if (fAbs > f) {
                                            i12 = i13;
                                            f = fAbs;
                                        }
                                    }
                                } else {
                                    float fAbs2 = (1.0f - Math.abs(f11 - 0.75f)) * f10;
                                    if (fAbs2 > f9) {
                                        i11 = i13;
                                        f7 = fAbs2;
                                    }
                                    if (f10 > 0.25f) {
                                        fAbs = (1.0f - Math.abs(f11 - 0.32f)) * f10;
                                        if (fAbs > f) {
                                        }
                                    }
                                }
                            } else {
                                eeVar = eeVar2;
                                iArr = iArr2;
                            }
                            if (i9 != iZ) {
                                i9 += 2;
                                c = c2;
                                eeVar2 = eeVar;
                                f6 = f8;
                                iArr2 = iArr;
                            } else {
                                i = i10;
                                i2 = i11;
                                i3 = i12;
                            }
                        }
                    } else {
                        eeVar = eeVar2;
                        j = 0;
                        i = 0;
                        i2 = 0;
                        i3 = 0;
                        f = -1.0f;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (i != 0) {
                        long j4 = i;
                        return new ee(f7 >= 0.0f ? r55.L(0.3f, i2) : -61323963959083008L, f >= 0.0f ? r55.L(0.35f, i3) : -64129896158330880L, r55.L(0.62f, (((int) (j2 / j4)) << 16) | (-16777216) | (((int) (j3 / j4)) << 8) | ((int) (j / j4))));
                    }
                }
                return eeVar;
            case 1:
                x32.R(obj);
                Bitmap bitmap2 = this.j0;
                int width2 = bitmap2.getWidth();
                int height2 = bitmap2.getHeight();
                if (width2 <= 0 || height2 <= 0) {
                    return null;
                }
                int i17 = width2 * height2;
                int[] iArr3 = new int[i17];
                bitmap2.copy(Bitmap.Config.ARGB_8888, false).getPixels(iArr3, 0, width2, 0, 0, width2, height2);
                int[] iArr4 = new int[i17];
                for (int i18 = 0; i18 < 3; i18++) {
                    ym1 ym1Var = ym1.a;
                    int[] iArr5 = iArr3;
                    int[] iArr6 = iArr4;
                    ym1.b(iArr5, iArr6, width2, height2, 7, true);
                    iArr3 = iArr5;
                    iArr4 = iArr6;
                    ym1.b(iArr4, iArr3, width2, height2, 7, false);
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr3, width2, height2, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                return new ti(bitmapCreateBitmap);
            case 2:
                x32.R(obj);
                Bitmap bitmap3 = this.j0;
                bitmap3.getClass();
                int width3 = bitmap3.getWidth();
                int height3 = bitmap3.getHeight();
                int i19 = width3 * height3;
                int[] iArr7 = new int[i19];
                bitmap3.getPixels(iArr7, 0, width3, 0, 0, width3, height3);
                int[] iArr8 = new int[i19];
                int i20 = 0;
                while (i20 < i5) {
                    int i21 = i7;
                    while (i21 < height3) {
                        int i22 = i21 * width3;
                        int i23 = i7;
                        int i24 = i23;
                        int i25 = i24;
                        int i26 = -4;
                        while (true) {
                            int i27 = iArr7[v62.B(i26, i7, width3 - 1) + i22];
                            i23 += (i27 >> 16) & 255;
                            i24 += (i27 >> 8) & 255;
                            i25 += i27 & 255;
                            if (i26 != i4) {
                                i26++;
                                i7 = 0;
                            } else {
                                int i28 = 0;
                                while (i28 < width3) {
                                    iArr8[i22 + i28] = ((i23 / 9) << 16) | (-16777216) | ((i24 / 9) << 8) | (i25 / 9);
                                    int i29 = width3 - 1;
                                    int i30 = iArr7[v62.B(i28 - 4, 0, i29) + i22];
                                    int i31 = iArr7[v62.B(i28 + 5, 0, i29) + i22];
                                    i23 += ((i31 >> 16) & 255) - ((i30 >> 16) & 255);
                                    i24 += ((i31 >> 8) & 255) - ((i30 >> 8) & 255);
                                    i25 = ((i31 & 255) - (i30 & 255)) + i25;
                                    i28++;
                                    bitmap3 = bitmap3;
                                }
                                i21++;
                                i4 = 4;
                                i7 = 0;
                            }
                        }
                    }
                    Bitmap bitmap4 = bitmap3;
                    for (int i32 = 0; i32 < width3; i32++) {
                        int i33 = 0;
                        int i34 = 0;
                        int i35 = 0;
                        int i36 = -4;
                        while (true) {
                            int i37 = iArr8[(v62.B(i36, 0, height3 - 1) * width3) + i32];
                            i33 += (i37 >> 16) & 255;
                            i34 += (i37 >> 8) & 255;
                            i35 += i37 & 255;
                            if (i36 != 4) {
                                i36++;
                            } else {
                                for (int i38 = 0; i38 < height3; i38++) {
                                    iArr7[(i38 * width3) + i32] = ((i33 / 9) << 16) | (-16777216) | ((i34 / 9) << 8) | (i35 / 9);
                                    int i39 = height3 - 1;
                                    int i40 = iArr8[(v62.B(i38 - 4, 0, i39) * width3) + i32];
                                    int i41 = iArr8[(v62.B(i38 + 5, 0, i39) * width3) + i32];
                                    i33 += ((i41 >> 16) & 255) - ((i40 >> 16) & 255);
                                    i34 += ((i41 >> 8) & 255) - ((i40 >> 8) & 255);
                                    i35 += (i41 & 255) - (i40 & 255);
                                }
                            }
                        }
                    }
                    i20++;
                    i4 = 4;
                    i5 = 3;
                    i7 = 0;
                    bitmap3 = bitmap4;
                }
                Bitmap bitmap5 = bitmap3;
                for (int i42 = 0; i42 < i19; i42++) {
                    int i43 = iArr7[i42];
                    float f12 = (i43 >> 16) & 255;
                    float f13 = (i43 >> 8) & 255;
                    float f14 = i43 & 255;
                    float f15 = (0.072f * f14) + (0.715f * f13) + (0.213f * f12);
                    iArr7[i42] = v62.B(k75.m0(((f14 - f15) * 1.5f) + f15), 0, 255) | (v62.B(k75.m0(((f12 - f15) * 1.5f) + f15), 0, 255) << 16) | (-16777216) | (v62.B(k75.m0(((f13 - f15) * 1.5f) + f15), 0, 255) << 8);
                }
                bitmap5.setPixels(iArr7, 0, width3, 0, 0, width3, height3);
                return dj9.a;
            case 3:
                x32.R(obj);
                return y32.u(this.j0);
            case 4:
                x32.R(obj);
                OrtSession ortSession = jc6.a;
                return jc6.a(this.j0);
            case 5:
                float f16 = 0.0f;
                float f17 = 60.0f;
                x32.R(obj);
                Bitmap bitmap6 = this.j0;
                bitmap6.getClass();
                float fMax = 256.0f / Math.max(bitmap6.getWidth(), bitmap6.getHeight());
                int iB = u06.b(bitmap6.getWidth(), fMax, 4);
                int iB2 = u06.b(bitmap6.getHeight(), fMax, 4);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap6, iB, iB2, true);
                bitmapCreateScaledBitmap.getClass();
                int i44 = iB * iB2;
                int[] iArr9 = new int[i44];
                bitmapCreateScaledBitmap.getPixels(iArr9, 0, iB, 0, 0, iB, iB2);
                Bitmap bitmapCopy = bitmapCreateScaledBitmap.copy(Bitmap.Config.ARGB_8888, true);
                if (bitmapCreateScaledBitmap != bitmap6) {
                    bitmapCreateScaledBitmap.recycle();
                }
                x33 x33Var = x33.a;
                bitmapCopy.getClass();
                x33.a(5, bitmapCopy);
                int[] iArr10 = new int[i44];
                bitmapCopy.getPixels(iArr10, 0, iB, 0, 0, iB, iB2);
                bitmapCopy.recycle();
                HashMap map = new HashMap();
                int i45 = 0;
                while (i45 < iB2) {
                    int i46 = 0;
                    while (i46 < iB) {
                        int i47 = (i45 * iB) + i46;
                        int i48 = iArr9[i47];
                        int i49 = (i48 >> 16) & 255;
                        int i50 = (i48 >> 8) & 255;
                        int i51 = i48 & 255;
                        if (i49 < 236 || i50 < 236 || i51 < 236) {
                            f2 = f17;
                        } else {
                            int i52 = iArr10[i47];
                            float f18 = (((i49 + i50) + i51) / 3.0f) - (((((i52 >> 16) & 255) + ((i52 >> 8) & 255)) + (i52 & 255)) / 3.0f);
                            if (f18 >= f17) {
                                f2 = f17;
                                float fA = v62.A(wl1.B(f18, f2, 90.0f, 0.4f), f16, 1.0f);
                                int i53 = (i46 / 8) + ((i45 / 8) * 1000);
                                la3 la3Var = (la3) map.get(Integer.valueOf(i53));
                                if (la3Var == null || la3Var.c < fA) {
                                    map.put(Integer.valueOf(i53), new la3((i46 + 0.5f) / fMax, (i45 + 0.5f) / fMax, fA));
                                }
                            }
                        }
                        i46++;
                        f17 = f2;
                        f16 = 0.0f;
                    }
                    i45++;
                    f16 = 0.0f;
                }
                Collection collectionValues = map.values();
                collectionValues.getClass();
                return i81.m1(i81.k1(collectionValues, new sg5((byte) 6)), 64);
            case 6:
                m87 m87Var2 = m87.h0;
                dg2 dg2Var = m87.n0;
                x32.R(obj);
                Bitmap bitmap7 = this.j0;
                int height4 = bitmap7.getHeight() * bitmap7.getWidth();
                int[] iArr11 = new int[height4];
                bitmap7.getPixels(iArr11, 0, bitmap7.getWidth(), 0, 0, bitmap7.getWidth(), bitmap7.getHeight());
                d87 d87Var2 = mj7.k;
                if (height4 == 0) {
                    d87Var = d87Var2;
                } else {
                    int iA = dg2Var.a();
                    float[] fArr3 = new float[iA];
                    float[] fArr4 = new float[iA];
                    float[] fArr5 = new float[iA];
                    int[] iArr12 = new int[iA];
                    float f19 = 0.0f;
                    while (i7 < height4) {
                        int i54 = iArr11[i7];
                        int i55 = (i54 >> 16) & i6;
                        int i56 = (i54 >> 8) & i6;
                        int i57 = i54 & i6;
                        int iMax = Math.max(i55, Math.max(i56, i57));
                        float fMin = iMax - Math.min(i55, Math.min(i56, i57));
                        d87 d87Var3 = d87Var2;
                        float f20 = fMin / 255.0f;
                        if (f20 >= 0.16f) {
                            if (fMin <= 0.0f) {
                                f5 = 0.0f;
                            } else {
                                if (iMax == i55) {
                                    f3 = (i56 - i57) / fMin;
                                    if (f3 < 0.0f) {
                                        f4 = 6.0f;
                                    }
                                    f5 = f3 * 60.0f;
                                } else if (iMax == i56) {
                                    f3 = (i57 - i55) / fMin;
                                    f4 = 2.0f;
                                } else {
                                    f3 = (i55 - i56) / fMin;
                                    f4 = 4.0f;
                                }
                                f3 += f4;
                                f5 = f3 * 60.0f;
                            }
                            float f21 = ((f5 % 360.0f) + 360.0f) % 360.0f;
                            if (f21 >= 18.0f) {
                                m87 m87Var3 = f21 < 68.0f ? m87.i0 : f21 < 165.0f ? m87.j0 : f21 < 198.0f ? m87.k0 : f21 < 290.0f ? m87.l0 : m87Var2;
                                int iOrdinal = m87Var3.ordinal();
                                fArr3[iOrdinal] = fArr3[iOrdinal] + f20;
                                double radians = Math.toRadians(f5);
                                fArr = fArr3;
                                double d = f20;
                                m87Var = m87Var2;
                                fArr4[iOrdinal] = fArr4[iOrdinal] + ((float) (Math.cos(radians) * d));
                                fArr5[iOrdinal] = fArr5[iOrdinal] + ((float) (Math.sin(radians) * d));
                                iArr12[iOrdinal] = iArr12[iOrdinal] + 1;
                                f19 += f20;
                            }
                        } else {
                            m87Var = m87Var2;
                            fArr = fArr3;
                        }
                        i7++;
                        d87Var2 = d87Var3;
                        fArr3 = fArr;
                        m87Var2 = m87Var;
                        i6 = 255;
                    }
                    d87Var = d87Var2;
                    float[] fArr6 = fArr3;
                    if (f19 >= height4 * 0.06f) {
                        int i58 = 1;
                        for (int i59 = 1; i59 < iA; i59++) {
                            if (fArr6[i59] > fArr6[i58]) {
                                i58 = i59;
                            }
                        }
                        m87 m87Var4 = (m87) dg2Var.get(i58);
                        float degrees = (((float) Math.toDegrees(Math.atan2(fArr5[i58], fArr4[i58]))) + 360.0f) % 360.0f;
                        float fMax2 = fArr6[i58] / Math.max(1, iArr12[i58]);
                        float fA2 = m87Var4.X;
                        float f22 = m87Var4.Y;
                        if (fA2 != f22) {
                            float f23 = ((degrees % 360.0f) + 360.0f) % 360.0f;
                            if (f22 > 360.0f && f23 < fA2 - 180.0f) {
                                f23 += 360.0f;
                            }
                            fA2 = v62.A(f23, fA2, f22) % 360.0f;
                        }
                        return new d87(m87Var4, fA2, v62.A((fMax2 * 0.3f) + 0.38f, 0.38f, 0.55f));
                    }
                }
                return d87Var;
            default:
                x32.R(obj);
                return y32.u(this.j0);
        }
    }
}
