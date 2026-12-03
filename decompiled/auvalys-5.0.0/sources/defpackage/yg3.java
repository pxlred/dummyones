package defpackage;

import java.io.EOFException;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yg3 {
    public String a;
    public String d;
    public final ArrayList f;
    public ArrayList g;
    public String h;
    public String b = "";
    public String c = "";
    public int e = -1;

    public yg3() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add("");
    }

    public final void a(String str) {
        str.getClass();
        g(str, 0, str.length(), false, false);
    }

    public final void b(String str, String str2) {
        str.getClass();
        ArrayList arrayList = this.g;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.g = arrayList;
        }
        arrayList.add(ww1.L(0, 0, 219, str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false));
        ArrayList arrayList2 = this.g;
        arrayList2.getClass();
        arrayList2.add(str2 != null ? ww1.L(0, 0, 219, str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false) : null);
    }

    public final zg3 c() {
        ArrayList arrayList;
        String str = this.a;
        if (str == null) {
            qi0.p("scheme == null");
            return null;
        }
        String strR = ww1.R(0, 0, 7, this.b);
        String strR2 = ww1.R(0, 0, 7, this.c);
        String str2 = this.d;
        if (str2 == null) {
            qi0.p("host == null");
            return null;
        }
        int iD = d();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList3.add(ww1.R(0, 0, 7, (String) obj));
        }
        ArrayList arrayList4 = this.g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(j81.r0(arrayList4, 10));
            int size2 = arrayList4.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList4.get(i2);
                i2++;
                String str3 = (String) obj2;
                arrayList.add(str3 != null ? ww1.R(0, 0, 3, str3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.h;
        return new zg3(str, strR, strR2, str2, iD, arrayList3, arrayList, str4 != null ? ww1.R(0, 0, 7, str4) : null, toString());
    }

    public final int d() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        String str = this.a;
        str.getClass();
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public final void e(String str) {
        str.getClass();
        String strM0 = v62.m0(ww1.R(0, 0, 7, str));
        if (strM0 != null) {
            this.d = strM0;
        } else {
            qi0.n("unexpected host: ".concat(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(zg3 zg3Var, String str) {
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        ArrayList arrayList2;
        char cCharAt;
        yg3 yg3Var = this;
        String str2 = str;
        str2.getClass();
        byte[] bArr = zn9.a;
        int iN = zn9.n(0, str2.length(), str2);
        int iO = zn9.o(iN, str2.length(), str2);
        int i5 = -1;
        if (iO - iN < 2) {
            i = -1;
        } else {
            char cCharAt2 = str2.charAt(iN);
            if ((tt3.s0(cCharAt2, 97) >= 0 && tt3.s0(cCharAt2, 122) <= 0) || (tt3.s0(cCharAt2, 65) >= 0 && tt3.s0(cCharAt2, 90) <= 0)) {
                i = iN + 1;
                while (true) {
                    if (i >= iO) {
                        break;
                    }
                    char cCharAt3 = str2.charAt(i);
                    if (('a' <= cCharAt3 && cCharAt3 < '{') || (('A' <= cCharAt3 && cCharAt3 < '[') || (('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                        i++;
                    } else if (cCharAt3 != ':') {
                        break;
                    }
                }
                i = -1;
            }
        }
        int i6 = 1;
        if (i != -1) {
            if (zp8.M(iN, str2, "https:", true)) {
                yg3Var.a = "https";
                iN += 6;
            } else {
                if (!zp8.M(iN, str2, "http:", true)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str2.substring(0, i) + '\'');
                }
                yg3Var.a = "http";
                iN += 5;
            }
        } else {
            if (zg3Var == null) {
                qi0.n("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str2.length() > 6 ? rp8.A0(6, str2).concat("...") : str2));
                return;
            }
            yg3Var.a = zg3Var.a;
        }
        int i7 = iN;
        int i8 = 0;
        while (true) {
            i2 = i6;
            if (i7 >= iO || !((cCharAt = str2.charAt(i7)) == '\\' || cCharAt == '/')) {
                break;
            }
            i8++;
            i7++;
            i6 = i2;
        }
        char c = '?';
        ArrayList arrayList3 = yg3Var.f;
        char c2 = '#';
        if (i8 >= 2 || zg3Var == null || !tt3.o0(zg3Var.a, yg3Var.a)) {
            int i9 = iN + i8;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                iN = zn9.f(i9, iO, str2, "@/\\?#");
                char cCharAt4 = iN != iO ? str2.charAt(iN) : (char) 65535;
                if (cCharAt4 == 65535 || cCharAt4 == c2 || cCharAt4 == '/' || cCharAt4 == '\\' || cCharAt4 == c) {
                    break;
                }
                if (cCharAt4 == '@') {
                    if (i10 == 0) {
                        int iG = zn9.g(str2, ':', i9, iN);
                        arrayList2 = arrayList3;
                        String strL = ww1.L(i9, iG, 240, str2, " \"':;<=>@[]^`{}|/\\?#", true);
                        if (i11 != 0) {
                            strL = u06.s(new StringBuilder(yg3Var.b), "%40", strL);
                        }
                        yg3Var.b = strL;
                        if (iG != iN) {
                            int i12 = iG + 1;
                            iN = iN;
                            yg3Var.c = ww1.L(i12, iN, 240, str, " \"':;<=>@[]^`{}|/\\?#", true);
                            i10 = i2;
                        } else {
                            iN = iN;
                        }
                        str2 = str;
                        i11 = i2;
                    } else {
                        arrayList2 = arrayList3;
                        StringBuilder sb = new StringBuilder(yg3Var.c);
                        sb.append("%40");
                        str2 = str;
                        sb.append(ww1.L(i9, iN, 240, str2, " \"':;<=>@[]^`{}|/\\?#", true));
                        yg3Var.c = sb.toString();
                    }
                    i9 = iN + 1;
                    arrayList3 = arrayList2;
                    c2 = '#';
                    c = '?';
                }
            }
            int i13 = i9;
            arrayList = arrayList3;
            int i14 = i13;
            while (true) {
                if (i14 >= iN) {
                    i3 = iN;
                    break;
                }
                char cCharAt5 = str2.charAt(i14);
                if (cCharAt5 == '[') {
                    do {
                        i14++;
                        if (i14 >= iN) {
                            break;
                        }
                    } while (str2.charAt(i14) != ']');
                } else if (cCharAt5 == ':') {
                    i3 = i14;
                    break;
                }
                i14++;
            }
            int i15 = i3 + 1;
            if (i15 < iN) {
                yg3Var.d = v62.m0(ww1.R(i13, i3, 4, str2));
                try {
                    i4 = Integer.parseInt(ww1.L(i15, iN, 248, str2, "", false));
                } catch (NumberFormatException unused) {
                }
                if (i2 > i4 || i4 >= 65536) {
                    i4 = -1;
                }
                yg3Var.e = i4;
                if (i4 == -1) {
                    throw new IllegalArgumentException(("Invalid URL port: \"" + str2.substring(i15, iN) + '\"').toString());
                }
            } else {
                yg3Var.d = v62.m0(ww1.R(i13, i3, 4, str2));
                String str3 = yg3Var.a;
                str3.getClass();
                if (str3.equals("http")) {
                    i5 = 80;
                } else if (str3.equals("https")) {
                    i5 = 443;
                }
                yg3Var.e = i5;
            }
            if (yg3Var.d == null) {
                throw new IllegalArgumentException(("Invalid URL host: \"" + str2.substring(i13, i3) + '\"').toString());
            }
        } else {
            yg3Var.b = zg3Var.e();
            yg3Var.c = zg3Var.a();
            yg3Var.d = zg3Var.d;
            yg3Var.e = zg3Var.e;
            arrayList3.clear();
            arrayList3.addAll(zg3Var.c());
            if (iN == iO || str2.charAt(iN) == '#') {
                String strD = zg3Var.d();
                yg3Var.g = strD != null ? ww1.S(ww1.L(0, 0, 211, strD, " \"'<>#", true)) : null;
            }
            arrayList = arrayList3;
        }
        int iF = zn9.f(iN, iO, str2, "?#");
        if (iN != iF) {
            char cCharAt6 = str2.charAt(iN);
            if (cCharAt6 == '/' || cCharAt6 == '\\') {
                ArrayList arrayList4 = arrayList;
                arrayList4.clear();
                arrayList4.add("");
                iN++;
            } else {
                arrayList.set(arrayList.size() - 1, "");
            }
            while (iN < iF) {
                int iF2 = zn9.f(iN, iF, str2, "/\\");
                boolean z = iF2 < iF;
                String str4 = str2;
                yg3Var.g(str4, iN, iF2, z, true);
                yg3 yg3Var2 = yg3Var;
                str2 = str4;
                iN = z ? iF2 + 1 : iF2;
                yg3Var = yg3Var2;
            }
        }
        yg3 yg3Var3 = yg3Var;
        if (iF < iO && str2.charAt(iF) == '?') {
            int iG2 = zn9.g(str2, '#', iF, iO);
            str2 = str;
            yg3Var3.g = ww1.S(ww1.L(iF + 1, iG2, 208, str, " \"'<>#", true));
            iF = iG2;
        }
        if (iF >= iO || str2.charAt(iF) != '#') {
            return;
        }
        yg3Var3.h = ww1.L(iF + 1, iO, 176, str, "", true);
    }

    public final void g(String str, int i, int i2, boolean z, boolean z2) throws EOFException {
        String strL = ww1.L(i, i2, 240, str, " \"<>^`{}|/\\?#", z2);
        if (strL.equals(".") || strL.equalsIgnoreCase("%2e")) {
            return;
        }
        boolean zEquals = strL.equals("..");
        ArrayList arrayList = this.f;
        if (zEquals || strL.equalsIgnoreCase("%2e.") || strL.equalsIgnoreCase(".%2e") || strL.equalsIgnoreCase("%2e%2e")) {
            if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                arrayList.add("");
                return;
            } else {
                arrayList.set(arrayList.size() - 1, "");
                return;
            }
        }
        if (((CharSequence) arrayList.get(arrayList.size() - 1)).length() == 0) {
            arrayList.set(arrayList.size() - 1, strL);
        } else {
            arrayList.add(strL);
        }
        if (z) {
            arrayList.add("");
        }
    }

    public final void h(String str) {
        if (str.equalsIgnoreCase("http")) {
            this.a = "http";
        } else if (str.equalsIgnoreCase("https")) {
            this.a = "https";
        } else {
            qi0.n("unexpected scheme: ".concat(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (rp8.S(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        int i = -1;
        if (this.e != -1 || this.a != null) {
            int iD = d();
            String str3 = this.a;
            if (str3 == null) {
                sb.append(':');
                sb.append(iD);
            } else {
                if (str3.equals("http")) {
                    i = 80;
                } else if (str3.equals("https")) {
                    i = 443;
                }
                if (iD != i) {
                }
            }
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append((String) arrayList.get(i2));
        }
        if (this.g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.g;
            arrayList2.getClass();
            ns3 ns3VarI0 = v62.i0(v62.n0(0, arrayList2.size()), 2);
            int i3 = ns3VarI0.X;
            int i4 = ns3VarI0.Y;
            int i5 = ns3VarI0.Z;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    String str4 = (String) arrayList2.get(i3);
                    String str5 = (String) arrayList2.get(i3 + 1);
                    if (i3 > 0) {
                        sb.append('&');
                    }
                    sb.append(str4);
                    if (str5 != null) {
                        sb.append('=');
                        sb.append(str5);
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        return sb.toString();
    }
}
