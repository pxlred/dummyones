package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class np5 {
    public static final char[] a = {'C', 'D', 'E', 'F', 'G', 'A', 'B'};
    public static final int[] b = {0, 2, 4, 5, 7, 9, 11};
    public static final int[] c = {0, 2, 4, 5, 7, 9, 11};
    public static final int[] d = {0, 2, 3, 5, 7, 8, 10};
    public static final String[] e = {"C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B"};
    public static final String[] f = {"C", "Db", "D", "Eb", "E", "F", "Gb", "G", "Ab", "A", "Bb", "B"};
    public static final String[] g = {"C", "Db", "D", "Eb", "E", "F", "F#", "G", "Ab", "A", "Bb", "B"};
    public static final String[] h = {"C", "C#", "D", "Eb", "E", "F", "F#", "G", "G#", "A", "Bb", "B"};
    public static final Set i = rt.i1(new Integer[]{5, 10, 3, 8, 1});

    public static String a(py0 py0Var, y44 y44Var) {
        py0Var.getClass();
        int i2 = py0Var.a;
        String strN = wl1.n(c(i2, y44Var), py0Var.b.X);
        int i3 = py0Var.c;
        return (i3 < 0 || i3 == i2) ? strN : u06.n(strN, "/", c(i3, y44Var));
    }

    public static String b(y44 y44Var) {
        y44Var.getClass();
        boolean z = y44Var.b;
        int i2 = y44Var.a;
        return wl1.n(z ? h[i2] : g[i2], z ? "m" : "");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(int i2, y44 y44Var) {
        char[] cArr;
        String strValueOf;
        int iD = d(i2);
        String[] strArr = e;
        if (y44Var == null) {
            return strArr[iD];
        }
        int iD2 = y44Var.a;
        boolean z = y44Var.b;
        int i3 = 0;
        char cCharAt = (z ? h[iD2] : g[iD2]).charAt(0);
        int i4 = 0;
        while (true) {
            cArr = a;
            if (i4 >= 7) {
                i4 = -1;
                break;
            }
            if (cCharAt == cArr[i4]) {
                break;
            }
            i4++;
        }
        int[] iArr = z ? d : c;
        int iD3 = d(iD - iD2);
        int iP0 = rt.P0(iD3, iArr);
        if (iP0 < 0) {
            if (!z) {
                if (iD3 != 1) {
                    if (iD3 != 3) {
                        if (iD3 != 6) {
                            i3 = iD3 != 8 ? 6 : 5;
                        }
                        i3 = 3;
                    }
                    i3 = 2;
                }
                iP0 = i3;
            } else if (iD3 != 1) {
                if (iD3 != 4) {
                    if (iD3 != 6) {
                        if (iD3 != 9) {
                        }
                        iP0 = i3;
                    }
                    i3 = 3;
                    iP0 = i3;
                }
                i3 = 2;
                iP0 = i3;
            } else {
                i3 = 1;
                iP0 = i3;
            }
        }
        int i5 = (i4 + iP0) % 7;
        int iD4 = d(iD - b[i5]);
        if (iD4 > 6) {
            iD4 -= 12;
        }
        if (iD4 == -1) {
            strValueOf = cArr[i5] + "b";
        } else if (iD4 == 0) {
            strValueOf = String.valueOf(cArr[i5]);
        } else if (iD4 != 1) {
            strValueOf = null;
        } else {
            strValueOf = cArr[i5] + "#";
        }
        if (strValueOf != null && !strValueOf.equals("E#") && !strValueOf.equals("B#") && !strValueOf.equals("Cb") && !strValueOf.equals("Fb")) {
            return strValueOf;
        }
        if (z) {
            iD2 = d(iD2 + 3);
        }
        return i.contains(Integer.valueOf(iD2)) ? f[iD] : strArr[iD];
    }

    public static int d(int i2) {
        return ((i2 % 12) + 12) % 12;
    }

    public static String e(y44 y44Var) {
        y44Var.getClass();
        return wl1.n(e[y44Var.a], y44Var.b ? "m" : "");
    }

    public static String f(py0 py0Var, y44 y44Var) {
        int i2 = py0Var.a;
        String strN = wl1.n(e[i2], py0Var.b.X);
        int i3 = py0Var.c;
        return (i3 < 0 || i3 == i2) ? strN : u06.n(strN, "/", c(i3, y44Var));
    }
}
