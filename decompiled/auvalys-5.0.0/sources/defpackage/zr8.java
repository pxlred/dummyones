package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zr8 {
    public static final p34 a = o32.e(new hg8(20));

    public static final List a(h34 h34Var) {
        w24 w24Var = h34Var instanceof w24 ? (w24) h34Var : null;
        return w24Var != null ? w24Var : ge2.X;
    }

    public static final Boolean b(h34 h34Var) {
        c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
        if (c44Var != null) {
            Boolean boolD = i34.d(c44Var);
            if (boolD != null) {
                return boolD;
            }
            String strA = c44Var instanceof u34 ? null : c44Var.a();
            if (strA != null) {
                return rp8.B0(strA);
            }
        }
        return null;
    }

    public static final Double c(h34 h34Var) {
        c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
        if (c44Var != null) {
            cq3 cq3Var = i34.a;
            Double D = yp8.D(c44Var.a());
            if (D != null) {
                return D;
            }
            String strA = c44Var instanceof u34 ? null : c44Var.a();
            if (strA != null) {
                return yp8.D(strA);
            }
        }
        return null;
    }

    public static final long d(yc8 yc8Var, Long l) {
        yc8Var.getClass();
        Long lE = e(yc8Var);
        if (lE == null) {
            return 0L;
        }
        long jLongValue = lE.longValue();
        if (l != null) {
            return Math.abs(jLongValue - l.longValue());
        }
        return 2305843009213693951L;
    }

    public static final Long e(yc8 yc8Var) {
        yc8Var.getClass();
        Integer num = yc8Var.d;
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                return Long.valueOf(num.intValue() * 1000);
            }
        }
        return null;
    }

    public static final h34 f(h34 h34Var, String str) {
        str.getClass();
        x34 x34Var = h34Var instanceof x34 ? (x34) h34Var : null;
        if (x34Var != null) {
            return (h34) x34Var.get(str);
        }
        return null;
    }

    public static final h34 g(String str) {
        str.getClass();
        try {
            return a.d(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final b15 h(String str) {
        List listM1;
        str.getClass();
        String strReplace = zp8.L(zz4.b(str), "\r\n", "\n").replace('\r', '\n');
        strReplace.getClass();
        boolean z = false;
        List listR0 = rp8.r0(strReplace, new char[]{'\n'});
        ArrayList arrayList = new ArrayList(j81.r0(listR0, 10));
        Iterator it = listR0.iterator();
        while (it.hasNext()) {
            arrayList.add(new k05(rp8.D0((String) it.next()).toString(), 0L, 0L, (ArrayList) null, (ya) null, 62));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (z) {
                arrayList2.add(obj);
            } else if (((k05) obj).a.length() != 0) {
                arrayList2.add(obj);
                z = true;
            }
        }
        if (arrayList2.isEmpty()) {
            listM1 = ge2.X;
        } else {
            ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
            while (listIterator.hasPrevious()) {
                if (((k05) listIterator.previous()).a.length() != 0) {
                    listM1 = i81.m1(arrayList2, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listM1 = ge2.X;
        }
        return new b15(zz4.f(listM1));
    }

    public static final String i(h34 h34Var) {
        c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
        if (c44Var != null) {
            if (!c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null) {
                cq3 cq3Var = i34.a;
                if (c44Var instanceof u34) {
                    return null;
                }
                return c44Var.a();
            }
        }
        return null;
    }

    public static final boolean j(yc8 yc8Var, Long l, long j) {
        Long lE = e(yc8Var);
        if (lE != null) {
            return l != null && Math.abs(lE.longValue() - l.longValue()) > j;
        }
        return false;
    }

    public static final String k(String str, g76... g76VarArr) {
        zg3 zg3VarC = null;
        try {
            yg3 yg3Var = new yg3();
            yg3Var.f(null, str);
            zg3VarC = yg3Var.c();
        } catch (IllegalArgumentException unused) {
        }
        if (zg3VarC == null) {
            return str;
        }
        yg3 yg3VarF = zg3VarC.f();
        for (g76 g76Var : g76VarArr) {
            String str2 = (String) g76Var.X;
            String str3 = (String) g76Var.Y;
            if (str3 != null) {
                yg3VarF.b(str2, str3);
            }
        }
        return yg3VarF.c().h;
    }
}
