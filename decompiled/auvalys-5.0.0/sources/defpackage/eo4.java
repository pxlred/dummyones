package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eo4 {
    public final mt4 a;
    public final long b;
    public final boolean c;

    static {
        lt4 lt4Var = mt4.Companion;
    }

    public eo4(mt4 mt4Var, long j, boolean z) {
        mt4Var.getClass();
        this.a = mt4Var;
        this.b = j;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eo4)) {
            return false;
        }
        eo4 eo4Var = (eo4) obj;
        return tt3.o0(this.a, eo4Var.a) && this.b == eo4Var.b && this.c == eo4Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + wl1.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Load(song=" + this.a + ", posMs=" + this.b + ", playing=" + this.c + ")";
    }
}
