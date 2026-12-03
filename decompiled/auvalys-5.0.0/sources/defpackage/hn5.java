package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hn5 {
    public final long a;
    public final long b;
    public final boolean c;

    public hn5(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final hn5 a(hn5 hn5Var) {
        return new hn5(dy5.f(this.a, hn5Var.a), Math.max(this.b, hn5Var.b), this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hn5)) {
            return false;
        }
        hn5 hn5Var = (hn5) obj;
        return dy5.c(this.a, hn5Var.a) && this.b == hn5Var.b && this.c == hn5Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + wl1.c(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbQ = wl1.q("MouseWheelScrollDelta(value=", dy5.h(this.a), ", timeMillis=", this.b);
        sbQ.append(", shouldApplyImmediately=");
        sbQ.append(this.c);
        sbQ.append(")");
        return sbQ.toString();
    }
}
