package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class rt extends r55 {
    public static /* synthetic */ void A0(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        x0(i, 0, i2, iArr, iArr2);
    }

    public static /* synthetic */ void B0(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        y0(0, i, i2, objArr, objArr2);
    }

    public static byte[] C0(byte[] bArr, int i, int i2) {
        bArr.getClass();
        r55.F(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        bArrCopyOfRange.getClass();
        return bArrCopyOfRange;
    }

    public static Object[] D0(Object[] objArr, int i, int i2) {
        objArr.getClass();
        r55.F(i2, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
        objArrCopyOfRange.getClass();
        return objArrCopyOfRange;
    }

    public static List E0(long[] jArr) {
        jArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(r65.g0(jArr.length));
        for (long j : jArr) {
            linkedHashSet.add(Long.valueOf(j));
        }
        return i81.s1(linkedHashSet);
    }

    public static void F0(int i, int i2, Object obj, Object[] objArr) {
        objArr.getClass();
        Arrays.fill(objArr, i, i2, obj);
    }

    public static void G0(double[] dArr) {
        int length = dArr.length;
        dArr.getClass();
        Arrays.fill(dArr, 0, length, 0.0d);
    }

    public static void H0(long[] jArr, long j) {
        int length = jArr.length;
        jArr.getClass();
        Arrays.fill(jArr, 0, length, j);
    }

    public static ArrayList J0(Object[] objArr) {
        objArr.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object K0(Object[] objArr) {
        objArr.getClass();
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static ps3 L0(double[] dArr) {
        return new ps3(0, dArr.length - 1, 1);
    }

    public static ps3 M0(int[] iArr) {
        iArr.getClass();
        return new ps3(0, iArr.length - 1, 1);
    }

    public static ps3 N0(long[] jArr) {
        jArr.getClass();
        return new ps3(0, jArr.length - 1, 1);
    }

    public static int O0(long[] jArr) {
        jArr.getClass();
        return jArr.length - 1;
    }

    public static int P0(int i, int[] iArr) {
        iArr.getClass();
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static int Q0(Object[] objArr, Object obj) {
        objArr.getClass();
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static String R0(byte[] bArr, String str, h13 h13Var, int i) {
        String str2 = (i & 2) != 0 ? "" : "[";
        String str3 = (i & 4) == 0 ? "]" : "";
        if ((i & 32) != 0) {
            h13Var = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (h13Var != null) {
                sb.append((CharSequence) h13Var.b(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    public static String S0(Object[] objArr, String str, String str2, String str3, h13 h13Var, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 32) != 0) {
            h13Var = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            sp8.h(sb, obj, h13Var);
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    public static Double T0(double[] dArr) {
        if (dArr.length == 0) {
            return null;
        }
        double dMax = dArr[0];
        int i = 1;
        int length = dArr.length - 1;
        if (1 <= length) {
            while (true) {
                dMax = Math.max(dMax, dArr[i]);
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dMax);
    }

    public static int U0(int[] iArr) {
        iArr.getClass();
        if (iArr.length == 0) {
            ju1.p();
            return 0;
        }
        int i = iArr[0];
        int i2 = 1;
        int length = iArr.length - 1;
        if (1 <= length) {
            while (true) {
                int i3 = iArr[i2];
                if (i > i3) {
                    i = i3;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return i;
    }

    public static byte[] V0(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        return bArrCopyOf;
    }

    public static char W0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            w57.n("Array is empty.");
            return (char) 0;
        }
        if (length == 1) {
            return cArr[0];
        }
        qi0.n("Array has more than one element.");
        return (char) 0;
    }

    public static void X0(Object[] objArr, Comparator comparator) {
        objArr.getClass();
        comparator.getClass();
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    public static List Y0(int[] iArr) {
        iArr.getClass();
        Integer[] numArr = new Integer[iArr.length];
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        Integer[] numArr2 = numArr;
        if (numArr2.length > 1) {
            Arrays.sort(numArr2);
        }
        List listAsList = Arrays.asList(numArr);
        listAsList.getClass();
        return listAsList;
    }

    public static List Z0(Object[] objArr, Comparator comparator) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, objArr.length);
            X0(objArr, comparator);
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static double a1(double[] dArr) {
        dArr.getClass();
        double d = 0.0d;
        for (double d2 : dArr) {
            d += d2;
        }
        return d;
    }

    public static int b1(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        return i;
    }

    public static long c1(long[] jArr) {
        jArr.getClass();
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        return j;
    }

    public static List d1(int i, byte[] bArr) {
        if (i < 0) {
            qi0.m(u06.l("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i != 0) {
            int i2 = 0;
            if (i < bArr.length) {
                if (i == 1) {
                    return r55.Y(Byte.valueOf(bArr[0]));
                }
                ArrayList arrayList = new ArrayList(i);
                int length = bArr.length;
                int i3 = 0;
                while (i2 < length) {
                    arrayList.add(Byte.valueOf(bArr[i2]));
                    i3++;
                    if (i3 == i) {
                        break;
                    }
                    i2++;
                }
                return arrayList;
            }
            int length2 = bArr.length;
            if (length2 != 0) {
                if (length2 == 1) {
                    return r55.Y(Byte.valueOf(bArr[0]));
                }
                ArrayList arrayList2 = new ArrayList(bArr.length);
                int length3 = bArr.length;
                while (i2 < length3) {
                    arrayList2.add(Byte.valueOf(bArr[i2]));
                    i2++;
                }
                return arrayList2;
            }
        }
        return ge2.X;
    }

    public static List e1(double[] dArr) {
        int length = dArr.length;
        if (length == 0) {
            return ge2.X;
        }
        if (length == 1) {
            return r55.Y(Double.valueOf(dArr[0]));
        }
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d : dArr) {
            arrayList.add(Double.valueOf(d));
        }
        return arrayList;
    }

    public static List f1(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return ge2.X;
        }
        if (length == 1) {
            return r55.Y(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static List g1(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return ge2.X;
        }
        if (length == 1) {
            return r55.Y(objArr[0]);
        }
        List listAsList = Arrays.asList(Arrays.copyOf(objArr, objArr.length));
        listAsList.getClass();
        return listAsList;
    }

    public static Set h1(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return le2.X;
        }
        if (length == 1) {
            return kz7.z0(Integer.valueOf(iArr[0]));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(r65.g0(iArr.length));
        for (int i : iArr) {
            linkedHashSet.add(Integer.valueOf(i));
        }
        return linkedHashSet;
    }

    public static Set i1(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            return le2.X;
        }
        if (length == 1) {
            return kz7.z0(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(r65.g0(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    public static List r0(Object[] objArr) {
        objArr.getClass();
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static double s0(double[] dArr) {
        dArr.getClass();
        double d = 0.0d;
        int i = 0;
        for (double d2 : dArr) {
            d += d2;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    public static boolean t0(int i, int[] iArr) {
        iArr.getClass();
        return P0(i, iArr) >= 0;
    }

    public static boolean u0(long[] jArr, long j) {
        int length = jArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (j == jArr[i]) {
                break;
            }
            i++;
        }
        return i >= 0;
    }

    public static boolean v0(Object[] objArr, Object obj) {
        objArr.getClass();
        return Q0(objArr, obj) >= 0;
    }

    public static void w0(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static void x0(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static void y0(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        objArr.getClass();
        objArr2.getClass();
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static void z0(long[] jArr, long[] jArr2, int i, int i2, int i3) {
        jArr.getClass();
        jArr2.getClass();
        System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
    }
}
