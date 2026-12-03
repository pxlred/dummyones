package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class tp8 extends sp8 {
    public static String A(String str) {
        List listI0 = rp8.i0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI0) {
            if (!rp8.e0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!y76.L(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Integer num = (Integer) i81.W0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listI0.size();
        int size2 = listI0.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listI0.iterator();
        while (true) {
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length3);
                i81.P0(arrayList3, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                r55.l0();
                throw null;
            }
            String str3 = (String) next;
            String strT = ((i == 0 || i == size2) && rp8.e0(str3)) ? null : rp8.T(iIntValue, str3);
            if (strT != null) {
                arrayList3.add(strT);
            }
            i = i3;
        }
    }

    public static String B(String str) {
        if (rp8.e0("|")) {
            qi0.n("marginPrefix must be non-blank string.");
            return null;
        }
        List listI0 = rp8.i0(str);
        int length = str.length();
        listI0.size();
        int size = listI0.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listI0) {
            int i2 = i + 1;
            if (i < 0) {
                r55.l0();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && rp8.e0(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!y76.L(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && zp8.M(i3, str2, "|", false)) ? str2.substring("|".length() + i3) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        i81.P0(arrayList, sb, "\n", null, 124);
        return sb.toString();
    }

    public static String z(String str) {
        byte b = 5;
        return nx7.f0(new ee9(new tt(str, b), new ub8("    ", b)), "\n", null, 62);
    }
}
