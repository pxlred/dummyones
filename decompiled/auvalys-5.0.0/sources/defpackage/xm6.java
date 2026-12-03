package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xm6 {
    public final List a;
    public final ArrayList b;
    public final List c;

    public xm6(ArrayList arrayList, List list, List list2) {
        list.getClass();
        this.a = list;
        this.b = arrayList;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xm6)) {
            return false;
        }
        xm6 xm6Var = (xm6) obj;
        return tt3.o0(this.a, xm6Var.a) && this.b.equals(xm6Var.b) && this.c.equals(xm6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + um2.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PodcastExtras(shows=" + this.a + ", later=" + this.b + ", channels=" + this.c + ")";
    }
}
