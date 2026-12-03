package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vg2 {
    public static final ug2 Companion = new ug2();
    public static final g84[] c = {null, q42.I(fc4.X, new un1(25))};
    public final double a;
    public final List b;

    public /* synthetic */ vg2(int i, double d, List list) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, tg2.a.d());
            throw null;
        }
        this.a = d;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vg2)) {
            return false;
        }
        vg2 vg2Var = (vg2) obj;
        return Double.compare(this.a, vg2Var.a) == 0 && tt3.o0(this.b, vg2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "EqConfig(preampDb=" + this.a + ", bands=" + this.b + ")";
    }

    public vg2(double d, List list) {
        list.getClass();
        this.a = d;
        this.b = list;
    }
}
