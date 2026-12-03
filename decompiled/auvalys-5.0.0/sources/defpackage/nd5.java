package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nd5 {
    public final fm3 a;
    public final int b;
    public final long c;

    public nd5(List list, int i, long j) {
        this.a = fm3.k(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd5)) {
            return false;
        }
        nd5 nd5Var = (nd5) obj;
        return this.a.equals(nd5Var.a) && this.b == nd5Var.b && this.c == nd5Var.c;
    }

    public final int hashCode() {
        return a52.L(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
