package defpackage;

import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class lu8 {
    public static final List a = r55.Z("zaneva://sync", "auralys://sync");

    /* JADX WARN: Removed duplicated region for block: B:111:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ku8 a(String str) {
        Object obj;
        String str2;
        String string;
        Integer numO;
        int iIntValue;
        String str3;
        String str4;
        String string2;
        Object tg7Var;
        int iB0;
        Object tg7Var2;
        String string3 = str != null ? rp8.D0(str).toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        String str5 = string3;
        if (str5.length() <= 4096) {
            ArrayList arrayListB1 = i81.b1(r55.Y("auvalys://sync"), a);
            int size = arrayListB1.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = arrayListB1.get(i);
                int i2 = i + 1;
                String str6 = (String) obj;
                if (str5.regionMatches(true, 0, str6, 0, str6.length())) {
                    break;
                }
                i = i2;
            }
            String str7 = (String) obj;
            if (str7 != null) {
                String strSubstring = str5.substring(str7.length());
                if (zp8.N(strSubstring, "/", false)) {
                    strSubstring = strSubstring.substring(1);
                }
                if (zp8.N(strSubstring, "?", false)) {
                    HashMap map = new HashMap();
                    Iterator it = rp8.r0(strSubstring.substring(1), new char[]{'&'}).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str8 = (String) it.next();
                            if (str8.length() != 0 && (iB0 = rp8.b0(str8, '=', 0, 6)) > 0) {
                                String lowerCase = str8.substring(0, iB0).toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                try {
                                    tg7Var2 = URLDecoder.decode(str8.substring(iB0 + 1), "UTF-8");
                                } catch (Throwable th) {
                                    tg7Var2 = new tg7(th);
                                }
                                if (tg7Var2 instanceof tg7) {
                                    tg7Var2 = null;
                                }
                                String str9 = (String) tg7Var2;
                                if (str9 == null) {
                                    break;
                                }
                                map.putIfAbsent(lowerCase, str9);
                            }
                        } else {
                            String str10 = (String) map.get("v");
                            if (str10 != null) {
                                if (!tt3.o0(rp8.D0(str10).toString(), "1")) {
                                    return ju8.a;
                                }
                                String str11 = (String) map.get("h");
                                if (str11 != null) {
                                    List listR0 = rp8.r0(str11, new char[]{','});
                                    ArrayList arrayList = new ArrayList(j81.r0(listR0, 10));
                                    Iterator it2 = listR0.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add(rp8.n0(rp8.m0(rp8.D0((String) it2.next()).toString(), "["), "]"));
                                    }
                                    if (!arrayList.isEmpty() && arrayList.size() <= 16) {
                                        if (arrayList.isEmpty()) {
                                            str2 = (String) map.get("p");
                                            if (str2 != null && (string = rp8.D0(str2).toString()) != null && (numO = zp8.O(10, string)) != null && 1 <= (iIntValue = numO.intValue()) && iIntValue < 65536) {
                                                str3 = (String) map.get("k");
                                                if (str3 == null) {
                                                    StringBuilder sb = new StringBuilder();
                                                    for (int i3 = 0; i3 < str3.length(); i3++) {
                                                        char cCharAt = str3.charAt(i3);
                                                        if (!y76.L(cCharAt)) {
                                                            sb.append(cCharAt);
                                                        }
                                                    }
                                                    String string4 = sb.toString();
                                                    if (string4.length() != 0 && string4.length() <= 64) {
                                                        try {
                                                            tg7Var = Base64.getUrlDecoder().decode(string4);
                                                        } catch (Throwable th2) {
                                                            tg7Var = new tg7(th2);
                                                        }
                                                        if (tg7Var instanceof tg7) {
                                                            tg7Var = null;
                                                        }
                                                        byte[] bArr = (byte[]) tg7Var;
                                                        if (bArr == null || bArr.length != 32) {
                                                            bArr = null;
                                                        }
                                                        if (bArr != null) {
                                                            List listS1 = i81.s1(i81.w1(qu8.b(arrayList)));
                                                            if (listS1.isEmpty()) {
                                                                return hu8.a;
                                                            }
                                                            String str12 = (String) map.get("n");
                                                            if (str12 == null || (string2 = rp8.D0(str12).toString()) == null) {
                                                                str4 = (String) i81.J0(listS1);
                                                            } else {
                                                                String strA0 = rp8.A0(80, string2);
                                                                str4 = strA0.length() > 0 ? strA0 : null;
                                                                if (str4 == null) {
                                                                }
                                                            }
                                                            return new iu8(new fu8(listS1, iIntValue, bArr, str4));
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            int size2 = arrayList.size();
                                            int i4 = 0;
                                            loop3: while (i4 < size2) {
                                                Object obj2 = arrayList.get(i4);
                                                i4++;
                                                String str13 = (String) obj2;
                                                if (str13.length() == 0 || str13.length() > 255) {
                                                    break;
                                                }
                                                for (int i5 = 0; i5 < str13.length(); i5++) {
                                                    char cCharAt2 = str13.charAt(i5);
                                                    if (y76.L(cCharAt2) || cCharAt2 == '/' || cCharAt2 == '\\') {
                                                        break loop3;
                                                    }
                                                }
                                            }
                                            str2 = (String) map.get("p");
                                            if (str2 != null) {
                                                str3 = (String) map.get("k");
                                                if (str3 == null) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return gu8.a;
    }
}
