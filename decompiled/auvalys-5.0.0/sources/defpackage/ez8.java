package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ez8 {
    public static final p34 a = o32.e(new mu8(13));

    public static String a(int i, String str) {
        str.getClass();
        int i2 = 0;
        while (true) {
            if (i2 >= str.length()) {
                break;
            }
            if (Character.isISOControl(str.charAt(i2))) {
                int length = str.length();
                char[] cArr = new char[length];
                for (int i3 = 0; i3 < length; i3++) {
                    cArr[i3] = Character.isISOControl(str.charAt(i3)) ? ' ' : str.charAt(i3);
                }
                str = new String(cArr);
            } else {
                i2++;
            }
        }
        String string = rp8.D0(str).toString();
        if (string.length() <= i) {
            return string;
        }
        if (Character.isHighSurrogate(string.charAt(i - 1))) {
            i--;
        }
        return rp8.F0(string.substring(0, i)).toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nz8 b(nz8 nz8Var) {
        String string;
        int iIntValue;
        nz8Var.getClass();
        List<cz8> list = nz8Var.d;
        HashSet hashSet = new HashSet();
        List<qz8> list2 = nz8Var.c;
        int i = 150;
        ArrayList arrayList = new ArrayList(Math.min(list2.size(), 150));
        for (qz8 qz8Var : list2) {
            if (arrayList.size() >= i) {
                break;
            }
            String string2 = rp8.D0(qz8Var.a).toString();
            if (c(string2) && hashSet.add(string2)) {
                String strA = a(200, qz8Var.b);
                List<String> list3 = qz8Var.c;
                ArrayList arrayList2 = new ArrayList(Math.min(list3.size(), 3));
                HashSet hashSet2 = new HashSet();
                for (String str : list3) {
                    if (arrayList2.size() >= 3) {
                        break;
                    }
                    String strA2 = a(100, str);
                    gd7 gd7Var = ku.d;
                    String strW = y06.W(strA2);
                    if (strW.length() > 0 && hashSet2.add(strW)) {
                        arrayList2.add(strA2);
                    }
                }
                Integer num = qz8Var.d;
                if (num == null || 1 > (iIntValue = num.intValue()) || iIntValue >= 86401) {
                    num = null;
                }
                String str2 = qz8Var.e;
                if (str2 == null || (string = rp8.D0(str2).toString()) == null || string.length() > 500 || !zp8.N(string, "https://", true) || string.length() <= 8) {
                    string = null;
                    int iB = v62.B(qz8Var.f, 1, 1000);
                    ArrayList arrayList3 = g71.a;
                    d64 d64VarC = g71.c(qz8Var.g);
                    String strD = d64VarC == null ? g71.d(d64VarC) : null;
                    bm5 bm5VarA = g71.a(qz8Var.h);
                    String strB = bm5VarA == null ? g71.b(bm5VarA) : null;
                    Integer num2 = qz8Var.i;
                    arrayList.add(new qz8(string2, strA, arrayList2, num, string, iB, strD, strB, num2 != null ? Integer.valueOf(v62.B(num2.intValue(), 0, 100)) : null, qz8Var.j));
                    i = 150;
                } else {
                    for (int i2 = 0; i2 < string.length(); i2++) {
                        char cCharAt = string.charAt(i2);
                        if (y76.L(cCharAt) || Character.isISOControl(cCharAt)) {
                            string = null;
                            break;
                        }
                    }
                    int iB2 = v62.B(qz8Var.f, 1, 1000);
                    ArrayList arrayList32 = g71.a;
                    d64 d64VarC2 = g71.c(qz8Var.g);
                    if (d64VarC2 == null) {
                    }
                    bm5 bm5VarA2 = g71.a(qz8Var.h);
                    if (bm5VarA2 == null) {
                    }
                    Integer num22 = qz8Var.i;
                    arrayList.add(new qz8(string2, strA, arrayList2, num, string, iB2, strD, strB, num22 != null ? Integer.valueOf(v62.B(num22.intValue(), 0, 100)) : null, qz8Var.j));
                    i = 150;
                }
            }
        }
        HashSet hashSet3 = new HashSet();
        int i3 = 60;
        ArrayList arrayList4 = new ArrayList(Math.min(list.size(), 60));
        for (cz8 cz8Var : list) {
            if (arrayList4.size() >= i3) {
                break;
            }
            String str3 = cz8Var.a;
            List<hz8> list4 = cz8Var.c;
            String strA3 = a(100, str3);
            gd7 gd7Var2 = ku.d;
            String strW2 = y06.W(strA3);
            if (strW2.length() != 0 && hashSet3.add(strW2)) {
                HashSet hashSet4 = new HashSet();
                hashSet4.add(strW2);
                ArrayList arrayList5 = new ArrayList(Math.min(list4.size(), 8));
                for (hz8 hz8Var : list4) {
                    if (arrayList5.size() >= 8) {
                        break;
                    }
                    String strA4 = a(100, hz8Var.a);
                    gd7 gd7Var3 = ku.d;
                    String strW3 = y06.W(strA4);
                    if (strW3.length() != 0 && hashSet4.add(strW3)) {
                        arrayList5.add(new hz8(strA4, v62.B(hz8Var.b, 1, 100)));
                    }
                }
                arrayList4.add(new cz8(v62.B(cz8Var.b, 1, 1000), strA3, arrayList5));
                i3 = 60;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map = new HashMap();
        for (Map.Entry entry : nz8Var.e.entrySet()) {
            String str4 = (String) entry.getKey();
            float fFloatValue = ((Number) entry.getValue()).floatValue();
            d64 d64VarC3 = g71.c(str4);
            if (d64VarC3 != null) {
                String strD2 = g71.d(d64VarC3);
                if (Math.abs(fFloatValue) <= Float.MAX_VALUE) {
                    Float f = (Float) map.get(strD2);
                    map.put(strD2, Float.valueOf(Math.max(f != null ? f.floatValue() : 0.0f, v62.A(fFloatValue, 0.0f, 1.0f))));
                }
            }
        }
        ArrayList arrayList6 = g71.a;
        int size = arrayList6.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList6.get(i4);
            i4++;
            String str5 = (String) obj;
            Float f2 = (Float) map.get(str5);
            if (f2 != null) {
                float fFloatValue2 = f2.floatValue();
                if (fFloatValue2 > 0.0f) {
                    linkedHashMap.put(str5, Float.valueOf(fFloatValue2));
                }
            }
        }
        return new nz8(nz8Var.a, nz8Var.b, arrayList, arrayList4, linkedHashMap);
    }

    public static boolean c(String str) {
        str.getClass();
        if (str.length() > 0 && str.length() <= 32) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '_' || cCharAt == '-'))) {
                }
            }
            return true;
        }
        return false;
    }
}
