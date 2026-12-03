package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uj1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public uj1(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof uj1)) {
            return false;
        }
        uj1 uj1Var = (uj1) obj;
        return di9.a(this.a, uj1Var.a) && di9.a(this.b, uj1Var.b) && di9.a(this.c, uj1Var.c) && di9.a(this.d, uj1Var.d) && di9.a(this.e, uj1Var.e);
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + wl1.c(this.d, wl1.c(this.c, wl1.c(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strI = p81.i(this.a);
        String strI2 = p81.i(this.b);
        String strI3 = p81.i(this.c);
        String strI4 = p81.i(this.d);
        String strI5 = p81.i(this.e);
        StringBuilder sbO = um2.o("ContextMenuColors(backgroundColor=", strI, ", textColor=", strI2, ", iconColor=");
        um2.v(sbO, strI3, ", disabledTextColor=", strI4, ", disabledIconColor=");
        return u06.s(sbO, strI5, ")");
    }
}
