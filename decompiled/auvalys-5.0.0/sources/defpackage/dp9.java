package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dp9 {
    public final long a;
    public final long b;
    public final hq2 c;
    public final boolean d;

    public dp9(long j, long j2, hq2 hq2Var, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = hq2Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp9)) {
            return false;
        }
        dp9 dp9Var = (dp9) obj;
        return di9.a(this.a, dp9Var.a) && di9.a(this.b, dp9Var.b) && tt3.o0(this.c, dp9Var.c) && this.d == dp9Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + wl1.c(this.b, Long.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("VeilConfig(initialColor=", p81.i(this.a), ", targetColor=", p81.i(this.b), ", animationSpec=");
        sbO.append(this.c);
        sbO.append(", matchParentSize=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
