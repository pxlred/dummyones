package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ur7 {
    public final sp5 a;
    public final ArrayList b;

    public ur7(sp5 sp5Var, ArrayList arrayList) {
        this.a = sp5Var;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur7)) {
            return false;
        }
        ur7 ur7Var = (ur7) obj;
        return tt3.o0(this.a, ur7Var.a) && this.b.equals(ur7Var.b);
    }

    public final int hashCode() {
        sp5 sp5Var = this.a;
        return this.b.hashCode() + ((sp5Var == null ? 0 : sp5Var.hashCode()) * 31);
    }

    public final String toString() {
        return "SearchPage(top=" + this.a + ", shelves=" + this.b + ")";
    }
}
