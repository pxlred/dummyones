package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wi1 {
    public final int a;
    public final long b;
    public final xi1 c;
    public final ru9 d;

    public wi1(int i, long j, xi1 xi1Var, ru9 ru9Var) {
        this.a = i;
        this.b = j;
        this.c = xi1Var;
        this.d = ru9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi1)) {
            return false;
        }
        wi1 wi1Var = (wi1) obj;
        return this.a == wi1Var.a && this.b == wi1Var.b && this.c == wi1Var.c && tt3.o0(this.d, wi1Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + wl1.c(this.b, Integer.hashCode(this.a) * 31, 31)) * 31;
        ru9 ru9Var = this.d;
        return iHashCode + (ru9Var == null ? 0 : ru9Var.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.a + ", timestamp=" + this.b + ", type=" + this.c + ", structureCompat=" + this.d + ")";
    }
}
