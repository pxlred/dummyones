package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m17 {
    public final boolean a;
    public final xn8 b;
    public final boolean c;

    public m17(boolean z, xn8 xn8Var, boolean z2) {
        this.a = z;
        this.b = xn8Var;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m17)) {
            return false;
        }
        m17 m17Var = (m17) obj;
        return this.a == m17Var.a && this.b == m17Var.b && this.c == m17Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QualitySetting(mobile=");
        sb.append(this.a);
        sb.append(", quality=");
        sb.append(this.b);
        sb.append(", saver=");
        return u06.t(sb, this.c, ")");
    }
}
