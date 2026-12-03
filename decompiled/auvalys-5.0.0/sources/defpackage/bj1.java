package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bj1 {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public bj1(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final List a(List list) {
        list.getClass();
        if (!this.a && !this.b && !this.c) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (b((sp5) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean b(sp5 sp5Var) {
        sp5Var.getClass();
        boolean z = sp5Var instanceof oc9;
        boolean z2 = this.c;
        boolean z3 = this.a;
        if (!z) {
            return sp5Var instanceof bc ? true : true;
        }
        if (!z3 || !((oc9) sp5Var).g) {
            if (this.b) {
                oc9 oc9Var = (oc9) sp5Var;
                if (!oc9Var.h || oc9Var.k) {
                }
            }
            if (z2) {
                oc9 oc9Var2 = (oc9) sp5Var;
                if (oc9Var2.h) {
                    Integer num = oc9Var2.e;
                    int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                    if (1 > iIntValue || iIntValue >= 61) {
                    }
                }
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bj1)) {
            return false;
        }
        bj1 bj1Var = (bj1) obj;
        return this.a == bj1Var.a && this.b == bj1Var.b && this.c == bj1Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u06.d(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentFilter(hideExplicit=");
        sb.append(this.a);
        sb.append(", hideVideo=");
        sb.append(this.b);
        sb.append(", hideShorts=");
        return u06.t(sb, this.c, ")");
    }
}
