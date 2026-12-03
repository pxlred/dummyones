package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hm5 {
    public final String a;
    public final sp5 b;
    public final List c;

    public hm5(String str, sp5 sp5Var, List list) {
        this.a = str;
        this.b = sp5Var;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm5)) {
            return false;
        }
        hm5 hm5Var = (hm5) obj;
        return this.a.equals(hm5Var.a) && this.b.equals(hm5Var.b) && this.c.equals(hm5Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "MoreLikeRow(key=" + this.a + ", seed=" + this.b + ", items=" + this.c + ")";
    }
}
