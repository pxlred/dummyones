package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ck4 implements tx7 {
    public final tx7 a;
    public final tx7 b;

    public ck4(tx7 tx7Var, tx7 tx7Var2) {
        tx7Var.getClass();
        tx7Var2.getClass();
        this.a = tx7Var;
        this.b = tx7Var2;
    }

    @Override // defpackage.tx7
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // defpackage.tx7
    public final int d(String str) {
        str.getClass();
        Integer numO = zp8.O(10, str);
        if (numO != null) {
            return numO.intValue();
        }
        qi0.n(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // defpackage.tx7
    public final v62 e() {
        return cq8.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ck4)) {
            return false;
        }
        ck4 ck4Var = (ck4) obj;
        return tt3.o0(this.a, ck4Var.a) && tt3.o0(this.b, ck4Var.b);
    }

    @Override // defpackage.tx7
    public final int f() {
        return 2;
    }

    @Override // defpackage.tx7
    public final String g(int i) {
        return String.valueOf(i);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // defpackage.tx7
    public final List i(int i) {
        if (i >= 0) {
            return ge2.X;
        }
        qi0.m(u06.l("Illegal index ", i, ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    @Override // defpackage.tx7
    public final tx7 j(int i) {
        if (i < 0) {
            qi0.m(u06.l("Illegal index ", i, ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        qi0.p("Unreached");
        return null;
    }

    @Override // defpackage.tx7
    public final boolean k(int i) {
        if (i >= 0) {
            return false;
        }
        qi0.m(u06.l("Illegal index ", i, ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
