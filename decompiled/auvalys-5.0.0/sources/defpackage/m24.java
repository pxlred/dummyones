package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m24 {
    public final String a;
    public final h24 b;

    public m24(String str, h24 h24Var) {
        this.a = str;
        this.b = h24Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m24)) {
            return false;
        }
        m24 m24Var = (m24) obj;
        return this.a.equals(m24Var.a) && this.b == m24Var.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        h24 h24Var = this.b;
        return iHashCode + (h24Var == null ? 0 : h24Var.hashCode());
    }

    public final String toString() {
        return "Typed(code=" + this.a + ", kind=" + this.b + ")";
    }
}
