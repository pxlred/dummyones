package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wb9 {
    public static final ub9 e = new ub9();
    public final double a;
    public final double b;
    public final g93 c;
    public final HashMap d = new HashMap();

    public wb9(double d, double d2, g93 g93Var) {
        this.a = d;
        this.b = d2;
        this.c = g93Var;
    }

    public final g93 a(double d) {
        if (d == 99.0d) {
            double d2 = this.a;
            if (d2 >= 105.0d && d2 < 125.0d) {
                return new g93(b(99));
            }
        }
        return new g93(rr5.o0(this.a, this.b, d));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(int i) {
        Integer numValueOf;
        Integer numValueOf2 = Integer.valueOf(i);
        HashMap map = this.d;
        Integer num = (Integer) map.get(numValueOf2);
        if (num != null) {
            return num.intValue();
        }
        if (i == 99) {
            double d = this.a;
            if (d < 105.0d || d >= 125.0d) {
                int iO0 = rr5.o0(this.a, this.b, i);
                dt1.W(iO0);
                rw.Q(iO0);
                numValueOf = Integer.valueOf(iO0);
            } else {
                int iB = b(98);
                int iB2 = b(100);
                numValueOf = Integer.valueOf((k75.m0(((iB & 255) + (iB2 & 255)) / 2.0f) & 255) | ((k75.m0((((iB >>> 16) & 255) + ((iB2 >>> 16) & 255)) / 2.0f) & 255) << 16) | (-16777216) | ((k75.m0((((iB >>> 8) & 255) + ((iB2 >>> 8) & 255)) / 2.0f) & 255) << 8));
            }
        }
        map.put(Integer.valueOf(i), numValueOf);
        return numValueOf.intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb9)) {
            return false;
        }
        wb9 wb9Var = (wb9) obj;
        return Double.compare(this.a, wb9Var.a) == 0 && Double.compare(this.b, wb9Var.b) == 0 && this.c.equals(wb9Var.c);
    }

    public final int hashCode() {
        return u06.a(this.b, Double.hashCode(this.a) * 31, 31) + this.c.a;
    }

    public final String toString() {
        return "TonalPalette(hue=" + this.a + ", chroma=" + this.b + ", keyColor=" + this.c + ")";
    }
}
