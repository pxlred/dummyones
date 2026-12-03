package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u54 {
    public final String a;
    public final String b;
    public final Long c;

    public u54(String str, String str2, Long l) {
        this.a = str;
        this.b = str2;
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u54)) {
            return false;
        }
        u54 u54Var = (u54) obj;
        return this.a.equals(u54Var.a) && this.b.equals(u54Var.b) && tt3.o0(this.c, u54Var.c);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        Long l = this.c;
        return iC + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Option(id=", this.a, ", accessKey=", this.b, ", durationMs=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
