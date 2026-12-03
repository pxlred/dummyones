package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jx0 {
    public final gx0 a;
    public final String b;
    public final String c;

    public jx0(gx0 gx0Var, String str, String str2) {
        this.a = gx0Var;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx0)) {
            return false;
        }
        jx0 jx0Var = (jx0) obj;
        return this.a == jx0Var.a && this.b.equals(jx0Var.b) && this.c.equals(jx0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + u06.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stamp(day=");
        sb.append(this.a);
        sb.append(", date=");
        sb.append(this.b);
        sb.append(", time=");
        return u06.s(sb, this.c, ")");
    }
}
