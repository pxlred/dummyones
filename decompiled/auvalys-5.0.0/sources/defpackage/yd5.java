package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.hardware.camera2.CameraAccessException;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class yd5 {
    public static hl3 F;
    public static hl3 G;
    public static hl3 H;
    public static final ce1 h;
    public static final ce1 i;
    public static final ce1 j;
    public static final ce1 o;
    public static final ce1 p;
    public static final ce1 q;
    public static vh7 t;
    public static final gk a = new gk(6);
    public static final float[][] b = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] c = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] d = {95.047f, 100.0f, 108.883f};
    public static final float[][] e = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final ce1 f = new ce1(-323700928, false, new wa1(8));
    public static final ce1 g = new ce1(-1554294577, false, new wa1(22));
    public static final ce1 k = new ce1(-79322679, false, new ie1(19));
    public static final ce1 l = new ce1(-1761979715, false, new ie1(20));
    public static final ce1 m = new ce1(-1113752258, false, new ie1(21));
    public static final ce1 n = new ce1(-1688454951, false, new ke1(17));
    public static final ce1 r = new ce1(1802949577, false, new me1(26));
    public static final ne1 s = new ne1(18);
    public static final short[] u = {32440, 31130};
    public static final short[] v = {31130, 26214};
    public static final short[] w = {32440, 29491};
    public static final byte[] x = {48, 49, 53, 0};
    public static final byte[] y = {48, 49, 48, 0};
    public static final byte[] z = {48, 48, 57, 0};
    public static final byte[] A = {48, 48, 53, 0};
    public static final byte[] B = {48, 48, 49, 0};
    public static final byte[] C = {48, 48, 49, 0};
    public static final byte[] D = {48, 48, 50, 0};
    public static final qc7 E = new qc7(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    static {
        byte b2 = 23;
        h = new ce1(1909801053, false, new wa1(b2));
        byte b3 = 24;
        i = new ce1(1666859485, false, new wa1(b3));
        byte b4 = 25;
        j = new ce1(-156327778, false, new wa1(b4));
        o = new ce1(-1501255836, false, new me1(b2));
        p = new ce1(-830581939, false, new me1(b3));
        q = new ce1(1144566698, false, new me1(b4));
    }

    public static final long A(pv7 pv7Var, long j2, fu7 fu7Var) {
        x64 x64VarC;
        long jA;
        long j3;
        oo5 oo5Var;
        int iD;
        float fA;
        oo5 oo5Var2;
        int iD2;
        oo5 oo5Var3;
        int iD3;
        float fB;
        oo5 oo5Var4;
        int iD4;
        zo5 zo5VarD = pv7Var.d(fu7Var);
        if (zo5VarD == null) {
            return 9205357640488583168L;
        }
        xu7 xu7Var = zo5VarD.c;
        x64 x64Var = pv7Var.p0;
        if (x64Var == null || (x64VarC = zo5VarD.c()) == null) {
            return 9205357640488583168L;
        }
        int i2 = fu7Var.b;
        c79 c79Var = (c79) xu7Var.a();
        if (i2 > (c79Var == null ? 0 : zo5VarD.b(c79Var))) {
            return 9205357640488583168L;
        }
        dy5 dy5Var = (dy5) pv7Var.u0.getValue();
        dy5Var.getClass();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (x64VarC.g0(x64Var, dy5Var.a) >> 32));
        c79 c79Var2 = (c79) xu7Var.a();
        if (c79Var2 == null) {
            jA = q79.b;
        } else {
            oo5 oo5Var5 = c79Var2.b;
            int iB = zo5VarD.b(c79Var2);
            if (iB < 1) {
                jA = q79.b;
            } else {
                int iD5 = oo5Var5.d(v62.B(i2, 0, iB - 1));
                jA = or8.a(c79Var2.i(iD5), oo5Var5.c(iD5, true));
            }
        }
        if (q79.c(jA)) {
            c79 c79Var3 = (c79) xu7Var.a();
            fA = (c79Var3 != null && (iD4 = (oo5Var4 = c79Var3.b).d(i2)) < oo5Var4.f) ? c79Var3.g(iD4) : -1.0f;
            j3 = 4294967295L;
        } else {
            j3 = 4294967295L;
            int i3 = (int) (jA >> 32);
            c79 c79Var4 = (c79) xu7Var.a();
            float fG = (c79Var4 != null && (iD2 = (oo5Var2 = c79Var4.b).d(i3)) < oo5Var2.f) ? c79Var4.g(iD2) : -1.0f;
            int i4 = ((int) (jA & 4294967295L)) - 1;
            c79 c79Var5 = (c79) xu7Var.a();
            float fH = (c79Var5 != null && (iD = (oo5Var = c79Var5.b).d(i4)) < oo5Var.f) ? c79Var5.h(iD) : -1.0f;
            fA = v62.A(fIntBitsToFloat, Math.min(fG, fH), Math.max(fG, fH));
        }
        if (fA == -1.0f) {
            return 9205357640488583168L;
        }
        if (!us3.a(j2, 0L) && Math.abs(fIntBitsToFloat - fA) > ((int) (j2 >> 32)) / 2) {
            return 9205357640488583168L;
        }
        c79 c79Var6 = (c79) xu7Var.a();
        if (c79Var6 != null && (iD3 = (oo5Var3 = c79Var6.b).d(i2)) < oo5Var3.f) {
            float f2 = oo5Var3.f(iD3);
            fB = ((oo5Var3.b(iD3) - f2) / 2.0f) + f2;
        } else {
            fB = -1.0f;
        }
        if (fB == -1.0f) {
            return 9205357640488583168L;
        }
        return x64Var.g0(x64VarC, (Float.floatToRawIntBits(fA) << 32) | (Float.floatToRawIntBits(fB) & j3));
    }

    public static final Paint B(cd9 cd9Var) {
        if (cd9Var == null) {
            fq3.a("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + dd7.a(cd9Var.getClass()).b());
        }
        return (Paint) cd9Var.Z;
    }

    public static final ll5 C(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new bd0(h13Var));
    }

    public static ll5 D(ll5 ll5Var, float f2, float f3, float f4, float f5, float f6, p08 p08Var, boolean z2, int i2) {
        return ll5Var.c(new w63((i2 & 1) != 0 ? 1.0f : f2, (i2 & 2) != 0 ? 1.0f : f3, (i2 & 4) != 0 ? 1.0f : f4, (i2 & 32) != 0 ? 0.0f : f5, (i2 & 256) != 0 ? 0.0f : f6, ut8.a(0.5f, 0.5f), (i2 & 2048) != 0 ? oz.z : p08Var, (i2 & 4096) != 0 ? false : z2, (i2 & 65536) == 0 ? 1 : 0, t64.a));
    }

    public static gb0 E(double d2, double d3, double d4) {
        int i2 = (int) (d2 / d3);
        if (i2 < 1) {
            i2 = 1;
        }
        double[] dArr = new double[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            dArr[i3] = i3 * d3;
        }
        return new gb0(dArr, d4);
    }

    public static int F(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z2 = f5 > 0.008856452f;
        float f6 = z2 ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z2) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = d;
        return ea1.c(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static final ll5 G(ll5 ll5Var, q64 q64Var) {
        ll5Var.getClass();
        q64Var.getClass();
        return ll5Var.c(new r64(q64Var));
    }

    public static float H(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static final String I(ye9 ye9Var, b33 b33Var) {
        int iOrdinal = ye9Var.ordinal();
        if (iOrdinal == 0) {
            return um2.h(b33Var, 751998035, R.string.lyrics_tr_google_name, b33Var, false);
        }
        if (iOrdinal == 6) {
            b33Var.b0(1837267382);
            b33Var.q(false);
            return "XAi";
        }
        if (iOrdinal == 10) {
            return um2.h(b33Var, 752001934, R.string.lyrics_tr_custom, b33Var, false);
        }
        b33Var.b0(752003824);
        b33Var.q(false);
        return ye9Var.Y;
    }

    public static final du9 J(p74 p74Var) {
        du9 du9Var = p74Var.s0;
        if (du9Var != null) {
            return du9Var;
        }
        throw wl1.e("Required value was null.");
    }

    public static Object K(v13 v13Var) {
        return y06.f0(de2.X, v13Var);
    }

    public static final int L(tt7 tt7Var, int i2) {
        int i3;
        int[] iArr = tt7Var.j0;
        int i4 = i2 + 1;
        int length = tt7Var.i0.length - 1;
        int i5 = 0;
        while (true) {
            if (i5 <= length) {
                i3 = (i5 + length) >>> 1;
                int i6 = iArr[i3];
                if (i6 >= i4) {
                    if (i6 <= i4) {
                        break;
                    }
                    length = i3 - 1;
                } else {
                    i5 = i3 + 1;
                }
            } else {
                i3 = (-i5) - 1;
                break;
            }
        }
        return i3 >= 0 ? i3 : ~i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v22 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r2v45, types: [int] */
    public static void M(u48 u48Var, cd9 cd9Var, short[] sArr, int i2, int i3) {
        int i4;
        short[] sArr2;
        int i5;
        int i6;
        int i7;
        short s2;
        int i8;
        char c2;
        ?? r25;
        short s3;
        int i9;
        boolean z2;
        int iI0;
        boolean z3;
        int[] iArr = (int[]) cd9Var.Z;
        int i10 = u48Var.g;
        t46 t46Var = u48Var.E;
        short[] sArr3 = t46Var.c;
        short[] sArr4 = t46Var.b;
        int[] iArr2 = t46Var.j;
        int i11 = 2;
        if (i10 != t46Var.k) {
            t46Var.a = u48Var.j << 7;
            iArr2[0] = 65536;
            iArr2[1] = 65536;
            t46Var.m = 20;
            t46Var.l = (byte) 2;
            t46Var.k = i10;
        }
        if (i3 == 0) {
            short[] sArr5 = sArr4;
            byte b2 = u48Var.A.f;
            u48Var.D = b2;
            if (b2 == 2) {
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    int i14 = u48Var.k * i13;
                    short[] sArr6 = (short[]) cd9Var.j0;
                    byte b3 = u48Var.i;
                    if (i14 >= iArr[b3 - 1] || i13 == b3) {
                        break;
                    }
                    int i15 = 0;
                    for (int i16 = 0; i16 < 5; i16++) {
                        i15 += sArr6[(((u48Var.i - 1) - i13) * 5) + i16];
                    }
                    if (i15 > i12) {
                        sArr2 = sArr5;
                        System.arraycopy(sArr6, ((short) ((u48Var.i - 1) - i13)) * 5, sArr2, 0, 5);
                        t46Var.a = iArr[(u48Var.i - 1) - i13] << 8;
                        i12 = i15;
                    } else {
                        sArr2 = sArr5;
                    }
                    i13++;
                    sArr5 = sArr2;
                }
                short[] sArr7 = sArr5;
                Arrays.fill(sArr7, 0, 5, (short) 0);
                sArr7[2] = (short) i12;
                if (i12 < 11469) {
                    int i17 = 11744256 / (i12 > 1 ? i12 : 1);
                    int i18 = 0;
                    for (int i19 = 5; i18 < i19; i19 = 5) {
                        sArr7[i18] = (short) ((sArr7[i18] * ((short) i17)) >> 10);
                        i18++;
                    }
                } else if (i12 > 15565) {
                    int i20 = 255016960 / (i12 > 1 ? i12 : 1);
                    for (int i21 = 0; i21 < 5; i21++) {
                        sArr7[i21] = (short) ((sArr7[i21] * ((short) i20)) >> 14);
                    }
                }
                i4 = 0;
            } else {
                t46Var.a = (((short) i10) * 18) << 8;
                i4 = 0;
                Arrays.fill(sArr5, 0, 5, (short) 0);
            }
            System.arraycopy(((short[][]) cd9Var.i0)[1], i4, sArr3, i4, u48Var.m);
            t46Var.i = (short) cd9Var.Y;
            System.arraycopy((int[]) cd9Var.h0, u48Var.i - 2, iArr2, i4, 2);
            t46Var.m = u48Var.k;
            t46Var.l = u48Var.i;
            return;
        }
        bz bzVar = new bz(0);
        bz bzVar2 = new bz(0);
        int i22 = u48Var.l;
        int[] iArr3 = u48Var.c;
        int[] iArr4 = u48Var.b;
        short[] sArr8 = new short[i22];
        int[] iArr5 = new int[i22 + u48Var.j];
        int[] iArr6 = {iArr2[0] >> 6, iArr2[1] >> 6};
        if (u48Var.o) {
            Arrays.fill(sArr3, 0, 16, (short) 0);
        }
        int i23 = u48Var.k;
        byte b4 = u48Var.i;
        short[] sArr9 = new short[i23 * 2];
        int i24 = 0;
        int i25 = 0;
        while (i24 < i11) {
            int i26 = i11;
            int i27 = 0;
            while (i27 < i23) {
                sArr9[i25 + i27] = (short) sd0.f0(sd0.k0(iArr4[(((i24 + b4) - 2) * i23) + i27], iArr6[i24]) >> 8);
                i27++;
                sArr8 = sArr8;
                iArr = iArr;
            }
            i25 += i23;
            i24++;
            i11 = i26;
        }
        int[] iArr7 = iArr;
        short[] sArr10 = sArr8;
        int i28 = i11;
        int i29 = i23 - 1;
        int i30 = 0;
        int iB = 0;
        while (true) {
            if (i30 >= i29) {
                i5 = 0;
                break;
            }
            short s4 = sArr9[i30];
            int iH0 = sd0.h0(iB, s4, s4);
            short s5 = sArr9[i30 + 1];
            iB = sd0.h0(iH0, s5, s5);
            if (iB < 0) {
                iB = (int) (sd0.b(iB) >> i28);
                i30 += 2;
                i5 = i28;
                break;
            }
            i30 += 2;
        }
        while (i30 < i29) {
            short s6 = sArr9[i30];
            int i31 = i5;
            short s7 = sArr9[i30 + 1];
            int iH02 = sd0.h0(s6 * s6, s7, s7);
            short[] sArr11 = sArr4;
            int[] iArr8 = iArr2;
            iB = (int) sd0.b(iB + (sd0.b(iH02) >> i31));
            if (iB < 0) {
                iB = (int) (sd0.b(iB) >> i28);
                i5 = i31 + 2;
            } else {
                i5 = i31;
            }
            i30 += 2;
            sArr4 = sArr11;
            iArr2 = iArr8;
        }
        int i32 = i5;
        short[] sArr12 = sArr4;
        int[] iArr9 = iArr2;
        if (i30 == i29) {
            short s8 = sArr9[i30];
            iB = (int) sd0.b(iB + (sd0.b(s8 * s8) >> i32));
        }
        if (((-1073741824) & iB) != 0) {
            iB = (int) (sd0.b(iB) >> i28);
            i6 = i32 + 2;
        } else {
            i6 = i32;
        }
        or8.l(bzVar, bzVar2, sArr9, i23, i23);
        int i33 = iB >> bzVar2.a;
        int i34 = bzVar.a >> i6;
        byte b5 = t46Var.l;
        int i35 = t46Var.m;
        if (i33 >= i34 ? (b5 * i35) - 128 < 0 : ((b5 - 1) * i35) - 128 < 0) {
            i7 = 0;
        }
        short s9 = t46Var.f;
        int i36 = u48Var.C;
        short s10 = u[1 < i36 ? 1 : i36];
        if (u48Var.D == i28) {
            s2 = v[1 < i36 ? 1 : i36];
        } else {
            if (1 < i36) {
                i36 = 1;
            }
            s2 = w[i36];
        }
        l80.l0(sArr3, u48Var.m, 64881);
        if (u48Var.C != 0) {
            i8 = i7;
            c2 = 3;
            r25 = 1;
            s3 = s2;
        } else if (u48Var.D == 2) {
            short s11 = 16384;
            for (int i37 = 0; i37 < 5; i37++) {
                s11 = (short) (s11 - sArr12[i37]);
            }
            if (3277 > s11) {
                s11 = 3277;
            }
            s9 = (short) ((s11 * t46Var.i) >> 14);
            i8 = i7;
            c2 = 3;
            r25 = 1;
            s3 = s2;
        } else {
            byte b6 = u48Var.m;
            int[][] iArrW = tt3.w(2, 16);
            int[] iArr10 = iArrW[0];
            int i38 = 0;
            for (int i39 = 0; i39 < b6; i39++) {
                short s12 = sArr3[i39];
                i38 += s12;
                iArr10[i39] = s12 << 12;
            }
            if (i38 >= 4096) {
                i8 = i7;
                iI0 = 0;
                c2 = 3;
                z3 = true;
            } else {
                int[] iArr11 = iArrW[0];
                int i40 = b6 - 1;
                int iI02 = 1073741824;
                while (true) {
                    c2 = 3;
                    if (i40 > 0) {
                        int i41 = iArr11[i40];
                        if (i41 > 16773022 || i41 < -16773022) {
                            break;
                        }
                        int i42 = 0 - (i41 << 7);
                        int iI03 = 1073741824 - sd0.i0(i42, i42);
                        sd0.s(iI03 > 32768);
                        sd0.s(iI03 <= 1073741824);
                        int iZ = sd0.Z(iI03 > 0 ? iI03 : -iI03);
                        int i43 = i7;
                        int i44 = 32 - iZ;
                        int iA0 = sd0.a0(iI03, 62 - iZ);
                        iI02 = sd0.i0(iI02, iI03) << 2;
                        sd0.s(iI02 >= 0);
                        sd0.s(iI02 <= 1073741824);
                        int[] iArr12 = iArrW[i40 & 1];
                        int[] iArr13 = iArr11;
                        int i45 = 0;
                        while (i45 < i40) {
                            int[] iArr14 = iArr12;
                            int i46 = i45;
                            iArr14[i46] = (int) sd0.e0(i44, (iArr13[i45] - ((int) sd0.e0(31, i42 * iArr13[(i40 - i45) - 1]))) * iA0);
                            i45 = i46 + 1;
                            i42 = i42;
                            iI02 = iI02;
                            i40 = i40;
                            iArr12 = iArr14;
                        }
                        i40--;
                        i7 = i43;
                        iArr11 = iArr12;
                    } else {
                        i8 = i7;
                        z2 = true;
                        z3 = true;
                        z2 = true;
                        int i47 = iArr11[0];
                        if (i47 <= 16773022 && i47 >= -16773022) {
                            int i48 = 0 - (i47 << 7);
                            iI0 = sd0.i0(iI02, 1073741824 - sd0.i0(i48, i48)) << 2;
                            sd0.s(iI0 >= 0);
                            sd0.s(iI0 <= 1073741824);
                        }
                    }
                }
                i8 = i7;
                z2 = true;
                iI0 = 0;
                z3 = z2;
            }
            if (134217728 < iI0) {
                iI0 = 134217728;
            }
            if (4194304 > iI0) {
                iI0 = 4194304;
            }
            ?? J0 = sd0.j0(iI0 << 3, s2) >> 14;
            s9 = 16384;
            s3 = J0;
            r25 = z3;
        }
        int i49 = t46Var.e;
        int iD0 = sd0.d0(t46Var.a, 8);
        int i50 = u48Var.l;
        int i51 = ((i50 - iD0) - u48Var.m) - 2;
        sd0.s(i51 > 0 ? r25 : false);
        int i52 = 8;
        a52.b0(sArr10, i51, u48Var.d, i51, sArr3, u48Var.l - i51, u48Var.m);
        int iA02 = sd0.a0(iArr9[r25], 46);
        if (iA02 >= 1073741823) {
            iA02 = 1073741823;
        }
        for (int i53 = u48Var.m + i51; i53 < u48Var.l; i53++) {
            iArr5[i53] = sd0.j0(iA02, sArr10[i53]);
        }
        int iD02 = iD0;
        int i54 = i50;
        int i55 = 0;
        while (i55 < u48Var.i) {
            char c3 = 2;
            int i56 = (i54 - iD02) + 2;
            int i57 = 0;
            while (i57 < u48Var.k) {
                int iJ0 = sd0.j0(iArr5[i56 - 4], sArr12[4]) + sd0.j0(iArr5[i56 - 3], sArr12[c2]) + sd0.j0(iArr5[i56 - 2], sArr12[c3]) + sd0.j0(iArr5[i56 - 1], sArr12[r25]) + sd0.j0(iArr5[i56], sArr12[0]) + 2;
                i56++;
                int i58 = i54;
                i49 = (int) ((i49 * 196314165) + 907633515);
                iArr5[i58] = (sd0.j0(iArr4[i8 + ((i49 >> 25) & 127)], s9) + iJ0) << 2;
                i54 = i58 + 1;
                i57++;
                i55 = i55;
                c3 = 2;
            }
            int i59 = i54;
            int i60 = i55;
            for (int i61 = 0; i61 < 5; i61++) {
                sArr12[i61] = (short) ((s10 * sArr12[i61]) >> 15);
            }
            s9 = (short) ((s9 * s3) >> 15);
            int i62 = t46Var.a;
            int iJ02 = sd0.j0(i62, 655) + i62;
            t46Var.a = iJ02;
            int i63 = (((short) u48Var.g) * 18) << 8;
            if (iJ02 >= i63) {
                iJ02 = i63;
            }
            t46Var.a = iJ02;
            iD02 = sd0.d0(iJ02, i52);
            i55 = i60 + 1;
            i54 = i59;
            i52 = 8;
        }
        int i64 = u48Var.l;
        int i65 = i64 - 16;
        System.arraycopy(iArr3, 0, iArr5, i65, 16);
        sd0.s(u48Var.m >= 10 ? r25 : false);
        int i66 = 0;
        while (true) {
            i9 = u48Var.j;
            if (i66 >= i9) {
                break;
            }
            int i67 = i64 + i66;
            int iJ03 = sd0.j0(iArr5[i67 - 10], sArr3[9]) + sd0.j0(iArr5[i67 - 9], sArr3[8]) + sd0.j0(iArr5[i67 - 8], sArr3[7]) + sd0.j0(iArr5[i67 - 7], sArr3[6]) + sd0.j0(iArr5[i67 - 6], sArr3[5]) + sd0.j0(iArr5[i67 - 5], sArr3[4]) + sd0.j0(iArr5[i67 - 4], sArr3[c2]) + sd0.j0(iArr5[i67 - 3], sArr3[2]) + sd0.j0(iArr5[i67 - 2], sArr3[r25]) + sd0.j0(iArr5[i67 - 1], sArr3[0]) + (u48Var.m >> 1);
            for (int i68 = 10; i68 < u48Var.m; i68++) {
                iJ03 += sd0.j0(iArr5[(i67 - i68) - 1], sArr3[i68]);
            }
            int i69 = iArr5[i67] + (iJ03 << 4);
            iArr5[i67] = i69;
            sArr[i2 + i66] = (short) sd0.f0(sd0.f0(sd0.d0(sd0.k0(i69, iArr6[r25]), 8)));
            i66++;
        }
        System.arraycopy(iArr5, i65 + i9, iArr3, 0, 16);
        t46Var.e = i49;
        t46Var.f = s9;
        for (int i70 = 0; i70 < 4; i70++) {
            iArr7[i70] = iD02;
        }
        u48Var.C++;
    }

    public static void N(u48 u48Var, yf2 yf2Var, int i2, int i3, int i4) {
        short sC;
        short sC2;
        int i5 = u48Var.m;
        x38 x38Var = u48Var.A;
        byte[] bArr = x38Var.c;
        byte[] bArr2 = x38Var.a;
        short[] sArr = new short[i5];
        short[] sArr2 = new short[i5];
        int iC = (i3 == 0 && u48Var.v[i2] == 0) ? yf2Var.c(w48.p, 8) : yf2Var.c(w48.o, 8) + 2;
        byte b2 = (byte) (iC >> 1);
        x38Var.f = b2;
        x38Var.g = (byte) (iC & 1);
        if (i4 == 2) {
            bArr2[0] = (byte) yf2Var.c(w48.c, 8);
        } else {
            bArr2[0] = (byte) (yf2Var.c(w48.b[b2], 8) << 3);
            bArr2[0] = (byte) (bArr2[0] + ((byte) yf2Var.c(w48.x, 8)));
        }
        for (int i6 = 1; i6 < u48Var.i; i6++) {
            bArr2[i6] = (byte) yf2Var.c(w48.c, 8);
        }
        zr5 zr5Var = u48Var.z;
        bArr[0] = (byte) yf2Var.d(zr5Var.e, (x38Var.f >> 1) * zr5Var.a);
        rw.c0(sArr, sArr2, u48Var.z, bArr[0]);
        sd0.s(u48Var.z.b == u48Var.m);
        int i7 = 0;
        while (true) {
            zr5 zr5Var2 = u48Var.z;
            if (i7 >= zr5Var2.b) {
                break;
            }
            int iD = yf2Var.d(zr5Var2.h, sArr[i7]);
            if (iD == 0) {
                iD -= yf2Var.c(w48.y, 8);
            } else if (iD == 8) {
                iD += yf2Var.c(w48.y, 8);
            }
            i7++;
            bArr[i7] = (byte) (iD - 4);
        }
        if (u48Var.i == 4) {
            x38Var.h = (byte) yf2Var.c(w48.q, 8);
        } else {
            x38Var.h = (byte) 4;
        }
        if (x38Var.f == 2) {
            if (i4 == 2 && u48Var.t == 2 && (sC2 = (short) yf2Var.c(w48.A, 8)) > 0) {
                sC = (short) (u48Var.u + (sC2 - 9));
                x38Var.d = sC;
            } else {
                short sC3 = (short) (yf2Var.c(w48.z, 8) * (u48Var.g >> 1));
                x38Var.d = sC3;
                sC = (short) (sC3 + ((short) yf2Var.c(u48Var.p, 8)));
                x38Var.d = sC;
            }
            u48Var.u = sC;
            x38Var.e = (byte) yf2Var.c(u48Var.q, 8);
            x38Var.i = (byte) yf2Var.c(w48.d, 8);
            for (int i8 = 0; i8 < u48Var.i; i8++) {
                x38Var.b[i8] = (byte) yf2Var.c(w48.e[x38Var.i], 8);
            }
            if (i4 == 0) {
                x38Var.j = (byte) yf2Var.c(w48.n, 8);
            } else {
                x38Var.j = (byte) 0;
            }
        }
        u48Var.t = x38Var.f;
        x38Var.k = (byte) yf2Var.c(w48.u, 8);
    }

    public static final o81 O(long j2) {
        h91 h91VarF = p81.f(j2);
        di7 di7Var = l91.e;
        if (tt3.o0(h91VarF, di7Var)) {
            return sm7.Y.t(p81.h(j2), p81.g(j2), p81.e(j2), p81.d(j2));
        }
        if (tt3.o0(h91VarF, l91.q)) {
            p57 p57Var = q57.c;
            float fH = p81.h(j2);
            float fG = p81.g(j2);
            float fE = p81.e(j2);
            float fD = p81.d(j2);
            p57Var.getClass();
            return new l57(fH, fG, fE, fD, p57Var);
        }
        if (tt3.o0(h91VarF, l91.r)) {
            p57 p57Var2 = q57.d;
            float fH2 = p81.h(j2);
            float fG2 = p81.g(j2);
            float fE2 = p81.e(j2);
            float fD2 = p81.d(j2);
            p57Var2.getClass();
            return new l57(fH2, fG2, fE2, fD2, p57Var2);
        }
        if (tt3.o0(h91VarF, l91.o)) {
            p57 p57Var3 = q57.e;
            float fH3 = p81.h(j2);
            float fG3 = p81.g(j2);
            float fE3 = p81.e(j2);
            float fD3 = p81.d(j2);
            p57Var3.getClass();
            return new l57(fH3, fG3, fE3, fD3, p57Var3);
        }
        if (tt3.o0(h91VarF, l91.j)) {
            p57 p57Var4 = q57.f;
            float fH4 = p81.h(j2);
            float fG4 = p81.g(j2);
            float fE4 = p81.e(j2);
            float fD4 = p81.d(j2);
            p57Var4.getClass();
            return new l57(fH4, fG4, fE4, fD4, p57Var4);
        }
        if (tt3.o0(h91VarF, l91.i)) {
            p57 p57Var5 = q57.g;
            float fH5 = p81.h(j2);
            float fG5 = p81.g(j2);
            float fE5 = p81.e(j2);
            float fD5 = p81.d(j2);
            p57Var5.getClass();
            return new l57(fH5, fG5, fE5, fD5, p57Var5);
        }
        if (tt3.o0(h91VarF, l91.t)) {
            y54 y54Var = z54.a;
            float fH6 = p81.h(j2);
            float fG6 = p81.g(j2);
            float fE6 = p81.e(j2);
            float fD6 = p81.d(j2);
            y54Var.getClass();
            return new x54(fH6, fG6, fE6, fD6, y54Var);
        }
        if (tt3.o0(h91VarF, l91.s)) {
            a2a a2aVar = b2a.b;
            float fH7 = p81.h(j2);
            float fG7 = p81.g(j2);
            float fE7 = p81.e(j2);
            float fD7 = p81.d(j2);
            a2aVar.getClass();
            return new z1a(fH7, fG7, fE7, fD7, a2aVar);
        }
        if (tt3.o0(h91VarF, l91.k)) {
            p57 p57Var6 = q57.h;
            float fH8 = p81.h(j2);
            float fG8 = p81.g(j2);
            float fE8 = p81.e(j2);
            float fD8 = p81.d(j2);
            p57Var6.getClass();
            return new l57(fH8, fG8, fE8, fD8, p57Var6);
        }
        if (tt3.o0(h91VarF, l91.l)) {
            p57 p57Var7 = q57.i;
            float fH9 = p81.h(j2);
            float fG9 = p81.g(j2);
            float fE9 = p81.e(j2);
            float fD9 = p81.d(j2);
            p57Var7.getClass();
            return new l57(fH9, fG9, fE9, fD9, p57Var7);
        }
        if (tt3.o0(h91VarF, l91.f)) {
            p57 p57Var8 = q57.b;
            float fH10 = p81.h(j2);
            float fG10 = p81.g(j2);
            float fE10 = p81.e(j2);
            float fD10 = p81.d(j2);
            p57Var8.getClass();
            return new l57(fH10, fG10, fE10, fD10, p57Var8);
        }
        if (!tt3.o0(h91VarF, l91.p)) {
            long jB = p81.b(j2, di7Var);
            return sm7.Y.t(p81.h(jB), p81.g(jB), p81.e(jB), p81.d(jB));
        }
        p57 p57Var9 = q57.j;
        float fH11 = p81.h(j2);
        float fG11 = p81.g(j2);
        float fE11 = p81.e(j2);
        float fD11 = p81.d(j2);
        p57Var9.getClass();
        return new l57(fH11, fG11, fE11, fD11, p57Var9);
    }

    public static Bundle P(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(yd5.class.getClassLoader());
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static final void Q(lf1 lf1Var, ll5 ll5Var, int i2, r02 r02Var, bi4 bi4Var, qo7 qo7Var, y64 y64Var, sb6 sb6Var) {
        ff1.l.getClass();
        nl8.B(lf1Var, t.N0, sb6Var);
        nl8.B(lf1Var, new n((byte) 15), ll5Var);
        nl8.B(lf1Var, new n((byte) 6), r02Var);
        nl8.B(lf1Var, new n((byte) 7), bi4Var);
        nl8.B(lf1Var, new n((byte) 8), qo7Var);
        nl8.B(lf1Var, new n((byte) 9), y64Var);
        nl8.B(lf1Var, t.P0, Integer.valueOf(i2));
    }

    public static final qc7 R(x64 x64Var) {
        qc7 qc7VarV = w02.v(x64Var, true);
        long jU = x64Var.U(qc7VarV.e());
        float f2 = qc7VarV.c;
        float f3 = qc7VarV.d;
        long jU2 = x64Var.U((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L));
        return new qc7(Float.intBitsToFloat((int) (jU >> 32)), Float.intBitsToFloat((int) (jU & 4294967295L)), Float.intBitsToFloat((int) (jU2 >> 32)), Float.intBitsToFloat((int) (jU2 & 4294967295L)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object S(zl1 zl1Var, Object obj, Object obj2, v13 v13Var, ek1 ek1Var) throws Throwable {
        vv0 vv0Var;
        Object objO0;
        Object objL;
        if (ek1Var instanceof vv0) {
            vv0Var = (vv0) ek1Var;
            int i2 = vv0Var.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vv0Var.l0 = i2 - Integer.MIN_VALUE;
            } else {
                vv0Var = new vv0(ek1Var);
            }
        }
        Object obj3 = vv0Var.k0;
        int i3 = vv0Var.l0;
        if (i3 != 0) {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj4 = vv0Var.j0;
            zl1 zl1Var2 = vv0Var.i0;
            try {
                x32.R(obj3);
                objO0 = obj4;
                zl1Var = zl1Var2;
                r55.g0(zl1Var, objO0);
                return obj3;
            } catch (Throwable th) {
                objO0 = obj4;
                zl1Var = zl1Var2;
                th = th;
                r55.g0(zl1Var, objO0);
                throw th;
            }
        }
        x32.R(obj3);
        objO0 = r55.o0(zl1Var, obj2);
        try {
            vv0Var.h0 = obj;
            vv0Var.i0 = zl1Var;
            vv0Var.j0 = objO0;
            vv0Var.l0 = 1;
            qi8 qi8Var = new qi8(vv0Var, zl1Var);
            if (v13Var == null) {
                objL = a52.h0(v13Var, obj, qi8Var);
            } else {
                eh9.U(2, v13Var);
                objL = v13Var.l(obj, qi8Var);
            }
            obj3 = objL;
            Object obj5 = jm1.X;
            if (obj3 == obj5) {
                return obj5;
            }
            r55.g0(zl1Var, objO0);
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            r55.g0(zl1Var, objO0);
            throw th;
        }
    }

    public static float T() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    public static final void a(h13 h13Var, ll5 ll5Var, h13 h13Var2, lf1 lf1Var, int i2, int i3) {
        int i4;
        ll5 ll5Var2;
        h13 h13Var3;
        h13 h13Var4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1783766393);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.i(h13Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= b33Var.i(h13Var2) ? 256 : 128;
        }
        if (b33Var.S(i4 & 1, (i4 & 147) != 146)) {
            gk gkVar = a;
            h13 h13Var5 = i5 != 0 ? gkVar : h13Var2;
            ll5Var2 = ll5Var;
            b(h13Var, ll5Var2, null, gkVar, h13Var5, b33Var, (i4 & 14) | 3072 | (i4 & 112) | ((i4 << 6) & 57344), 4);
            h13Var3 = h13Var;
            h13Var4 = h13Var5;
        } else {
            ll5Var2 = ll5Var;
            h13Var3 = h13Var;
            b33Var.V();
            h13Var4 = h13Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new mm(h13Var3, ll5Var2, h13Var4, i2, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(h13 h13Var, ll5 ll5Var, h13 h13Var2, h13 h13Var3, h13 h13Var4, lf1 lf1Var, int i2, int i3) {
        int i4;
        h13 h13Var5;
        int i5;
        h13 h13Var6;
        int i6;
        h13 h13Var7;
        h13 h13Var8;
        h13 h13Var9;
        h13 h13Var10;
        zb7 zb7VarU;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-180024211);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.i(h13Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 |= 384;
        } else {
            if ((i2 & 384) == 0) {
                h13Var5 = h13Var2;
                i4 |= b33Var.i(h13Var5) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i2 & 3072) == 0) {
                    h13Var6 = h13Var3;
                    i4 |= b33Var.i(h13Var6) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                if (i6 == 0) {
                    if ((i2 & 24576) == 0) {
                        h13Var7 = h13Var4;
                        i4 |= b33Var.i(h13Var7) ? 16384 : 8192;
                    }
                    if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
                        b33Var.V();
                        h13Var8 = h13Var5;
                        h13Var9 = h13Var6;
                        h13Var10 = h13Var7;
                    } else {
                        if (i7 != 0) {
                            h13Var5 = null;
                        }
                        h13 h13Var11 = a;
                        h13 h13Var12 = i5 != 0 ? h13Var11 : h13Var6;
                        if (i6 == 0) {
                            h13Var11 = h13Var7;
                        }
                        int iHashCode = Long.hashCode(b33Var.U);
                        ll5 ll5VarB = bi1.B(b33Var, ll5Var.c(iu2.b).c(rv2.b).c(tv2.b).c(pv2.b));
                        r02 r02Var = (r02) b33Var.k(jg1.i);
                        y64 y64Var = (y64) b33Var.k(jg1.o);
                        sb6 sb6VarM = b33Var.m();
                        bi4 bi4Var = (bi4) b33Var.k(mv4.a);
                        qo7 qo7Var = (qo7) b33Var.k(iw4.a);
                        if (h13Var5 != null) {
                            b33Var.b0(1313917368);
                            f13 f13VarT = t(h13Var, b33Var, i4 & 14);
                            b33Var.e0();
                            if (b33Var.T) {
                                b33Var.l(f13VarT);
                            } else {
                                b33Var.n0();
                            }
                            Q(b33Var, ll5VarB, iHashCode, r02Var, bi4Var, qo7Var, y64Var, sb6VarM);
                            nl8.B(b33Var, new n((byte) 10), h13Var5);
                            nl8.B(b33Var, new n((byte) 11), h13Var11);
                            nl8.B(b33Var, new n((byte) 12), h13Var12);
                            b33Var.q(true);
                            b33Var.q(false);
                        } else {
                            byte b2 = 14;
                            b33Var.b0(1314774735);
                            f13 f13VarT2 = t(h13Var, b33Var, i4 & 14);
                            b33Var.W(125, 1, null, null);
                            b33Var.r = true;
                            if (b33Var.T) {
                                b33Var.l(f13VarT2);
                            } else {
                                b33Var.n0();
                            }
                            Q(b33Var, ll5VarB, iHashCode, r02Var, bi4Var, qo7Var, y64Var, sb6VarM);
                            nl8.B(b33Var, new n((byte) 13), h13Var11);
                            nl8.B(b33Var, new n(b2), h13Var12);
                            b33Var.q(true);
                            b33Var.q(false);
                        }
                        h13 h13Var13 = h13Var12;
                        h13Var10 = h13Var11;
                        h13Var8 = h13Var5;
                        h13Var9 = h13Var13;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new nm((Object) h13Var, ll5Var, (Object) h13Var8, (w13) h13Var9, (w13) h13Var10, i2, i3, (byte) 0);
                        return;
                    }
                    return;
                }
                i4 |= 24576;
                h13Var7 = h13Var4;
                if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            h13Var6 = h13Var3;
            i6 = i3 & 16;
            if (i6 == 0) {
            }
            h13Var7 = h13Var4;
            if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        h13Var5 = h13Var2;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        h13Var6 = h13Var3;
        i6 = i3 & 16;
        if (i6 == 0) {
        }
        h13Var7 = h13Var4;
        if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void c(defpackage.bq r31, defpackage.lf1 r32, int r33) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd5.c(bq, lf1, int):void");
    }

    public static final void d(f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(172331452);
        int i3 = (b33Var2.i(f13Var) ? 4 : 2) | i2;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            ll5 ll5VarH0 = rr5.h0(eh9.Z(bi1.h(rr5.B(l68.h(il5.b, 42.0f), hk7.a(50)), -4294967296L, oz.z), false, null, null, f13Var, 15), 20.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarH0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, b85VarC);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            z69.b(un9.i(R.string.poster_done, b33Var2), null, -68948110730067968L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).k, 0L, hk8.h(16), ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var2, 0, 0, 131066);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i2, (byte) 15);
        }
    }

    public static final void e(f13 f13Var, lf1 lf1Var, int i2) {
        f13 f13Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1577484687);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            f13Var2 = f13Var;
            ah.f(f13Var2, l68.m(il5.b, 48.0f), false, null, null, null, s38.q, b33Var, 1572918, 60);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var2, i2, (byte) 18);
        }
    }

    public static final void f(f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(467900779);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            String strI = un9.i(R.string.lyrics_tr_keys_google, b33Var);
            List listZ = r55.Z(new g76("OpenRouter", "https://openrouter.ai/keys"), new g76("OpenAI", "https://platform.openai.com/api-keys"), new g76("Perplexity", "https://www.perplexity.ai/settings/api"), new g76("Claude", "https://console.anthropic.com/settings/keys"), new g76("Gemini", "https://aistudio.google.com/apikey"), new g76("XAi", "https://console.x.ai"), new g76("Mistral", "https://console.mistral.ai/api-keys"), new g76("Inception", "https://platform.inceptionlabs.ai"), new g76("DeepL", "https://www.deepl.com/pro-api"));
            String strI2 = un9.i(R.string.lyrics_tr_keys_line, b33Var);
            String strI3 = un9.i(R.string.lyrics_tr_where_keys, b33Var);
            String strI4 = un9.i(R.string.look_ok, b33Var);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new f79((byte) 12);
                b33Var.k0(objP);
            }
            List listY = r55.Y(new d22(strI4, false, false, (f13) objP, 124));
            e86 e86Var = di3.a;
            s22.a(strI3, null, listY, f13Var, wl1.f(null, "info"), false, rw.Y(-2032826684, new zk8(k76Var, strI, listZ, strI2), b33Var), b33Var, 1575984, 32);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i2, (byte) 17);
        }
    }

    public static final void g(u15 u15Var, ej6 ej6Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1497506431);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(u15Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ej6Var) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new sr2();
                b33Var.k0(objP);
            }
            sr2 sr2Var = (sr2) objP;
            ll5 ll5VarD = D(l68.c, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575);
            boolean zI = ((i3 & 14) == 4) | ((i3 & 112) == 32) | b33Var.i(sr2Var);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new ox3((Object) u15Var, (Object) ej6Var, (Object) sr2Var, (byte) 10);
                b33Var.k0(objP2);
            }
            d6.j(b33Var, y06.K(ll5VarD, (h13) objP2));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(u15Var, ej6Var, i2, (byte) 17);
        }
    }

    public static final void h(u15 u15Var, ej6 ej6Var, boolean z2, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1241451533);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(u15Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ej6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.h(z2) ? 256 : 128;
        }
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Boolean boolValueOf = Boolean.valueOf(u15Var.a());
            boolean z3 = (i3 & 14) == 4;
            int i4 = i3 & 112;
            boolean z4 = z3 | (i4 == 32);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z4 || objP == zh0Var) {
                objP = new vs4(u15Var, ej6Var, null, (byte) 6);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, boolValueOf);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = o98.b(new nz2(u15Var, (byte) 10));
                b33Var.k0(objP2);
            }
            boolean z5 = z2 && ((Boolean) ((pj8) objP2).getValue()).booleanValue();
            boolean zH = b33Var.h(z5) | (i4 == 32);
            Object objP3 = b33Var.P();
            if (zH || objP3 == zh0Var) {
                objP3 = new tq(ej6Var, z5, (byte) 5);
                b33Var.k0(objP3);
            }
            mj7.e0((f13) objP3, b33Var);
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var) {
                objP4 = o98.b(new nz2(u15Var, (byte) 11));
                b33Var.k0(objP4);
            }
            pj8 pj8Var = (pj8) objP4;
            Object objP5 = b33Var.P();
            if (objP5 == zh0Var) {
                objP5 = o98.b(new nz2(u15Var, (byte) 12));
                b33Var.k0(objP5);
            }
            pj8 pj8Var2 = (pj8) objP5;
            Object objP6 = b33Var.P();
            if (objP6 == zh0Var) {
                objP6 = new ra4(pj8Var, pj8Var2, (byte) 18);
                b33Var.k0(objP6);
            }
            mj7.e0((f13) objP6, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq((Object) u15Var, (Object) ej6Var, z2, i2, (byte) 3);
        }
    }

    public static final void i(f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-934096536);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            String strI = un9.i(R.string.lyrics_tr_mode, b33Var);
            String strI2 = un9.i(R.string.look_ok, b33Var);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new f79((byte) 11);
                b33Var.k0(objP);
            }
            List listY = r55.Y(new d22(strI2, false, false, (f13) objP, 124));
            e86 e86Var = di3.a;
            s22.a(strI, null, listY, f13Var, wl1.f(null, "info"), false, rw.Y(1668049473, new vm3(k76Var, (byte) 8), b33Var), b33Var, 1575984, 32);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i2, (byte) 16);
        }
    }

    public static final cd9 j() {
        return new cd9(new Paint(7));
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0940  */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v61, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v74 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(am8 am8Var, x13 x13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        byte b2;
        Object obj;
        Context context;
        int i3;
        ar1 ar1Var;
        zh0 zh0Var;
        cc9 cc9Var;
        b86 b86Var;
        zq5 zq5Var;
        a86 a86Var;
        zq5 zq5Var2;
        im1 im1Var;
        zq5 zq5Var3;
        zq5 zq5Var4;
        am8 am8Var2;
        zq5 zq5Var5;
        Context context2;
        zq5 zq5Var6;
        zq5 zq5Var7;
        zq5 zq5Var8;
        b33 b33Var2;
        a86 a86Var2;
        Object dkVar;
        zq5 zq5Var9;
        x13 x13Var2;
        zq5 zq5Var10;
        zq5 zq5Var11;
        zq5 zq5Var12;
        zq5 zq5Var13;
        zq5 zq5Var14;
        zq5 zq5Var15;
        b33 b33Var3;
        zq5 zq5Var16;
        Context context3;
        int i4;
        zh0 zh0Var2;
        Object ii6Var;
        ne1 ne1Var;
        ne1 ne1Var2;
        do3 do3Var;
        il5 il5Var;
        ne1 ne1Var3;
        ne1 ne1Var4;
        zq5 zq5Var17;
        zq5 zq5Var18;
        final b86 b86Var2;
        final zq5 zq5Var19;
        final zq5 zq5Var20;
        i1a i1aVar;
        zq5 zq5Var21;
        zq5 zq5Var22;
        zq5 zq5Var23;
        zq5 zq5Var24;
        Context context4;
        do3 do3Var2;
        zq5 zq5Var25;
        zq5 zq5Var26;
        zq5 zq5Var27;
        ne1 ne1Var5;
        zq5 zq5Var28;
        zq5 zq5Var29;
        zq5 zq5Var30;
        a86 a86Var3;
        im1 im1Var2;
        final b86 b86Var3;
        zh0 zh0Var3;
        a86 a86Var4;
        ne1 ne1Var6;
        ne1 ne1Var7;
        boolean z2;
        b33 b33Var4;
        boolean z3;
        zh0 zh0Var4;
        zh0 zh0Var5;
        ne1 ne1Var8;
        byte b3;
        do3 do3Var3;
        bf3 bf3Var;
        float f2;
        a86 a86Var5;
        a86 a86Var6;
        ne1 ne1Var9;
        ne1 ne1Var10;
        ne1 ne1Var11;
        Object objP;
        zq5 zq5Var31;
        zh0 zh0Var6;
        il5 il5Var2;
        boolean z4;
        ?? r1;
        zh0 zh0Var7;
        zq5 zq5Var32;
        b86 b86Var4;
        int i5;
        int i6;
        zq5 zq5Var33;
        a86 a86Var7;
        a86 a86Var8;
        Object vl8Var;
        zq5 zq5Var34;
        a86 a86Var9;
        a86 a86Var10;
        zq5 zq5Var35;
        a86 a86Var11;
        x13Var.getClass();
        b33 b33Var5 = (b33) lf1Var;
        b33Var5.c0(893048692);
        int i7 = i2 | (b33Var5.i(am8Var) ? 4 : 2) | (b33Var5.i(x13Var) ? 32 : 16);
        if (b33Var5.S(i7 & 1, (i7 & 19) != 18)) {
            Context context5 = (Context) b33Var5.k(ch.b);
            Object objP2 = b33Var5.P();
            zh0 zh0Var8 = kf1.a;
            if (objP2 == zh0Var8) {
                objP2 = mj7.s0(b33Var5);
                b33Var5.k0(objP2);
            }
            im1 im1Var3 = (im1) objP2;
            boolean zG = b33Var5.g(am8Var);
            Object objP3 = b33Var5.P();
            if (zG || objP3 == zh0Var8) {
                objP3 = n62.N(am8Var);
                b33Var5.k0(objP3);
            }
            zq5 zq5Var36 = (zq5) objP3;
            boolean zG2 = b33Var5.g(am8Var);
            Object objP4 = b33Var5.P();
            if (zG2 || objP4 == zh0Var8) {
                objP4 = n62.N(null);
                b33Var5.k0(objP4);
            }
            zq5 zq5Var37 = (zq5) objP4;
            Object objP5 = b33Var5.P();
            if (objP5 == zh0Var8) {
                objP5 = fo0.i(0, b33Var5);
            }
            b86 b86Var5 = (b86) objP5;
            Object objP6 = b33Var5.P();
            cc9 cc9Var2 = cc9.Y;
            if (objP6 == zh0Var8) {
                objP6 = n62.N(cc9Var2);
                b33Var5.k0(objP6);
            }
            zq5 zq5Var38 = (zq5) objP6;
            Object objP7 = b33Var5.P();
            ar1 ar1Var2 = ar1.X;
            if (objP7 == zh0Var8) {
                objP7 = n62.N(ar1Var2);
                b33Var5.k0(objP7);
            }
            zq5 zq5Var39 = (zq5) objP7;
            Object objP8 = b33Var5.P();
            if (objP8 == zh0Var8) {
                objP8 = wl1.i(0.35f, b33Var5);
            }
            a86 a86Var12 = (a86) objP8;
            Object objP9 = b33Var5.P();
            if (objP9 == zh0Var8) {
                objP9 = wl1.i(0.25f, b33Var5);
            }
            a86 a86Var13 = (a86) objP9;
            Object objP10 = b33Var5.P();
            if (objP10 == zh0Var8) {
                objP10 = wl1.i(0.35f, b33Var5);
            }
            a86 a86Var14 = (a86) objP10;
            Object objP11 = b33Var5.P();
            if (objP11 == zh0Var8) {
                objP11 = wl1.i(0.35f, b33Var5);
            }
            a86 a86Var15 = (a86) objP11;
            Object objP12 = b33Var5.P();
            if (objP12 == zh0Var8) {
                objP12 = n62.N(null);
                b33Var5.k0(objP12);
            }
            zq5 zq5Var40 = (zq5) objP12;
            Object objP13 = b33Var5.P();
            if (objP13 == zh0Var8) {
                objP13 = n62.N(Boolean.FALSE);
                b33Var5.k0(objP13);
            }
            zq5 zq5Var41 = (zq5) objP13;
            Object objP14 = b33Var5.P();
            if (objP14 == zh0Var8) {
                objP14 = n62.N(Boolean.FALSE);
                b33Var5.k0(objP14);
            }
            zq5 zq5Var42 = (zq5) objP14;
            Object objP15 = b33Var5.P();
            if (objP15 == zh0Var8) {
                objP15 = wl1.i(1.0f, b33Var5);
            }
            a86 a86Var16 = (a86) objP15;
            Object objP16 = b33Var5.P();
            if (objP16 == zh0Var8) {
                obj = null;
                context = context5;
                objP16 = n62.N(new dy5(0L));
                b33Var5.k0(objP16);
            } else {
                obj = null;
                context = context5;
            }
            zq5 zq5Var43 = (zq5) objP16;
            Object objP17 = b33Var5.P();
            if (objP17 == zh0Var8) {
                objP17 = n62.N(obj);
                b33Var5.k0(objP17);
            }
            zq5 zq5Var44 = (zq5) objP17;
            Object objP18 = b33Var5.P();
            if (objP18 == zh0Var8) {
                objP18 = n62.N(obj);
                b33Var5.k0(objP18);
            }
            zq5 zq5Var45 = (zq5) objP18;
            Object objP19 = b33Var5.P();
            if (objP19 == zh0Var8) {
                objP19 = n62.N(obj);
                b33Var5.k0(objP19);
            }
            zq5 zq5Var46 = (zq5) objP19;
            int i8 = i7 & 112;
            Context context6 = context;
            boolean zI = b33Var5.i(am8Var) | (i8 == 32) | b33Var5.g(zq5Var36) | b33Var5.i(context6) | b33Var5.g(zq5Var37) | b33Var5.i(im1Var3);
            Object objP20 = b33Var5.P();
            if (zI || objP20 == zh0Var8) {
                i3 = i8;
                ar1Var = ar1Var2;
                zh0Var = zh0Var8;
                cc9Var = cc9Var2;
                objP20 = new tl8(x13Var, am8Var, zq5Var36, context6, zq5Var37, b86Var5, zq5Var45, zq5Var40, zq5Var39, a86Var12, a86Var13, zq5Var38, im1Var3, zq5Var41, zq5Var46, null);
                b86Var = b86Var5;
                zq5Var = zq5Var39;
                a86Var = a86Var13;
                zq5Var2 = zq5Var38;
                im1Var = im1Var3;
                zq5Var3 = zq5Var41;
                zq5Var4 = zq5Var46;
                am8Var2 = am8Var;
                zq5Var5 = zq5Var36;
                context2 = context6;
                zq5Var6 = zq5Var37;
                zq5Var7 = zq5Var45;
                zq5Var8 = zq5Var40;
                b33Var2 = b33Var5;
                a86Var2 = a86Var12;
                b33Var2.k0(objP20);
            } else {
                context2 = context6;
                i3 = i8;
                zq5Var = zq5Var39;
                ar1Var = ar1Var2;
                a86Var = a86Var13;
                zq5Var8 = zq5Var40;
                zh0Var = zh0Var8;
                zq5Var5 = zq5Var36;
                zq5Var4 = zq5Var46;
                cc9Var = cc9Var2;
                a86Var2 = a86Var12;
                b86Var = b86Var5;
                b33Var2 = b33Var5;
                zq5Var3 = zq5Var41;
                zq5Var7 = zq5Var45;
                zq5Var6 = zq5Var37;
                zq5Var2 = zq5Var38;
                am8Var2 = am8Var;
                im1Var = im1Var3;
            }
            mj7.W(b33Var2, (v13) objP20, am8Var2);
            int i9 = i3;
            boolean zG3 = b33Var2.g(zq5Var5) | (i9 == 32);
            Object objP21 = b33Var2.P();
            zh0 zh0Var9 = zh0Var;
            if (zG3 || objP21 == zh0Var9) {
                zq5 zq5Var47 = zq5Var7;
                dkVar = new dk((Object) zq5Var47, (Object) x13Var, (Object) zq5Var8, (Object) zq5Var3, (Object) zq5Var42, (Object) zq5Var5, (byte) 16);
                zq5Var9 = zq5Var47;
                x13Var2 = x13Var;
                zq5Var10 = zq5Var8;
                zq5Var11 = zq5Var42;
                zq5Var12 = zq5Var5;
                b33Var2.k0(dkVar);
            } else {
                dkVar = objP21;
                zq5Var10 = zq5Var8;
                zq5Var12 = zq5Var5;
                zq5Var9 = zq5Var7;
                zq5Var11 = zq5Var42;
                x13Var2 = x13Var;
            }
            sd0.a(false, (f13) dkVar, b33Var2, 0, 1);
            if (((Boolean) zq5Var11.getValue()).booleanValue()) {
                b33Var2.b0(1791589908);
                String strI = un9.i(R.string.poster_se_discard_title, b33Var2);
                String strI2 = un9.i(R.string.poster_se_discard, b33Var2);
                String strI3 = un9.i(R.string.poster_cancel, b33Var2);
                boolean zG4 = (i9 == 32) | b33Var2.g(zq5Var12);
                Object objP22 = b33Var2.P();
                if (zG4 || objP22 == zh0Var9) {
                    objP22 = new i56((Object) x13Var2, (Object) zq5Var11, (Object) zq5Var12, (byte) 28);
                    b33Var2.k0(objP22);
                }
                f13 f13Var = (f13) objP22;
                Object objP23 = b33Var2.P();
                if (objP23 == zh0Var9) {
                    objP23 = new y68(zq5Var11, (byte) 24);
                    b33Var2.k0(objP23);
                }
                zq5Var14 = zq5Var11;
                context3 = context2;
                zq5Var15 = zq5Var9;
                zq5Var13 = zq5Var12;
                i4 = 0;
                zq5Var16 = zq5Var6;
                zh0Var2 = zh0Var9;
                f72.s(strI, null, strI2, strI3, f13Var, (f13) objP23, false, null, b33Var2, 196656, 192);
                b33Var3 = b33Var2;
                b33Var3.q(false);
            } else {
                zq5Var13 = zq5Var12;
                zq5Var14 = zq5Var11;
                zq5Var15 = zq5Var9;
                b33Var3 = b33Var2;
                zq5Var16 = zq5Var6;
                context3 = context2;
                i4 = 0;
                zh0Var2 = zh0Var9;
                b33Var3.b0(1792014670);
                b33Var3.q(false);
            }
            mp2 mp2Var = l68.c;
            bf3 bf3Var2 = oz.z;
            ll5 ll5VarO = bi1.O(bi1.O(bi1.h(mp2Var, -68948110730067968L, bf3Var2), bi1.m), bi1.o);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var3, i4);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarO);
            ff1.l.getClass();
            b33Var3.e0();
            boolean z5 = b33Var3.T;
            do3 do3Var4 = p74.W0;
            if (z5) {
                b33Var3.l(do3Var4);
            } else {
                b33Var3.n0();
            }
            ne1 ne1Var12 = t.O0;
            nl8.B(b33Var3, ne1Var12, ka1VarA);
            ne1 ne1Var13 = t.N0;
            nl8.B(b33Var3, ne1Var13, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var14 = t.P0;
            nl8.B(b33Var3, ne1Var14, numValueOf);
            nl8.y(b33Var3);
            ne1 ne1Var15 = t.M0;
            nl8.B(b33Var3, ne1Var15, ll5VarB);
            il5 il5Var3 = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.h(l68.f(il5Var3, 1.0f), 58.0f), 4.0f, 0.0f, 12.0f, 0.0f, 10);
            mb0 mb0Var = t.t0;
            us usVar = rw.c;
            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var3, 48);
            int iHashCode2 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM2 = b33Var3.m();
            ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarJ0);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var4);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var12, el7VarA);
            nl8.B(b33Var3, ne1Var13, sb6VarM2);
            fo0.t(iHashCode2, b33Var3, ne1Var14, b33Var3);
            nl8.B(b33Var3, ne1Var15, ll5VarB2);
            boolean zG5 = b33Var3.g(zq5Var13) | (i9 == 32);
            Object objP24 = b33Var3.P();
            if (zG5 || objP24 == zh0Var2) {
                ne1Var = ne1Var15;
                ne1Var2 = ne1Var12;
                do3Var = do3Var4;
                zq5 zq5Var48 = zq5Var13;
                zq5 zq5Var49 = zq5Var3;
                il5Var = il5Var3;
                ne1Var3 = ne1Var13;
                ne1Var4 = ne1Var14;
                ii6Var = new ii6((Object) x13Var, (Object) zq5Var49, (Object) zq5Var14, (Object) zq5Var48, (byte) 13);
                zq5Var17 = zq5Var49;
                zq5Var18 = zq5Var48;
                b33Var3.k0(ii6Var);
            } else {
                zq5 zq5Var50 = zq5Var13;
                ne1Var3 = ne1Var13;
                zq5Var18 = zq5Var50;
                ne1Var = ne1Var15;
                ne1Var2 = ne1Var12;
                do3Var = do3Var4;
                ii6Var = objP24;
                zq5Var17 = zq5Var3;
                il5Var = il5Var3;
                ne1Var4 = ne1Var14;
            }
            b33 b33Var6 = b33Var3;
            ne1 ne1Var16 = ne1Var;
            final zq5 zq5Var51 = zq5Var18;
            ne1 ne1Var17 = ne1Var4;
            ah.f((f13) ii6Var, null, false, null, null, null, st3.f, b33Var6, 1572864, 62);
            String strI4 = un9.i(R.string.poster_sticker_editor, b33Var6);
            rb2 rb2Var = i89.b;
            b89 b89Var = ((dh9) b33Var6.k(rb2Var)).b;
            ax2 ax2Var = ax2.l0;
            ne1 ne1Var18 = ne1Var2;
            ne1 ne1Var19 = ne1Var3;
            zh0 zh0Var10 = zh0Var2;
            final im1 im1Var4 = im1Var;
            Context context7 = context3;
            z69.b(strI4, rr5.j0(new e84(1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14), -3671307979849728L, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(b89Var, 0L, hk8.h(19), ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var6, 0, 24576, 114680);
            final i1a i1aVar2 = (i1a) zq5Var16.getValue();
            final zq5 zq5Var52 = zq5Var16;
            boolean zI2 = b33Var6.i(i1aVar2) | b33Var6.g(zq5Var52) | b33Var6.i(im1Var4) | b33Var6.g(zq5Var51);
            Object objP25 = b33Var6.P();
            if (zI2 || objP25 == zh0Var10) {
                zq5 zq5Var53 = zq5Var4;
                final byte b4 = 0;
                b86Var2 = b86Var;
                final zq5 zq5Var54 = zq5Var2;
                zq5Var19 = zq5Var17;
                zq5Var20 = zq5Var53;
                f13 f13Var2 = new f13() { // from class: ol8
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b5 = b4;
                        dj9 dj9Var = dj9.a;
                        cc9 cc9Var3 = cc9.Z;
                        zq5 zq5Var55 = zq5Var54;
                        i1a i1aVar3 = i1aVar2;
                        switch (b5) {
                            case 0:
                                if (i1aVar3 != null) {
                                    et etVar = i1aVar3.j;
                                    if (!etVar.isEmpty()) {
                                        et etVar2 = i1aVar3.k;
                                        byte[] bArr = i1aVar3.e;
                                        etVar2.addLast(Arrays.copyOf(bArr, bArr.length));
                                        byte[] bArr2 = (byte[]) etVar.removeLast();
                                        bArr2.getClass();
                                        i1aVar3.e = bArr2;
                                        i1aVar3.b(((cc9) zq5Var55.getValue()) == cc9Var3, 0, 0, i1aVar3.a, i1aVar3.b);
                                        yd5.l(im1Var4, zq5Var19, b86Var2, zq5Var20, zq5Var52, zq5Var51);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i1aVar3 != null) {
                                    et etVar3 = i1aVar3.k;
                                    if (!etVar3.isEmpty()) {
                                        et etVar4 = i1aVar3.j;
                                        byte[] bArr3 = i1aVar3.e;
                                        etVar4.addLast(Arrays.copyOf(bArr3, bArr3.length));
                                        byte[] bArr4 = (byte[]) etVar3.removeLast();
                                        bArr4.getClass();
                                        i1aVar3.e = bArr4;
                                        i1aVar3.b(((cc9) zq5Var55.getValue()) == cc9Var3, 0, 0, i1aVar3.a, i1aVar3.b);
                                        yd5.l(im1Var4, zq5Var19, b86Var2, zq5Var20, zq5Var52, zq5Var51);
                                        break;
                                    }
                                }
                                break;
                        }
                        return dj9Var;
                    }
                };
                i1aVar = i1aVar2;
                zq5Var21 = zq5Var51;
                zq5Var22 = zq5Var54;
                b33Var6.k0(f13Var2);
                objP25 = f13Var2;
            } else {
                i1aVar = i1aVar2;
                zq5Var21 = zq5Var51;
                b86Var2 = b86Var;
                zq5Var22 = zq5Var2;
                zq5Var20 = zq5Var4;
                zq5Var19 = zq5Var17;
            }
            ah.f((f13) objP25, null, false, null, null, null, st3.g, b33Var6, 1572864, 62);
            boolean zI3 = b33Var6.i(i1aVar) | b33Var6.g(zq5Var52) | b33Var6.i(im1Var4) | b33Var6.g(zq5Var21);
            Object objP26 = b33Var6.P();
            if (zI3 || objP26 == zh0Var10) {
                final byte b5 = 1;
                final zq5 zq5Var55 = zq5Var21;
                final i1a i1aVar3 = i1aVar;
                final zq5 zq5Var56 = zq5Var22;
                f13 f13Var3 = new f13() { // from class: ol8
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b52 = b5;
                        dj9 dj9Var = dj9.a;
                        cc9 cc9Var3 = cc9.Z;
                        zq5 zq5Var552 = zq5Var56;
                        i1a i1aVar32 = i1aVar3;
                        switch (b52) {
                            case 0:
                                if (i1aVar32 != null) {
                                    et etVar = i1aVar32.j;
                                    if (!etVar.isEmpty()) {
                                        et etVar2 = i1aVar32.k;
                                        byte[] bArr = i1aVar32.e;
                                        etVar2.addLast(Arrays.copyOf(bArr, bArr.length));
                                        byte[] bArr2 = (byte[]) etVar.removeLast();
                                        bArr2.getClass();
                                        i1aVar32.e = bArr2;
                                        i1aVar32.b(((cc9) zq5Var552.getValue()) == cc9Var3, 0, 0, i1aVar32.a, i1aVar32.b);
                                        yd5.l(im1Var4, zq5Var19, b86Var2, zq5Var20, zq5Var52, zq5Var55);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i1aVar32 != null) {
                                    et etVar3 = i1aVar32.k;
                                    if (!etVar3.isEmpty()) {
                                        et etVar4 = i1aVar32.j;
                                        byte[] bArr3 = i1aVar32.e;
                                        etVar4.addLast(Arrays.copyOf(bArr3, bArr3.length));
                                        byte[] bArr4 = (byte[]) etVar3.removeLast();
                                        bArr4.getClass();
                                        i1aVar32.e = bArr4;
                                        i1aVar32.b(((cc9) zq5Var552.getValue()) == cc9Var3, 0, 0, i1aVar32.a, i1aVar32.b);
                                        yd5.l(im1Var4, zq5Var19, b86Var2, zq5Var20, zq5Var52, zq5Var55);
                                        break;
                                    }
                                }
                                break;
                        }
                        return dj9Var;
                    }
                };
                zq5Var22 = zq5Var56;
                b33Var6.k0(f13Var3);
                objP26 = f13Var3;
            }
            ah.f((f13) objP26, null, false, null, null, null, st3.h, b33Var6, 1572864, 62);
            il5 il5Var4 = il5Var;
            d6.j(b33Var6, l68.o(il5Var4, 4.0f));
            boolean zG6 = b33Var6.g(zq5Var52) | b33Var6.i(im1Var4) | b33Var6.i(context7) | b33Var6.g(zq5Var21) | (i9 == 32);
            Object objP27 = b33Var6.P();
            if (zG6 || objP27 == zh0Var10) {
                zq5Var23 = zq5Var21;
                zq5Var24 = zq5Var10;
                dk dkVar2 = new dk((Object) im1Var4, (Object) zq5Var52, (Object) zq5Var24, (Object) x13Var, (Object) context7, (Object) zq5Var23, (byte) 17);
                context4 = context7;
                b33Var6.k0(dkVar2);
                objP27 = dkVar2;
            } else {
                context4 = context7;
                zq5Var23 = zq5Var21;
                zq5Var24 = zq5Var10;
            }
            d((f13) objP27, b33Var6, 0);
            b33Var6.q(true);
            r02 r02Var = (r02) b33Var6.k(jg1.i);
            ll5 ll5VarB3 = rr5.B(l68.f(new e84(1.0f, true), 1.0f), hk7.b(0.0f));
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode3 = Long.hashCode(b33Var6.U);
            sb6 sb6VarM3 = b33Var6.m();
            ll5 ll5VarB4 = bi1.B(b33Var6, ll5VarB3);
            b33Var6.e0();
            if (b33Var6.T) {
                do3Var2 = do3Var;
                b33Var6.l(do3Var2);
            } else {
                do3Var2 = do3Var;
                b33Var6.n0();
            }
            nl8.B(b33Var6, ne1Var18, b85VarC);
            nl8.B(b33Var6, ne1Var19, sb6VarM3);
            fo0.t(iHashCode3, b33Var6, ne1Var17, b33Var6);
            nl8.B(b33Var6, ne1Var16, ll5VarB4);
            i1a i1aVar4 = (i1a) zq5Var52.getValue();
            if (i1aVar4 != null) {
                b33Var6.b0(-1013387449);
                Object[] objArr = {i1aVar4, (cc9) zq5Var22.getValue(), Float.valueOf(a86Var14.h()), Float.valueOf(a86Var15.h())};
                boolean zI4 = b33Var6.i(i1aVar4) | b33Var6.g(r02Var) | b33Var6.g(zq5Var52) | b33Var6.i(im1Var4) | b33Var6.g(zq5Var23);
                Object objP28 = b33Var6.P();
                if (zI4 || objP28 == zh0Var10) {
                    zq5 zq5Var57 = zq5Var19;
                    ne1Var5 = ne1Var18;
                    zq5 zq5Var58 = zq5Var24;
                    zq5 zq5Var59 = zq5Var23;
                    b86 b86Var6 = b86Var2;
                    zq5Var30 = zq5Var20;
                    zq5Var27 = zq5Var52;
                    vl8Var = new vl8(i1aVar4, r02Var, zq5Var22, zq5Var58, a86Var16, zq5Var43, a86Var14, zq5Var44, a86Var15, b86Var6, im1Var4, zq5Var57, zq5Var30, zq5Var27, zq5Var59);
                    zq5Var34 = zq5Var44;
                    a86Var9 = a86Var15;
                    im1Var2 = im1Var4;
                    zq5Var29 = zq5Var57;
                    zq5Var26 = zq5Var59;
                    zq5Var28 = zq5Var22;
                    zq5Var25 = zq5Var58;
                    a86Var10 = a86Var16;
                    zq5Var35 = zq5Var43;
                    a86Var11 = a86Var14;
                    b86Var2 = b86Var6;
                    b33Var6.k0(vl8Var);
                } else {
                    vl8Var = objP28;
                    ne1Var5 = ne1Var18;
                    zq5Var25 = zq5Var24;
                    im1Var2 = im1Var4;
                    zq5Var26 = zq5Var23;
                    zq5Var28 = zq5Var22;
                    zq5Var29 = zq5Var19;
                    a86Var10 = a86Var16;
                    zq5Var35 = zq5Var43;
                    zq5Var34 = zq5Var44;
                    zq5Var27 = zq5Var52;
                    zq5Var30 = zq5Var20;
                    a86Var11 = a86Var14;
                    a86Var9 = a86Var15;
                }
                jn6 jn6Var = xt8.a;
                ll5 ll5VarC = mp2Var.c(new wt8(null, null, objArr, (PointerInputEventHandler) vl8Var, 3));
                boolean zI5 = b33Var6.i(i1aVar4);
                Object objP29 = b33Var6.P();
                if (zI5 || objP29 == zh0Var10) {
                    b86 b86Var7 = b86Var2;
                    ck ckVar = new ck((Object) i1aVar4, (Object) b86Var7, (Object) a86Var10, (Object) zq5Var35, (Object) zq5Var34, (Object) a86Var11, (byte) 10);
                    a86Var3 = a86Var11;
                    b86Var3 = b86Var7;
                    b33Var6.k0(ckVar);
                    objP29 = ckVar;
                } else {
                    a86Var3 = a86Var11;
                    b86Var3 = b86Var2;
                }
                z3 = false;
                l80.a(ll5VarC, (h13) objP29, b33Var6, 0);
                b33Var6.q(false);
                ne1Var6 = ne1Var19;
                b33Var4 = b33Var6;
                zh0Var3 = zh0Var10;
                a86Var4 = a86Var9;
                z2 = true;
                ne1Var7 = ne1Var16;
            } else {
                zq5Var25 = zq5Var24;
                zq5Var26 = zq5Var23;
                zq5Var27 = zq5Var52;
                ne1Var5 = ne1Var18;
                zq5Var28 = zq5Var22;
                zq5Var29 = zq5Var19;
                zq5Var30 = zq5Var20;
                a86Var3 = a86Var14;
                im1Var2 = im1Var4;
                b86Var3 = b86Var2;
                b33Var6.b0(-1005155523);
                b85 b85VarC2 = de0.c(t.n0, false);
                int iHashCode4 = Long.hashCode(b33Var6.U);
                sb6 sb6VarM4 = b33Var6.m();
                ll5 ll5VarB5 = bi1.B(b33Var6, mp2Var);
                b33Var6.e0();
                if (b33Var6.T) {
                    b33Var6.l(do3Var2);
                } else {
                    b33Var6.n0();
                }
                nl8.B(b33Var6, ne1Var5, b85VarC2);
                nl8.B(b33Var6, ne1Var19, sb6VarM4);
                fo0.t(iHashCode4, b33Var6, ne1Var17, b33Var6);
                nl8.B(b33Var6, ne1Var16, ll5VarB5);
                zh0Var3 = zh0Var10;
                a86Var4 = a86Var15;
                ne1Var6 = ne1Var19;
                ne1Var7 = ne1Var16;
                z2 = true;
                dz6.a(null, -3671307979849728L, 0.0f, 0, 0.0f, b33Var6, 0, 61);
                b33Var4 = b33Var6;
                b33Var4.q(true);
                z3 = false;
                b33Var4.q(false);
            }
            Float f3 = (Float) zq5Var25.getValue();
            if (f3 == null) {
                b33Var4.b0(-1004956721);
                b33Var4.q(z3);
                a86Var5 = a86Var4;
                r1 = z3;
                b3 = 15;
                ne1Var8 = ne1Var17;
                do3Var3 = do3Var2;
                z4 = z2;
                ne1Var9 = ne1Var5;
                ne1Var10 = ne1Var7;
                il5Var2 = il5Var4;
                ne1Var11 = ne1Var6;
                a86Var6 = a86Var3;
                zh0Var6 = zh0Var3;
                bf3Var = bf3Var2;
                f2 = 4.0f;
            } else {
                b33Var4.b0(-1004956720);
                float fFloatValue = f3.floatValue();
                ll5 ll5VarI0 = rr5.i0(bi1.h(rr5.B(rr5.j0(pe0.a.a(il5Var4, t.k0), 0.0f, 10.0f, 0.0f, 0.0f, 13), hk7.a(50)), -1866148167532150784L, bf3Var2), 14.0f, 4.0f, 4.0f, 4.0f);
                el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var4, 48);
                int iHashCode5 = Long.hashCode(b33Var4.U);
                sb6 sb6VarM5 = b33Var4.m();
                ll5 ll5VarB6 = bi1.B(b33Var4, ll5VarI0);
                b33Var4.e0();
                if (b33Var4.T) {
                    b33Var4.l(do3Var2);
                } else {
                    b33Var4.n0();
                }
                nl8.B(b33Var4, ne1Var5, el7VarA2);
                nl8.B(b33Var4, ne1Var6, sb6VarM5);
                fo0.t(iHashCode5, b33Var4, ne1Var17, b33Var4);
                nl8.B(b33Var4, ne1Var7, ll5VarB6);
                long jC = p81.c(-4294967296L, 0.22f);
                ll5 ll5VarM = l68.m(il5Var4, 17.0f);
                boolean zD = b33Var4.d(fFloatValue);
                Object objP30 = b33Var4.P();
                if (zD) {
                    zh0Var4 = zh0Var3;
                } else {
                    zh0Var4 = zh0Var3;
                    if (objP30 == zh0Var4) {
                    }
                    zh0Var5 = zh0Var4;
                    b33 b33Var7 = b33Var4;
                    ne1Var8 = ne1Var17;
                    b3 = 15;
                    do3Var3 = do3Var2;
                    bf3Var = bf3Var2;
                    f2 = 4.0f;
                    dz6.b((f13) objP30, ll5VarM, -4294967296L, 2.0f, jC, 0, 0.0f, b33Var7, 28080);
                    d6.j(b33Var7, l68.o(il5Var4, 10.0f));
                    a86Var5 = a86Var4;
                    a86Var6 = a86Var3;
                    ne1Var9 = ne1Var5;
                    ne1Var10 = ne1Var7;
                    ne1Var11 = ne1Var6;
                    z69.b(un9.j(R.string.poster_se_working, new Object[]{Integer.valueOf((int) (fFloatValue * 100.0f))}, b33Var7), null, -3671307979849728L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var7.k(rb2Var)).e, 0L, hk8.h(15), ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var7, 0, 0, 131066);
                    String strI5 = un9.i(R.string.poster_cancel, b33Var7);
                    b89 b89VarA = b89.a(((dh9) b33Var7.k(rb2Var)).e, 0L, hk8.h(15), ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777209);
                    ll5 ll5VarB7 = rr5.B(il5Var4, hk7.a(50));
                    objP = b33Var7.P();
                    if (objP != zh0Var5) {
                        zq5Var31 = zq5Var15;
                        objP = new y68(zq5Var31, (byte) 25);
                        b33Var7.k0(objP);
                    } else {
                        zq5Var31 = zq5Var15;
                    }
                    zq5Var15 = zq5Var31;
                    zh0Var6 = zh0Var5;
                    il5Var2 = il5Var4;
                    z69.b(strI5, rr5.g0(eh9.Z(ll5VarB7, false, null, null, (f13) objP, 15), 10.0f, 8.0f), -3671307979849728L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var7, 0, 0, 131064);
                    b33Var4 = b33Var7;
                    z4 = true;
                    b33Var4.q(true);
                    r1 = 0;
                    b33Var4.q(false);
                }
                objP30 = new az4(fFloatValue);
                b33Var4.k0(objP30);
                zh0Var5 = zh0Var4;
                b33 b33Var72 = b33Var4;
                ne1Var8 = ne1Var17;
                b3 = 15;
                do3Var3 = do3Var2;
                bf3Var = bf3Var2;
                f2 = 4.0f;
                dz6.b((f13) objP30, ll5VarM, -4294967296L, 2.0f, jC, 0, 0.0f, b33Var72, 28080);
                d6.j(b33Var72, l68.o(il5Var4, 10.0f));
                a86Var5 = a86Var4;
                a86Var6 = a86Var3;
                ne1Var9 = ne1Var5;
                ne1Var10 = ne1Var7;
                ne1Var11 = ne1Var6;
                z69.b(un9.j(R.string.poster_se_working, new Object[]{Integer.valueOf((int) (fFloatValue * 100.0f))}, b33Var72), null, -3671307979849728L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var72.k(rb2Var)).e, 0L, hk8.h(15), ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var72, 0, 0, 131066);
                String strI52 = un9.i(R.string.poster_cancel, b33Var72);
                b89 b89VarA2 = b89.a(((dh9) b33Var72.k(rb2Var)).e, 0L, hk8.h(15), ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777209);
                ll5 ll5VarB72 = rr5.B(il5Var4, hk7.a(50));
                objP = b33Var72.P();
                if (objP != zh0Var5) {
                }
                zq5Var15 = zq5Var31;
                zh0Var6 = zh0Var5;
                il5Var2 = il5Var4;
                z69.b(strI52, rr5.g0(eh9.Z(ll5VarB72, false, null, null, (f13) objP, 15), 10.0f, 8.0f), -3671307979849728L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA2, b33Var72, 0, 0, 131064);
                b33Var4 = b33Var72;
                z4 = true;
                b33Var4.q(true);
                r1 = 0;
                b33Var4.q(false);
            }
            b33Var4.q(z4);
            il5 il5Var5 = il5Var2;
            byte b6 = 14;
            ll5 ll5VarJ02 = rr5.j0(st3.N(bi1.h(l68.h(l68.f(il5Var5, 1.0f), 260.0f), -66121214795448320L, bf3Var), st3.E(b33Var4), r1, 14), 0.0f, f2, 0.0f, 12.0f, 5);
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var4, r1);
            int iHashCode6 = Long.hashCode(b33Var4.U);
            sb6 sb6VarM6 = b33Var4.m();
            ll5 ll5VarB8 = bi1.B(b33Var4, ll5VarJ02);
            b33Var4.e0();
            if (b33Var4.T) {
                b33Var4.l(do3Var3);
            } else {
                b33Var4.n0();
            }
            nl8.B(b33Var4, ne1Var9, ka1VarA2);
            nl8.B(b33Var4, ne1Var11, sb6VarM6);
            fo0.t(iHashCode6, b33Var4, ne1Var8, b33Var4);
            nl8.B(b33Var4, ne1Var10, ll5VarB8);
            f72.m(un9.i(R.string.poster_se_background, b33Var4), b33Var4, r1);
            final zq5 zq5Var60 = zq5Var26;
            final zq5 zq5Var61 = zq5Var28;
            final zq5 zq5Var62 = zq5Var25;
            final zq5 zq5Var63 = zq5Var30;
            final zq5 zq5Var64 = zq5Var27;
            final zq5 zq5Var65 = zq5Var;
            final a86 a86Var17 = a86Var2;
            final zq5 zq5Var66 = zq5Var29;
            final a86 a86Var18 = a86Var;
            final zq5 zq5Var67 = zq5Var15;
            final Context context8 = context4;
            final im1 im1Var5 = im1Var2;
            v13 v13Var = new v13() { // from class: pl8
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    b33 b33Var8 = (b33) lf1Var2;
                    if (b33Var8.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        String strI6 = un9.i(R.string.poster_se_remove_bg, b33Var8);
                        hl3 hl3Var = vp6.a;
                        hl3 hl3VarF = wl1.f(null, "sparkles");
                        zq5 zq5Var68 = zq5Var62;
                        boolean z6 = ((Float) zq5Var68.getValue()) == null;
                        im1 im1Var6 = im1Var5;
                        boolean zI6 = b33Var8.i(im1Var6);
                        zq5 zq5Var69 = zq5Var64;
                        boolean zG7 = zI6 | b33Var8.g(zq5Var69);
                        Context context9 = context8;
                        boolean zI7 = zG7 | b33Var8.i(context9);
                        zq5 zq5Var70 = zq5Var60;
                        boolean zG8 = zI7 | b33Var8.g(zq5Var70);
                        Object objP31 = b33Var8.P();
                        if (zG8 || objP31 == kf1.a) {
                            ql8 ql8Var = new ql8(im1Var6, zq5Var65, zq5Var67, zq5Var69, zq5Var68, zq5Var61, zq5Var66, zq5Var63, zq5Var70, a86Var17, a86Var18, b86Var3, context9);
                            b33Var8.k0(ql8Var);
                            objP31 = ql8Var;
                        }
                        f72.n(strI6, hl3VarF, false, z6, null, (f13) objP31, b33Var8, 0, 20);
                    } else {
                        b33Var8.V();
                    }
                    return dj9.a;
                }
            };
            b86 b86Var8 = b86Var3;
            f72.k(rw.Y(1273459, v13Var, b33Var4), b33Var4, 6);
            ar1 ar1Var3 = ar1.Y;
            List listZ = r55.Z(ar1Var, ar1Var3);
            ar1 ar1Var4 = (ar1) zq5Var65.getValue();
            Object objP31 = b33Var4.P();
            zh0 zh0Var11 = zh0Var6;
            if (objP31 == zh0Var11) {
                objP31 = new xq7(zq5Var65, (byte) 23);
                b33Var4.k0(objP31);
            }
            b33 b33Var8 = b33Var4;
            cv3.b(listZ, ar1Var4, (h13) objP31, rr5.g0(il5Var5, 16.0f, 6.0f), true, new oq6(b6), b33Var8, 28038, 0);
            if (((ar1) zq5Var65.getValue()) == ar1Var3) {
                b33Var8.b0(-107612096);
                float fH = a86Var17.h();
                Object objP32 = b33Var8.P();
                if (objP32 == zh0Var11) {
                    objP32 = new m22(a86Var17, (byte) 13);
                    b33Var8.k0(objP32);
                }
                h13 h13Var = (h13) objP32;
                boolean zI6 = b33Var8.i(im1Var5) | b33Var8.g(zq5Var64) | b33Var8.i(context8) | b33Var8.g(zq5Var60);
                Object objP33 = b33Var8.P();
                if (zI6 || objP33 == zh0Var11) {
                    zh0Var7 = zh0Var11;
                    zq5Var33 = zq5Var65;
                    a86Var7 = a86Var17;
                    i6 = 6;
                    ql8 ql8Var = new ql8(im1Var5, zq5Var25, zq5Var15, zq5Var64, context8, zq5Var33, a86Var7, a86Var18, zq5Var61, zq5Var66, b86Var8, zq5Var63, zq5Var60, (byte) 1);
                    a86Var8 = a86Var18;
                    zq5Var60 = zq5Var60;
                    b33Var8.k0(ql8Var);
                    objP33 = ql8Var;
                } else {
                    a86Var7 = a86Var17;
                    zh0Var7 = zh0Var11;
                    a86Var8 = a86Var18;
                    zq5Var33 = zq5Var65;
                    i6 = 6;
                }
                o(R.string.poster_se_tolerance, fH, h13Var, (f13) objP33, b33Var8, 384);
                float fH2 = a86Var8.h();
                Object objP34 = b33Var8.P();
                if (objP34 == zh0Var7) {
                    objP34 = new m22(a86Var8, (byte) 14);
                    b33Var8.k0(objP34);
                }
                h13 h13Var2 = (h13) objP34;
                boolean zI7 = b33Var8.i(im1Var5) | b33Var8.g(zq5Var64) | b33Var8.i(context8) | b33Var8.g(zq5Var60);
                Object objP35 = b33Var8.P();
                if (zI7 || objP35 == zh0Var7) {
                    zq5 zq5Var68 = zq5Var60;
                    ql8 ql8Var2 = new ql8(im1Var5, zq5Var25, zq5Var15, zq5Var64, context8, zq5Var33, a86Var7, a86Var8, zq5Var61, zq5Var66, b86Var8, zq5Var63, zq5Var68, (byte) 2);
                    zq5Var32 = zq5Var61;
                    b86Var4 = b86Var8;
                    zq5Var60 = zq5Var68;
                    b33Var8.k0(ql8Var2);
                    objP35 = ql8Var2;
                } else {
                    zq5Var32 = zq5Var61;
                    b86Var4 = b86Var8;
                }
                o(R.string.poster_se_smooth, fH2, h13Var2, (f13) objP35, b33Var8, 384);
                i5 = 0;
                b33Var8.q(false);
            } else {
                zh0Var7 = zh0Var11;
                zq5Var32 = zq5Var61;
                b86Var4 = b86Var8;
                i5 = 0;
                i6 = 6;
                b33Var8.b0(-107271902);
                b33Var8.q(false);
            }
            f72.m(un9.i(R.string.poster_se_brush, b33Var8), b33Var8, i5);
            List listZ2 = r55.Z(cc9.X, cc9Var, cc9.Z);
            cc9 cc9Var3 = (cc9) zq5Var32.getValue();
            boolean zG7 = b33Var8.g(zq5Var64);
            Object objP36 = b33Var8.P();
            if (zG7 || objP36 == zh0Var7) {
                b2 = 5;
                objP36 = new zu7(zq5Var32, zq5Var64, b86Var4, b2);
                b33Var8.k0(objP36);
            } else {
                b2 = 5;
            }
            zh0 zh0Var12 = zh0Var7;
            int i10 = i6;
            cv3.b(listZ2, cc9Var3, (h13) objP36, rr5.g0(il5Var5, 16.0f, 6.0f), true, new oq6(b3), b33Var8, 27654, 0);
            b33Var = b33Var8;
            float fH3 = a86Var6.h();
            Object objP37 = b33Var.P();
            if (objP37 == zh0Var12) {
                objP37 = new m22(a86Var6, (byte) 11);
                b33Var.k0(objP37);
            }
            h13 h13Var3 = (h13) objP37;
            Object objP38 = b33Var.P();
            if (objP38 == zh0Var12) {
                objP38 = new zg8((byte) 7);
                b33Var.k0(objP38);
            }
            o(R.string.poster_se_brush_size, fH3, h13Var3, (f13) objP38, b33Var, 3456);
            float fH4 = a86Var5.h();
            Object objP39 = b33Var.P();
            if (objP39 == zh0Var12) {
                objP39 = new m22(a86Var5, (byte) 12);
                b33Var.k0(objP39);
            }
            h13 h13Var4 = (h13) objP39;
            Object objP40 = b33Var.P();
            if (objP40 == zh0Var12) {
                objP40 = new zg8((byte) 8);
                b33Var.k0(objP40);
            }
            o(R.string.poster_se_softness, fH4, h13Var4, (f13) objP40, b33Var, 3456);
            f72.k(rw.Y(-1810489942, new z80((Object) zq5Var64, (Object) im1Var5, (Object) zq5Var60, (Object) zq5Var32, (Object) zq5Var66, (Object) b86Var4, (Object) zq5Var63, (byte) 6), b33Var), b33Var, i10);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var = b33Var5;
            b2 = 5;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8(am8Var, x13Var, i2, b2);
        }
    }

    public static final void l(im1 im1Var, zq5 zq5Var, b86 b86Var, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4) {
        zq5Var.setValue(Boolean.TRUE);
        b86Var.i(b86Var.h() + 1);
        t14 t14Var = (t14) zq5Var2.getValue();
        ek1 ek1Var = null;
        if (t14Var != null) {
            t14Var.j(null);
        }
        i1a i1aVar = (i1a) zq5Var3.getValue();
        if (i1aVar == null) {
            return;
        }
        px1 px1Var = w32.a;
        zq5Var2.setValue(rr5.Y(im1Var, mw1.Z, null, new ub7((Object) i1aVar, (Object) zq5Var4, ek1Var, (byte) 19), 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m(zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, Context context, zq5 zq5Var4, a86 a86Var, a86 a86Var2, zq5 zq5Var5, im1 im1Var, zq5 zq5Var6, b86 b86Var, zq5 zq5Var7, zq5 zq5Var8, ar1 ar1Var, boolean z2, fk1 fk1Var) {
        xl8 xl8Var;
        zq5 zq5Var9;
        zq5 zq5Var10;
        Context context2;
        zq5 zq5Var11;
        a86 a86Var3;
        a86 a86Var4;
        im1 im1Var2;
        zq5 zq5Var12;
        b86 b86Var2;
        zq5 zq5Var13;
        zq5 zq5Var14;
        boolean z3;
        ar1 ar1Var2;
        dj9 dj9Var;
        Object obj;
        zq5 zq5Var15;
        i1a i1aVar;
        ll8 ll8Var;
        zq5 zq5Var16;
        zq5 zq5Var17;
        zq5 zq5Var18;
        Object obj2;
        boolean z4;
        i1a i1aVar2;
        zq5 zq5Var19;
        zq5 zq5Var20;
        b86 b86Var3;
        ar1 ar1Var3;
        Object obj3;
        a86 a86Var5;
        a86 a86Var6;
        boolean z5;
        zq5 zq5Var21;
        byte[] bArr;
        im1 im1Var3;
        byte[] bArr2;
        zq5 zq5Var22;
        zq5 zq5Var23;
        zq5 zq5Var24;
        zq5 zq5Var25;
        zq5 zq5Var26;
        Object objX0;
        hc6 hc6Var;
        zq5 zq5Var27;
        Object obj4;
        Context context3;
        zq5 zq5Var28;
        zq5 zq5Var29;
        b86 b86Var4;
        zq5 zq5Var30;
        im1 im1Var4;
        boolean z6;
        byte[] bArr3;
        zq5 zq5Var31;
        zq5 zq5Var32;
        boolean z7;
        byte[] bArr4;
        Object obj5;
        Context context4;
        zq5 zq5Var33;
        zq5 zq5Var34;
        b86 b86Var5;
        zq5 zq5Var35;
        im1 im1Var5;
        hc6 hc6Var2;
        hc6 hc6Var3;
        Object objX02;
        Object tg7Var;
        boolean z8;
        zq5 zq5Var36;
        zq5 zq5Var37;
        zq5 zq5Var38;
        zq5 zq5Var39;
        byte[] bArr5;
        b86 b86Var6;
        i1a i1aVar3;
        zq5 zq5Var40;
        px1 px1Var;
        nj8 nj8Var;
        ek1 ek1Var;
        zq5 zq5Var41;
        zq5 zq5Var42;
        zq5 zq5Var43;
        im1 im1Var6;
        ll8 ll8Var2 = ll8.Z;
        ar1 ar1Var4 = ar1.Y;
        dj9 dj9Var2 = dj9.a;
        if (fk1Var instanceof xl8) {
            xl8Var = (xl8) fk1Var;
            int i2 = xl8Var.z0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xl8Var.z0 = i2 - Integer.MIN_VALUE;
            } else {
                xl8Var = new xl8(fk1Var);
            }
        }
        Object obj6 = xl8Var.y0;
        Object obj7 = jm1.X;
        int i3 = xl8Var.z0;
        if (i3 == 0) {
            x32.R(obj6);
            i1a i1aVar4 = (i1a) zq5Var2.getValue();
            if (i1aVar4 == null) {
                return dj9Var2;
            }
            zq5Var3.setValue(new Float(0.0f));
            if (z2) {
                px1 px1Var2 = w32.a;
                yl8 yl8Var = new yl8(i1aVar4, null, (byte) 0);
                xl8Var.h0 = zq5Var;
                zq5Var10 = zq5Var2;
                xl8Var.i0 = zq5Var10;
                xl8Var.j0 = zq5Var3;
                context2 = context;
                xl8Var.k0 = context2;
                zq5Var11 = zq5Var4;
                xl8Var.l0 = zq5Var11;
                a86Var3 = a86Var;
                xl8Var.m0 = a86Var3;
                a86Var4 = a86Var2;
                xl8Var.n0 = a86Var4;
                xl8Var.o0 = zq5Var5;
                xl8Var.p0 = im1Var;
                xl8Var.q0 = zq5Var6;
                xl8Var.r0 = b86Var;
                xl8Var.s0 = zq5Var7;
                xl8Var.t0 = zq5Var8;
                xl8Var.u0 = i1aVar4;
                xl8Var.x0 = z2;
                xl8Var.z0 = 1;
                Object objX03 = rr5.x0(px1Var2, yl8Var, xl8Var);
                if (objX03 == obj7) {
                    return obj7;
                }
                im1Var2 = im1Var;
                b86Var2 = b86Var;
                zq5Var17 = zq5Var7;
                zq5Var18 = zq5Var8;
                obj2 = objX03;
                z4 = z2;
                i1aVar2 = i1aVar4;
                zq5Var19 = zq5Var;
                zq5Var15 = zq5Var3;
                zq5Var16 = zq5Var5;
                zq5Var20 = zq5Var6;
            } else {
                zq5Var9 = zq5Var;
                zq5Var10 = zq5Var2;
                context2 = context;
                zq5Var11 = zq5Var4;
                a86Var3 = a86Var;
                a86Var4 = a86Var2;
                if (ar1Var == ar1Var4) {
                    im1Var2 = im1Var;
                    zq5Var12 = zq5Var6;
                    b86Var2 = b86Var;
                    zq5Var13 = zq5Var7;
                    z3 = z2;
                    ar1Var2 = ar1Var4;
                    dj9Var = dj9Var2;
                    obj = obj7;
                    ll8Var = ll8.Y;
                    zq5Var15 = zq5Var3;
                    zq5Var14 = zq5Var8;
                    i1aVar = i1aVar4;
                } else {
                    im1Var2 = im1Var;
                    zq5Var12 = zq5Var6;
                    b86Var2 = b86Var;
                    zq5Var13 = zq5Var7;
                    zq5Var14 = zq5Var8;
                    z3 = z2;
                    ar1Var2 = ar1Var4;
                    dj9Var = dj9Var2;
                    obj = obj7;
                    zq5Var15 = zq5Var3;
                    i1aVar = i1aVar4;
                    ll8Var = ll8Var2;
                }
                zq5Var16 = zq5Var5;
                if (ll8Var != ll8.X) {
                    zq5Var15.setValue(null);
                    n(R.string.poster_se_kept, context2);
                    return dj9Var;
                }
                byte[] bArr6 = i1aVar.e;
                b86 b86Var7 = b86Var2;
                byte[] bArrCopyOf = Arrays.copyOf(bArr6, bArr6.length);
                if (ll8Var == ll8Var2) {
                    zq5Var11.setValue(ar1.X);
                    hc6 hc6Var4 = new hc6();
                    zq5Var9.setValue(hc6Var4);
                    px1 px1Var3 = w32.a;
                    yl8 yl8Var2 = new yl8(i1aVar, null, (byte) 1);
                    xl8Var.h0 = zq5Var9;
                    xl8Var.i0 = zq5Var10;
                    xl8Var.j0 = zq5Var15;
                    xl8Var.k0 = context2;
                    xl8Var.l0 = zq5Var11;
                    xl8Var.m0 = a86Var3;
                    xl8Var.n0 = a86Var4;
                    xl8Var.o0 = zq5Var16;
                    xl8Var.p0 = im1Var2;
                    xl8Var.q0 = zq5Var12;
                    xl8Var.r0 = b86Var7;
                    zq5 zq5Var44 = zq5Var13;
                    xl8Var.s0 = zq5Var44;
                    zq5 zq5Var45 = zq5Var12;
                    xl8Var.t0 = zq5Var14;
                    xl8Var.u0 = i1aVar;
                    xl8Var.v0 = bArrCopyOf;
                    xl8Var.w0 = hc6Var4;
                    xl8Var.x0 = z3;
                    xl8Var.z0 = 2;
                    objX0 = rr5.x0(px1Var3, yl8Var2, xl8Var);
                    Object obj8 = obj;
                    if (objX0 == obj8) {
                        return obj8;
                    }
                    hc6Var = hc6Var4;
                    zq5Var27 = zq5Var15;
                    obj4 = obj8;
                    context3 = context2;
                    zq5Var28 = zq5Var14;
                    zq5Var29 = zq5Var16;
                    b86Var4 = b86Var7;
                    zq5Var30 = zq5Var44;
                    im1Var4 = im1Var2;
                    z6 = z3;
                    bArr3 = bArrCopyOf;
                    zq5Var31 = zq5Var45;
                    objX0.getClass();
                    Bitmap bitmap = (Bitmap) objX0;
                    px1 px1Var4 = w32.a;
                    h71 h71Var = new h71(context3, bitmap, hc6Var, zq5Var27, null, (byte) 12);
                    hc6Var3 = hc6Var;
                    z7 = z6;
                    bArr4 = bArr3;
                    context4 = context3;
                    zq5Var33 = zq5Var27;
                    xl8Var.h0 = zq5Var9;
                    xl8Var.i0 = zq5Var10;
                    xl8Var.j0 = zq5Var33;
                    xl8Var.k0 = context4;
                    xl8Var.l0 = zq5Var11;
                    xl8Var.m0 = a86Var3;
                    xl8Var.n0 = a86Var4;
                    xl8Var.o0 = zq5Var29;
                    xl8Var.p0 = im1Var4;
                    xl8Var.q0 = zq5Var31;
                    xl8Var.r0 = b86Var4;
                    xl8Var.s0 = zq5Var30;
                    xl8Var.t0 = zq5Var28;
                    xl8Var.u0 = i1aVar;
                    zq5Var32 = zq5Var28;
                    xl8Var.v0 = bArr4;
                    bArr4 = bArr4;
                    xl8Var.w0 = hc6Var3;
                    hc6Var = hc6Var3;
                    xl8Var.x0 = z7;
                    z7 = z7;
                    xl8Var.z0 = 3;
                    objX02 = rr5.x0(px1Var4, h71Var, xl8Var);
                    obj5 = obj4;
                    if (objX02 != obj5) {
                    }
                } else {
                    b86Var3 = b86Var7;
                    zq5 zq5Var46 = zq5Var12;
                    ar1Var3 = ar1Var2;
                    obj3 = obj;
                    a86Var5 = a86Var4;
                    a86Var6 = a86Var3;
                    z5 = z3;
                    zq5Var21 = zq5Var15;
                    bArr = bArrCopyOf;
                    im1Var3 = im1Var2;
                    bArr2 = null;
                    zq5Var22 = zq5Var11;
                    zq5Var23 = zq5Var13;
                    zq5Var24 = zq5Var10;
                    zq5Var25 = zq5Var46;
                    zq5Var26 = zq5Var14;
                    if (bArr2 != null) {
                    }
                }
            }
        } else if (i3 == 1) {
            boolean z9 = xl8Var.x0;
            i1a i1aVar5 = xl8Var.u0;
            zq5 zq5Var47 = xl8Var.t0;
            zq5 zq5Var48 = xl8Var.s0;
            b86 b86Var8 = xl8Var.r0;
            zq5Var20 = xl8Var.q0;
            im1 im1Var7 = xl8Var.p0;
            zq5 zq5Var49 = xl8Var.o0;
            a86 a86Var7 = xl8Var.n0;
            a86 a86Var8 = xl8Var.m0;
            zq5 zq5Var50 = xl8Var.l0;
            Context context5 = xl8Var.k0;
            zq5 zq5Var51 = xl8Var.j0;
            zq5 zq5Var52 = xl8Var.i0;
            zq5Var19 = xl8Var.h0;
            x32.R(obj6);
            z4 = z9;
            i1aVar2 = i1aVar5;
            obj2 = obj6;
            zq5Var18 = zq5Var47;
            zq5Var17 = zq5Var48;
            b86Var2 = b86Var8;
            im1Var2 = im1Var7;
            a86Var4 = a86Var7;
            zq5Var16 = zq5Var49;
            context2 = context5;
            zq5Var15 = zq5Var51;
            zq5Var10 = zq5Var52;
            a86Var3 = a86Var8;
            zq5Var11 = zq5Var50;
        } else if (i3 == 2) {
            boolean z10 = xl8Var.x0;
            hc6 hc6Var5 = xl8Var.w0;
            byte[] bArr7 = xl8Var.v0;
            i1a i1aVar6 = xl8Var.u0;
            zq5 zq5Var53 = xl8Var.t0;
            zq5 zq5Var54 = xl8Var.s0;
            b86 b86Var9 = xl8Var.r0;
            zq5 zq5Var55 = xl8Var.q0;
            im1 im1Var8 = xl8Var.p0;
            zq5 zq5Var56 = xl8Var.o0;
            a86 a86Var9 = xl8Var.n0;
            a86 a86Var10 = xl8Var.m0;
            zq5 zq5Var57 = xl8Var.l0;
            Context context6 = xl8Var.k0;
            zq5 zq5Var58 = xl8Var.j0;
            zq5 zq5Var59 = xl8Var.i0;
            zq5 zq5Var60 = xl8Var.h0;
            x32.R(obj6);
            zq5Var27 = zq5Var58;
            hc6Var = hc6Var5;
            ar1Var2 = ar1Var4;
            dj9Var = dj9Var2;
            obj4 = obj7;
            i1aVar = i1aVar6;
            zq5Var28 = zq5Var53;
            zq5Var31 = zq5Var55;
            im1Var4 = im1Var8;
            zq5Var29 = zq5Var56;
            zq5Var11 = zq5Var57;
            zq5Var10 = zq5Var59;
            bArr3 = bArr7;
            b86Var4 = b86Var9;
            z6 = z10;
            context3 = context6;
            zq5Var9 = zq5Var60;
            objX0 = obj6;
            zq5Var30 = zq5Var54;
            a86Var4 = a86Var9;
            a86Var3 = a86Var10;
            objX0.getClass();
            Bitmap bitmap2 = (Bitmap) objX0;
            try {
                px1 px1Var42 = w32.a;
                h71 h71Var2 = new h71(context3, bitmap2, hc6Var, zq5Var27, null, (byte) 12);
                hc6Var3 = hc6Var;
                z7 = z6;
                bArr4 = bArr3;
                context4 = context3;
                zq5Var33 = zq5Var27;
                try {
                    xl8Var.h0 = zq5Var9;
                    xl8Var.i0 = zq5Var10;
                    xl8Var.j0 = zq5Var33;
                    xl8Var.k0 = context4;
                    xl8Var.l0 = zq5Var11;
                    xl8Var.m0 = a86Var3;
                    xl8Var.n0 = a86Var4;
                    xl8Var.o0 = zq5Var29;
                    xl8Var.p0 = im1Var4;
                    xl8Var.q0 = zq5Var31;
                    xl8Var.r0 = b86Var4;
                    xl8Var.s0 = zq5Var30;
                    xl8Var.t0 = zq5Var28;
                    xl8Var.u0 = i1aVar;
                    zq5Var32 = zq5Var28;
                } catch (Throwable th) {
                    th = th;
                    zq5Var32 = zq5Var28;
                }
            } catch (Throwable th2) {
                th = th2;
                zq5Var32 = zq5Var28;
                z7 = z6;
                bArr4 = bArr3;
                obj5 = obj4;
                context4 = context3;
                zq5Var33 = zq5Var27;
            }
            try {
                xl8Var.v0 = bArr4;
                bArr4 = bArr4;
                try {
                    xl8Var.w0 = hc6Var3;
                    hc6Var = hc6Var3;
                    try {
                        xl8Var.x0 = z7;
                        z7 = z7;
                    } catch (Throwable th3) {
                        th = th3;
                        z7 = z7;
                    }
                    try {
                        xl8Var.z0 = 3;
                        objX02 = rr5.x0(px1Var42, h71Var2, xl8Var);
                        obj5 = obj4;
                    } catch (Throwable th4) {
                        th = th4;
                        obj5 = obj4;
                        zq5Var34 = zq5Var29;
                        b86Var5 = b86Var4;
                        zq5Var35 = zq5Var30;
                        im1Var5 = im1Var4;
                        hc6Var2 = hc6Var;
                        tg7Var = new tg7(th);
                        if (tg7Var instanceof tg7) {
                        }
                        dr1 dr1Var = (dr1) tg7Var;
                        Object obj9 = obj5;
                        zq5Var9.setValue(null);
                        if (!hc6Var2.a) {
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    hc6Var = hc6Var3;
                }
            } catch (Throwable th6) {
                th = th6;
                bArr4 = bArr4;
                obj5 = obj4;
                hc6Var = hc6Var3;
                zq5Var34 = zq5Var29;
                b86Var5 = b86Var4;
                zq5Var35 = zq5Var30;
                im1Var5 = im1Var4;
                hc6Var2 = hc6Var;
                tg7Var = new tg7(th);
                if (tg7Var instanceof tg7) {
                }
                dr1 dr1Var2 = (dr1) tg7Var;
                Object obj92 = obj5;
                zq5Var9.setValue(null);
                if (!hc6Var2.a) {
                }
            }
            if (objX02 != obj5) {
                return obj5;
            }
            zq5Var34 = zq5Var29;
            b86Var5 = b86Var4;
            zq5Var35 = zq5Var30;
            im1Var5 = im1Var4;
            hc6Var2 = hc6Var;
            obj6 = objX02;
            tg7Var = (dr1) obj6;
            if (tg7Var instanceof tg7) {
            }
            dr1 dr1Var22 = (dr1) tg7Var;
            Object obj922 = obj5;
            zq5Var9.setValue(null);
            if (!hc6Var2.a) {
            }
        } else {
            if (i3 != 3) {
                if (i3 != 4) {
                    if (i3 != 5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zq5Var36 = xl8Var.t0;
                    zq5Var41 = xl8Var.s0;
                    b86Var3 = xl8Var.r0;
                    zq5Var37 = xl8Var.q0;
                    im1Var6 = xl8Var.p0;
                    zq5Var42 = xl8Var.j0;
                    zq5Var43 = xl8Var.i0;
                    x32.R(obj6);
                    dj9Var = dj9Var2;
                    ek1Var = null;
                    zq5Var42.setValue(ek1Var);
                    im1 im1Var9 = im1Var6;
                    l(im1Var9, zq5Var37, b86Var3, zq5Var41, zq5Var43, zq5Var36);
                    return dj9Var;
                }
                z5 = xl8Var.x0;
                bArr = xl8Var.v0;
                i1aVar3 = xl8Var.u0;
                zq5Var26 = xl8Var.t0;
                zq5Var23 = xl8Var.s0;
                b86Var6 = xl8Var.r0;
                zq5Var40 = xl8Var.q0;
                im1 im1Var10 = xl8Var.p0;
                zq5Var39 = xl8Var.o0;
                zq5Var21 = xl8Var.j0;
                zq5Var38 = xl8Var.i0;
                x32.R(obj6);
                dj9Var = dj9Var2;
                im1Var3 = im1Var10;
                obj3 = obj7;
                bArr2 = (byte[]) obj6;
                bArr5 = bArr;
                i1aVar = i1aVar3;
                b86Var3 = b86Var6;
                z8 = z5;
                zq5Var36 = zq5Var26;
                zq5Var37 = zq5Var40;
                i1aVar.a(bArr5);
                bArr2.getClass();
                i1aVar.e = bArr2;
                px1Var = w32.a;
                ek1Var = null;
                nj8Var = new nj8(i1aVar, zq5Var39, ek1Var, (byte) 3);
                xl8Var.h0 = null;
                xl8Var.i0 = zq5Var38;
                xl8Var.j0 = zq5Var21;
                xl8Var.k0 = null;
                xl8Var.l0 = null;
                xl8Var.m0 = null;
                xl8Var.n0 = null;
                xl8Var.o0 = null;
                xl8Var.p0 = im1Var3;
                xl8Var.q0 = zq5Var37;
                xl8Var.r0 = b86Var3;
                xl8Var.s0 = zq5Var23;
                xl8Var.t0 = zq5Var36;
                xl8Var.u0 = null;
                xl8Var.v0 = null;
                xl8Var.w0 = null;
                xl8Var.x0 = z8;
                xl8Var.z0 = 5;
                if (rr5.x0(px1Var, nj8Var, xl8Var) == obj3) {
                    return obj3;
                }
                zq5Var41 = zq5Var23;
                zq5Var42 = zq5Var21;
                zq5Var43 = zq5Var38;
                im1Var6 = im1Var3;
                zq5Var42.setValue(ek1Var);
                im1 im1Var92 = im1Var6;
                l(im1Var92, zq5Var37, b86Var3, zq5Var41, zq5Var43, zq5Var36);
                return dj9Var;
            }
            boolean z11 = xl8Var.x0;
            hc6 hc6Var6 = xl8Var.w0;
            byte[] bArr8 = xl8Var.v0;
            i1a i1aVar7 = xl8Var.u0;
            zq5 zq5Var61 = xl8Var.t0;
            zq5Var35 = xl8Var.s0;
            b86 b86Var10 = xl8Var.r0;
            zq5 zq5Var62 = xl8Var.q0;
            im1Var5 = xl8Var.p0;
            zq5 zq5Var63 = xl8Var.o0;
            a86 a86Var11 = xl8Var.n0;
            a86 a86Var12 = xl8Var.m0;
            zq5 zq5Var64 = xl8Var.l0;
            Context context7 = xl8Var.k0;
            zq5 zq5Var65 = xl8Var.j0;
            zq5 zq5Var66 = xl8Var.i0;
            zq5 zq5Var67 = xl8Var.h0;
            try {
                x32.R(obj6);
                z7 = z11;
                ar1Var2 = ar1Var4;
                dj9Var = dj9Var2;
                bArr4 = bArr8;
                zq5Var31 = zq5Var62;
                zq5Var32 = zq5Var61;
                b86Var5 = b86Var10;
                zq5Var34 = zq5Var63;
                a86Var3 = a86Var12;
                zq5Var11 = zq5Var64;
                zq5Var33 = zq5Var65;
                zq5Var10 = zq5Var66;
                zq5Var9 = zq5Var67;
                hc6Var2 = hc6Var6;
                obj5 = obj7;
                i1aVar = i1aVar7;
                a86Var4 = a86Var11;
                context4 = context7;
            } catch (Throwable th7) {
                th = th7;
                z7 = z11;
                ar1Var2 = ar1Var4;
                dj9Var = dj9Var2;
                bArr4 = bArr8;
                zq5Var31 = zq5Var62;
                zq5Var32 = zq5Var61;
                b86Var5 = b86Var10;
                zq5Var34 = zq5Var63;
                a86Var3 = a86Var12;
                zq5Var11 = zq5Var64;
                zq5Var33 = zq5Var65;
                zq5Var10 = zq5Var66;
                zq5Var9 = zq5Var67;
                hc6Var2 = hc6Var6;
                obj5 = obj7;
                i1aVar = i1aVar7;
                a86Var4 = a86Var11;
                context4 = context7;
                tg7Var = new tg7(th);
                if (tg7Var instanceof tg7) {
                }
                dr1 dr1Var222 = (dr1) tg7Var;
                Object obj9222 = obj5;
                zq5Var9.setValue(null);
                if (!hc6Var2.a) {
                }
            }
            try {
                tg7Var = (dr1) obj6;
            } catch (Throwable th8) {
                th = th8;
                tg7Var = new tg7(th);
                if (tg7Var instanceof tg7) {
                }
                dr1 dr1Var2222 = (dr1) tg7Var;
                Object obj92222 = obj5;
                zq5Var9.setValue(null);
                if (!hc6Var2.a) {
                }
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            dr1 dr1Var22222 = (dr1) tg7Var;
            Object obj922222 = obj5;
            zq5Var9.setValue(null);
            if (!hc6Var2.a) {
                zq5Var33.setValue(null);
                return dj9Var;
            }
            Bitmap bitmap3 = dr1Var22222 != null ? dr1Var22222.a : null;
            if (bitmap3 != null) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap3.getHeight() * bitmap3.getRowBytes());
                bitmap3.copyPixelsToBuffer(byteBufferAllocate);
                byte[] bArrArray = byteBufferAllocate.array();
                int i4 = i1aVar.a * i1aVar.b;
                byte[] bArr9 = new byte[i4];
                int i5 = 0;
                while (i5 < i4) {
                    bArr9[i5] = (byte) Math.min(bArrArray[(i5 % i1aVar.a) + (bitmap3.getRowBytes() * (i5 / i1aVar.a))] & 255, i1aVar.f[i5] & 255);
                    i5++;
                    bArrArray = bArrArray;
                }
                a86Var5 = a86Var4;
                zq5Var22 = zq5Var11;
                a86Var6 = a86Var3;
                z5 = z7;
                bArr = bArr4;
                b86Var3 = b86Var5;
                zq5Var26 = zq5Var32;
                zq5Var21 = zq5Var33;
                im1Var3 = im1Var5;
                zq5Var24 = zq5Var10;
                zq5Var23 = zq5Var35;
                ar1Var3 = ar1Var2;
                obj3 = obj922222;
                zq5Var25 = zq5Var31;
                bArr2 = bArr9;
                zq5Var16 = zq5Var34;
            } else {
                if ((dr1Var22222 != null ? dr1Var22222.b : null) != cr1.X && !z7) {
                    zq5Var33.setValue(null);
                    n(R.string.poster_se_failed, context4);
                    return dj9Var;
                }
                n(R.string.poster_se_no_person_colour, context4);
                ar1 ar1Var5 = ar1Var2;
                zq5Var11.setValue(ar1Var5);
                zq5 zq5Var68 = zq5Var10;
                zq5Var25 = zq5Var31;
                bArr2 = null;
                zq5Var22 = zq5Var11;
                zq5Var24 = zq5Var68;
                a86Var5 = a86Var4;
                a86Var6 = a86Var3;
                z5 = z7;
                b86Var3 = b86Var5;
                zq5Var26 = zq5Var32;
                zq5Var16 = zq5Var34;
                zq5Var21 = zq5Var33;
                im1Var3 = im1Var5;
                zq5Var23 = zq5Var35;
                obj3 = obj922222;
                ar1Var3 = ar1Var5;
                bArr = bArr4;
            }
            if (bArr2 != null) {
                zq5Var22.setValue(ar1Var3);
                zq5Var21.setValue(new Float(0.5f));
                px1 px1Var5 = w32.a;
                ht6 ht6Var = new ht6(i1aVar, a86Var6, a86Var5, null, (byte) 15);
                xl8Var.h0 = null;
                xl8Var.i0 = zq5Var24;
                xl8Var.j0 = zq5Var21;
                xl8Var.k0 = null;
                xl8Var.l0 = null;
                xl8Var.m0 = null;
                xl8Var.n0 = null;
                xl8Var.o0 = zq5Var16;
                xl8Var.p0 = im1Var3;
                xl8Var.q0 = zq5Var25;
                xl8Var.r0 = b86Var3;
                xl8Var.s0 = zq5Var23;
                xl8Var.t0 = zq5Var26;
                xl8Var.u0 = i1aVar;
                xl8Var.v0 = bArr;
                xl8Var.w0 = null;
                xl8Var.x0 = z5;
                xl8Var.z0 = 4;
                Object objX04 = rr5.x0(px1Var5, ht6Var, xl8Var);
                if (objX04 == obj3) {
                    return obj3;
                }
                b86Var6 = b86Var3;
                i1aVar3 = i1aVar;
                zq5Var40 = zq5Var25;
                zq5Var38 = zq5Var24;
                zq5Var39 = zq5Var16;
                obj6 = objX04;
                bArr2 = (byte[]) obj6;
                bArr5 = bArr;
                i1aVar = i1aVar3;
                b86Var3 = b86Var6;
                z8 = z5;
                zq5Var36 = zq5Var26;
                zq5Var37 = zq5Var40;
                i1aVar.a(bArr5);
                bArr2.getClass();
                i1aVar.e = bArr2;
                px1Var = w32.a;
                ek1Var = null;
                nj8Var = new nj8(i1aVar, zq5Var39, ek1Var, (byte) 3);
                xl8Var.h0 = null;
                xl8Var.i0 = zq5Var38;
                xl8Var.j0 = zq5Var21;
                xl8Var.k0 = null;
                xl8Var.l0 = null;
                xl8Var.m0 = null;
                xl8Var.n0 = null;
                xl8Var.o0 = null;
                xl8Var.p0 = im1Var3;
                xl8Var.q0 = zq5Var37;
                xl8Var.r0 = b86Var3;
                xl8Var.s0 = zq5Var23;
                xl8Var.t0 = zq5Var36;
                xl8Var.u0 = null;
                xl8Var.v0 = null;
                xl8Var.w0 = null;
                xl8Var.x0 = z8;
                xl8Var.z0 = 5;
                if (rr5.x0(px1Var, nj8Var, xl8Var) == obj3) {
                }
            } else {
                byte[] bArr10 = bArr;
                z8 = z5;
                zq5Var36 = zq5Var26;
                zq5Var37 = zq5Var25;
                zq5Var38 = zq5Var24;
                zq5Var39 = zq5Var16;
                bArr5 = bArr10;
                i1aVar.a(bArr5);
                bArr2.getClass();
                i1aVar.e = bArr2;
                px1Var = w32.a;
                ek1Var = null;
                nj8Var = new nj8(i1aVar, zq5Var39, ek1Var, (byte) 3);
                xl8Var.h0 = null;
                xl8Var.i0 = zq5Var38;
                xl8Var.j0 = zq5Var21;
                xl8Var.k0 = null;
                xl8Var.l0 = null;
                xl8Var.m0 = null;
                xl8Var.n0 = null;
                xl8Var.o0 = null;
                xl8Var.p0 = im1Var3;
                xl8Var.q0 = zq5Var37;
                xl8Var.r0 = b86Var3;
                xl8Var.s0 = zq5Var23;
                xl8Var.t0 = zq5Var36;
                xl8Var.u0 = null;
                xl8Var.v0 = null;
                xl8Var.w0 = null;
                xl8Var.x0 = z8;
                xl8Var.z0 = 5;
                if (rr5.x0(px1Var, nj8Var, xl8Var) == obj3) {
                }
            }
        }
        zq5 zq5Var69 = zq5Var20;
        zq5Var9 = zq5Var19;
        zq5Var12 = zq5Var69;
        zq5 zq5Var70 = zq5Var18;
        ar1Var2 = ar1Var4;
        ll8Var = (ll8) obj2;
        zq5Var14 = zq5Var70;
        boolean z12 = z4;
        obj = obj7;
        i1aVar = i1aVar2;
        z3 = z12;
        zq5Var13 = zq5Var17;
        dj9Var = dj9Var2;
        if (ll8Var != ll8.X) {
        }
    }

    public static final void n(int i2, Context context) {
        Toast.makeText(context, i2, 0).show();
    }

    public static final void o(final int i2, float f2, h13 h13Var, f13 f13Var, lf1 lf1Var, final int i3) {
        final f13 f13Var2;
        final h13 h13Var2;
        final float f3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(868385175);
        int i4 = (b33Var.e(i2) ? 4 : 2) | i3 | (b33Var.d(f2) ? 32 : 16);
        if ((i3 & 3072) == 0) {
            i4 |= b33Var.i(f13Var) ? 2048 : 1024;
        }
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            f72.p(un9.i(i2, b33Var), fo0.o(k75.m0(100.0f * f2), "%"), f2, true, h13Var, f13Var, b33Var, ((i4 << 3) & 896) | 27648 | ((i4 << 6) & 458752), 0);
            f3 = f2;
            h13Var2 = h13Var;
            f13Var2 = f13Var;
        } else {
            f13Var2 = f13Var;
            h13Var2 = h13Var;
            f3 = f2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: rl8
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    yd5.o(i2, f3, h13Var2, f13Var2, (lf1) obj, o42.t0(i3 | 1));
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:186:0x07ae A[PHI: r0 r1
      0x07ae: PHI (r0v3 boolean) = 
      (r0v4 boolean)
      (r0v5 boolean)
      (r0v6 boolean)
      (r0v7 boolean)
      (r0v8 boolean)
      (r0v9 boolean)
      (r0v10 boolean)
      (r0v12 boolean)
     binds: [B:61:0x025a, B:183:0x079e, B:168:0x0709, B:160:0x06b2, B:131:0x0517, B:123:0x04b0, B:111:0x043d, B:104:0x03c5] A[DONT_GENERATE, DONT_INLINE]
      0x07ae: PHI (r1v2 byte) = (r1v3 byte), (r1v4 byte), (r1v5 byte), (r1v6 byte), (r1v7 byte), (r1v8 byte), (r1v9 byte), (r1v11 byte) binds: [B:61:0x025a, B:183:0x079e, B:168:0x0709, B:160:0x06b2, B:131:0x0517, B:123:0x04b0, B:111:0x043d, B:104:0x03c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(yz7 yz7Var, lf1 lf1Var, int i2) {
        int i3;
        byte b2;
        b33 b33Var;
        pj8 pj8Var;
        pj8 pj8Var2;
        String str;
        Object obj;
        String strT0;
        boolean z2;
        zq5 zq5Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1553555712);
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? b33Var2.g(yz7Var) : b33Var2.i(yz7Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) b33Var2.k(ch.b);
            bq bqVarD = y76.D(context);
            aj0 aj0Var = bqVarD.e;
            pj8 pj8VarV1 = aj0Var.v1(ff9.a, b33Var2, 0);
            jm8 jm8Var = ye9.j0;
            String str2 = (String) pj8VarV1.getValue();
            jm8Var.getClass();
            ye9 ye9VarJ = jm8.j(str2);
            pj8 pj8VarV12 = aj0Var.v1(ff9.b, b33Var2, 0);
            pj8 pj8VarV13 = aj0Var.v1(ff9.c, b33Var2, 0);
            pj8 pj8VarV14 = aj0Var.v1(ff9.d, b33Var2, 0);
            pj8 pj8VarV15 = aj0Var.v1(ff9.e, b33Var2, 0);
            pj8 pj8VarV16 = aj0Var.v1(ff9.f, b33Var2, 0);
            pj8 pj8VarV17 = aj0Var.v1(ff9.g, b33Var2, 0);
            Object objP = b33Var2.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = fo0.i(0, b33Var2);
            }
            b86 b86Var = (b86) objP;
            int iH = b86Var.h();
            int iOrdinal = ye9VarJ.ordinal();
            String str3 = ye9VarJ.X;
            List list = ye9VarJ.h0;
            boolean zE = b33Var2.e(iOrdinal) | b33Var2.e(iH);
            Object objP2 = b33Var2.P();
            if (zE || objP2 == obj2) {
                pj8Var = pj8VarV15;
                pj8Var2 = pj8VarV16;
                Object string = context.getApplicationContext().getSharedPreferences("lyrics_secrets", 0).getString("key_".concat(str3), "");
                objP2 = string == null ? "" : string;
                b33Var2.k0(objP2);
            } else {
                pj8Var = pj8VarV15;
                pj8Var2 = pj8VarV16;
            }
            String str4 = (String) objP2;
            Iterator it = rp8.r0((String) pj8VarV13.getValue(), new char[]{'\n'}).iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    obj = null;
                    break;
                }
                Object next = it.next();
                str = null;
                Iterator it2 = it;
                if (zp8.N((String) next, str3.concat("="), false)) {
                    obj = next;
                    break;
                }
                it = it2;
            }
            String str5 = (String) obj;
            if (str5 != null) {
                strT0 = rp8.t0('=', str5, str5);
            } else {
                strT0 = (String) i81.L0(list);
                if (strT0 == null) {
                    strT0 = "";
                }
            }
            Object objP3 = b33Var2.P();
            if (objP3 == obj2) {
                objP3 = n62.N(str);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var2 = (zq5) objP3;
            String strI = un9.i(R.string.lyrics_tr_not_set, b33Var2);
            String str6 = strT0;
            ll5 ll5VarE0 = rr5.e0(st3.N(l68.c, st3.E(b33Var2), false, 14), yz7Var.a.h);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarE0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, ka1VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            am7.j(Integer.valueOf(R.string.lyrics_tr_group_provider), 0.0f, rw.Y(-210428277, new kq6((Object) ye9VarJ, (Object) zq5Var2, (Object) pj8VarV12, (Object) strI, (byte) 22), b33Var2), b33Var2, 384);
            am7.j(Integer.valueOf(R.string.lyrics_tr_group_key), 0.0f, rw.Y(562182146, new kx3((Object) str4, (Object) strI, (Object) ye9VarJ, (Object) str6, (Object) zq5Var2, (Object) pj8VarV17, (byte) 10), b33Var2), b33Var2, 384);
            pj8 pj8Var3 = pj8Var;
            pj8 pj8Var4 = pj8Var2;
            am7.j(Integer.valueOf(R.string.lyrics_tr_group_mode), 0.0f, rw.Y(-1261005117, new nq((Object) ye9VarJ, (Object) pj8VarV14, (Object) zq5Var2, (Object) pj8Var3, (Object) pj8Var4, (byte) 19), b33Var2), b33Var2, 384);
            d6.j(b33Var2, l68.h(il5.b, 16.0f));
            b33Var2.q(true);
            Object objP4 = b33Var2.P();
            byte b3 = 18;
            if (objP4 == obj2) {
                objP4 = new xm8(zq5Var2, b3);
                b33Var2.k0(objP4);
            }
            f13 f13Var = (f13) objP4;
            String str7 = (String) zq5Var2.getValue();
            if (str7 != null) {
                int iHashCode2 = str7.hashCode();
                se9 se9Var = se9.X;
                switch (iHashCode2) {
                    case -2022018614:
                        z2 = false;
                        b2 = 6;
                        if (!str7.equals("mode_info")) {
                            b33Var2.b0(-581492990);
                            b33Var2.q(z2);
                            b33Var = b33Var2;
                            break;
                        } else {
                            b33Var2.b0(-1681358955);
                            i(f13Var, b33Var2, 6);
                            b33Var2.q(false);
                            b33Var = b33Var2;
                            break;
                        }
                    case -1613589672:
                        z2 = false;
                        b2 = 6;
                        if (str7.equals("language")) {
                            b33Var2.b0(-1681336742);
                            String strI2 = un9.i(R.string.lyrics_tr_language, b33Var2);
                            List list2 = re9.a;
                            ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                            Iterator it3 = list2.iterator();
                            while (it3.hasNext()) {
                                arrayList.add((String) ((g76) it3.next()).X);
                            }
                            String strA = (String) pj8Var4.getValue();
                            if (rp8.e0(strA)) {
                                List list3 = re9.a;
                                String language = Locale.getDefault().getLanguage();
                                language.getClass();
                                String country = Locale.getDefault().getCountry();
                                country.getClass();
                                strA = re9.a(language, country);
                            }
                            oq6 oq6Var = new oq6((byte) 20);
                            boolean zI = b33Var2.i(aj0Var);
                            Object objP5 = b33Var2.P();
                            if (zI || objP5 == obj2) {
                                objP5 = new sf4(aj0Var, b2);
                                b33Var2.k0(objP5);
                            }
                            s22.c(strI2, arrayList, strA, oq6Var, (h13) objP5, f13Var, null, b33Var2, 196608, 64);
                            b33Var2.q(false);
                            b33Var = b33Var2;
                            break;
                        }
                        break;
                    case -987494927:
                        z2 = false;
                        b2 = 6;
                        if (str7.equals("provider")) {
                            b33Var2.b0(-1681439368);
                            String strI3 = un9.i(R.string.lyrics_tr_provider, b33Var2);
                            List listS1 = i81.s1(ye9.p0);
                            oq6 oq6Var2 = new oq6((byte) 16);
                            boolean zI2 = b33Var2.i(aj0Var) | b33Var2.g(pj8VarV13);
                            Object objP6 = b33Var2.P();
                            if (zI2 || objP6 == obj2) {
                                objP6 = new yy4(aj0Var, pj8VarV13, (byte) 1);
                                b33Var2.k0(objP6);
                            }
                            s22.c(strI3, listS1, ye9VarJ, oq6Var2, (h13) objP6, f13Var, null, b33Var2, 196608, 64);
                            b33Var2.q(false);
                            b33Var = b33Var2;
                            break;
                        }
                        break;
                    case -979805852:
                        z2 = false;
                        b2 = 6;
                        if (str7.equals("prompt")) {
                            b33Var2.b0(-582460221);
                            boolean zE2 = b33Var2.e(((se9) pj8VarV14.getValue()).ordinal());
                            Object objP7 = b33Var2.P();
                            if (zE2 || objP7 == obj2) {
                                sy5 sy5Var = bqVarD.c;
                                sy5Var.getClass();
                                ry5 ry5VarA = sy5Var.a();
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                ry5VarA.c(15L, timeUnit);
                                ry5VarA.d(20L, timeUnit);
                                new sy5(ry5VarA);
                                ry5 ry5VarA2 = sy5Var.a();
                                ry5VarA2.c(30L, timeUnit);
                                ry5VarA2.d(90L, timeUnit);
                                ry5VarA2.e(30L, timeUnit);
                                new sy5(ry5VarA2);
                                ry5 ry5VarA3 = sy5Var.a();
                                ry5VarA3.c(30L, timeUnit);
                                ry5VarA3.d(120L, timeUnit);
                                ry5VarA3.e(30L, timeUnit);
                                new sy5(ry5VarA3);
                                o32.e(new n15((byte) 18));
                                Pattern pattern = ig5.c;
                                k02.v("application/json");
                                y34 y34Var = new y34();
                                s22.b0(y34Var, "type", "object");
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                c44 c44VarB = i34.b("array");
                                c44VarB.getClass();
                                y34 y34Var2 = new y34();
                                s22.b0(y34Var2, "type", "string");
                                y34Var.b(new x34(linkedHashMap), "properties");
                                ArrayList arrayList2 = new ArrayList();
                                c44 c44VarB2 = i34.b("lines");
                                c44VarB2.getClass();
                                arrayList2.add(c44VarB2);
                                y34Var.b(new w24(arrayList2), "required");
                                s22.Z(y34Var, "additionalProperties", Boolean.FALSE);
                                y34Var.a();
                                se9 se9Var2 = (se9) pj8VarV14.getValue();
                                se9Var2.getClass();
                                objP7 = se9Var2 == se9Var ? "You translate song lyrics into {language}.\nTranslate every line so it reads naturally and could be sung, keeping the meaning, the mood and the images.\nKeep names, places and made-up words as they are.\nLine N of your answer is the translation of line N of the input.\nReturn exactly {count} lines, never merge or split lines, and add no notes.\nAnswer only with JSON: {\"lines\": [\"...\"]}." : "You write how song lyrics are pronounced, using the script of {language}.\nDo not translate: write the sound of each line as a speaker of {language} would spell it.\nLine N of your answer is the pronunciation of line N of the input.\nReturn exactly {count} lines, never merge or split lines, and add no notes.\nAnswer only with JSON: {\"lines\": [\"...\"]}.";
                                b33Var2.k0(objP7);
                            }
                            String str8 = (String) objP7;
                            String strI4 = un9.i(R.string.lyrics_tr_prompt, b33Var2);
                            String str9 = (String) pj8Var3.getValue();
                            if (rp8.e0(str9)) {
                                str9 = str8;
                            }
                            boolean zI3 = b33Var2.i(aj0Var) | b33Var2.g(str8);
                            Object objP8 = b33Var2.P();
                            if (zI3 || objP8 == obj2) {
                                objP8 = new rm8((Object) aj0Var, (Object) str8, (byte) 21);
                                b33Var2.k0(objP8);
                            }
                            h13 h13Var = (h13) objP8;
                            e86 e86Var = di3.a;
                            f13 f13Var2 = null;
                            hl3 hl3VarF = wl1.f(null, "edit");
                            if (rp8.e0((String) pj8Var3.getValue())) {
                                b33Var2.b0(-581905539);
                            } else {
                                b33Var2.b0(-581967383);
                                boolean zI4 = b33Var2.i(aj0Var);
                                Object objP9 = b33Var2.P();
                                if (zI4 || objP9 == obj2) {
                                    objP9 = new w68(aj0Var, zq5Var2, (byte) 1);
                                    b33Var2.k0(objP9);
                                }
                                f13Var2 = (f13) objP9;
                            }
                            b33Var2.q(false);
                            s22.g(strI4, str9, h13Var, f13Var, hl3VarF, null, false, 12, null, f13Var2, null, null, null, b33Var2, 113249280, 0, 31328);
                            b33 b33Var3 = b33Var2;
                            b33Var3.q(false);
                            b33Var = b33Var3;
                            break;
                        }
                        break;
                    case -444441273:
                        z2 = false;
                        b2 = 6;
                        if (str7.equals("model_custom")) {
                            b33Var2.b0(-1681384148);
                            String strI5 = un9.i(R.string.lyrics_tr_model, b33Var2);
                            boolean zG = b33Var2.g(pj8VarV13) | b33Var2.e(ye9VarJ.ordinal()) | b33Var2.i(aj0Var);
                            Object objP10 = b33Var2.P();
                            if (zG || objP10 == obj2) {
                                objP10 = new zu7((Object) aj0Var, (Object) ye9VarJ, (Object) pj8VarV13, (byte) 16);
                                b33Var2.k0(objP10);
                            }
                            e86 e86Var2 = di3.a;
                            s22.g(strI5, str6, (h13) objP10, f13Var, wl1.f(null, "discover_tune"), null, false, 0, null, null, null, null, null, b33Var2, 3072, 0, 32736);
                            b33 b33Var4 = b33Var2;
                            b33Var4.q(false);
                            b33Var = b33Var4;
                            break;
                        }
                        break;
                    case 106079:
                        z2 = false;
                        b2 = 6;
                        if (str7.equals("key")) {
                            b33Var2.b0(-1681412497);
                            String strI6 = un9.i(ye9VarJ == ye9.m0 ? R.string.lyrics_tr_deepl_key : R.string.lyrics_tr_key, b33Var2);
                            boolean zI5 = b33Var2.i(context) | b33Var2.e(ye9VarJ.ordinal());
                            Object objP11 = b33Var2.P();
                            if (zI5 || objP11 == obj2) {
                                objP11 = new zu7((Object) context, (Object) ye9VarJ, (Object) b86Var, (byte) 15);
                                b33Var2.k0(objP11);
                            }
                            e86 e86Var3 = di3.a;
                            s22.g(strI6, str4, (h13) objP11, f13Var, wl1.f(null, "key"), null, false, 0, new k54(0, 7, 0, 123), null, null, null, null, b33Var2, 805309440, 0, 32224);
                            b33 b33Var5 = b33Var2;
                            b33Var5.q(false);
                            b33Var = b33Var5;
                            break;
                        }
                        break;
                    case 116079:
                        if (!str7.equals("url")) {
                            b2 = 6;
                            z2 = false;
                            b33Var2.b0(-581492990);
                            b33Var2.q(z2);
                            b33Var = b33Var2;
                            break;
                        } else {
                            b33Var2.b0(-1681420430);
                            String strI7 = un9.i(R.string.lyrics_tr_base_url, b33Var2);
                            String str10 = (String) pj8VarV12.getValue();
                            boolean zI6 = b33Var2.i(aj0Var);
                            Object objP12 = b33Var2.P();
                            if (zI6 || objP12 == obj2) {
                                objP12 = new sf4(aj0Var, (byte) 7);
                                b33Var2.k0(objP12);
                            }
                            e86 e86Var4 = di3.a;
                            b2 = 6;
                            s22.g(strI7, str10, (h13) objP12, f13Var, wl1.f(str, "link"), null, false, 0, new k54(0, 5, 0, 123), null, null, null, null, b33Var2, 805309440, 0, 32224);
                            b33 b33Var6 = b33Var2;
                            b33Var6.q(false);
                            b33Var = b33Var6;
                            break;
                        }
                    case 3288564:
                        if (!str7.equals("keys")) {
                            z2 = false;
                            b2 = 6;
                            b33Var2.b0(-581492990);
                            b33Var2.q(z2);
                            b33Var = b33Var2;
                            break;
                        } else {
                            b33Var2.b0(-1681422127);
                            f(f13Var, b33Var2, 6);
                            b33Var2.q(false);
                            b2 = 6;
                            b33Var = b33Var2;
                            break;
                        }
                    case 3357091:
                        if (str7.equals("mode")) {
                            b33Var2.b0(-1681370904);
                            String strI8 = un9.i(R.string.lyrics_tr_mode, b33Var2);
                            List listZ = r55.Z(se9Var, se9.Y);
                            se9 se9Var3 = (se9) pj8VarV14.getValue();
                            oq6 oq6Var3 = new oq6((byte) 19);
                            boolean zI7 = b33Var2.i(aj0Var);
                            Object objP13 = b33Var2.P();
                            if (zI7 || objP13 == obj2) {
                                objP13 = new sf4(aj0Var, (byte) 9);
                                b33Var2.k0(objP13);
                            }
                            s22.c(strI8, listZ, se9Var3, oq6Var3, (h13) objP13, f13Var, null, b33Var2, 196656, 64);
                            b33Var2.q(false);
                            b2 = 6;
                            b33Var = b33Var2;
                            break;
                        }
                        z2 = false;
                        b2 = 6;
                        b33Var2.b0(-581492990);
                        b33Var2.q(z2);
                        b33Var = b33Var2;
                        break;
                    case 104069929:
                        if (str7.equals("model")) {
                            b33Var2.b0(-583703104);
                            String strI9 = un9.i(R.string.lyrics_tr_custom, b33Var2);
                            String strI10 = un9.i(R.string.lyrics_tr_model, b33Var2);
                            ArrayList arrayListA1 = i81.a1(strI9, list);
                            String str11 = list.contains(str6) ? str6 : str;
                            if (str11 == null) {
                                str11 = strI9;
                            }
                            oq6 oq6Var4 = new oq6((byte) 17);
                            boolean zG2 = b33Var2.g(strI9) | b33Var2.g(pj8VarV13) | b33Var2.e(ye9VarJ.ordinal()) | b33Var2.i(aj0Var);
                            Object objP14 = b33Var2.P();
                            if (zG2 || objP14 == obj2) {
                                Object aaVar = new aa(strI9, zq5Var2, aj0Var, ye9VarJ, pj8VarV13);
                                zq5Var = zq5Var2;
                                b33Var2.k0(aaVar);
                                objP14 = aaVar;
                            } else {
                                zq5Var = zq5Var2;
                            }
                            h13 h13Var2 = (h13) objP14;
                            Object objP15 = b33Var2.P();
                            if (objP15 == obj2) {
                                objP15 = new xm8(zq5Var, (byte) 19);
                                b33Var2.k0(objP15);
                            }
                            s22.c(strI10, arrayListA1, str11, oq6Var4, h13Var2, (f13) objP15, null, b33Var2, 196608, 64);
                            b33Var2.q(false);
                            b2 = 6;
                            b33Var = b33Var2;
                            break;
                        }
                        z2 = false;
                        b2 = 6;
                        b33Var2.b0(-581492990);
                        b33Var2.q(z2);
                        b33Var = b33Var2;
                        break;
                    case 1811342943:
                        if (str7.equals("formality")) {
                            b33Var2.b0(-1681378456);
                            String strI11 = un9.i(R.string.lyrics_tr_formality, b33Var2);
                            List listS12 = i81.s1(bu1.Z);
                            bu1 bu1Var = (bu1) pj8VarV17.getValue();
                            oq6 oq6Var5 = new oq6((byte) 18);
                            boolean zI8 = b33Var2.i(aj0Var);
                            Object objP16 = b33Var2.P();
                            if (zI8 || objP16 == obj2) {
                                objP16 = new sf4(aj0Var, (byte) 8);
                                b33Var2.k0(objP16);
                            }
                            s22.c(strI11, listS12, bu1Var, oq6Var5, (h13) objP16, f13Var, null, b33Var2, 196608, 64);
                            b33Var2.q(false);
                            b2 = 6;
                            b33Var = b33Var2;
                            break;
                        }
                        z2 = false;
                        b2 = 6;
                        b33Var2.b0(-581492990);
                        b33Var2.q(z2);
                        b33Var = b33Var2;
                        break;
                    default:
                        z2 = false;
                        b2 = 6;
                        b33Var2.b0(-581492990);
                        b33Var2.q(z2);
                        b33Var = b33Var2;
                        break;
                }
            }
        } else {
            b2 = 6;
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w80(yz7Var, i2, b2);
        }
    }

    public static final void q(aj0 aj0Var, ye9 ye9Var, pj8 pj8Var, String str) {
        List listR0 = rp8.r0((String) pj8Var.getValue(), new char[]{'\n'});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            String str2 = (String) obj;
            if (!rp8.e0(str2) && !zp8.N(str2, ye9Var.X.concat("="), false)) {
                arrayList.add(obj);
            }
        }
        aj0Var.c1(ff9.c, i81.Q0(i81.a1(ye9Var.X + "=" + rp8.D0(str).toString(), arrayList), "\n", null, null, null, 62));
    }

    public static void r(int[] iArr, int[] iArr2, int[] iArr3, int i2, int i3, int i4) {
        int i5 = i4 - i3;
        int[] iArr4 = new int[i4];
        int i6 = 0;
        sd0.s(i4 > 0);
        sd0.s(i2 >= 0);
        if (i2 != 0) {
            for (int i7 = 0; i7 < i4; i7++) {
                iArr4[i7] = iArr[i7];
            }
            for (int i8 = 0; i8 < i2; i8++) {
                iArr4[i8] = sd0.n(iArr[i8], iArr3[i8]);
                int i9 = (i4 - i8) - 1;
                iArr4[i9] = sd0.n(iArr[i9], iArr3[i8]);
            }
            iArr = iArr4;
        }
        int i10 = (i4 << 7) + 1;
        int i11 = i4 & 1;
        if (i11 != 0) {
            int i12 = iArr[0];
            i10 += (i12 * i12) >> 9;
        }
        while (i11 < i4) {
            int i13 = iArr[i11];
            int i14 = i10 + ((i13 * i13) >> 9);
            int i15 = iArr[i11 + 1];
            i10 = i14 + ((i15 * i15) >> 9);
            i11 += 2;
        }
        int iC = (sd0.C(i10) - 20) / 2;
        if (iC > 0) {
            for (int i16 = 0; i16 < i4; i16++) {
                iArr4[i16] = sd0.t(iArr[i16], iC);
            }
        } else {
            iArr4 = iArr;
            iC = 0;
        }
        s55.J(iArr4, iArr4, iArr2, i5, i3 + 1);
        for (int i17 = 0; i17 <= i3; i17++) {
            int i18 = 0;
            for (int i19 = i17 + i5; i19 < i4; i19++) {
                i18 += iArr4[i19] * iArr4[i19 - i17];
            }
            iArr2[i17] = iArr2[i17] + i18;
        }
        int i20 = iC * 2;
        if (i20 <= 0) {
            iArr2[0] = iArr2[0] + ((int) (1 << (-i20)));
        }
        int i21 = iArr2[0];
        if (i21 < 268435456) {
            int iJ = 29 - sd0.j(i21);
            while (i6 <= i3) {
                iArr2[i6] = (int) (iArr2[i6] << iJ);
                i6++;
            }
            return;
        }
        if (i21 >= 536870912) {
            int i22 = i21 >= 1073741824 ? 2 : 1;
            while (i6 <= i3) {
                iArr2[i6] = iArr2[i6] >> i22;
                i6++;
            }
        }
    }

    public static final boolean s(qc7 qc7Var, long j2) {
        float f2 = qc7Var.a;
        float f3 = qc7Var.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        if (f2 > fIntBitsToFloat || fIntBitsToFloat > f3) {
            return false;
        }
        float f4 = qc7Var.b;
        float f5 = qc7Var.d;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        return f4 <= fIntBitsToFloat2 && fIntBitsToFloat2 <= f5;
    }

    public static final f13 t(h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        int iHashCode = Long.hashCode(b33Var.U);
        Context context = (Context) b33Var.k(ch.b);
        z23 z23VarL0 = oz.L0(b33Var);
        qn7 qn7Var = (qn7) b33Var.k(sn7.a);
        View view = (View) b33Var.k(ch.f);
        boolean zI = ((((i2 & 14) ^ 6) > 4 && b33Var.g(h13Var)) || (i2 & 6) == 4) | b33Var.i(context) | b33Var.i(z23VarL0) | b33Var.i(qn7Var) | b33Var.e(iHashCode) | b33Var.i(view);
        Object objP = b33Var.P();
        if (zI || objP == kf1.a) {
            om omVar = new om(context, h13Var, z23VarL0, qn7Var, iHashCode, view, (byte) 0);
            b33Var.k0(omVar);
            objP = omVar;
        }
        return (f13) objP;
    }

    public static bj1 u(aj0 aj0Var, lf1 lf1Var) {
        aj0Var.getClass();
        pj8 pj8VarV1 = aj0Var.v1(ij1.c, lf1Var, 0);
        pj8 pj8VarV12 = aj0Var.v1(ij1.d, lf1Var, 0);
        pj8 pj8VarV13 = aj0Var.v1(ij1.g, lf1Var, 0);
        b33 b33Var = (b33) lf1Var;
        boolean zH = b33Var.h(((Boolean) pj8VarV1.getValue()).booleanValue()) | b33Var.h(((Boolean) pj8VarV12.getValue()).booleanValue()) | b33Var.h(((Boolean) pj8VarV13.getValue()).booleanValue());
        Object objP = b33Var.P();
        if (zH || objP == kf1.a) {
            objP = new bj1(((Boolean) pj8VarV1.getValue()).booleanValue(), ((Boolean) pj8VarV12.getValue()).booleanValue(), ((Boolean) pj8VarV13.getValue()).booleanValue());
            b33Var.k0(objP);
        }
        return (bj1) objP;
    }

    public static ll5 v(ll5 ll5Var, f80 f80Var, f13 f13Var, h13 h13Var, f13 f13Var2, f13 f13Var3, f13 f13Var4, h13 h13Var2, h13 h13Var3, int i2) {
        f13 f13Var5 = (i2 & 32) != 0 ? null : f13Var4;
        h13 h13Var4 = (i2 & 64) != 0 ? null : h13Var2;
        ll5Var.getClass();
        f80Var.getClass();
        f13Var.getClass();
        h13Var.getClass();
        s08 s08Var = new s08(f13Var);
        ll5 ma3Var = il5.b;
        ll5 ll5VarC = ll5Var.c(h13Var4 != null ? C(ma3Var, h13Var4) : ma3Var).c(f13Var5 != null ? new oq3(s08Var, f13Var5) : ma3Var).c(f13Var3 != null ? new h08(s08Var, f13Var3) : ma3Var);
        if (f13Var2 != null) {
            ma3Var = new ma3(s08Var, f13Var2);
        }
        return ll5VarC.c(ma3Var).c(new d92(f80Var, s08Var, h13Var, h13Var4, s, h13Var3));
    }

    public static int w(Exception exc) {
        boolean zO0 = false;
        if (!(exc instanceof CameraAccessException)) {
            if (exc instanceof IllegalArgumentException) {
                return 7;
            }
            if (exc instanceof SecurityException) {
                return 8;
            }
            if (Build.VERSION.SDK_INT == 28) {
                if (exc instanceof RuntimeException) {
                    StackTraceElement[] stackTrace = ((RuntimeException) exc).getStackTrace();
                    stackTrace.getClass();
                    zO0 = tt3.o0(stackTrace.length == 0 ? null : stackTrace[0].getMethodName(), "_enableShutterSound");
                }
                if (zO0) {
                    return 10;
                }
            }
            Log.w("CXCP", "Unexpected throwable: " + exc);
            return 11;
        }
        CameraAccessException cameraAccessException = (CameraAccessException) exc;
        int reason = cameraAccessException.getReason();
        if (reason == 1) {
            return 3;
        }
        if (reason == 2) {
            return 6;
        }
        if (reason == 3) {
            return 0;
        }
        if (reason == 4) {
            return 1;
        }
        if (reason == 5) {
            return 2;
        }
        Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
        return 11;
    }

    public static final hl3 x() {
        hl3 hl3Var = F;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.AddCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 2.0f);
        w86VarD.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        w86VarD.l(4.48f, 10.0f, 10.0f, 10.0f);
        w86VarD.l(10.0f, -4.48f, 10.0f, -10.0f);
        w86VarD.k(17.52f, 2.0f, 12.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(16.0f, 13.0f);
        w86VarD.g(-3.0f);
        w86VarD.n(3.0f);
        w86VarD.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarD.l(-1.0f, -0.45f, -1.0f, -1.0f);
        w86VarD.n(-3.0f);
        w86VarD.h(8.0f, 13.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarD.l(0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.g(3.0f);
        w86VarD.h(11.0f, 8.0f);
        w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.l(1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.n(3.0f);
        w86VarD.g(3.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.l(-0.45f, 1.0f, -1.0f, 1.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        F = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 y() {
        hl3 hl3Var = G;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.ArrowForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(5.0f, 13.0f);
        w86Var.g(11.17f);
        w86Var.i(-4.88f, 4.88f);
        w86Var.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
        w86Var.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86Var.i(6.59f, -6.59f);
        w86Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86Var.i(-6.58f, -6.6f);
        w86Var.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86Var.h(16.17f, 11.0f);
        w86Var.f(5.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        G = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 z() {
        hl3 hl3Var = H;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.ClearAll", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(6.0f, 13.0f);
        w86Var.g(12.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.h(6.0f, 11.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        um2.x(w86Var, 4.0f, 17.0f, 12.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.h(4.0f, 15.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.c();
        w86Var.j(7.0f, 8.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(12.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.h(8.0f, 7.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        H = hl3VarD;
        return hl3VarD;
    }
}
