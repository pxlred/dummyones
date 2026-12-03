package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c4 extends z3 {
    public static c4 c;

    @Override // defpackage.z3
    public final int[] b(int i) {
        int length = e().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < length && e().charAt(i) == '\n' && (e().charAt(i) == '\n' || (i != 0 && e().charAt(i - 1) != '\n'))) {
            i++;
        }
        if (i >= length) {
            return null;
        }
        int i2 = i + 1;
        while (i2 < length && !m(i2)) {
            i2++;
        }
        return c(i, i2);
    }

    @Override // defpackage.z3
    public final int[] k(int i) {
        int length = e().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && e().charAt(i - 1) == '\n' && !m(i)) {
            i--;
        }
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        while (i2 > 0 && (e().charAt(i2) == '\n' || (i2 != 0 && e().charAt(i2 - 1) != '\n'))) {
            i2--;
        }
        return c(i2, i);
    }

    public final boolean m(int i) {
        if (i <= 0 || e().charAt(i - 1) == '\n') {
            return false;
        }
        return i == e().length() || e().charAt(i) == '\n';
    }
}
