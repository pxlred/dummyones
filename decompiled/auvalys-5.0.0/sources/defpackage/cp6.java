package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class cp6 {
    public static final List a = r55.Z(8, 10, 12, 15);

    public static int a(int i, Long l) {
        Object obj;
        List listB = b(l);
        if (listB.isEmpty()) {
            return 10;
        }
        if (listB.contains(Integer.valueOf(i))) {
            return i;
        }
        Iterator it = listB.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iAbs = Math.abs(((Number) next).intValue() - i);
                do {
                    Object next2 = it.next();
                    int iAbs2 = Math.abs(((Number) next2).intValue() - i);
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        return num != null ? num.intValue() : ((Number) i81.J0(listB)).intValue();
    }

    public static List b(Long l) {
        List list = a;
        if (l == null || l.longValue() <= 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).intValue() * 1000 <= l.longValue()) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        int iLongValue = (int) (l.longValue() / 1000);
        return ((long) iLongValue) * 1000 >= 2000 ? r55.Y(Integer.valueOf(iLongValue)) : ge2.X;
    }

    public static bp6 c(float f, int i, long j, long j2) {
        if (j2 <= 0 || i <= 0) {
            return null;
        }
        float f2 = j - j2;
        if (f < f2) {
            return null;
        }
        float f3 = f - f2;
        float fA = v62.A(f3 / j2, 0.0f, 1.0f);
        float fI = yf9.i(2.0f, fA, 3.0f, fA * fA);
        if (fI <= 0.0f) {
            return null;
        }
        return new bp6(fI, v62.B((int) ((f3 * 30.0f) / 1000.0f), 0, i - 1));
    }

    public static long d(long j, long j2, long j3, long j4) {
        if (j >= 0) {
            j2 = j;
        } else if (j2 < 0) {
            j = j4 > 0 ? (long) (j4 * 0.3d) : 30000L;
            j2 = j;
        }
        if (j4 > 0) {
            return v62.C(j2, 0L, Math.max(0L, j4 - j3));
        }
        if (j2 < 0) {
            return 0L;
        }
        return j2;
    }

    public static vr6 e(vr6 vr6Var, boolean z, boolean z2) {
        vr6Var.getClass();
        return f(z, z2).contains(vr6Var) ? vr6Var : vr6.Y;
    }

    public static List f(boolean z, boolean z2) {
        return (z && z2) ? r55.Z(vr6.Y, vr6.Z, vr6.h0) : r55.Z(vr6.Y, vr6.h0);
    }
}
