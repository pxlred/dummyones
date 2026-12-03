package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fq2 {
    public final List a;
    public final Set b;

    public fq2(List list, Set set) {
        list.getClass();
        this.a = list;
        this.b = set;
    }

    public final ArrayList a(yc8 yc8Var) {
        yc8Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            fe8 fe8Var = (fe8) obj;
            if (this.b.contains(fe8Var) || fe8Var.h0) {
                if (kz7.O(fe8Var, yc8Var)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq2)) {
            return false;
        }
        fq2 fq2Var = (fq2) obj;
        return tt3.o0(this.a, fq2Var.a) && this.b.equals(fq2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FinderSettings(order=" + this.a + ", enabled=" + this.b + ")";
    }
}
