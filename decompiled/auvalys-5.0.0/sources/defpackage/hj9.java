package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hj9 {
    public static gj9 a(Object obj) {
        l33 l33Var = (l33) obj;
        gj9 gj9Var = l33Var.unknownFields;
        if (gj9Var != gj9.f) {
            return gj9Var;
        }
        gj9 gj9Var2 = new gj9(0, new int[8], new Object[8], true);
        l33Var.unknownFields = gj9Var2;
        return gj9Var2;
    }

    public static boolean b(int i, h21 h21Var, Object obj) throws cu3 {
        int i2 = h21Var.Y;
        d71 d71Var = (d71) h21Var.i0;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            h21Var.G(0);
            ((gj9) obj).c(i3 << 3, Long.valueOf(d71Var.s()));
            return true;
        }
        if (i4 == 1) {
            h21Var.G(1);
            ((gj9) obj).c((i3 << 3) | 1, Long.valueOf(d71Var.p()));
            return true;
        }
        if (i4 == 2) {
            ((gj9) obj).c((i3 << 3) | 2, h21Var.o());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw cu3.b();
            }
            h21Var.G(5);
            ((gj9) obj).c(5 | (i3 << 3), Integer.valueOf(d71Var.o()));
            return true;
        }
        gj9 gj9Var = new gj9(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new cu3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (h21Var.f() != Integer.MAX_VALUE && b(i7, h21Var, gj9Var)) {
        }
        if (i6 != h21Var.Y) {
            throw new cu3("Protocol message end-group tag did not match expected tag.");
        }
        if (gj9Var.e) {
            gj9Var.e = false;
        }
        ((gj9) obj).c(i5 | 3, gj9Var);
        return true;
    }
}
