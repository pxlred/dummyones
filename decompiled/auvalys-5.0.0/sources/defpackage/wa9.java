package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wa9 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public wa9(String str, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wa9)) {
            return false;
        }
        wa9 wa9Var = (wa9) obj;
        return tt3.o0(this.a, wa9Var.a) && this.b == wa9Var.b && this.c == wa9Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u06.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Part(text=");
        sb.append(this.a);
        sb.append(", bracketed=");
        sb.append(this.b);
        sb.append(", dash=");
        return u06.t(sb, this.c, ")");
    }
}
