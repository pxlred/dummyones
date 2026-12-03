package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gt7 {
    public final jt7 a;
    public final jt7 b;

    public gt7(jt7 jt7Var, jt7 jt7Var2) {
        this.a = jt7Var;
        this.b = jt7Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gt7.class != obj.getClass()) {
            return false;
        }
        gt7 gt7Var = (gt7) obj;
        return this.a.equals(gt7Var.a) && this.b.equals(gt7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        jt7 jt7Var = this.a;
        sb.append(jt7Var);
        jt7 jt7Var2 = this.b;
        if (jt7Var.equals(jt7Var2)) {
            str = "";
        } else {
            str = ", " + jt7Var2;
        }
        return u06.s(sb, str, "]");
    }
}
