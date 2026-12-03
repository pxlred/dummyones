package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ll4 {
    public final List a;
    public final boolean b;
    public final Integer c;
    public final long d;

    public ll4(List list, boolean z, Integer num, long j) {
        this.a = list;
        this.b = z;
        this.c = num;
        this.d = j;
    }

    public static ll4 a(ll4 ll4Var, List list, Integer num, long j, int i) {
        if ((i & 1) != 0) {
            list = ll4Var.a;
        }
        List list2 = list;
        boolean z = (i & 2) != 0 ? ll4Var.b : true;
        if ((i & 4) != 0) {
            num = ll4Var.c;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            j = ll4Var.d;
        }
        ll4Var.getClass();
        list2.getClass();
        return new ll4(list2, z, num2, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ll4)) {
            return false;
        }
        ll4 ll4Var = (ll4) obj;
        return tt3.o0(this.a, ll4Var.a) && this.b == ll4Var.b && tt3.o0(this.c, ll4Var.c) && this.d == ll4Var.d;
    }

    public final int hashCode() {
        int iD = u06.d(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        return Long.hashCode(this.d) + ((iD + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "Channel(msgs=" + this.a + ", loaded=" + this.b + ", online=" + this.c + ", readyAt=" + this.d + ")";
    }

    public /* synthetic */ ll4() {
        this(ge2.X, false, null, 0L);
    }
}
