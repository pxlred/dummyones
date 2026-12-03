package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ip6 implements jp6 {
    public final tm5 a;
    public final float b;

    public ip6(tm5 tm5Var, float f) {
        tm5Var.getClass();
        this.a = tm5Var;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ip6)) {
            return false;
        }
        ip6 ip6Var = (ip6) obj;
        return this.a == ip6Var.a && Float.compare(this.b, ip6Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Running(output=" + this.a + ", progress=" + this.b + ")";
    }
}
