package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class xg3 {
    static {
        ci0 ci0Var = ci0.h0;
        zh0.g("\"\\");
        zh0.g("\t ,=");
    }

    public static final boolean a(kg7 kg7Var) {
        if (tt3.o0(kg7Var.X.b, "HEAD")) {
            return false;
        }
        int i = kg7Var.h0;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && zn9.k(kg7Var) == -1 && !"chunked".equalsIgnoreCase(kg7.d(kg7Var, "Transfer-Encoding"))) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(t tVar, zg3 zg3Var, i93 i93Var) {
        int i;
        List list;
        yk1 yk1Var;
        zg3 zg3Var2;
        long j;
        yk1 yk1Var2;
        String strSubstring;
        tVar.getClass();
        zg3Var.getClass();
        i93Var.getClass();
        if (tVar == t.V0) {
            return;
        }
        Pattern pattern = yk1.j;
        int size = i93Var.size();
        int i2 = 0;
        ArrayList arrayList = null;
        while (true) {
            i = 2;
            if (i2 >= size) {
                break;
            }
            if ("Set-Cookie".equalsIgnoreCase(i93Var.b(i2))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(i93Var.f(i2));
            }
            i2++;
        }
        List listUnmodifiableList = ge2.X;
        if (arrayList != null) {
            List listUnmodifiableList2 = Collections.unmodifiableList(arrayList);
            listUnmodifiableList2.getClass();
            list = listUnmodifiableList2;
        } else {
            list = listUnmodifiableList;
        }
        int size2 = list.size();
        int i3 = 0;
        ArrayList arrayList2 = null;
        while (i3 < size2) {
            String str = (String) list.get(i3);
            str.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c = ';';
            int iH = zn9.h(str, ';', 0, 0, 6);
            char c2 = '=';
            int iH2 = zn9.h(str, '=', 0, iH, i);
            if (iH2 == iH) {
                yk1Var = null;
            } else {
                int iN = zn9.n(0, iH2, str);
                String strSubstring2 = str.substring(iN, zn9.o(iN, iH2, str));
                if (strSubstring2.length() != 0 && zn9.m(strSubstring2) == -1) {
                    int iN2 = zn9.n(iH2 + 1, iH, str);
                    String strSubstring3 = str.substring(iN2, zn9.o(iN2, iH, str));
                    if (zn9.m(strSubstring3) == -1) {
                        int i4 = iH + 1;
                        int length = str.length();
                        boolean z = false;
                        boolean z2 = false;
                        boolean z3 = false;
                        long j2 = -1;
                        long jZ0 = 253402300799999L;
                        String strSubstring4 = null;
                        String str2 = null;
                        boolean z4 = true;
                        while (true) {
                            if (i4 < length) {
                                int iG = zn9.g(str, c, i4, length);
                                int iG2 = zn9.g(str, c2, i4, iG);
                                int iN3 = zn9.n(i4, iG2, str);
                                String strSubstring5 = str.substring(iN3, zn9.o(iN3, iG2, str));
                                if (iG2 < iG) {
                                    int iN4 = zn9.n(iG2 + 1, iG, str);
                                    strSubstring = str.substring(iN4, zn9.o(iN4, iG, str));
                                } else {
                                    strSubstring = "";
                                }
                                if (strSubstring5.equalsIgnoreCase("expires")) {
                                    try {
                                        jZ0 = oz.z0(strSubstring.length(), strSubstring);
                                        z2 = true;
                                    } catch (NumberFormatException | IllegalArgumentException unused) {
                                    }
                                } else if (strSubstring5.equalsIgnoreCase("max-age")) {
                                    try {
                                        j2 = Long.parseLong(strSubstring);
                                        if (j2 <= 0) {
                                            j2 = Long.MIN_VALUE;
                                        }
                                    } catch (NumberFormatException e) {
                                        Pattern patternCompile = Pattern.compile("-?\\d+");
                                        patternCompile.getClass();
                                        if (!patternCompile.matcher(strSubstring).matches()) {
                                            throw e;
                                        }
                                        j2 = zp8.N(strSubstring, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                    }
                                    z2 = true;
                                } else if (strSubstring5.equalsIgnoreCase("domain")) {
                                    if (zp8.F(strSubstring, ".", false)) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    String strM0 = v62.m0(rp8.m0(strSubstring, "."));
                                    if (strM0 == null) {
                                        throw new IllegalArgumentException();
                                    }
                                    str2 = strM0;
                                    z4 = false;
                                } else if (strSubstring5.equalsIgnoreCase("path")) {
                                    strSubstring4 = strSubstring;
                                } else if (strSubstring5.equalsIgnoreCase("secure")) {
                                    z3 = true;
                                } else if (strSubstring5.equalsIgnoreCase("httponly")) {
                                    z = true;
                                }
                                i4 = iG + 1;
                                c = ';';
                                c2 = '=';
                            } else {
                                if (j2 == Long.MIN_VALUE) {
                                    zg3Var2 = zg3Var;
                                    j = Long.MIN_VALUE;
                                } else if (j2 != -1) {
                                    long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * 1000 : Long.MAX_VALUE);
                                    if (j3 < jCurrentTimeMillis || j3 > 253402300799999L) {
                                        zg3Var2 = zg3Var;
                                        j = 253402300799999L;
                                    } else {
                                        zg3Var2 = zg3Var;
                                        j = j3;
                                    }
                                } else {
                                    zg3Var2 = zg3Var;
                                    j = jZ0;
                                }
                                String str3 = zg3Var2.d;
                                if (str2 == null) {
                                    str2 = str3;
                                } else if (!tt3.o0(str3, str2) && (!zp8.F(str3, str2, false) || str3.charAt((str3.length() - str2.length()) - 1) != '.' || zn9.f.d(str3))) {
                                    yk1Var2 = null;
                                    yk1Var = yk1Var2;
                                }
                                if (str3.length() == str2.length() || PublicSuffixDatabase.g.a(str2) != null) {
                                    if (strSubstring4 == null || !zp8.N(strSubstring4, "/", false)) {
                                        String strB = zg3Var2.b();
                                        int iG0 = rp8.g0(strB, '/', 0, 6);
                                        strSubstring4 = iG0 != 0 ? strB.substring(0, iG0) : "/";
                                    }
                                    yk1Var2 = new yk1(strSubstring2, strSubstring3, j, str2, strSubstring4, z3, z, z2, z4);
                                }
                                yk1Var = yk1Var2;
                            }
                        }
                    }
                }
            }
            if (yk1Var != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(yk1Var);
            }
            i3++;
            i = 2;
        }
        if (arrayList2 != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            listUnmodifiableList.getClass();
        }
        listUnmodifiableList.isEmpty();
    }
}
