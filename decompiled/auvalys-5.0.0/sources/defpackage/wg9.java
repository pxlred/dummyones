package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wg9 {
    public final b15 a;
    public final Long b;

    public wg9(b15 b15Var, Long l) {
        this.a = b15Var;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wg9)) {
            return false;
        }
        wg9 wg9Var = (wg9) obj;
        return this.a.equals(wg9Var.a) && tt3.o0(this.b, wg9Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        Long l = this.b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "TtmlResult(doc=" + this.a + ", bodyDurationMs=" + this.b + ")";
    }
}
