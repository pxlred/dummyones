package defpackage;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hx9 {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final i86 a = new i86();
    public final StringBuilder b = new StringBuilder();

    public static String a(i86 i86Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = i86Var.b;
        int i2 = i86Var.c;
        while (i < i2 && !z) {
            char c2 = (char) i86Var.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        i86Var.O(i - i86Var.b);
        return sb.toString();
    }

    public static String b(i86 i86Var, StringBuilder sb) {
        c(i86Var);
        if (i86Var.a() == 0) {
            return null;
        }
        String strA = a(i86Var, sb);
        if (!strA.isEmpty()) {
            return strA;
        }
        return "" + ((char) i86Var.A());
    }

    public static void c(i86 i86Var) {
        while (true) {
            for (boolean z = true; i86Var.a() > 0 && z; z = false) {
                int i = i86Var.b;
                byte[] bArr = i86Var.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    i86Var.O(1);
                } else {
                    int i2 = i86Var.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                }
                                if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            i86Var.O(i2 - i86Var.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
