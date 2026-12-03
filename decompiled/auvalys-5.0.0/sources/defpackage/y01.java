package defpackage;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y01 {
    public static final double[] f = {1.0d, 1.0d, 0.4d, 0.25d, 0.3d, 0.12d, 0.15d, 0.1d, 0.05d};
    public int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;

    /* JADX WARN: Illegal instructions before constructor call */
    public y01(Bitmap bitmap, Matrix matrix) {
        int[] iArr = new int[bitmap.getHeight() * bitmap.getWidth()];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        this(bitmap, matrix, iArr);
    }

    public static final boolean b(ArrayList arrayList, y01 y01Var, py0 py0Var, double[] dArr, double d, boolean z, int i) {
        if (i < 0 || i >= arrayList.size()) {
            return false;
        }
        int i2 = ((int[]) arrayList.get(i))[2];
        int i3 = y01Var.b;
        dg2 dg2Var = (dg2) y01Var.d;
        return i2 != i3 && h(py0Var, dArr, d, z, new py0(i2 / dg2Var.a(), (f17) dg2Var.get(i2 % dg2Var.a()), -1));
    }

    public static void c(ArrayList arrayList, xz0 xz0Var, double d) {
        int i;
        z01 z01Var;
        long j;
        int i2;
        long j2;
        ArrayList arrayList2 = arrayList;
        int iMax = 0;
        while (iMax < arrayList2.size()) {
            Object obj = arrayList2.get(iMax);
            obj.getClass();
            z01 z01Var2 = (z01) obj;
            long j3 = z01Var2.b;
            long j4 = z01Var2.a;
            py0 py0Var = z01Var2.c;
            if (py0Var == null) {
                iMax++;
            } else {
                int i3 = 12;
                double[] dArr = new double[12];
                int length = xz0Var.c.length;
                int i4 = 0;
                while (i4 < length) {
                    double dA = xz0Var.a(i4) * 1000.0d;
                    if (dA >= j4 && dA < j3) {
                        int i5 = 0;
                        while (i5 < i3) {
                            dArr[i5] = dArr[i5] + xz0Var.b[(i4 * 12) + i5];
                            i5++;
                            iMax = iMax;
                            i3 = 12;
                        }
                    }
                    i4++;
                    iMax = iMax;
                    i3 = 12;
                }
                int i6 = iMax;
                double dA1 = rt.a1(dArr);
                int i7 = i6 + 1;
                boolean z = ((double) (j3 - j4)) <= (2.2d * d) * 1000.0d;
                iMax = i7;
                if (d(arrayList2, py0Var, dArr, dA1, z, i7)) {
                    arrayList2 = arrayList;
                    i = iMax;
                } else {
                    i = i6 - 1;
                    arrayList2 = arrayList;
                    if (!d(arrayList2, py0Var, dArr, dA1, z, i)) {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    if (i == iMax) {
                        Object obj2 = arrayList2.get(iMax);
                        obj2.getClass();
                        z01Var = (z01) obj2;
                        j2 = z01Var2.a;
                        j = 0;
                        i2 = 6;
                    } else {
                        iMax = i6 - 1;
                        Object obj3 = arrayList2.get(iMax);
                        obj3.getClass();
                        z01Var = (z01) obj3;
                        j = z01Var2.b;
                        i2 = 5;
                        j2 = 0;
                    }
                    arrayList2.set(iMax, z01.a(z01Var, j2, j, i2));
                    arrayList2.remove(i6);
                    iMax = Math.max(0, i6 - 1);
                }
            }
        }
    }

    public static final boolean d(ArrayList arrayList, py0 py0Var, double[] dArr, double d, boolean z, int i) {
        if (i < 0 || i >= arrayList.size() || ((z01) arrayList.get(i)).c == null) {
            return false;
        }
        py0 py0Var2 = new py0(py0Var.a, py0Var.b, -1);
        py0 py0Var3 = ((z01) arrayList.get(i)).c;
        py0Var3.getClass();
        return h(py0Var2, dArr, d, z, new py0(py0Var3.a, py0Var3.b, -1));
    }

    public static double[] e(double[] dArr) {
        double dS0 = rt.s0(dArr);
        double[] dArr2 = new double[12];
        for (int i = 0; i < 12; i++) {
            dArr2[i] = dArr[i] - dS0;
        }
        double d = 0.0d;
        for (int i2 = 0; i2 < 12; i2++) {
            double d2 = dArr2[i2];
            d += d2 * d2;
        }
        double dSqrt = Math.sqrt(d);
        double dA1 = rt.a1(dArr);
        if (dA1 <= 1.0E-9d || dSqrt < dA1 * 1.0E-6d) {
            return null;
        }
        for (int i3 = 0; i3 < 12; i3++) {
            dArr2[i3] = dArr2[i3] / dSqrt;
        }
        return dArr2;
    }

    public static boolean h(py0 py0Var, double[] dArr, double d, boolean z, py0 py0Var2) {
        int i;
        int i2 = py0Var2.a;
        int i3 = py0Var.a;
        if (i2 != i3 && d > 0.0d) {
            double d2 = dArr[i2];
            double d3 = dArr[i3];
            if (d2 >= d * 0.25d) {
                Set setH1 = rt.h1(py0Var.a());
                Set setH12 = rt.h1(py0Var2.a());
                Set set = setH1;
                if ((set instanceof Collection) && set.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = set.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (setH12.contains(Integer.valueOf(((Number) it.next()).intValue())) && (i = i + 1) < 0) {
                            r55.k0();
                            throw null;
                        }
                    }
                }
                boolean z2 = z && ((d2 >= d3 && i >= 2) || d2 >= 1.5d * d3);
                boolean z3 = !setH1.contains(Integer.valueOf(i2)) && setH12.containsAll(setH1) && d2 >= d3 * 0.8d;
                if (z2 || z3) {
                    return true;
                }
            }
        }
        return false;
    }

    public int a(long j) {
        int i = this.a + 1;
        long[] jArr = (long[]) this.c;
        int length = jArr.length;
        if (i > length) {
            int i2 = length * 2;
            long[] jArr2 = new long[i2];
            int[] iArr = new int[i2];
            rt.z0(jArr, jArr2, 0, 0, jArr.length);
            rt.A0(0, 0, 14, (int[]) this.d, iArr);
            this.c = jArr2;
            this.d = iArr;
        }
        int i3 = this.a;
        this.a = i3 + 1;
        int[] iArr2 = (int[]) this.e;
        int length2 = iArr2.length;
        if (this.b >= length2) {
            int i4 = length2 * 2;
            iArr2 = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                iArr2[i5] = i6;
                i5 = i6;
            }
            rt.A0(0, 0, 14, (int[]) this.e, iArr2);
            this.e = iArr2;
        }
        int[] iArr3 = iArr2;
        int i7 = this.b;
        this.b = iArr2[i7];
        long[] jArr3 = (long[]) this.c;
        jArr3[i3] = j;
        ((int[]) this.d)[i3] = i7;
        iArr3[i7] = i3;
        while (i3 > 0) {
            int i8 = ((i3 + 1) >> 1) - 1;
            if (tt3.t0(jArr3[i8], j) <= 0) {
                break;
            }
            m(i8, i3);
            i3 = i8;
        }
        return i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jd1 f(TypedArray typedArray, Resources.Theme theme, String str, int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        jd1 jd1Var;
        Object obj = null;
        byte b = 0;
        if (qp8.e((XmlPullParser) this.c, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 < 28 || i2 > 31) {
                try {
                    jd1Var = jd1.i(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
                } catch (Exception e) {
                    Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                    jd1Var = null;
                }
                if (jd1Var == null) {
                    jd1Var = new jd1(obj, b, b);
                }
            } else {
                jd1Var = new jd1(obj, typedValue.data, b);
            }
        }
        n(typedArray.getChangingConfigurations());
        return jd1Var;
    }

    public float g(TypedArray typedArray, String str, int i, float f2) {
        if (qp8.e((XmlPullParser) this.c, str)) {
            f2 = typedArray.getFloat(i, f2);
        }
        n(typedArray.getChangingConfigurations());
        return f2;
    }

    public double[] i(y44 y44Var, boolean z) {
        dg2 dg2Var = (dg2) this.d;
        int i = this.a;
        double[] dArr = new double[i];
        int i2 = i - 1;
        for (int i3 = 0; i3 < i2; i3++) {
            Map map = g54.a;
            char[] cArr = np5.a;
            int iD = np5.d((i3 / dg2Var.a()) - y44Var.a);
            f17 f17Var = (f17) dg2Var.get(i3 % dg2Var.a());
            boolean z2 = y44Var.b;
            f17Var.getClass();
            dArr[i3] = ((double[]) q65.h0(f17Var, z2 ? g54.b : g54.a))[iD];
        }
        dArr[this.b] = 0.3d;
        double dA1 = z ? rt.a1(dArr) : 1.0d;
        double[] dArr2 = new double[i];
        for (int i4 = 0; i4 < i; i4++) {
            dArr2[i4] = Math.log(dArr[i4] / dA1);
        }
        return dArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:214:0x045a, code lost:
    
        defpackage.qi0.n("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x045d, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x082c  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x098c A[LOOP:44: B:462:0x0986->B:464:0x098c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x09c4 A[LOOP:45: B:466:0x09c2->B:467:0x09c4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:470:0x09e2 A[LOOP:46: B:469:0x09e0->B:470:0x09e2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0a2a  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0bd0 A[LOOP:51: B:537:0x0bc9->B:539:0x0bd0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0bf2  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0c1c  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0cd4  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0d09  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0d2e  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0d30  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0d60  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0d82  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x0874 A[EDGE_INSN: B:703:0x0874->B:422:0x0874 BREAK  A[LOOP:35: B:374:0x0765->B:705:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:745:0x0be5 A[EDGE_INSN: B:745:0x0be5->B:540:0x0be5 BREAK  A[LOOP:51: B:537:0x0bc9->B:539:0x0bd0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:746:0x0cc7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public eq j(xz0 xz0Var, double[] dArr) {
        int i;
        int i2;
        int i3;
        int size;
        int[][] iArr;
        Object obj;
        Object next;
        int i4;
        int[] iArr2;
        double[] dArr2;
        ArrayList arrayList;
        int iMax;
        Iterator it;
        int size2;
        int i5;
        int size3;
        int i6;
        ArrayList arrayList2;
        int size4;
        int i7;
        ArrayList arrayList3;
        Iterator it2;
        os3 os3Var;
        long jC;
        int i8;
        boolean z;
        int i9;
        int i10;
        os3 os3Var2;
        Object next2;
        Integer num;
        y44 y44Var;
        double d;
        int i11;
        Object next3;
        int i12;
        double[] dArr3;
        int i13;
        py0 py0Var;
        py0 py0Var2;
        boolean z2;
        int i14;
        int i15;
        int i16;
        double d2;
        double[][] dArr4;
        double[] dArr5;
        double[] dArr6;
        int i17;
        double d3;
        int i18;
        int i19;
        double d4;
        boolean z3;
        int i20;
        double d5;
        int i21;
        int i22;
        int i23;
        float[] fArr;
        y01 y01Var = this;
        int i24 = y01Var.a;
        x01 x01Var = (x01) y01Var.c;
        int i25 = y01Var.b;
        dg2 dg2Var = (dg2) y01Var.d;
        float[] fArr2 = xz0Var.b;
        float[] fArr3 = xz0Var.a;
        float[] fArr4 = xz0Var.c;
        double d6 = xz0Var.g;
        ArrayList arrayList4 = new ArrayList();
        for (double d7 : dArr) {
            if (d7 < d6 - 0.05d) {
                arrayList4.add(Double.valueOf(d7));
            }
        }
        ArrayList arrayList5 = new ArrayList(arrayList4);
        if (arrayList5.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            if (((Number) arrayList5.get(0)).doubleValue() > 0.05d) {
            }
            int size5 = arrayList5.size();
            i2 = size5 + 1;
            double[] dArr7 = new double[i2];
            i3 = 0;
            while (i3 < i2) {
                float[] fArr5 = fArr2;
                dArr7[i3] = i3 < arrayList5.size() ? ((Number) arrayList5.get(i3)).doubleValue() : d6;
                i3++;
                fArr2 = fArr5;
            }
            float[] fArr6 = fArr2;
            size = arrayList5.size();
            if (size != 0 || fArr4.length == 0) {
                ge2 ge2Var = ge2.X;
                return new eq(ge2Var, ge2Var, (Object) null, (byte) 15);
            }
            double[][] dArr8 = new double[size][];
            for (int i26 = 0; i26 < size; i26++) {
                dArr8[i26] = new double[12];
            }
            double[][] dArr9 = new double[size][];
            int i27 = 0;
            while (i27 < size) {
                dArr9[i27] = new double[12];
                i27++;
                dArr8 = dArr8;
            }
            double[][] dArr10 = dArr8;
            double[] dArr11 = new double[size];
            double[] dArr12 = new double[size];
            float[] fArrCopyOf = Arrays.copyOf(fArr4, fArr4.length);
            if (fArrCopyOf.length > 1) {
                Arrays.sort(fArrCopyOf);
            }
            double d8 = fArrCopyOf[fArr4.length / 2];
            if (d8 < 1.0E-12d) {
                d8 = 1.0E-12d;
            }
            int[] iArr3 = new int[size];
            int[] iArr4 = new int[size];
            int length = fArr4.length;
            int i28 = 0;
            while (true) {
                double d9 = d8;
                if (i28 >= length) {
                    break;
                }
                double dA = xz0Var.a(i28);
                if (dA < dArr7[0] || dA >= dArr7[size5]) {
                    i21 = -1;
                } else {
                    int i29 = size5 - 1;
                    int i30 = 0;
                    while (i30 < i29) {
                        int i31 = ((i30 + i29) + 1) >>> 1;
                        if (dArr7[i31] <= dA) {
                            i30 = i31;
                        } else {
                            i29 = i31 - 1;
                        }
                    }
                    i21 = i30;
                }
                if (i21 >= 0) {
                    i23 = i28;
                    int i32 = i21;
                    fArr = fArr3;
                    double dMin = Math.min(dA - dArr7[i21], dArr7[i21 + 1] - dA);
                    if (dMin < 0.0d) {
                        dMin = 0.0d;
                    }
                    double d10 = dMin + 0.02d;
                    int i33 = 0;
                    while (i33 < 12) {
                        double[] dArr13 = dArr10[i32];
                        int i34 = (i23 * 12) + i33;
                        int i35 = length;
                        double d11 = d10;
                        dArr13[i33] = (fArr[i34] * d11) + dArr13[i33];
                        double[] dArr14 = dArr9[i32];
                        dArr14[i33] = (fArr6[i34] * d11) + dArr14[i33];
                        i33++;
                        length = i35;
                        d10 = d11;
                    }
                    i22 = length;
                    double d12 = d10;
                    double d13 = dArr11[i32];
                    double d14 = fArr4[i23];
                    dArr11[i32] = (d12 * d14) + d13;
                    dArr12[i32] = dArr12[i32] + d12;
                    iArr4[i32] = iArr4[i32] + 1;
                    if (d14 < d9 * 0.02d) {
                        iArr3[i32] = iArr3[i32] + 1;
                    }
                } else {
                    i22 = length;
                    i23 = i28;
                    fArr = fArr3;
                }
                i28 = i23 + 1;
                d8 = d9;
                length = i22;
                fArr3 = fArr;
            }
            float[] fArr7 = fArr3;
            int i36 = 0;
            while (true) {
                if (i36 >= size) {
                    break;
                }
                double d15 = dArr12[i36];
                if (d15 > 0.0d) {
                    dArr11[i36] = dArr11[i36] / d15;
                } else {
                    int iB = v62.B((int) ((((dArr7[i36] + dArr7[i36 + 1]) * 0.5d) - xz0Var.e) * xz0Var.d), 0, fArr4.length - 1);
                    int i37 = 0;
                    while (i37 < 12) {
                        int i38 = (iB * 12) + i37;
                        int i39 = i37;
                        dArr10[i36][i39] = fArr7[i38];
                        dArr9[i36][i39] = fArr6[i38];
                        i37 = i39 + 1;
                        iB = iB;
                    }
                    dArr11[i36] = fArr4[iB];
                }
                i36++;
            }
            Double[] dArr15 = new Double[size];
            for (int i40 = 0; i40 < size; i40++) {
                dArr15[i40] = Double.valueOf(dArr11[i40]);
            }
            Double[] dArr16 = dArr15;
            if (dArr16.length > 1) {
                Arrays.sort(dArr16);
            }
            List listAsList = Arrays.asList(dArr15);
            listAsList.getClass();
            double dDoubleValue = ((Number) listAsList.get(size / 2)).doubleValue();
            double d16 = dDoubleValue >= 1.0E-12d ? dDoubleValue : 1.0E-12d;
            double[][] dArr17 = new double[size][];
            for (int i41 = 0; i41 < size; i41++) {
                dArr17[i41] = new double[i24];
            }
            int i42 = 0;
            while (i42 < size) {
                double[] dArrE = e(dArr10[i42]);
                double[] dArr18 = dArr9[i42];
                dArr18.getClass();
                if (dArr18.length == 0) {
                    ju1.p();
                    return null;
                }
                double d17 = dArr18[0];
                int length2 = dArr18.length - 1;
                if (1 <= length2) {
                    dArr5 = dArrE;
                    dArr6 = dArr7;
                    i17 = size;
                    double dMax = d17;
                    int i43 = 1;
                    while (true) {
                        dMax = Math.max(dMax, dArr18[i43]);
                        if (i43 == length2) {
                            break;
                        }
                        i43++;
                    }
                    d17 = dMax;
                } else {
                    dArr5 = dArrE;
                    dArr6 = dArr7;
                    i17 = size;
                }
                boolean z4 = d17 > 0.0d && rt.a1(dArr9[i42]) > rt.a1(dArr10[i42]) * 0.05d;
                int i44 = i24 - 1;
                int i45 = 0;
                while (i45 < i44) {
                    int iA = i45 / dg2Var.a();
                    if (dArr5 != null) {
                        double[] dArr19 = ((double[][]) y01Var.e)[i45];
                        i19 = i42;
                        d4 = 0.0d;
                        for (int i46 = 0; i46 < 12; i46++) {
                            d4 = (dArr5[i46] * dArr19[i46]) + d4;
                        }
                    } else {
                        i19 = i42;
                        d4 = 0.0d;
                    }
                    if (z4) {
                        x01Var.getClass();
                        double[] dArr20 = dArr9[i19];
                        int iA2 = i45 / dg2Var.a();
                        int[] iArr5 = ((f17) dg2Var.get(i45 % dg2Var.a())).Y;
                        int length3 = iArr5.length;
                        z3 = z4;
                        double d18 = 0.0d;
                        int i47 = 0;
                        while (i47 < length3) {
                            int i48 = iArr5[i47];
                            if (i48 == 0) {
                                i20 = length3;
                                d5 = 1.0d;
                            } else {
                                i20 = length3;
                                d5 = i47 == 1 ? 0.8d : i47 == 2 ? 0.6d : 0.5d;
                            }
                            double d19 = (d5 * dArr20[(iA2 + i48) % 12]) / d17;
                            if (d19 > d18) {
                                d18 = d19;
                            }
                            i47++;
                            length3 = i20;
                        }
                        d4 = ((d18 - 0.5d) * 0.22d) + d4;
                    } else {
                        z3 = z4;
                    }
                    dArr17[i19][i45] = d4 + x01Var.a[i45 % dg2Var.a()];
                    i45++;
                    i42 = i19;
                    z4 = z3;
                }
                int i49 = i42;
                boolean z5 = dArr11[i49] < d16 * 0.02d || dArr5 == null || ((i18 = iArr4[i49]) > 0 && iArr3[i49] * 2 > i18);
                double[] dArr21 = dArr17[i49];
                if (z5) {
                    d3 = 3.0d;
                } else {
                    x01Var.getClass();
                    d3 = 0.18d;
                }
                dArr21[i25] = d3;
                i42 = i49 + 1;
                dArr7 = dArr6;
                size = i17;
            }
            double[] dArr22 = dArr7;
            int i50 = size;
            double[] dArr23 = new double[i24];
            int i51 = 0;
            while (i51 < i24) {
                dArr23[i51] = Math.log(i51 == i25 ? 0.3d : f[i51 % dg2Var.a()]);
                i51++;
            }
            int[] iArrO = y01Var.o(dArr17, null, new t0(dArr23, (byte) 22));
            int length4 = iArrO.length;
            double[][] dArr24 = new double[24][];
            int i52 = 0;
            while (i52 < 24) {
                dArr24[i52] = y01Var.i(new y44(i52 % 12, i52 >= 12), false);
                i52++;
            }
            int length5 = iArrO.length;
            int i53 = 0;
            while (true) {
                if (i53 >= length5) {
                    i53 = -1;
                    break;
                }
                if (iArrO[i53] != i25) {
                    break;
                }
                i53++;
            }
            int length6 = iArrO.length - 1;
            if (length6 >= 0) {
                while (true) {
                    int i54 = length6 - 1;
                    if (iArrO[length6] != i25) {
                        break;
                    }
                    if (i54 < 0) {
                        break;
                    }
                    length6 = i54;
                }
                length6 = -1;
            } else {
                length6 = -1;
            }
            double[][] dArr25 = new double[length4][];
            int i55 = 0;
            loop20: while (true) {
                f17 f17Var = f17.i0;
                f17 f17Var2 = f17.h0;
                if (i55 >= length4) {
                    x01 x01Var2 = x01Var;
                    double[][] dArr26 = dArr25;
                    double[] dArr27 = dArr26[0];
                    double[] dArrCopyOf = Arrays.copyOf(dArr27, dArr27.length);
                    int[][] iArr6 = new int[length4][];
                    for (int i56 = 0; i56 < length4; i56++) {
                        iArr6[i56] = new int[24];
                    }
                    int i57 = 1;
                    while (true) {
                        if (i57 >= length4) {
                            break;
                        }
                        int i58 = 0;
                        for (int i59 = 1; i59 < 24; i59++) {
                            if (dArrCopyOf[i59] > dArrCopyOf[i58]) {
                                i58 = i59;
                            }
                        }
                        double[] dArr28 = new double[24];
                        double[] dArr29 = dArrCopyOf;
                        int i60 = 0;
                        for (int i61 = 24; i60 < i61; i61 = 24) {
                            double d20 = dArr29[i60];
                            double d21 = dArr29[i58];
                            x01Var2.getClass();
                            double d22 = d21 - 24.0d;
                            if (d20 >= d22) {
                                dArr28[i60] = d20 + dArr26[i57][i60];
                                iArr6[i57][i60] = i60;
                            } else {
                                dArr28[i60] = d22 + dArr26[i57][i60];
                                iArr6[i57][i60] = i58;
                            }
                            i60++;
                        }
                        i57++;
                        dArrCopyOf = dArr28;
                    }
                    double[] dArr30 = dArrCopyOf;
                    int[] iArr7 = new int[length4];
                    os3 os3Var3 = (os3) rt.L0(dArr30).iterator();
                    if (os3Var3.Z) {
                        Object next4 = os3Var3.next();
                        if (os3Var3.Z) {
                            double d23 = dArr30[((Number) next4).intValue()];
                            while (true) {
                                Object next5 = os3Var3.next();
                                iArr = iArr6;
                                Object obj2 = next4;
                                double d24 = dArr30[((Number) next5).intValue()];
                                if (Double.compare(d23, d24) < 0) {
                                    d23 = d24;
                                    next4 = next5;
                                } else {
                                    next4 = obj2;
                                }
                                if (!os3Var3.Z) {
                                    break;
                                }
                                y01Var = this;
                                iArr6 = iArr;
                            }
                        } else {
                            iArr = iArr6;
                        }
                        obj = next4;
                    } else {
                        iArr = iArr6;
                        obj = null;
                    }
                    Integer num2 = (Integer) obj;
                    int iIntValue = num2 != null ? num2.intValue() : 0;
                    int i62 = length4 - 1;
                    for (int i63 = -1; i63 < i62; i63 = -1) {
                        iArr7[i62] = iIntValue;
                        iIntValue = iArr[i62][iIntValue];
                        i62--;
                    }
                    int i64 = 0;
                    while (i64 < length4) {
                        int i65 = i64;
                        while (i65 < length4 && iArr7[i65] == iArr7[i64]) {
                            i65++;
                        }
                        int i66 = iArr7[i64];
                        int iD = i66 % 12;
                        boolean z6 = i66 >= 12;
                        if (iD < 0 || iD >= 12) {
                            qi0.n("Failed requirement.");
                            return null;
                        }
                        if (z6) {
                            iD = np5.d(iD + 3);
                        }
                        int iD2 = np5.d(iD + 9);
                        int i67 = length4;
                        int i68 = i64;
                        double d25 = 0.0d;
                        double d26 = 0.0d;
                        int i69 = -1;
                        int i70 = -1;
                        while (i68 < i65) {
                            int i71 = i68;
                            int i72 = iArrO[i71];
                            if (i72 != i25) {
                                if (i69 < 0) {
                                    i69 = i71;
                                }
                                int iA3 = i72 / dg2Var.a();
                                i16 = i64;
                                f17 f17VarA = ((f17) dg2Var.get(i72 % dg2Var.a())).a();
                                double d27 = dArr22[i71 + 1] - dArr22[i71];
                                if (iA3 == iD && f17VarA == f17Var2) {
                                    d25 += d27;
                                }
                                if (iA3 == iD2 && f17VarA == f17Var) {
                                    d26 += d27;
                                }
                                int i73 = i69;
                                if (iA3 == np5.d(iD2 + 7) && f17VarA == f17Var2) {
                                    d26 = (d27 * 0.5d) + d26;
                                }
                                i70 = i71;
                                i69 = i73;
                            } else {
                                i16 = i64;
                            }
                            i68 = i71 + 1;
                            i64 = i16;
                        }
                        int i74 = i64;
                        double d28 = dArr22[i65] - dArr22[i74];
                        if (d28 < 1.0E-6d) {
                            d28 = 1.0E-6d;
                        }
                        double d29 = d28;
                        Iterator it3 = r55.Z(Integer.valueOf(i69), Integer.valueOf(i70)).iterator();
                        while (it3.hasNext()) {
                            int iIntValue2 = ((Number) it3.next()).intValue();
                            if (iIntValue2 >= 0) {
                                int iA4 = iArrO[iIntValue2] / dg2Var.a();
                                f17 f17VarA2 = ((f17) dg2Var.get(iArrO[iIntValue2] % dg2Var.a())).a();
                                if (iA4 == iD && f17VarA2 == f17Var2) {
                                    d25 = (d29 * 0.08d) + d25;
                                }
                                if (iA4 == iD2 && f17VarA2 == f17Var) {
                                    d26 = (0.08d * d29) + d26;
                                }
                            }
                        }
                        y44 y44Var2 = d26 > d25 ? new y44(iD2, true) : new y44(iD, false);
                        for (int i75 = i74; i75 < i65; i75++) {
                            iArr7[i75] = y44Var2.a + (y44Var2.b ? 12 : 0);
                        }
                        i64 = i65;
                        length4 = i67;
                    }
                    int[] iArr8 = null;
                    double[][] dArr31 = new double[24][];
                    int i76 = 0;
                    for (int i77 = 24; i76 < i77; i77 = 24) {
                        dArr31[i76] = y01Var.i(new y44(i76 % 12, i76 >= 12), true);
                        i76++;
                    }
                    int i78 = 4;
                    int[] iArr9 = new int[4];
                    int length7 = iArrO.length;
                    int i79 = 0;
                    for (int i80 = 1; i80 < length7; i80++) {
                        if (iArrO[i80] != iArrO[i80 - 1]) {
                            int i81 = i80 % 4;
                            iArr9[i81] = iArr9[i81] + 1;
                            i79++;
                        }
                    }
                    if (i79 >= 8) {
                        os3 os3Var4 = (os3) rt.M0(iArr9).iterator();
                        if (os3Var4.Z) {
                            next = os3Var4.next();
                            if (os3Var4.Z) {
                                int i82 = iArr9[((Number) next).intValue()];
                                while (true) {
                                    Object next6 = os3Var4.next();
                                    i4 = i78;
                                    int i83 = iArr9[((Number) next6).intValue()];
                                    if (i82 < i83) {
                                        i82 = i83;
                                        next = next6;
                                    }
                                    if (!os3Var4.Z) {
                                        break;
                                    }
                                    y01Var = this;
                                    i78 = 4;
                                    iArr8 = null;
                                }
                            } else {
                                i4 = 4;
                            }
                        } else {
                            i4 = 4;
                            next = null;
                        }
                        next.getClass();
                        int iIntValue3 = ((Number) next).intValue();
                        iArr2 = iArr7;
                        if (iArr9[iIntValue3] >= i79 * 0.4d) {
                            int length8 = iArrO.length;
                            dArr2 = new double[length8];
                            for (int i84 = 0; i84 < length8; i84++) {
                                int i85 = ((i84 - iIntValue3) + 4) % 4;
                                dArr2[i84] = i85 != 0 ? i85 != 2 ? 0.95d : 0.85d : 0.7d;
                            }
                        }
                        int[] iArr10 = iArr2;
                        int[] iArrO2 = y01Var.o(dArr17, dArr2, new p70((Object) dArr31, (Object) iArr10, (byte) 8));
                        arrayList = new ArrayList();
                        if (1 <= i50) {
                            int i86 = 0;
                            int i87 = 1;
                            while (true) {
                                if (i87 == i50 || iArrO2[i87] != iArrO2[i86]) {
                                    arrayList.add(new int[]{i86, i87, iArrO2[i86]});
                                    i86 = i87;
                                }
                                if (i87 == i50) {
                                    break;
                                }
                                i87++;
                            }
                        }
                        while (true) {
                            char c = 1;
                            if (arrayList.size() > 1) {
                                break;
                            }
                            int size6 = arrayList.size();
                            double d30 = Double.MAX_VALUE;
                            int i88 = 0;
                            int i89 = -1;
                            while (i88 < size6) {
                                double d31 = dArr22[((int[]) arrayList.get(i88))[c]] - dArr22[((int[]) arrayList.get(i88))[0]];
                                if (d31 < ((((int[]) arrayList.get(i88))[2] != i25 || i88 <= 0 || i88 >= arrayList.size() + (-1)) ? 0.45d : 1.0d) && d31 < d30) {
                                    i89 = i88;
                                    d30 = d31;
                                }
                                i88++;
                                c = 1;
                            }
                            if (i89 < 0) {
                                break;
                            }
                            Object obj3 = arrayList.get(i89);
                            obj3.getClass();
                            int[] iArr11 = (int[]) obj3;
                            int[] iArr12 = i89 > 0 ? (int[]) arrayList.get(i89 - 1) : iArr8;
                            int[] iArr13 = i89 < arrayList.size() + (-1) ? (int[]) arrayList.get(i89 + 1) : iArr8;
                            if (iArr12 != null) {
                                if (iArr13 != null) {
                                    int i90 = iArr12[2];
                                    int i91 = iArr11[1];
                                    double d32 = 0.0d;
                                    for (int i92 = iArr11[0]; i92 < i91; i92++) {
                                        d32 += dArr17[i92][i90];
                                    }
                                    int i93 = iArr13[2];
                                    int i94 = iArr11[1];
                                    double d33 = 0.0d;
                                    for (int i95 = iArr11[0]; i95 < i94; i95++) {
                                        d33 += dArr17[i95][i93];
                                    }
                                    if (d32 < d33) {
                                        iArr13.getClass();
                                        iArr13[0] = iArr11[0];
                                    }
                                }
                                iArr12[1] = iArr11[1];
                            }
                            arrayList.remove(i89);
                            int i96 = 1;
                            while (i96 < arrayList.size()) {
                                int i97 = i96 - 1;
                                if (((int[]) arrayList.get(i96))[2] == ((int[]) arrayList.get(i97))[2]) {
                                    ((int[]) arrayList.get(i97))[1] = ((int[]) arrayList.get(i96))[1];
                                    Object objRemove = arrayList.remove(i96);
                                    objRemove.getClass();
                                } else {
                                    i96++;
                                }
                            }
                        }
                        iMax = 0;
                        while (iMax < arrayList.size()) {
                            Object obj4 = arrayList.get(iMax);
                            obj4.getClass();
                            int[] iArr14 = (int[]) obj4;
                            int i98 = iArr14[2];
                            if (i98 != i25) {
                                int i99 = 12;
                                double[] dArr32 = new double[12];
                                int i100 = iArr14[0];
                                int i101 = iArr14[1];
                                while (i100 < i101) {
                                    int i102 = 0;
                                    while (i102 < i99) {
                                        dArr32[i102] = dArr32[i102] + dArr9[i100][i102];
                                        i102++;
                                        i99 = 12;
                                    }
                                    i100++;
                                    i99 = 12;
                                }
                                double dA1 = rt.a1(dArr32);
                                int iA5 = i98 / dg2Var.a();
                                if (dA1 > 0.0d) {
                                    py0 py0Var3 = new py0(iA5, (f17) dg2Var.get(i98 % dg2Var.a()), -1);
                                    if (iArr14[1] - iArr14[0] <= 2) {
                                        py0Var2 = py0Var3;
                                        z2 = true;
                                    } else {
                                        py0Var2 = py0Var3;
                                        z2 = false;
                                    }
                                    int i103 = iMax + 1;
                                    if (b(arrayList, this, py0Var2, dArr32, dA1, z2, i103)) {
                                        i15 = i103;
                                        i14 = i15;
                                    } else {
                                        int i104 = iMax - 1;
                                        i14 = i103;
                                        i15 = b(arrayList, this, py0Var2, dArr32, dA1, z2, i104) ? i104 : -1;
                                    }
                                    if (i15 < 0) {
                                        iMax = i14;
                                    } else {
                                        if (i15 == i14) {
                                            ((int[]) arrayList.get(i14))[0] = iArr14[0];
                                        } else {
                                            ((int[]) arrayList.get(iMax - 1))[1] = iArr14[1];
                                        }
                                        int i105 = 1;
                                        while (i105 < arrayList.size()) {
                                            int i106 = i105 - 1;
                                            if (((int[]) arrayList.get(i105))[2] == ((int[]) arrayList.get(i106))[2]) {
                                                ((int[]) arrayList.get(i106))[1] = ((int[]) arrayList.get(i105))[1];
                                                Object objRemove2 = arrayList.remove(i105);
                                                objRemove2.getClass();
                                            } else {
                                                i105++;
                                            }
                                        }
                                        iMax = Math.max(0, iMax - 1);
                                    }
                                }
                            }
                            iMax++;
                        }
                        char c2 = 0;
                        it = arrayList.iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            Object next7 = it.next();
                            next7.getClass();
                            int[] iArr15 = (int[]) next7;
                            iArr15[2] = l(xz0Var, iArr15[2], dArr22[iArr15[c2]], dArr22[iArr15[1]]);
                            arrayList = arrayList;
                            c2 = 0;
                        }
                        ArrayList arrayList6 = arrayList;
                        double[] dArr33 = new double[arrayList6.size() + 1];
                        size2 = arrayList6.size();
                        for (i5 = 0; i5 < size2; i5++) {
                            dArr33[i5] = dArr22[((int[]) arrayList6.get(i5))[0]];
                        }
                        dArr33[arrayList6.size()] = d6;
                        size3 = arrayList6.size();
                        i6 = 1;
                        while (i6 < size3) {
                            int i107 = i6;
                            dArr33[i107] = k(xz0Var, dArr33[i6], ((int[]) arrayList6.get(i6 - 1))[2], ((int[]) arrayList6.get(i6))[2], dArr22, ((int[]) arrayList6.get(i6))[0]);
                            i6 = i107 + 1;
                            arrayList6 = arrayList6;
                        }
                        ArrayList arrayList7 = arrayList6;
                        arrayList2 = new ArrayList();
                        size4 = arrayList7.size();
                        i7 = 0;
                        while (i7 < size4) {
                            ArrayList arrayList8 = arrayList7;
                            int i108 = ((int[]) arrayList8.get(i7))[2];
                            if (i108 == i25) {
                                i11 = size4;
                                arrayList7 = arrayList8;
                                i12 = i7;
                                dArr3 = dArr33;
                                i13 = i4;
                                py0Var = null;
                                d = 1000.0d;
                            } else {
                                d = 1000.0d;
                                int iA6 = i108 / dg2Var.a();
                                py0 py0Var4 = new py0(iA6, (f17) dg2Var.get(i108 % dg2Var.a()), -1);
                                int i109 = ((int[]) arrayList8.get(i7))[0];
                                int i110 = ((int[]) arrayList8.get(i7))[1];
                                i11 = size4;
                                arrayList7 = arrayList8;
                                if (i110 - i109 < 2) {
                                    i12 = i7;
                                    dArr3 = dArr33;
                                } else {
                                    int i111 = 12;
                                    double[] dArr34 = new double[12];
                                    while (i109 < i110) {
                                        double[] dArr35 = dArr34;
                                        int i112 = 0;
                                        while (i112 < i111) {
                                            dArr35[i112] = dArr35[i112] + dArr9[i109][i112];
                                            i112++;
                                            i111 = 12;
                                        }
                                        i109++;
                                        dArr34 = dArr35;
                                        i111 = 12;
                                    }
                                    double[] dArr36 = dArr34;
                                    os3 os3Var5 = (os3) rt.L0(dArr36).iterator();
                                    if (os3Var5.Z) {
                                        next3 = os3Var5.next();
                                        if (os3Var5.Z) {
                                            double d34 = dArr36[((Number) next3).intValue()];
                                            while (true) {
                                                Object next8 = os3Var5.next();
                                                i12 = i7;
                                                dArr3 = dArr33;
                                                double d35 = dArr36[((Number) next8).intValue()];
                                                if (Double.compare(d34, d35) < 0) {
                                                    d34 = d35;
                                                    next3 = next8;
                                                }
                                                if (!os3Var5.Z) {
                                                    break;
                                                }
                                                dArr33 = dArr3;
                                                i7 = i12;
                                            }
                                        } else {
                                            i12 = i7;
                                            dArr3 = dArr33;
                                        }
                                    } else {
                                        i12 = i7;
                                        dArr3 = dArr33;
                                        next3 = null;
                                    }
                                    Integer num3 = (Integer) next3;
                                    if (num3 != null) {
                                        int iIntValue4 = num3.intValue();
                                        if (dArr36[iIntValue4] > 0.0d && iIntValue4 != iA6) {
                                            int iD3 = np5.d(iIntValue4 - iA6);
                                            i13 = i4;
                                            boolean z7 = iD3 == 3 || iD3 == i13;
                                            f17 f17Var3 = py0Var4.b;
                                            int[] iArr16 = f17Var3.Y;
                                            boolean z8 = z7;
                                            boolean z9 = iArr16.length == i13 && iD3 == iArr16[3];
                                            if ((z8 || z9) && rt.t0(iIntValue4, py0Var4.a()) && dArr36[iIntValue4] > dArr36[iA6] * 2.0d) {
                                                py0Var = new py0(iA6, f17Var3, iIntValue4);
                                            }
                                        }
                                        py0Var = py0Var4;
                                    }
                                }
                                i13 = i4;
                                py0Var = py0Var4;
                            }
                            long j = (long) (dArr3[i12] * d);
                            i7 = i12 + 1;
                            long j2 = (long) (dArr3[i7] * d);
                            if (j2 > j) {
                                if (arrayList2.isEmpty() || !tt3.o0(((z01) i81.R0(arrayList2)).c, py0Var)) {
                                    arrayList2.add(new z01(j, j2, py0Var));
                                } else {
                                    arrayList2.set(arrayList2.size() - 1, z01.a((z01) i81.R0(arrayList2), 0L, j2, 5));
                                }
                            }
                            size4 = i11;
                            i4 = i13;
                            dArr33 = dArr3;
                        }
                        ps3 ps3VarN0 = v62.n0(1, i2);
                        arrayList3 = new ArrayList(j81.r0(ps3VarN0, 10));
                        it2 = ps3VarN0.iterator();
                        while (true) {
                            os3Var = (os3) it2;
                            if (os3Var.Z) {
                                break;
                            }
                            int iNextInt = os3Var.nextInt();
                            arrayList3.add(Double.valueOf(dArr22[iNextInt] - dArr22[iNextInt - 1]));
                        }
                        List listJ1 = i81.j1(arrayList3);
                        double dDoubleValue2 = listJ1.isEmpty() ? 0.5d : ((Number) listJ1.get(listJ1.size() / 2)).doubleValue();
                        jC = v62.C((long) (0.75d * dDoubleValue2 * 1000.0d), 350L, 450L);
                        i8 = 0;
                        while (true) {
                            if (i8 < arrayList2.size()) {
                                z = true;
                                break;
                            }
                            if (arrayList2.size() <= 1) {
                                z = true;
                                break;
                            }
                            Object obj5 = arrayList2.get(i8);
                            obj5.getClass();
                            z01 z01Var = (z01) obj5;
                            long j3 = jC;
                            if (z01Var.b - z01Var.a >= j3) {
                                i8++;
                            } else if (i8 > 0) {
                                int i113 = i8 - 1;
                                Object obj6 = arrayList2.get(i113);
                                obj6.getClass();
                                arrayList2.set(i113, z01.a((z01) obj6, 0L, z01Var.b, 5));
                                arrayList2.remove(i8);
                                if (i8 < arrayList2.size() && tt3.o0(((z01) arrayList2.get(i8)).c, ((z01) arrayList2.get(i113)).c)) {
                                    Object obj7 = arrayList2.get(i113);
                                    obj7.getClass();
                                    arrayList2.set(i113, z01.a((z01) obj7, 0L, ((z01) arrayList2.get(i8)).b, 5));
                                    arrayList2.remove(i8);
                                }
                            } else {
                                Object obj8 = arrayList2.get(1);
                                obj8.getClass();
                                arrayList2.set(1, z01.a((z01) obj8, z01Var.a, 0L, 6));
                                arrayList2.remove(0).getClass();
                            }
                            jC = j3;
                        }
                        c(arrayList2, xz0Var, dDoubleValue2);
                        ArrayList arrayList9 = new ArrayList();
                        for (i9 = 0; i9 < i50; i9++) {
                            if (i9 == 0 || iArr10[i9] != iArr10[i9 - 1]) {
                                Long lValueOf = Long.valueOf((long) (dArr22[i9] * 1000.0d));
                                int i114 = iArr10[i9];
                                arrayList9.add(new g76(lValueOf, new y44(i114 % 12, i114 >= 12 ? z : false)));
                            }
                        }
                        double[] dArr37 = new double[24];
                        for (i10 = 0; i10 < i50; i10++) {
                            if (iArrO[i10] != i25) {
                                int i115 = iArr10[i10];
                                dArr37[i115] = (dArr22[i10 + 1] - dArr22[i10]) + dArr37[i115];
                            }
                        }
                        os3Var2 = (os3) rt.L0(dArr37).iterator();
                        if (os3Var2.Z) {
                            next2 = null;
                        } else {
                            next2 = os3Var2.next();
                            if (os3Var2.Z) {
                                double d36 = dArr37[((Number) next2).intValue()];
                                do {
                                    Object next9 = os3Var2.next();
                                    double d37 = dArr37[((Number) next9).intValue()];
                                    if (Double.compare(d36, d37) < 0) {
                                        next2 = next9;
                                        d36 = d37;
                                    }
                                } while (os3Var2.Z);
                            }
                        }
                        num = (Integer) next2;
                        if (num == null) {
                            y44Var = null;
                        } else {
                            if (dArr37[num.intValue()] <= 0.0d) {
                                num = null;
                            }
                            if (num != null) {
                                int iIntValue5 = num.intValue();
                                y44Var = new y44(iIntValue5 % 12, iIntValue5 >= 12 ? z : false);
                            }
                        }
                        return new eq(arrayList2, arrayList9, y44Var, (byte) 15);
                    }
                    i4 = 4;
                    iArr2 = iArr7;
                    dArr2 = iArr8;
                    int[] iArr102 = iArr2;
                    int[] iArrO22 = y01Var.o(dArr17, dArr2, new p70((Object) dArr31, (Object) iArr102, (byte) 8));
                    arrayList = new ArrayList();
                    if (1 <= i50) {
                    }
                    while (true) {
                        char c3 = 1;
                        if (arrayList.size() > 1) {
                        }
                    }
                    iMax = 0;
                    while (iMax < arrayList.size()) {
                    }
                    char c22 = 0;
                    it = arrayList.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                    }
                    ArrayList arrayList62 = arrayList;
                    double[] dArr332 = new double[arrayList62.size() + 1];
                    size2 = arrayList62.size();
                    while (i5 < size2) {
                    }
                    dArr332[arrayList62.size()] = d6;
                    size3 = arrayList62.size();
                    i6 = 1;
                    while (i6 < size3) {
                    }
                    ArrayList arrayList72 = arrayList62;
                    arrayList2 = new ArrayList();
                    size4 = arrayList72.size();
                    i7 = 0;
                    while (i7 < size4) {
                    }
                    ps3 ps3VarN02 = v62.n0(1, i2);
                    arrayList3 = new ArrayList(j81.r0(ps3VarN02, 10));
                    it2 = ps3VarN02.iterator();
                    while (true) {
                        os3Var = (os3) it2;
                        if (os3Var.Z) {
                        }
                        int iNextInt2 = os3Var.nextInt();
                        arrayList3.add(Double.valueOf(dArr22[iNextInt2] - dArr22[iNextInt2 - 1]));
                    }
                    List listJ12 = i81.j1(arrayList3);
                    double dDoubleValue22 = listJ12.isEmpty() ? 0.5d : ((Number) listJ12.get(listJ12.size() / 2)).doubleValue();
                    jC = v62.C((long) (0.75d * dDoubleValue22 * 1000.0d), 350L, 450L);
                    i8 = 0;
                    while (true) {
                        if (i8 < arrayList2.size()) {
                        }
                        jC = j3;
                    }
                    c(arrayList2, xz0Var, dDoubleValue22);
                    ArrayList arrayList92 = new ArrayList();
                    while (i9 < i50) {
                    }
                    double[] dArr372 = new double[24];
                    while (i10 < i50) {
                    }
                    os3Var2 = (os3) rt.L0(dArr372).iterator();
                    if (os3Var2.Z) {
                    }
                    num = (Integer) next2;
                    if (num == null) {
                    }
                    return new eq(arrayList2, arrayList92, y44Var, (byte) 15);
                }
                x01 x01Var3 = x01Var;
                double[][] dArr38 = dArr24;
                double[] dArr39 = new double[24];
                int i116 = 0;
                for (int i117 = 24; i116 < i117; i117 = 24) {
                    int i118 = iArrO[i55];
                    if (i118 == i25) {
                        dArr4 = dArr25;
                        d2 = 0.0d;
                    } else {
                        d2 = dArr38[i116][i118];
                        int i119 = i116 % 12;
                        dArr4 = dArr25;
                        boolean z10 = i116 >= 12;
                        if (i119 < 0 || i119 >= 12) {
                            break loop20;
                        }
                        if (i118 / dg2Var.a() == i119) {
                            if (((f17) dg2Var.get(i118 % dg2Var.a())).a() == (z10 ? f17Var : f17Var2) && (i55 == i53 || i55 == length6)) {
                                d2 += 2.5d;
                            }
                        }
                    }
                    dArr39[i116] = d2;
                    i116++;
                    dArr25 = dArr4;
                }
                dArr25[i55] = dArr39;
                i55++;
                x01Var = x01Var3;
                dArr24 = dArr38;
            }
        }
        arrayList5.add(i, Double.valueOf(0.0d));
        int size52 = arrayList5.size();
        i2 = size52 + 1;
        double[] dArr72 = new double[i2];
        i3 = 0;
        while (i3 < i2) {
        }
        float[] fArr62 = fArr2;
        size = arrayList5.size();
        if (size != 0) {
        }
        ge2 ge2Var2 = ge2.X;
        return new eq(ge2Var2, ge2Var2, (Object) null, (byte) 15);
    }

    public double k(xz0 xz0Var, double d, int i, int i2, double[] dArr, int i3) {
        double d2;
        double d3;
        double d4 = xz0Var.d;
        double d5 = xz0Var.e;
        float[] fArr = xz0Var.c;
        int i4 = this.b;
        if (i != i4 || i2 != i4) {
            if (i == i4 || i2 == i4) {
                boolean z = i == i4;
                float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
                if (fArrCopyOf.length > 1) {
                    Arrays.sort(fArrCopyOf);
                }
                double d6 = fArrCopyOf[fArr.length / 2];
                if (d6 < 1.0E-12d) {
                    d6 = 1.0E-12d;
                }
                int i5 = i3 + 1;
                int length = dArr.length - 1;
                if (i5 > length) {
                    i5 = length;
                }
                double dZ = v62.z(dArr[i5] - dArr[i3 < 0 ? 0 : i3], 0.2d, 1.2d);
                double d7 = d - dZ;
                int i6 = (int) ((d7 - d5) * d4);
                if (i6 < 0) {
                    i6 = 0;
                }
                double d8 = d + dZ;
                int i7 = (int) ((d8 - d5) * d4);
                int length2 = fArr.length - 1;
                if (i7 > length2) {
                    i7 = length2;
                }
                if (i7 > i6) {
                    double d9 = d6 * 0.1d;
                    if (z) {
                        if (i6 <= i7) {
                            while (fArr[i6] < d9) {
                                double d10 = d7;
                                double d11 = d8;
                                if (i6 != i7) {
                                    i6++;
                                    d7 = d10;
                                    d8 = d11;
                                }
                            }
                            return v62.z(xz0Var.a(i6) + 0.0925d, d7, d8);
                        }
                    } else if (i6 <= i7) {
                        while (fArr[i7] < d9) {
                            if (i7 != i6) {
                                i7--;
                            }
                        }
                        return v62.z(xz0Var.a(i7) - 0.0925d, d7, d8);
                    }
                }
            } else {
                int i8 = i3 + 1;
                int length3 = dArr.length - 1;
                if (i8 > length3) {
                    i8 = length3;
                }
                double d12 = dArr[i8];
                int i9 = i3 - 1;
                if (i9 < 0) {
                    i9 = 0;
                }
                double dZ2 = v62.z(((d12 - dArr[i9]) / 2.0d) / 2.0d, 0.08d, 0.4d);
                int i10 = (int) (((d - dZ2) - d5) * d4);
                if (i10 < 0) {
                    i10 = 0;
                }
                int i11 = (int) (((d + dZ2) - d5) * d4);
                int length4 = fArr.length - 1;
                if (i11 > length4) {
                    i11 = length4;
                }
                int i12 = i11 - i10;
                if (i12 >= 2) {
                    int i13 = i12 + 1;
                    double[] dArr2 = new double[i13];
                    double[] dArr3 = new double[i13];
                    if (i10 <= i11) {
                        int i14 = i10;
                        while (true) {
                            double[] dArr4 = new double[12];
                            for (int i15 = 0; i15 < 12; i15++) {
                                dArr4[i15] = xz0Var.a[(i14 * 12) + i15];
                            }
                            double[] dArrE = e(dArr4);
                            if (dArrE != null) {
                                double d13 = 0.0d;
                                double d14 = 0.0d;
                                for (int i16 = 0; i16 < 12; i16++) {
                                    double d15 = dArrE[i16];
                                    double[][] dArr5 = (double[][]) this.e;
                                    d13 = (dArr5[i][i16] * d15) + d13;
                                    d14 = (d15 * dArr5[i2][i16]) + d14;
                                }
                                int i17 = i14 - i10;
                                dArr2[i17] = d13;
                                dArr3[i17] = d14;
                            }
                            if (i14 == i11) {
                                break;
                            }
                            i14++;
                        }
                    }
                    int i18 = i10 + 1;
                    double d16 = Double.NEGATIVE_INFINITY;
                    double d17 = d;
                    if (i18 <= i11) {
                        while (true) {
                            if (i10 <= i11) {
                                int i19 = i10;
                                d3 = 0.0d;
                                while (true) {
                                    int i20 = i19 - i10;
                                    d3 += i19 < i18 ? dArr2[i20] : dArr3[i20];
                                    if (i19 == i11) {
                                        break;
                                    }
                                    i19++;
                                }
                            } else {
                                d3 = 0.0d;
                            }
                            double dA = (xz0Var.a(i18) + xz0Var.a(i18 - 1)) * 0.5d;
                            if (d3 > 1.0E-9d + d16) {
                                d16 = d3;
                                d17 = dA;
                            }
                            if (i18 == i11) {
                                break;
                            }
                            i18++;
                        }
                    }
                    if (i10 <= i11) {
                        int i21 = i10;
                        d2 = 0.0d;
                        while (true) {
                            d2 += xz0Var.a(i21) < d ? dArr2[i21 - i10] : dArr3[i21 - i10];
                            if (i21 == i11) {
                                break;
                            }
                            i21++;
                        }
                    } else {
                        d2 = 0.0d;
                    }
                    if (d16 - d2 > 0.15d) {
                        return d17;
                    }
                }
            }
        }
        return d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r5 != 4) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int l(xz0 xz0Var, int i, double d, double d2) {
        List<f17> listZ;
        int length;
        int i2;
        double[] dArrE;
        Object next;
        double[] dArr;
        int iIntValue;
        double d3;
        int i3 = i;
        dg2 dg2Var = (dg2) this.d;
        if (i3 != this.b) {
            int iA = i3 / dg2Var.a();
            int iOrdinal = ((f17) dg2Var.get(i3 % dg2Var.a())).ordinal();
            f17 f17Var = f17.h0;
            f17 f17Var2 = f17.i0;
            char c = 3;
            if (iOrdinal == 0) {
                listZ = r55.Z(f17Var, f17.j0, f17.k0);
                int i4 = 12;
                double[] dArr2 = new double[12];
                double[] dArr3 = new double[12];
                length = xz0Var.c.length;
                i2 = 0;
                while (i2 < length) {
                    double dA = xz0Var.a(i2);
                    if (dA >= d && dA < d2) {
                        int i5 = 0;
                        while (i5 < i4) {
                            int i6 = (i2 * 12) + i5;
                            dArr2[i5] = dArr2[i5] + xz0Var.a[i6];
                            dArr3[i5] = dArr3[i5] + xz0Var.b[i6];
                            i5++;
                            dArr2 = dArr2;
                            c = c;
                            i2 = i2;
                            i4 = 12;
                        }
                    }
                    i2++;
                    dArr2 = dArr2;
                    c = c;
                    i4 = 12;
                }
                char c2 = c;
                dArrE = e(dArr2);
                if (dArrE != null) {
                    os3 os3Var = (os3) rt.L0(dArr3).iterator();
                    if (os3Var.Z) {
                        next = os3Var.next();
                        if (os3Var.Z) {
                            double d4 = dArr3[((Number) next).intValue()];
                            while (true) {
                                Object next2 = os3Var.next();
                                dArr = dArr3;
                                double d5 = dArr[((Number) next2).intValue()];
                                if (Double.compare(d4, d5) < 0) {
                                    d4 = d5;
                                    next = next2;
                                }
                                if (!os3Var.Z) {
                                    break;
                                }
                                dArr3 = dArr;
                            }
                        } else {
                            dArr = dArr3;
                        }
                    } else {
                        dArr = dArr3;
                        next = null;
                    }
                    Integer num = (Integer) next;
                    double d6 = 0.0d;
                    if (num == null) {
                        iIntValue = iA;
                    } else {
                        if (dArr[num.intValue()] <= 0.0d) {
                            num = null;
                        }
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                    }
                    double d7 = Double.NEGATIVE_INFINITY;
                    for (f17 f17Var3 : listZ) {
                        int iA2 = (dg2Var.a() * iA) + f17Var3.ordinal();
                        if (f17Var3 == f17Var || f17Var3 == f17Var2) {
                            d3 = d6;
                        } else {
                            ((x01) this.c).getClass();
                            d3 = -0.03d;
                        }
                        if (f17Var3 != f17Var && f17Var3 != f17Var2 && iIntValue != iA) {
                            char[] cArr = np5.a;
                            int iD = np5.d(f17Var3.Y[c2] + iA);
                            if (iD == np5.d(iIntValue + 7) || iD == np5.d(iIntValue + 4)) {
                                d3 -= 0.06d;
                            }
                        }
                        for (int i7 = 0; i7 < 12; i7++) {
                            d3 = (dArrE[i7] * ((double[][]) this.e)[iA2][i7]) + d3;
                        }
                        if (d3 > d7) {
                            i3 = iA2;
                            d7 = d3;
                        }
                        d6 = 0.0d;
                    }
                    return i3;
                }
            } else {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2 && iOrdinal != 3) {
                    }
                    listZ = r55.Z(f17Var, f17.j0, f17.k0);
                    int i42 = 12;
                    double[] dArr22 = new double[12];
                    double[] dArr32 = new double[12];
                    length = xz0Var.c.length;
                    i2 = 0;
                    while (i2 < length) {
                    }
                    char c22 = c;
                    dArrE = e(dArr22);
                    if (dArrE != null) {
                    }
                }
                listZ = r55.Z(f17Var2, f17.l0);
                int i422 = 12;
                double[] dArr222 = new double[12];
                double[] dArr322 = new double[12];
                length = xz0Var.c.length;
                i2 = 0;
                while (i2 < length) {
                }
                char c222 = c;
                dArrE = e(dArr222);
                if (dArrE != null) {
                }
            }
        }
        return i3;
    }

    public void m(int i, int i2) {
        long[] jArr = (long[]) this.c;
        int[] iArr = (int[]) this.d;
        int[] iArr2 = (int[]) this.e;
        long j = jArr[i];
        jArr[i] = jArr[i2];
        jArr[i2] = j;
        int i3 = iArr[i];
        int i4 = iArr[i2];
        iArr[i] = i4;
        iArr[i2] = i3;
        iArr2[i4] = i;
        iArr2[i3] = i2;
    }

    public void n(int i) {
        this.a = i | this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int[] o(double[][] dArr, double[] dArr2, h13 h13Var) {
        double d;
        Object obj;
        double d2;
        x01 x01Var = (x01) this.c;
        int length = dArr.length;
        int i = this.a;
        double[] dArr3 = new double[i];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            d = 14.0d;
            if (i3 >= i) {
                break;
            }
            x01Var.getClass();
            dArr3[i3] = (14.0d * dArr[0][i3]) + ((double[]) h13Var.b(0))[i3];
            i3++;
        }
        int[][] iArr = new int[length][];
        for (int i4 = 0; i4 < length; i4++) {
            iArr[i4] = new int[i];
        }
        int i5 = 1;
        while (true) {
            int i6 = -1;
            if (i5 >= length) {
                break;
            }
            double[] dArr4 = (double[]) h13Var.b(Integer.valueOf(i5));
            if (dArr2 != null) {
                d2 = dArr2[i5];
            } else {
                x01Var.getClass();
                d2 = 0.82d;
            }
            double dLog = Math.log(d2);
            double dLog2 = Math.log(1.0d - d2);
            int i7 = -1;
            while (i2 < i) {
                if (i6 >= 0) {
                    double d3 = dArr3[i2];
                    if (d3 > dArr3[i6]) {
                        i7 = i6;
                        i6 = i2;
                    } else if (i7 < 0 || d3 > dArr3[i7]) {
                        i7 = i2;
                    }
                }
                i2++;
            }
            double[] dArr5 = new double[i];
            double d4 = d;
            int i8 = 0;
            while (i8 < i) {
                int i9 = i6 != i8 ? i6 : i7;
                double d5 = dArr3[i8] + dLog;
                double d6 = dArr3[i9] + dLog2 + dArr4[i8];
                if (d5 >= d6) {
                    dArr5[i8] = d5;
                    iArr[i5][i8] = i8;
                } else {
                    dArr5[i8] = d6;
                    iArr[i5][i8] = i9;
                }
                double d7 = dArr5[i8];
                x01Var.getClass();
                dArr5[i8] = (dArr[i5][i8] * d4) + d7;
                i8++;
            }
            i5++;
            dArr3 = dArr5;
            d = d4;
            i2 = 0;
        }
        int[] iArr2 = new int[length];
        os3 os3Var = (os3) rt.L0(dArr3).iterator();
        if (os3Var.Z) {
            Object next = os3Var.next();
            if (os3Var.Z) {
                double d8 = dArr3[((Number) next).intValue()];
                do {
                    Object next2 = os3Var.next();
                    double d9 = dArr3[((Number) next2).intValue()];
                    if (Double.compare(d8, d9) < 0) {
                        next = next2;
                        d8 = d9;
                    }
                } while (os3Var.Z);
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        int iIntValue = num != null ? num.intValue() : this.b;
        for (int i10 = length - 1; -1 < i10; i10--) {
            iArr2[i10] = iIntValue;
            iIntValue = iArr[i10][iIntValue];
        }
        return iArr2;
    }

    public y01(Bitmap bitmap, Matrix matrix, int[] iArr) {
        bitmap.getClass();
        iArr.getClass();
        this.c = bitmap;
        this.d = matrix;
        this.e = iArr;
        this.a = bitmap.getWidth();
        this.b = bitmap.getHeight();
    }

    public y01(Bitmap bitmap, int i, int i2, Bitmap bitmap2, Bitmap bitmap3) {
        bitmap.getClass();
        this.c = bitmap;
        this.a = i;
        this.b = i2;
        this.d = bitmap2;
        this.e = bitmap3;
    }
}
