package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qj5 {
    public static final Set a = rt.i1(new String[]{"LM", "SE", "RDPN"});

    public static bu a(zy5 zy5Var) {
        String str = zy5Var.a;
        return new bu(str, zy5Var.b, l(zy5Var.c), zp8.N(str, "UC", false), null, 0L, zy5Var.f, 48);
    }

    public static rr2 b(String str) {
        str.getClass();
        return nx7.g0(new tt(str, (byte) 4), new ee9(new tt(new ps3(1, 999, 1), (byte) 1), new y05(str, (byte) 7)));
    }

    public static oj5 c(String str, List list, rr2 rr2Var, h13 h13Var) {
        list.getClass();
        List listJ1 = i81.j1(list);
        qr2 qr2Var = new qr2(rr2Var);
        while (qr2Var.hasNext()) {
            String str2 = (String) qr2Var.next();
            List<List> list2 = (List) h13Var.b(str2);
            if (list2.isEmpty()) {
                return new mj5(str2);
            }
            if (!list2.isEmpty()) {
                for (List list3 : list2) {
                    if (list3.size() == listJ1.size() && i81.j1(list3).equals(listJ1)) {
                        return nj5.a;
                    }
                }
            }
        }
        Iterator it = nx7.c0(rr2Var, 1).iterator();
        String str3 = (String) (!it.hasNext() ? null : it.next());
        if (str3 != null) {
            str = str3;
        }
        return new mj5(str);
    }

    public static Long d(Long l, Long l2) {
        return l == null ? l2 : l2 == null ? l : Long.valueOf(Math.min(l.longValue(), l2.longValue()));
    }

    public static String e(String str) {
        str.getClass();
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        strNormalize.getClass();
        StringBuilder sb = new StringBuilder();
        int length = strNormalize.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strNormalize.charAt(i);
            if (Character.getType(cCharAt) != 6) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Locale locale = Locale.ROOT;
        List listR0 = rp8.r0(fo0.r(locale, string, locale), new char[]{' ', '\t', '\n'});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return i81.Q0(arrayList, " ", null, null, null, 62);
    }

    public static String f(String str, Integer num, Map map) {
        str.getClass();
        map.getClass();
        List list = (List) map.get(e(str));
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                xb8 xb8Var = (xb8) obj;
                if (num == null || xb8Var.g == null || Math.abs(num.intValue() - xb8Var.g.intValue()) <= 2) {
                    arrayList.add(obj);
                }
            }
            xb8 xb8Var2 = (xb8) (arrayList.size() == 1 ? arrayList.get(0) : null);
            if (xb8Var2 != null) {
                return xb8Var2.a;
            }
        }
        return null;
    }

    public static xb8 g(xb8 xb8Var, Long l, Long l2) {
        Long lD = xb8Var.k;
        if (l != null) {
            lD = d(lD, l);
        }
        Long l3 = lD;
        Long lD2 = xb8Var.l;
        if (l2 != null) {
            lD2 = d(lD2, l2);
        }
        return xb8.a(xb8Var, null, null, null, null, null, null, null, false, false, l3, lD2, null, false, false, false, 521215);
    }

    public static xb8 h(xb8 xb8Var, xb8 xb8Var2, Long l, Long l2) {
        String str = xb8Var.d;
        String str2 = xb8Var2.c;
        String str3 = xb8Var.c;
        boolean zE0 = rp8.e0(str3);
        String str4 = xb8Var.b;
        if (rp8.e0(str4)) {
            str4 = xb8Var2.b;
        }
        String str5 = zE0 ? str2 : str3;
        if (str.length() == 0 && (zE0 || str3.equals(str2))) {
            str = xb8Var2.d;
        }
        String str6 = xb8Var.e;
        if (str6 == null) {
            str6 = xb8Var2.e;
        }
        String str7 = xb8Var.f;
        if (str7 == null) {
            str7 = xb8Var2.f;
        }
        Integer num = xb8Var.g;
        if (num == null) {
            num = xb8Var2.g;
        }
        String str8 = xb8Var.h;
        if (str8 == null) {
            str8 = xb8Var2.h;
        }
        boolean z = xb8Var.i || xb8Var2.i;
        Long lD = xb8Var.k;
        if (l != null) {
            lD = d(lD, l);
        }
        Long lD2 = xb8Var.l;
        if (l2 != null) {
            lD2 = d(lD2, l2);
        }
        return xb8.a(xb8Var, str4, str5, str, str6, str7, num, str8, z, false, lD, lD2, null, false, false, false, 520705);
    }

    public static Long i(Long l) {
        if (l == null || l.longValue() <= 0) {
            return null;
        }
        return l.longValue() < 100000000000L ? Long.valueOf(l.longValue() * 1000) : l;
    }

    public static xb8 j(hz5 hz5Var, List list, Map map, Long l, Long l2) {
        map.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            zy5 zy5Var = (zy5) map.get(str);
            g76 g76Var = null;
            if (zy5Var != null) {
                if (rp8.e0(zy5Var.b) || zy5Var.e) {
                    zy5Var = null;
                }
                if (zy5Var != null) {
                    g76Var = new g76(str, zy5Var.b);
                }
            }
            if (g76Var != null) {
                arrayList.add(g76Var);
            }
        }
        return new xb8(hz5Var.a, hz5Var.b, i81.Q0(arrayList, ", ", null, null, new lj5((byte) 2), 30), i81.Q0(arrayList, ",", null, null, new lj5((byte) 3), 30), hz5Var.e, hz5Var.f, hz5Var.c, l(hz5Var.d), hz5Var.g, hz5Var.p, l, l2, null, false, hz5Var.o, hz5Var.q, 126976);
    }

    public static String k(String str) {
        str.getClass();
        String string = rp8.D0(str).toString();
        Locale locale = Locale.ROOT;
        return fo0.r(locale, string, locale);
    }

    public static String l(String str) {
        String string;
        if (str == null || (string = rp8.D0(str).toString()) == null) {
            return null;
        }
        if (zp8.N(string, "https://", false) || zp8.N(string, "http://", false)) {
            return string;
        }
        return null;
    }
}
