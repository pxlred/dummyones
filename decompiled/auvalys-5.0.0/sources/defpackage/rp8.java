package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class rp8 extends zp8 {
    public static String A0(int i, String str) {
        str.getClass();
        if (i < 0) {
            qi0.m(u06.l("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static Boolean B0(String str) {
        str.getClass();
        if (str.equals("true")) {
            return Boolean.TRUE;
        }
        if (str.equals("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static Set C0(String str) {
        int length = str.length();
        if (length == 0) {
            return le2.X;
        }
        if (length == 1) {
            return kz7.z0(Character.valueOf(str.charAt(0)));
        }
        int length2 = str.length();
        if (length2 > 128) {
            length2 = 128;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(r65.g0(length2));
        for (int i = 0; i < str.length(); i++) {
            linkedHashSet.add(Character.valueOf(str.charAt(i)));
        }
        return linkedHashSet;
    }

    public static CharSequence D0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zL = y76.L(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zL) {
                    break;
                }
                length--;
            } else if (zL) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String E0(String str, char... cArr) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            char cCharAt = str.charAt(!z ? i : length);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (cCharAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            boolean z2 = i2 >= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static CharSequence F0(String str) {
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!y76.L(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }

    public static String G0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char cCharAt = str.charAt(length);
                int length2 = cArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        i2 = -1;
                        break;
                    }
                    if (cCharAt == cArr[i2]) {
                        break;
                    }
                    i2++;
                }
                if (i2 < 0) {
                    charSequenceSubSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return charSequenceSubSequence.toString();
    }

    public static CharSequence H0(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!y76.L(charSequence.charAt(i))) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    public static String I0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                charSequenceSubSequence = "";
                break;
            }
            char cCharAt = str.charAt(i);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (cCharAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            if (i2 < 0) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                break;
            }
            i++;
        }
        return charSequenceSubSequence.toString();
    }

    public static boolean R(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (c0(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (a0(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean S(CharSequence charSequence, char c) {
        charSequence.getClass();
        return b0(charSequence, c, 0, 2) >= 0;
    }

    public static String T(int i, String str) {
        str.getClass();
        if (i < 0) {
            qi0.m(u06.l("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static String U(int i, String str) {
        str.getClass();
        if (i < 0) {
            qi0.m(u06.l("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length() - i;
        if (length < 0) {
            length = 0;
        }
        return A0(length, str);
    }

    public static boolean V(CharSequence charSequence, String str) {
        return charSequence instanceof String ? zp8.F((String) charSequence, str, false) : l0(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean W(String str, char c) {
        return str.length() > 0 && y76.x(str.charAt(str.length() - 1), c, false);
    }

    public static char X(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        w57.n("Char sequence is empty.");
        return (char) 0;
    }

    public static Character Y(int i, String str) {
        if (i < 0 || i >= str.length()) {
            return null;
        }
        return Character.valueOf(str.charAt(i));
    }

    public static final int Z(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? a0(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int a0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        ns3 ns3Var;
        if (z2) {
            charSequence.getClass();
            int length = charSequence.length() - 1;
            if (i > length) {
                i = length;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            ns3Var = new ns3(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length2 = charSequence.length();
            if (i2 > length2) {
                i2 = length2;
            }
            ns3Var = new ps3(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = ns3Var.Z;
        int i4 = ns3Var.Y;
        int i5 = ns3Var.X;
        if (!z3 || !(charSequence2 instanceof String)) {
            boolean z4 = z;
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z5 = z4;
                    z4 = z5;
                    if (!l0(charSequence4, 0, charSequence3, i5, charSequence2.length(), z5)) {
                        if (i5 == i4) {
                            break;
                        }
                        i5 += i3;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    } else {
                        return i5;
                    }
                }
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            int i6 = i5;
            while (true) {
                String str = (String) charSequence2;
                boolean z6 = z;
                if (!zp8.I(0, i6, str.length(), str, (String) charSequence, z6)) {
                    if (i6 == i4) {
                        break;
                    }
                    i6 += i3;
                    z = z6;
                } else {
                    return i6;
                }
            }
        }
        return -1;
    }

    public static int b0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? d0(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int c0(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return Z(charSequence, str, i, z);
    }

    public static final int d0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(rt.W0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (y76.x(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    public static boolean e0(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!y76.L(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static char f0(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        w57.n("Char sequence is empty.");
        return (char) 0;
    }

    public static int g0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            charSequence.getClass();
            i = charSequence.length() - 1;
        }
        charSequence.getClass();
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(rt.W0(cArr), i);
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            i = length;
        }
        while (-1 < i) {
            if (y76.x(cArr[0], charSequence.charAt(i), false)) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static int h0(CharSequence charSequence, String str, int i) {
        int length;
        if ((i & 2) != 0) {
            charSequence.getClass();
            length = charSequence.length() - 1;
        } else {
            length = 0;
        }
        int i2 = length;
        charSequence.getClass();
        str.getClass();
        return !(charSequence instanceof String) ? a0(charSequence, str, i2, 0, false, true) : ((String) charSequence).lastIndexOf(str, i2);
    }

    public static List i0(CharSequence charSequence) {
        gj4 gj4Var = new gj4(charSequence);
        if (!gj4Var.hasNext()) {
            return ge2.X;
        }
        Object next = gj4Var.next();
        if (!gj4Var.hasNext()) {
            return r55.Y(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (gj4Var.hasNext()) {
            arrayList.add(gj4Var.next());
        }
        return arrayList;
    }

    public static String j0(String str, int i, char c) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            qi0.n(u06.l("Desired length ", i, " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            sb.append((CharSequence) str);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(c);
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static String k0(String str, int i, char c) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            qi0.n(u06.l("Desired length ", i, " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(c);
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static final boolean l0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!y76.x(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String m0(String str, String str2) {
        str.getClass();
        return zp8.N(str, str2, false) ? str.substring(str2.length()) : str;
    }

    public static String n0(String str, String str2) {
        str.getClass();
        return V(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static StringBuilder o0(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < i) {
            ju1.m(wl1.l("End index (", i2, ") is less than start index (", i, ")."));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i);
        sb.append(charSequence2);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static final void p0(int i) {
        if (i >= 0) {
            return;
        }
        qi0.m(u06.k(i, "Limit must be non-negative, but was "));
    }

    public static final List q0(CharSequence charSequence, String str, int i) {
        p0(i);
        int iZ = Z(charSequence, str, 0, false);
        if (iZ == -1 || i == 1) {
            return r55.Y(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iZ).toString());
            length = str.length() + iZ;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            iZ = Z(charSequence, str, length, false);
        } while (iZ != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List r0(CharSequence charSequence, char[] cArr) {
        charSequence.getClass();
        byte b = 1;
        if (cArr.length == 1) {
            return q0(charSequence, String.valueOf(cArr[0]), 0);
        }
        p0(0);
        yo3 yo3Var = new yo3(new p02(charSequence, 0, new gk5(cArr, (byte) 21)), b);
        ArrayList arrayList = new ArrayList(j81.r0(yo3Var, 10));
        Iterator it = yo3Var.iterator();
        while (true) {
            o02 o02Var = (o02) it;
            if (!o02Var.hasNext()) {
                return arrayList;
            }
            ps3 ps3Var = (ps3) o02Var.next();
            ps3Var.getClass();
            arrayList.add(charSequence.subSequence(ps3Var.X, ps3Var.Y + 1).toString());
        }
    }

    public static List s0(CharSequence charSequence, String[] strArr, int i) {
        byte b = 4;
        int i2 = (i & 4) != 0 ? 0 : 2;
        charSequence.getClass();
        byte b2 = 1;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() > 0) {
                return q0(charSequence, str, i2);
            }
        }
        p0(i2);
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        yo3 yo3Var = new yo3(new p02(charSequence, i2, new p93(listAsList, b)), b2);
        ArrayList arrayList = new ArrayList(j81.r0(yo3Var, 10));
        Iterator it = yo3Var.iterator();
        while (true) {
            o02 o02Var = (o02) it;
            if (!o02Var.hasNext()) {
                return arrayList;
            }
            ps3 ps3Var = (ps3) o02Var.next();
            ps3Var.getClass();
            arrayList.add(charSequence.subSequence(ps3Var.X, ps3Var.Y + 1).toString());
        }
    }

    public static String t0(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iB0 = b0(str, c, 0, 6);
        return iB0 == -1 ? str2 : str.substring(iB0 + 1, str.length());
    }

    public static String u0(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iC0 = c0(str, str2, 0, false, 6);
        return iC0 == -1 ? str3 : str.substring(str2.length() + iC0, str.length());
    }

    public static String v0(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iG0 = g0(str, c, 0, 6);
        return iG0 == -1 ? str2 : str.substring(iG0 + 1, str.length());
    }

    public static String w0(String str, char c) {
        str.getClass();
        str.getClass();
        int iB0 = b0(str, c, 0, 6);
        return iB0 == -1 ? str : str.substring(0, iB0);
    }

    public static String x0(String str, String str2) {
        str.getClass();
        str.getClass();
        int iC0 = c0(str, str2, 0, false, 6);
        return iC0 == -1 ? str : str.substring(0, iC0);
    }

    public static String y0(String str, char c) {
        int iG0 = g0(str, c, 0, 6);
        return iG0 == -1 ? str : str.substring(0, iG0);
    }

    public static CharSequence z0(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i < 0) {
            qi0.m(u06.l("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(0, i);
    }
}
