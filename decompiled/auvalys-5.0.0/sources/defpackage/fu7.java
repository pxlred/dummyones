package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fu7 {
    public final bg7 a;
    public final int b;
    public final long c;

    public fu7(bg7 bg7Var, int i, long j) {
        this.a = bg7Var;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fu7)) {
            return false;
        }
        fu7 fu7Var = (fu7) obj;
        return this.a == fu7Var.a && this.b == fu7Var.b && this.c == fu7Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + fo0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo(direction=");
        sb.append(this.a);
        sb.append(", offset=");
        sb.append(this.b);
        sb.append(", selectableId=");
        return u06.q(sb, this.c, ")");
    }
}
