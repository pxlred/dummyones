package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class tn1 {
    public static final p34 a = o32.e(new nj1(8));

    public static String a(String str) {
        str.getClass();
        int iG0 = rp8.g0(str, '|', 0, 6);
        return iG0 < 0 ? str : u06.n(str.substring(0, iG0), ", SDK ", str.substring(iG0 + 1));
    }

    public static String b(vo1 vo1Var) {
        vo1Var.getClass();
        return "Auvalys " + vo1Var.c + " (" + vo1Var.b + ")";
    }

    public static final long c(x34 x34Var, String str) {
        Object obj = x34Var.get(str);
        Long lValueOf = null;
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var == null) {
            return 0L;
        }
        if (c44Var.b()) {
            c44Var = null;
        }
        if (c44Var == null) {
            return 0L;
        }
        try {
            lValueOf = Long.valueOf(i34.h(c44Var));
        } catch (f34 unused) {
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 0L;
    }

    public static final String d(x34 x34Var, String str) {
        Object obj = x34Var.get(str);
        String strA = null;
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var != null) {
            if (!c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null) {
                strA = c44Var.a();
            }
        }
        return strA == null ? "" : strA;
    }

    public static ArrayList e(List list, xo1 xo1Var) {
        list.getClass();
        xo1Var.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((vo1) it.next()).a));
        }
        ArrayList arrayList = xo1Var.a;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(Long.valueOf(((vo1) obj).a))) {
                arrayList2.add(obj);
            }
        }
        return i81.b1(list, arrayList2);
    }

    public static String f(long j, TimeZone timeZone) {
        if (j <= 0) {
            return "-";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.US);
        simpleDateFormat.setTimeZone(timeZone);
        return simpleDateFormat.format(new Date(j)) + " (" + j + ")";
    }
}
