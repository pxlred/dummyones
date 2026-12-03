package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class pp7 {
    public static final Class a;
    public static final hj9 b;
    public static final hj9 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        uz6 uz6Var = uz6.c;
        hj9 hj9Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            uz6 uz6Var2 = uz6.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                hj9Var = (hj9) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = hj9Var;
        c = new hj9();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += f71.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f71.h(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f71.h(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += f71.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += f71.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int iIntValue = ((Integer) list.get(i2)).intValue();
            i += f71.i((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return i;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iJ += f71.j((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iJ;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += f71.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += f71.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static void k(hj9 hj9Var, Object obj, Object obj2) {
        hj9Var.getClass();
        l33 l33Var = (l33) obj;
        gj9 gj9Var = l33Var.unknownFields;
        gj9 gj9Var2 = ((l33) obj2).unknownFields;
        gj9 gj9Var3 = gj9.f;
        if (!gj9Var3.equals(gj9Var2)) {
            if (gj9Var3.equals(gj9Var)) {
                int i = gj9Var.a + gj9Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(gj9Var.b, i);
                System.arraycopy(gj9Var2.b, 0, iArrCopyOf, gj9Var.a, gj9Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(gj9Var.c, i);
                System.arraycopy(gj9Var2.c, 0, objArrCopyOf, gj9Var.a, gj9Var2.a);
                gj9Var = new gj9(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                gj9Var.getClass();
                if (!gj9Var2.equals(gj9Var3)) {
                    if (!gj9Var.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = gj9Var.a + gj9Var2.a;
                    gj9Var.a(i2);
                    System.arraycopy(gj9Var2.b, 0, gj9Var.b, gj9Var.a, gj9Var2.a);
                    System.arraycopy(gj9Var2.c, 0, gj9Var.c, gj9Var.a, gj9Var2.a);
                    gj9Var.a = i2;
                }
            }
        }
        l33Var.unknownFields = gj9Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.o(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        f71Var.D(i3);
        while (i2 < list.size()) {
            f71Var.m(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.t(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        f71Var.D(i3);
        while (i2 < list.size()) {
            f71Var.u(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += f71.j(((Integer) list.get(i3)).intValue());
        }
        f71Var.D(iJ);
        while (i2 < list.size()) {
            f71Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        f71Var.D(i3);
        while (i2 < list.size()) {
            f71Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        f71Var.D(i3);
        while (i2 < list.size()) {
            f71Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.r(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        f71Var.D(i3);
        while (i2 < list.size()) {
            f71Var.s(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += f71.j(((Integer) list.get(i3)).intValue());
        }
        f71Var.D(iJ);
        while (i2 < list.size()) {
            f71Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += f71.j(((Long) list.get(i3)).longValue());
        }
        f71Var.D(iJ);
        while (i2 < list.size()) {
            f71Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        f71Var.D(i3);
        while (i2 < list.size()) {
            f71Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        f71Var.D(i3);
        while (i2 < list.size()) {
            f71Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                f71Var.C(i, (iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int iIntValue2 = ((Integer) list.get(i4)).intValue();
            i3 += f71.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        f71Var.D(i3);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            f71Var.D((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i2++;
        }
    }

    public static void x(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                f71Var.E(i, (jLongValue >> 63) ^ (jLongValue << 1));
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iJ += f71.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        f71Var.D(iJ);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            f71Var.F((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i2++;
        }
    }

    public static void y(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.C(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += f71.i(((Integer) list.get(i4)).intValue());
        }
        f71Var.D(i3);
        while (i2 < list.size()) {
            f71Var.D(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, n85 n85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f71 f71Var = (f71) n85Var.Y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f71Var.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        f71Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += f71.j(((Long) list.get(i3)).longValue());
        }
        f71Var.D(iJ);
        while (i2 < list.size()) {
            f71Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, ct3 ct3Var, Object obj2, hj9 hj9Var) {
        return obj2;
    }
}
