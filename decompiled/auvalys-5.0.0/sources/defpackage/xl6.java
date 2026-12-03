package defpackage;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xl6 {
    public static final xl6 a = new xl6();
    public static final gd7 b = new gd7("^[A-Za-z0-9_-]{1,64}$");
    public static final p34 c = o32.e(new vg6(18));

    public static String a(String str, String str2, List list) {
        y34 y34Var = new y34();
        s22.b0(y34Var, "key", str);
        s22.b0(y34Var, "title", b(a, str2));
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u28 u28Var = (u28) it.next();
            y34 y34Var2 = new y34();
            s22.b0(y34Var2, "id", u28Var.a);
            s22.b0(y34Var2, "title", u28Var.b);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = u28Var.c.iterator();
            while (it2.hasNext()) {
                c44 c44VarB = i34.b((String) it2.next());
                c44VarB.getClass();
                arrayList2.add(c44VarB);
            }
            y34Var2.b(new w24(arrayList2), "artists");
            String str3 = u28Var.d;
            if (str3 != null) {
                s22.b0(y34Var2, "thumb", str3);
            } else {
                y34Var2.b(u34.INSTANCE, "thumb");
            }
            Integer num = u28Var.e;
            if (num != null) {
                s22.a0(y34Var2, "dur", num);
            } else {
                y34Var2.b(u34.INSTANCE, "dur");
            }
            arrayList.add(y34Var2.a());
        }
        y34Var.b(new w24(arrayList), "songs");
        return y34Var.a().toString();
    }

    public static String b(xl6 xl6Var, String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile("\\s+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll(" ");
        strReplaceAll.getClass();
        String string = rp8.D0(strReplaceAll).toString();
        if (string.length() == 0) {
            string = "Playlist";
        }
        return rp8.F0(rp8.A0(80, string)).toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Set c(String str) {
        String strA;
        x34 x34VarI = i(str);
        if (x34VarI == null) {
            return le2.X;
        }
        Object obj = x34VarI.get("features");
        Iterable<h34> iterable = obj instanceof w24 ? (w24) obj : null;
        if (iterable == null) {
            iterable = ge2.X;
        }
        ArrayList arrayList = new ArrayList();
        for (h34 h34Var : iterable) {
            c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
            if (c44Var == null) {
                strA = null;
            } else {
                if (!c44Var.b()) {
                    c44Var = null;
                }
                if (c44Var != null) {
                    strA = c44Var.a();
                }
            }
            if (strA != null) {
                arrayList.add(strA);
            }
        }
        return i81.x1(arrayList);
    }

    public static String d(String str, ArrayList arrayList) {
        str.getClass();
        String string = rp8.D0(str).toString();
        if (string.length() == 0) {
            string = "Playlist";
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String lowerCase = rp8.D0((String) obj).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            hashSet.add(lowerCase);
        }
        String lowerCase2 = string.toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        if (!hashSet.contains(lowerCase2)) {
            return string;
        }
        int i2 = 2;
        while (true) {
            String lowerCase3 = (string + " (" + i2 + ")").toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
            if (!hashSet.contains(lowerCase3)) {
                return string + " (" + i2 + ")";
            }
            i2++;
        }
    }

    public static String e(String str) {
        String string;
        if (str == null || (string = rp8.D0(str).toString()) == null) {
            return null;
        }
        if (!zp8.N(string, "https://", false) || string.length() > 500) {
            return null;
        }
        for (int i = 0; i < string.length(); i++) {
            if (y76.L(string.charAt(i))) {
                return null;
            }
        }
        return string;
    }

    public static String f(String str) {
        str.getClass();
        String strM0 = rp8.m0(str, "local:");
        if (b.d(strM0)) {
            return strM0;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(cx0.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return "h".concat(rp8.A0(40, rt.R0(bArrDigest, "", new vg6((byte) 17), 30)));
    }

    public static Long g(x34 x34Var, String str) {
        String strA;
        Double D;
        Object obj = x34Var.get(str);
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var != null) {
            if (c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null && (strA = c44Var.a()) != null && (D = yp8.D(strA)) != null) {
                if (Math.abs(D.doubleValue()) > Double.MAX_VALUE) {
                    D = null;
                }
                if (D != null) {
                    return Long.valueOf((long) D.doubleValue());
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList h(String str) {
        Object tg7Var;
        w24 w24Var;
        int i;
        String strL;
        String strL2;
        String string;
        yr5 yr5Var;
        int iLongValue;
        ArrayList arrayList = null;
        if (!rp8.e0(str) && str.length() <= 1000000) {
            try {
                tg7Var = c.d(str);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            h34 h34Var = (h34) tg7Var;
            if (h34Var != null) {
                if (h34Var instanceof w24) {
                    w24Var = (w24) h34Var;
                } else if (h34Var instanceof x34) {
                    Object obj = ((x34) h34Var).get("playlists");
                    w24Var = obj instanceof w24 ? (w24) obj : null;
                    if (w24Var != null) {
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = w24Var.X.iterator();
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    h34 h34Var2 = (h34) it.next();
                    x34 x34Var = h34Var2 instanceof x34 ? (x34) h34Var2 : null;
                    if (x34Var != null && (strL = l(x34Var, "key")) != null) {
                        String str2 = b.d(strL) ? strL : null;
                        if (str2 != null && (strL2 = l(x34Var, "code")) != null && (string = rp8.D0(strL2).toString()) != null) {
                            String str3 = (string.length() <= 0 || string.length() > 16) ? null : string;
                            if (str3 == null) {
                                yr5Var = null;
                            } else {
                                String strL3 = l(x34Var, "title");
                                if (strL3 == null) {
                                    strL3 = "";
                                }
                                String strA0 = rp8.A0(80, strL3);
                                Long lG = g(x34Var, "count");
                                if (lG != null && (iLongValue = (int) lG.longValue()) >= 0) {
                                    i = iLongValue;
                                }
                                int i2 = i;
                                Long lG2 = g(x34Var, "updated");
                                long j = 0;
                                if (lG2 != null) {
                                    long jLongValue = lG2.longValue();
                                    if (jLongValue >= 0) {
                                        j = jLongValue;
                                    }
                                }
                                yr5Var = new yr5(i2, j, str2, str3, strA0);
                            }
                        }
                    }
                    if (yr5Var != null) {
                        arrayList2.add(yr5Var);
                    }
                }
                HashSet hashSet = new HashSet();
                arrayList = new ArrayList();
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    if (hashSet.add(((yr5) obj2).a)) {
                        arrayList.add(obj2);
                    }
                }
            }
        }
        return arrayList;
    }

    public static x34 i(String str) {
        Object tg7Var;
        if (rp8.e0(str) || str.length() > 1000000) {
            return null;
        }
        try {
            Object objD = c.d(str);
            tg7Var = objD instanceof x34 ? (x34) objD : null;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        return (x34) (tg7Var instanceof tg7 ? null : tg7Var);
    }

    public static vl6 j(List list) {
        list.getClass();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList(Math.min(list.size(), 500));
        Iterator it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            xb8 xb8Var = (xb8) it.next();
            xb8Var.getClass();
            String str = xb8Var.a;
            if (zp8.N(str, "local:", false) || xb8Var.r || !b.d(str)) {
                i++;
            } else if (hashSet.add(str)) {
                if (arrayList.size() < 500) {
                    arrayList.add(xb8Var);
                } else {
                    i2++;
                }
            }
        }
        return new vl6(arrayList, i, i2);
    }

    public static String l(x34 x34Var, String str) {
        Object obj = x34Var.get(str);
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var != null) {
            if (!c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null) {
                return c44Var.a();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q18 m(String str) {
        String strL;
        String string;
        x34 x34VarI = i(str);
        if (x34VarI != null && (strL = l(x34VarI, "code")) != null && (string = rp8.D0(strL).toString()) != null) {
            if (string.length() <= 0 || string.length() > 16) {
                string = null;
                if (string != null) {
                    String strL2 = l(x34VarI, "url");
                    String string2 = strL2 != null ? rp8.D0(strL2).toString() : null;
                    Long lG = g(x34VarI, "updated");
                    long j = 0;
                    if (lG != null) {
                        long jLongValue = lG.longValue();
                        if (jLongValue >= 0) {
                            j = jLongValue;
                        }
                    }
                    return new q18(j, string, string2);
                }
            } else {
                for (int i = 0; i < string.length(); i++) {
                    if (!Character.isLetterOrDigit(string.charAt(i))) {
                        string = null;
                        break;
                    }
                }
                if (string != null) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011a  */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v18, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final s28 k(String str) {
        String strL;
        String string;
        int i;
        int size;
        Long lG;
        String strA0;
        String string2;
        String string3;
        String strL2;
        String string4;
        ?? A0;
        String strA02;
        String strA;
        String string5;
        String strA03;
        Long lG2;
        u28 u28Var;
        String string6;
        String strA04;
        String strA2;
        String string7;
        x34 x34VarI = i(str);
        r28 r28Var = null;
        if (x34VarI != null && (strL = l(x34VarI, "code")) != null && (string = rp8.D0(strL).toString()) != null) {
            String str2 = (string.length() <= 0 || string.length() > 16) ? null : string;
            if (str2 != null) {
                Object obj = x34VarI.get("songs");
                List list = obj instanceof w24 ? (w24) obj : null;
                List list2 = ge2.X;
                if (list == null) {
                    list = list2;
                }
                ArrayList arrayList = new ArrayList();
                for (h34 h34Var : list) {
                    x34 x34Var = h34Var instanceof x34 ? (x34) h34Var : null;
                    if (x34Var != null && (strL2 = l(x34Var, "id")) != null && (string4 = rp8.D0(strL2).toString()) != null) {
                        String str3 = b.d(string4) ? string4 : null;
                        if (str3 == null) {
                            u28Var = null;
                        } else {
                            Object obj2 = (h34) x34Var.get("artists");
                            if (obj2 instanceof w24) {
                                A0 = new ArrayList();
                                for (h34 h34Var2 : (Iterable) obj2) {
                                    c44 c44Var = h34Var2 instanceof c44 ? (c44) h34Var2 : null;
                                    if (c44Var == null) {
                                        strA04 = null;
                                    } else {
                                        if (!c44Var.b()) {
                                            c44Var = null;
                                        }
                                        if (c44Var != null && (strA2 = c44Var.a()) != null && (string7 = rp8.D0(strA2).toString()) != null) {
                                            if (string7.length() <= 0) {
                                                string7 = null;
                                            }
                                            if (string7 != null) {
                                                strA04 = rp8.A0(100, string7);
                                            }
                                        }
                                    }
                                    if (strA04 != null) {
                                        A0.add(strA04);
                                    }
                                }
                            } else if (obj2 instanceof c44) {
                                if (!((c44) obj2).b()) {
                                    obj2 = null;
                                }
                                c44 c44Var2 = (c44) obj2;
                                if (c44Var2 == null || (strA = c44Var2.a()) == null || (string5 = rp8.D0(strA).toString()) == null) {
                                    strA02 = null;
                                    A0 = r55.a0(strA02);
                                } else {
                                    if (string5.length() <= 0) {
                                        string5 = null;
                                    }
                                    if (string5 != null) {
                                        strA02 = rp8.A0(100, string5);
                                    }
                                    A0 = r55.a0(strA02);
                                }
                            } else {
                                A0 = list2;
                            }
                            String strL3 = l(x34Var, "title");
                            if (strL3 == null || (string6 = rp8.D0(strL3).toString()) == null) {
                                strA03 = str3;
                                List listM1 = i81.m1(A0, 3);
                                String strE = e(l(x34Var, "thumb"));
                                lG2 = g(x34Var, "dur");
                                if (lG2 == null) {
                                    int iLongValue = (int) lG2.longValue();
                                    Integer numValueOf = (1 > iLongValue || iLongValue >= 86401) ? null : Integer.valueOf(iLongValue);
                                    u28Var = new u28(str3, strA03, listM1, strE, numValueOf);
                                }
                            } else {
                                if (string6.length() <= 0) {
                                    string6 = null;
                                }
                                if (string6 != null) {
                                    strA03 = rp8.A0(200, string6);
                                }
                                List listM12 = i81.m1(A0, 3);
                                String strE2 = e(l(x34Var, "thumb"));
                                lG2 = g(x34Var, "dur");
                                if (lG2 == null) {
                                }
                            }
                        }
                    }
                    if (u28Var != null) {
                        arrayList.add(u28Var);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    if (hashSet.add(((u28) obj3).a)) {
                        arrayList2.add(obj3);
                    }
                }
                List listM13 = i81.m1(arrayList2, 500);
                Object obj4 = x34VarI.get("owner");
                x34 x34Var2 = obj4 instanceof x34 ? (x34) obj4 : null;
                if (x34Var2 != null) {
                    String strL4 = l(x34Var2, "id");
                    String string8 = strL4 != null ? rp8.D0(strL4).toString() : null;
                    if (string8 == null) {
                        string8 = "";
                    }
                    String strL5 = l(x34Var2, "name");
                    String strA05 = (strL5 == null || (string3 = rp8.D0(strL5).toString()) == null) ? null : rp8.A0(60, string3);
                    if (strA05 == null) {
                        strA05 = "";
                    }
                    String strL6 = l(x34Var2, "username");
                    if (strL6 == null || (string2 = rp8.D0(strL6).toString()) == null) {
                        strA0 = null;
                        if (string8.length() == 0 || strA05.length() != 0 || strA0 != null) {
                            String strA06 = rp8.A0(64, string8);
                            if (strA05.length() == 0) {
                                strA05 = strA0 == null ? "" : strA0;
                            }
                            r28Var = new r28(strA06, strA05, strA0, rw.C(l(x34Var2, "avatar")));
                        }
                    } else {
                        String strM0 = rp8.m0(string2, "@");
                        if (strM0.length() <= 0) {
                            strM0 = null;
                        }
                        if (strM0 != null) {
                            strA0 = rp8.A0(40, strM0);
                        }
                        if (string8.length() == 0) {
                            String strA062 = rp8.A0(64, string8);
                            if (strA05.length() == 0) {
                            }
                            r28Var = new r28(strA062, strA05, strA0, rw.C(l(x34Var2, "avatar")));
                        }
                    }
                }
                Iterator it = listM13.iterator();
                long jIntValue = 0;
                while (it.hasNext()) {
                    jIntValue += ((u28) it.next()).e != null ? r5.intValue() : 0;
                }
                long j = 0;
                if (listM13.isEmpty()) {
                    Long lG3 = g(x34VarI, "count");
                    if (lG3 == null) {
                        i = 0;
                        if (jIntValue <= 0) {
                            Long lG4 = g(x34VarI, "dur");
                            if (lG4 != null) {
                                long jLongValue = lG4.longValue();
                                jIntValue = jLongValue < 0 ? 0L : jLongValue;
                            }
                        }
                        String strL7 = l(x34VarI, "title");
                        String strB = b(this, strL7 != null ? strL7 : "");
                        lG = g(x34VarI, "updated");
                        if (lG != null) {
                            long jLongValue2 = lG.longValue();
                            if (jLongValue2 >= 0) {
                                j = jLongValue2;
                            }
                        }
                        return new s28(str2, strB, r28Var, listM13, j, i, jIntValue);
                    }
                    int iLongValue2 = (int) lG3.longValue();
                    size = iLongValue2 < 0 ? 0 : iLongValue2;
                } else {
                    size = listM13.size();
                }
                i = size;
                if (jIntValue <= 0) {
                }
                String strL72 = l(x34VarI, "title");
                String strB2 = b(this, strL72 != null ? strL72 : "");
                lG = g(x34VarI, "updated");
                if (lG != null) {
                }
                return new s28(str2, strB2, r28Var, listM13, j, i, jIntValue);
            }
        }
        return null;
    }
}
