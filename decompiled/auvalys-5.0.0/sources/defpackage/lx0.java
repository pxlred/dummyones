package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class lx0 {
    public static final ps3 a = new ps3(127462, 127487, 1);
    public static final ps3 b = new ps3(127995, 127999, 1);
    public static final ps3 c = new ps3(917536, 917631, 1);

    /* JADX WARN: Removed duplicated region for block: B:54:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(String str) {
        int iCharCount;
        str.getClass();
        int length = str.length();
        int iCharCount2 = 0;
        int i = 0;
        loop0: while (iCharCount2 < length) {
            int iCodePointAt = str.codePointAt(iCharCount2);
            if (Character.isWhitespace(iCodePointAt)) {
                iCharCount2 += Character.charCount(iCodePointAt);
            } else {
                if (iCodePointAt != 35 && iCodePointAt != 42 && (48 > iCodePointAt || iCodePointAt >= 58)) {
                    ps3 ps3Var = a;
                    int i2 = ps3Var.X;
                    int i3 = ps3Var.Y;
                    if (iCodePointAt <= i3 && i2 <= iCodePointAt) {
                        int iCharCount3 = Character.charCount(iCodePointAt) + iCharCount2;
                        if (iCharCount3 < length) {
                            int i4 = ps3Var.X;
                            int iCodePointAt2 = str.codePointAt(iCharCount3);
                            if (i4 <= iCodePointAt2 && iCodePointAt2 <= i3) {
                                i++;
                                iCharCount2 = Character.charCount(str.codePointAt(iCharCount3)) + iCharCount3;
                            }
                        }
                        return 0;
                    }
                    if (b(iCodePointAt, Character.charCount(iCodePointAt) + iCharCount2, str)) {
                        i++;
                        iCharCount2 = Character.charCount(iCodePointAt) + iCharCount2;
                        while (iCharCount2 < length) {
                            int iCodePointAt3 = str.codePointAt(iCharCount2);
                            if (iCodePointAt3 == 65039 || iCodePointAt3 == 65038) {
                                iCharCount = Character.charCount(iCodePointAt3);
                            } else {
                                ps3 ps3Var2 = b;
                                int i5 = ps3Var2.X;
                                if (iCodePointAt3 > ps3Var2.Y || i5 > iCodePointAt3) {
                                    ps3 ps3Var3 = c;
                                    int i6 = ps3Var3.X;
                                    if ((iCodePointAt3 > ps3Var3.Y || i6 > iCodePointAt3) && iCodePointAt3 != 8419) {
                                        if (iCodePointAt3 != 8205) {
                                            break;
                                        }
                                        iCharCount2++;
                                        if (iCharCount2 >= length) {
                                            break loop0;
                                        }
                                        int iCodePointAt4 = str.codePointAt(iCharCount2);
                                        if (!b(iCodePointAt4, Character.charCount(iCodePointAt4) + iCharCount2, str)) {
                                            break loop0;
                                        }
                                        iCharCount = Character.charCount(iCodePointAt4);
                                    }
                                }
                            }
                            iCharCount2 += iCharCount;
                        }
                        if (i > 12) {
                        }
                    }
                    return 0;
                }
                int i7 = iCharCount2 + 1;
                if (i7 < length && str.codePointAt(i7) == 65039) {
                    i7 = iCharCount2 + 2;
                }
                if (i7 >= length || str.codePointAt(i7) != 8419) {
                    return 0;
                }
                i++;
                iCharCount2 = i7 + 1;
            }
        }
        return i;
    }

    public static boolean b(int i, int i2, String str) {
        if (126976 <= i && i < 129792) {
            ps3 ps3Var = a;
            int i3 = ps3Var.X;
            if (i <= ps3Var.Y && i3 <= i) {
                return false;
            }
            ps3 ps3Var2 = b;
            return i > ps3Var2.Y || ps3Var2.X > i;
        }
        if (9728 <= i && i < 10176) {
            return true;
        }
        if (8960 <= i && i < 9216) {
            return true;
        }
        if ((11008 <= i && i < 11264) || i == 12336 || i == 12349 || i == 12951 || i == 12953) {
            return true;
        }
        if (i2 >= str.length() || str.codePointAt(i2) != 65039) {
            return false;
        }
        if (Character.getType(i) != 28) {
            return 8192 <= i && i < 11264;
        }
        return true;
    }

    public static String c(String str) {
        str.getClass();
        String strReplace = str.replace('\n', ' ');
        strReplace.getClass();
        String string = rp8.D0(strReplace).toString();
        return string.length() <= 80 ? string : wl1.n(rp8.F0(rp8.A0(79, string)).toString(), "…");
    }
}
