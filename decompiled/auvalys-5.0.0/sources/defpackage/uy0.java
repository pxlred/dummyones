package defpackage;

import android.util.SparseLongArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uy0 implements dr9, en2, fn2, z85 {
    public long X;
    public Object Y;

    public uy0(en2 en2Var, long j) {
        this.Y = en2Var;
        w02.A(en2Var.getPosition() >= j);
        this.X = j;
    }

    public static long B(uy0 uy0Var, long j, float f) {
        long jF = dy5.f(uy0Var.X, j);
        uy0Var.X = jF;
        float fD = ((q26) uy0Var.Y) == null ? dy5.d(jF) : Math.abs(uy0Var.C(jF));
        if (fD <= 0.0f || fD < f) {
            return 9205357640488583168L;
        }
        q26 q26Var = (q26) uy0Var.Y;
        long j2 = uy0Var.X;
        if (q26Var == null) {
            return dy5.e(uy0Var.X, dy5.g(dy5.b(j2, dy5.d(j2)), f));
        }
        float fC = uy0Var.C(j2) - (Math.signum(uy0Var.C(uy0Var.X)) * f);
        long j3 = uy0Var.X;
        q26 q26Var2 = (q26) uy0Var.Y;
        q26 q26Var3 = q26.Y;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (q26Var2 == q26Var3 ? j3 & 4294967295L : j3 >> 32));
        if (((q26) uy0Var.Y) == q26Var3) {
            return (Float.floatToRawIntBits(fC) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L);
        }
        return (Float.floatToRawIntBits(fC) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public ty0 A(boolean z) {
        double d;
        int i;
        double d2;
        int i2;
        int i3;
        gb0 gb0Var;
        double d3;
        int i4;
        double d4;
        jd1 jd1Var;
        long j = this.X;
        vn2 vn2Var = (vn2) this.Y;
        jd1 jd1Var2 = vn2Var.A;
        jd1 jd1Var3 = vn2Var.D;
        double d5 = vn2Var.G;
        double d6 = 0.0d;
        double dAtan2 = (d5 == 0.0d && vn2Var.H == 0.0d) ? 0.0d : Math.atan2(vn2Var.H, d5) / 6.283185307179586d;
        int i5 = jd1Var3.Y;
        int i6 = i5 * 12;
        float[] fArr = new float[i6];
        float[] fArr2 = new float[i6];
        int i7 = 0;
        while (i7 < i5) {
            int[] iArr = vn2Var.C.a;
            int i8 = iArr[i7];
            int i9 = i7 + 1;
            int i10 = i9 < i5 ? iArr[i9] : jd1Var2.Y;
            while (i8 < i10) {
                double d7 = d6;
                double dLog = (((Math.log(((float[]) jd1Var2.Z)[i8] / 440.0d) * 12.0d) / vn2.J) + 69.0d) - dAtan2;
                int iRound = (int) Math.round(dLog);
                int i11 = i7;
                double dCos = Math.cos((dLog - iRound) * 3.141592653589793d);
                long j2 = j;
                float fSqrt = (float) (Math.sqrt(((float[]) vn2Var.B.Z)[i8]) * dCos * dCos);
                int i12 = ((iRound % 12) + 12) % 12;
                double dJ = e32.J(dLog, 45.0d, 52.0d, 84.0d, 96.0d);
                if (dJ > d7) {
                    int i13 = (i11 * 12) + i12;
                    jd1Var = jd1Var2;
                    fArr[i13] = fArr[i13] + ((float) (fSqrt * dJ));
                } else {
                    jd1Var = jd1Var2;
                }
                double dJ2 = e32.J(dLog, 28.0d, 31.0d, 50.0d, 56.0d);
                if (dJ2 > d7) {
                    int i14 = (i11 * 12) + i12;
                    fArr2[i14] = fArr2[i14] + ((float) (fSqrt * dJ2));
                }
                i8++;
                i7 = i11;
                jd1Var2 = jd1Var;
                d6 = d7;
                j = j2;
            }
            i7 = i9;
        }
        long j3 = j;
        double d8 = d6;
        jd1 jd1Var4 = vn2Var.p;
        float[] fArrCopyOf = Arrays.copyOf((float[]) jd1Var4.Z, jd1Var4.Y);
        double d9 = vn2Var.b;
        double d10 = d9 / vn2Var.h;
        double d11 = (vn2Var.g / 2.0d) / d9;
        float[] fArrCopyOf2 = Arrays.copyOf((float[]) jd1Var3.Z, jd1Var3.Y);
        double d12 = vn2Var.c;
        double d13 = d12 / vn2Var.s;
        double d14 = (vn2Var.r / 2.0d) / d12;
        double d15 = vn2Var.f / vn2Var.a;
        int i15 = 12;
        int i16 = 0;
        xz0 xz0Var = new xz0(fArrCopyOf, d10, d11, fArr, fArr2, fArrCopyOf2, d13, d14, dAtan2, d15);
        int length = fArrCopyOf.length;
        if (length < ((int) (4.0d * d10))) {
            gb0Var = yd5.E(d15, 0.5d, 120.0d);
            i3 = 0;
            i = 12;
            i2 = 1;
            d = 100.0d;
        } else {
            int i17 = (int) (0.25d * d10);
            if (i17 < 1) {
                i17 = 1;
            }
            double[] dArr = new double[length + 1];
            int i18 = 0;
            while (i18 < length) {
                int i19 = i18 + 1;
                dArr[i19] = dArr[i18] + fArrCopyOf[i18];
                i18 = i19;
            }
            d = 100.0d;
            double[] dArr2 = new double[length];
            int i20 = 0;
            while (i20 < length) {
                int i21 = i20 - i17;
                if (i21 < 0) {
                    i21 = i16;
                }
                int i22 = i20 + i17 + 1;
                if (i22 > length) {
                    i22 = length;
                }
                double d16 = dArr[i22] - dArr[i21];
                int i23 = i22 - i21;
                int i24 = i15;
                double d17 = fArrCopyOf[i20] - (d16 / i23);
                if (d17 < d8) {
                    d17 = d8;
                }
                dArr2[i20] = d17;
                i20++;
                i15 = i24;
                i16 = 0;
            }
            int i25 = i15;
            double d18 = d8;
            for (int i26 = 0; i26 < length; i26++) {
                double d19 = dArr2[i26];
                d18 += d19 * d19;
            }
            double d20 = length;
            double dSqrt = Math.sqrt(d18 / d20);
            if (dSqrt < 1.0E-9d) {
                gb0Var = yd5.E(d15, 0.5d, 120.0d);
            } else {
                for (int i27 = 0; i27 < length; i27++) {
                    dArr2[i27] = dArr2[i27] / dSqrt;
                }
                double d21 = d10 * 60.0d;
                int i28 = (int) (d21 / 200.0d);
                if (i28 < 2) {
                    i28 = 2;
                }
                int i29 = (int) (d21 / 50.0d);
                int i30 = length / 2;
                if (i29 > i30) {
                    i29 = i30;
                }
                if (i29 <= i28 + 2) {
                    gb0Var = yd5.E(d15, 0.5d, 120.0d);
                } else {
                    double[] dArr3 = new double[i29 + 2];
                    int i31 = i28 - 1;
                    i = i25;
                    int i32 = i29 + 1;
                    if (i31 <= i32) {
                        while (true) {
                            double d22 = d8;
                            for (int i33 = i31; i33 < length; i33++) {
                                d22 = (dArr2[i33] * dArr2[i33 - i31]) + d22;
                            }
                            d2 = d20;
                            dArr3[i31] = d22 / (length - i31);
                            if (i31 == i32) {
                                break;
                            }
                            i31++;
                            d20 = d2;
                        }
                    } else {
                        d2 = d20;
                    }
                    double d23 = d8;
                    for (int i34 = 0; i34 < length; i34++) {
                        double d24 = dArr2[i34];
                        d23 = (d24 * d24) + d23;
                    }
                    double d25 = d23 / d2;
                    int i35 = -1;
                    if (i28 <= i29) {
                        double d26 = Double.NEGATIVE_INFINITY;
                        while (true) {
                            double dLog2 = Math.log((d21 / i28) / 115.0d) / Math.log(2.0d);
                            double dExp = dArr3[i28] * Math.exp((((-0.5d) * dLog2) * dLog2) / 0.81d);
                            if (dExp > d26) {
                                i35 = i28;
                                d26 = dExp;
                            }
                            if (i28 == i29) {
                                break;
                            }
                            i28++;
                        }
                    }
                    double d27 = dArr3[i35 - 1];
                    double d28 = dArr3[i35];
                    double d29 = dArr3[i35 + 1];
                    double d30 = (d27 - (d28 * 2.0d)) + d29;
                    double dZ = i35 + (d30 < d8 ? v62.z(((d27 - d29) * 0.5d) / d30, -0.5d, 0.5d) : d8);
                    double d31 = d21 / dZ;
                    if (d25 > d8) {
                        int i36 = ((dArr3[i35] / d25) > 0.08d ? 1 : ((dArr3[i35] / d25) == 0.08d ? 0 : -1));
                    }
                    double[] dArr4 = new double[length];
                    int[] iArr2 = new int[length];
                    for (int i37 = 0; i37 < length; i37++) {
                        iArr2[i37] = -1;
                    }
                    int i38 = (int) (dZ / 2.0d);
                    int i39 = i38 < 1 ? 1 : i38;
                    int i40 = (int) (dZ * 2.0d);
                    int i41 = i40 + 1;
                    double[] dArr5 = new double[i41];
                    int i42 = 0;
                    while (i42 < i41) {
                        double[] dArr6 = dArr4;
                        int[] iArr3 = iArr2;
                        if (i42 == 0) {
                            d3 = d8;
                        } else {
                            double dLog3 = Math.log(i42 / dZ);
                            d3 = dLog3 * 100.0d * dLog3;
                        }
                        dArr5[i42] = d3;
                        i42++;
                        dArr4 = dArr6;
                        iArr2 = iArr3;
                    }
                    double[] dArr7 = dArr4;
                    int[] iArr4 = iArr2;
                    for (int i43 = 0; i43 < length; i43++) {
                        int i44 = i43 - i40;
                        if (i44 < 0) {
                            i44 = 0;
                        }
                        double d32 = d8;
                        int i45 = -1;
                        for (int i46 = i43 - i39; i46 >= i44; i46--) {
                            double d33 = dArr7[i46] - dArr5[i43 - i46];
                            if (i45 < 0 || d33 > d32) {
                                i45 = i46;
                                d32 = d33;
                            }
                        }
                        dArr7[i43] = dArr2[i43] + ((i45 < 0 || d32 <= d8) ? d8 : d32);
                        if (i45 < 0 || d32 <= d8) {
                            i45 = -1;
                        }
                        iArr4[i43] = i45;
                    }
                    int i47 = length - 1;
                    i2 = 1;
                    int i48 = (length - ((int) dZ)) - 1;
                    if (i48 < 0) {
                        i48 = 0;
                    }
                    double d34 = Double.NEGATIVE_INFINITY;
                    while (i48 < length) {
                        double d35 = dArr7[i48];
                        if (d35 > d34) {
                            i47 = i48;
                            d34 = d35;
                        }
                        i48++;
                    }
                    ArrayList arrayList = new ArrayList();
                    while (i47 >= 0) {
                        arrayList.add(Integer.valueOf(i47));
                        i47 = iArr4[i47];
                    }
                    Collections.reverse(arrayList);
                    if (arrayList.size() < 4) {
                        gb0Var = yd5.E(d15, 60.0d / v62.z(d31, 50.0d, 200.0d), d31);
                        i3 = 0;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        double d36 = dZ / d10;
                        i3 = 0;
                        double dDoubleValue = (((Number) arrayList.get(0)).doubleValue() / d10) + d11;
                        ArrayList arrayList3 = new ArrayList();
                        while (true) {
                            dDoubleValue -= d36;
                            if (dDoubleValue <= 0.02d) {
                                break;
                            }
                            arrayList3.add(Double.valueOf(dDoubleValue));
                        }
                        Collections.reverse(arrayList3);
                        n81.v0(arrayList2, arrayList3);
                        Iterator it = arrayList.iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            it.next().getClass();
                            arrayList2.add(Double.valueOf((((Number) r7).intValue() / d10) + d11));
                        }
                        double dDoubleValue2 = ((Number) i81.R0(arrayList2)).doubleValue();
                        while (true) {
                            dDoubleValue2 += d36;
                            if (dDoubleValue2 >= d15 - 0.02d) {
                                break;
                            }
                            arrayList2.add(Double.valueOf(dDoubleValue2));
                        }
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it2 = arrayList2.iterator();
                        it2.getClass();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            next.getClass();
                            double dDoubleValue3 = ((Number) next).doubleValue();
                            if (arrayList4.isEmpty() || dDoubleValue3 - ((Number) i81.R0(arrayList4)).doubleValue() > d36 / 3.0d) {
                                arrayList4.add(Double.valueOf(dDoubleValue3));
                            }
                        }
                        double[] dArr8 = new double[arrayList4.size()];
                        int size = arrayList4.size();
                        int i49 = 0;
                        int i50 = 0;
                        while (i50 < size) {
                            Object obj = arrayList4.get(i50);
                            i50++;
                            dArr8[i49] = ((Number) obj).doubleValue();
                            i49++;
                        }
                        gb0Var = new gb0(dArr8, d31);
                    }
                }
            }
            i2 = 1;
            i = i25;
            i3 = 0;
        }
        x01 x01Var = new x01();
        y01 y01Var = new y01();
        y01Var.c = x01Var;
        dg2 dg2Var = f17.r0;
        y01Var.d = dg2Var;
        int iA = dg2Var.a() * 12;
        y01Var.a = iA + 1;
        y01Var.b = iA;
        int iA2 = dg2Var.a() * 12;
        double[][] dArr9 = new double[iA2][];
        int i51 = i3;
        while (true) {
            int i52 = 3;
            if (i51 >= iA2) {
                break;
            }
            int iA3 = i51 / ((dg2) y01Var.d).a();
            dg2 dg2Var2 = (dg2) y01Var.d;
            f17 f17Var = (f17) dg2Var2.get(i51 % dg2Var2.a());
            x01 x01Var2 = (x01) y01Var.c;
            double[] dArr10 = new double[i];
            int[] iArr5 = f17Var.Y;
            int length2 = iArr5.length;
            int i53 = i3;
            while (i53 < length2) {
                int i54 = iArr5[i53];
                if (i54 == 0) {
                    x01Var2.getClass();
                    d4 = 1.5d;
                } else if (i53 == i52) {
                    x01Var2.getClass();
                    d4 = 0.6d;
                } else {
                    d4 = 1.0d;
                }
                x01Var2.getClass();
                int i55 = iA3;
                int i56 = i2;
                while (true) {
                    int iRound2 = ((i55 + i54) + ((int) Math.round((Math.log(i56) * 12.0d) / Math.log(2.0d)))) % 12;
                    dArr10[iRound2] = dArr10[iRound2] + d4;
                    d4 *= 0.6d;
                    if (i56 != 6) {
                        i56++;
                    }
                }
                i53++;
                iA3 = i55;
                i52 = 3;
            }
            double dS0 = rt.s0(dArr10);
            double[] dArr11 = new double[12];
            for (int i57 = 0; i57 < 12; i57++) {
                dArr11[i57] = dArr10[i57] - dS0;
            }
            double d37 = d8;
            int i58 = 0;
            for (int i59 = 12; i58 < i59; i59 = 12) {
                double d38 = dArr11[i58];
                d37 += d38 * d38;
                i58++;
            }
            double dSqrt2 = Math.sqrt(d37);
            if (dSqrt2 > 1.0E-12d) {
                i4 = 12;
                for (int i60 = 0; i60 < 12; i60++) {
                    dArr11[i60] = dArr11[i60] / dSqrt2;
                }
            } else {
                i4 = 12;
            }
            dArr9[i51] = dArr11;
            i51++;
            i = i4;
            i3 = 0;
        }
        y01Var.e = dArr9;
        eq eqVarJ = y01Var.j(xz0Var, gb0Var.a);
        long j4 = (long) (xz0Var.g * 1000.0d);
        y44 y44Var = (y44) eqVarJ.h0;
        List<g76> list = (List) eqVarJ.Z;
        ty0 ty0Var = new ty0(3, j4, y44Var, list, k75.l0(xz0Var.f * d), gb0Var.b, (List) eqVarJ.Y);
        if (j3 == 0 && !z) {
            return ty0Var;
        }
        int i61 = z ? 0 : 3;
        long j5 = j4 + j3;
        ArrayList arrayList5 = new ArrayList(j81.r0(list, 10));
        for (g76 g76Var : list) {
            arrayList5.add(new g76(Long.valueOf(((Number) g76Var.X).longValue() + j3), (y44) g76Var.Y));
        }
        List<z01> list2 = ty0Var.g;
        ArrayList arrayList6 = new ArrayList(j81.r0(list2, 10));
        for (z01 z01Var : list2) {
            arrayList6.add(z01.a(z01Var, z01Var.a + j3, z01Var.b + j3, 4));
        }
        return ty0.a(ty0Var, i61, j5, arrayList5, arrayList6, 52);
    }

    public float C(long j) {
        return Float.intBitsToFloat((int) (((q26) this.Y) == q26.Y ? j >> 32 : j & 4294967295L));
    }

    public void D(int i, float[] fArr) {
        fArr.getClass();
        vn2 vn2Var = (vn2) this.Y;
        vn2Var.f += i;
        vn2Var.d.d(fArr, i, new un2(vn2Var, (byte) 0));
    }

    @Override // defpackage.fn2
    public vc9 E(int i, int i2) {
        return ((fn2) this.Y).E(i, i2);
    }

    public i93 F() {
        tl2 tl2Var = new tl2((byte) 1);
        while (true) {
            String strD = ((lg0) this.Y).D(this.X);
            this.X -= strD.length();
            if (strD.length() == 0) {
                return tl2Var.k();
            }
            int iB0 = rp8.b0(strD, ':', 1, 4);
            if (iB0 != -1) {
                tl2Var.i(strD.substring(0, iB0), strD.substring(iB0 + 1));
            } else if (strD.charAt(0) == ':') {
                tl2Var.i("", strD.substring(1));
            } else {
                tl2Var.i("", strD);
            }
        }
    }

    public void G(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.Y;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        if (j2 == -9223372036854775807L || j > j2) {
            sparseLongArray.put(i, j);
            if (j2 == -9223372036854775807L || j2 == this.X) {
                String str = ao9.a;
                if (sparseLongArray.size() == 0) {
                    ju1.p();
                    return;
                }
                long jMin = Long.MAX_VALUE;
                for (int i2 = 0; i2 < sparseLongArray.size(); i2++) {
                    jMin = Math.min(jMin, sparseLongArray.valueAt(i2));
                }
                this.X = jMin;
            }
        }
    }

    @Override // defpackage.fn2
    public void H(ht7 ht7Var) {
        ((fn2) this.Y).H(new fj8(this, ht7Var, ht7Var));
    }

    @Override // defpackage.dr9
    public void a(vq9 vq9Var) {
        ((i58) this.Y).f.execute(new vl5((Object) this, (Object) vq9Var, (byte) 13));
    }

    @Override // defpackage.dr9
    public void c(int i, int i2) {
        ((i58) this.Y).f.execute(new gp5((byte) 1, i, i2, this));
    }

    @Override // defpackage.z85
    public cg6 d() {
        return cg6.d;
    }

    @Override // defpackage.dr9
    public void e(long j, boolean z) {
        if (j == 0) {
            ((i58) this.Y).l = true;
        }
        this.X = j;
        ((i58) this.Y).f.execute(new hp5(this, j, z, (byte) 1));
    }

    @Override // defpackage.en2
    public long f() {
        return ((en2) this.Y).f() - this.X;
    }

    @Override // defpackage.en2
    public long getPosition() {
        return ((en2) this.Y).getPosition() - this.X;
    }

    @Override // defpackage.dr9
    public void h(float f) {
        ((i58) this.Y).f.execute(new fp5(this, f, (byte) 1));
    }

    @Override // defpackage.en2
    public boolean i(byte[] bArr, int i, int i2, boolean z) {
        return ((en2) this.Y).i(bArr, 0, i2, z);
    }

    @Override // defpackage.en2
    public boolean k(int i, boolean z) {
        return ((en2) this.Y).k(i, true);
    }

    @Override // defpackage.en2
    public boolean l(byte[] bArr, int i, int i2, boolean z) {
        return ((en2) this.Y).l(bArr, i, i2, z);
    }

    @Override // defpackage.en2
    public long m() {
        return ((en2) this.Y).m() - this.X;
    }

    @Override // defpackage.en2
    public void n(int i) {
        ((en2) this.Y).n(i);
    }

    @Override // defpackage.z85
    public long o() {
        return this.X;
    }

    @Override // defpackage.en2
    public int p(int i) {
        return ((en2) this.Y).p(i);
    }

    @Override // defpackage.fn2
    public void r() {
        ((fn2) this.Y).r();
    }

    @Override // defpackage.wr1
    public int read(byte[] bArr, int i, int i2) {
        return ((en2) this.Y).read(bArr, i, i2);
    }

    @Override // defpackage.en2
    public void readFully(byte[] bArr, int i, int i2) {
        ((en2) this.Y).readFully(bArr, i, i2);
    }

    @Override // defpackage.en2
    public int t(byte[] bArr, int i, int i2) {
        return ((en2) this.Y).t(bArr, i, i2);
    }

    @Override // defpackage.dr9
    public void u() {
        ((i58) this.Y).f.execute(new zm2((Object) this, (byte) 26));
    }

    @Override // defpackage.en2
    public void v() {
        ((en2) this.Y).v();
    }

    @Override // defpackage.en2
    public void w(int i) {
        ((en2) this.Y).w(i);
    }

    @Override // defpackage.en2
    public void z(byte[] bArr, int i, int i2) {
        ((en2) this.Y).z(bArr, i, i2);
    }

    public /* synthetic */ uy0(q26 q26Var, int i) {
        this(0L, (i & 1) != 0 ? null : q26Var);
    }

    public /* synthetic */ uy0(long j, Object obj) {
        this.X = j;
        this.Y = obj;
    }

    public uy0(int i, long j) {
        this.X = j;
        this.Y = new vn2(i);
    }

    public uy0(long j, q26 q26Var) {
        this.Y = q26Var;
        this.X = j;
    }

    @Override // defpackage.z85
    public void b(cg6 cg6Var) {
    }
}
