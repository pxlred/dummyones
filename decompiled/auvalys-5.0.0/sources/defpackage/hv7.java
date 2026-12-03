package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hv7 {
    public final m83 a;
    public final long b;
    public final gv7 c;
    public final boolean d;

    public hv7(m83 m83Var, long j, gv7 gv7Var, boolean z) {
        this.a = m83Var;
        this.b = j;
        this.c = gv7Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hv7)) {
            return false;
        }
        hv7 hv7Var = (hv7) obj;
        return this.a == hv7Var.a && dy5.c(this.b, hv7Var.b) && this.c == hv7Var.c && this.d == hv7Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + wl1.c(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.a + ", position=" + dy5.h(this.b) + ", anchor=" + this.c + ", visible=" + this.d + ")";
    }
}
