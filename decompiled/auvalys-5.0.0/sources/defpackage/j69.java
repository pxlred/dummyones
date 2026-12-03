package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j69 {
    public static final j69 a = new j69();
    public static final gd7 b = new gd7("[ \t\r\n]+");

    public static String a(int i, String str) {
        int iB = v62.B(i, 0, str.length());
        if (1 <= iB && iB < str.length() && Character.isHighSurrogate(str.charAt(iB - 1))) {
            iB--;
        }
        return rp8.F0(str.substring(0, iB)).toString();
    }

    public static String b(String str, kp6 kp6Var, float f, float f2, float f3, k79 k79Var) {
        str.getClass();
        if (str.length() == 0 || k79Var.a(str, kp6Var, f, f2) <= f3) {
            return str;
        }
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = ((i + length) + 1) / 2;
            if (k79Var.a(wl1.n(a(i2, str), "…"), kp6Var, f, f2) <= f3) {
                i = i2;
            } else {
                length = i2 - 1;
            }
        }
        String strA = a(i, str);
        return strA.length() == 0 ? "" : strA.concat("…");
    }

    public static float c(String str, kp6 kp6Var, float f, float f2, float f3, dp5 dp5Var) {
        str.getClass();
        while (f > f2 && dp5Var.a(str, kp6Var, f, 0.0f) > f3) {
            f -= 2.0f;
        }
        return Math.max(f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.ArrayList] */
    public static i69 d(j69 j69Var, String str, kp6 kp6Var, float f, float f2, float f3, int i, k79 k79Var) {
        float f4;
        ArrayList arrayListZ;
        ge2 ge2Var;
        ge2 ge2Var2;
        String strN;
        str.getClass();
        String string = rp8.D0(str).toString();
        gd7 gd7Var = b;
        List listG = gd7Var.g(string);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        ge2 ge2Var3 = ge2.X;
        int i2 = 0;
        if (zIsEmpty) {
            return new i69(f, ge2Var3, false);
        }
        float fMax = f;
        while (true) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = i2;
            String str2 = "";
            while (true) {
                f4 = 0.0f;
                arrayListZ = null;
                if (i3 >= size) {
                    ge2Var = ge2Var3;
                    if (str2.length() > 0) {
                        arrayList2.add(str2);
                    }
                    if (arrayList2.size() > i) {
                        break;
                    }
                } else {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    String str3 = (String) obj2;
                    if (k79Var.a(str3, kp6Var, fMax, 0.0f) > f3) {
                        ge2Var = ge2Var3;
                        break;
                    }
                    if (str2.length() == 0) {
                        ge2Var = ge2Var3;
                        strN = str3;
                    } else {
                        ge2Var = ge2Var3;
                        strN = u06.n(str2, " ", str3);
                    }
                    if (k79Var.a(strN, kp6Var, fMax, 0.0f) <= f3) {
                        str2 = strN;
                    } else {
                        arrayList2.add(str2);
                        if (arrayList2.size() >= i) {
                            break;
                        }
                        str2 = str3;
                    }
                    ge2Var3 = ge2Var;
                }
            }
            arrayList2 = null;
            if (arrayList2 != null) {
                if (arrayList2.size() == 2) {
                    int size2 = arrayList.size();
                    float fMax2 = Float.MAX_VALUE;
                    for (int i4 = 1; i4 < size2; i4++) {
                        String strQ0 = i81.Q0(arrayList.subList(0, i4), " ", null, null, null, 62);
                        String strQ02 = i81.Q0(arrayList.subList(i4, arrayList.size()), " ", null, null, null, 62);
                        float fA = k79Var.a(strQ0, kp6Var, fMax, 0.0f);
                        float fA2 = k79Var.a(strQ02, kp6Var, fMax, 0.0f);
                        if (fA <= f3 && fA2 <= f3 && Math.max(fA, fA2) < fMax2) {
                            fMax2 = Math.max(fA, fA2);
                            arrayListZ = r55.Z(strQ0, strQ02);
                        }
                    }
                    if (arrayListZ != null) {
                        arrayList2 = arrayListZ;
                    }
                }
                return new i69(fMax, arrayList2, false);
            }
            if (fMax <= f2) {
                List listG2 = gd7Var.g(rp8.D0(str).toString());
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listG2) {
                    if (((String) obj3).length() > 0) {
                        arrayList3.add(obj3);
                    }
                }
                et etVar = new et(arrayList3);
                if (etVar.isEmpty() || i <= 0) {
                    ge2Var2 = ge2Var;
                } else {
                    ?? arrayList4 = new ArrayList();
                    while (true) {
                        if (etVar.isEmpty() || arrayList4.size() >= i) {
                            break;
                        }
                        if (arrayList4.size() == i - 1) {
                            arrayList4.add(b(i81.Q0(etVar, " ", null, null, null, 62), kp6Var, f2, f4, f3, k79Var));
                            break;
                        }
                        String strSubstring = "";
                        while (true) {
                            if (etVar.isEmpty()) {
                                break;
                            }
                            String str4 = (String) etVar.first();
                            String strN2 = strSubstring.length() == 0 ? str4 : u06.n(strSubstring, " ", str4);
                            if (k79Var.a(strN2, kp6Var, f2, 0.0f) <= f3) {
                                strSubstring = strN2;
                            } else if (strSubstring.length() == 0) {
                                int length = str4.length() - 1;
                                while (length > 1 && k79Var.a(str4.substring(0, length), kp6Var, f2, 0.0f) > f3) {
                                    length--;
                                }
                                if (1 <= length && length < str4.length()) {
                                    int i5 = length - 1;
                                    if (Character.isHighSurrogate(str4.charAt(i5))) {
                                        length = length >= 2 ? i5 : length + 1;
                                    }
                                }
                                int iB = v62.B(length, 1, str4.length());
                                strSubstring = str4.substring(0, iB);
                                if (iB >= str4.length()) {
                                    etVar.removeFirst();
                                } else {
                                    etVar.set(0, str4.substring(iB));
                                }
                            }
                        }
                        arrayList4.add(strSubstring);
                        f4 = 0.0f;
                    }
                    ge2Var2 = arrayList4;
                }
                return new i69(f2, ge2Var2, true);
            }
            fMax = Math.max(f2, fMax - 2.0f);
            ge2Var3 = ge2Var;
            i2 = 0;
        }
    }
}
