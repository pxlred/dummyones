package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qk4 implements tx7 {
    public final tx7 a;

    public qk4(tx7 tx7Var) {
        this.a = tx7Var;
    }

    @Override // defpackage.tx7
    public final int d(String str) {
        str.getClass();
        Integer numO = zp8.O(10, str);
        if (numO != null) {
            return numO.intValue();
        }
        qi0.n(str.concat(" is not a valid list index"));
        return 0;
    }

    @Override // defpackage.tx7
    public final v62 e() {
        return cq8.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk4)) {
            return false;
        }
        qk4 qk4Var = (qk4) obj;
        return tt3.o0(this.a, qk4Var.a) && tt3.o0(a(), qk4Var.a());
    }

    @Override // defpackage.tx7
    public final int f() {
        return 1;
    }

    @Override // defpackage.tx7
    public final String g(int i) {
        return String.valueOf(i);
    }

    public final int hashCode() {
        return a().hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.tx7
    public final List i(int i) {
        if (i >= 0) {
            return ge2.X;
        }
        df5.q(um2.n("Illegal index ", i, ", "), a(), " expects only non-negative indices");
        return null;
    }

    @Override // defpackage.tx7
    public final tx7 j(int i) {
        if (i >= 0) {
            return this.a;
        }
        df5.q(um2.n("Illegal index ", i, ", "), a(), " expects only non-negative indices");
        return null;
    }

    @Override // defpackage.tx7
    public final boolean k(int i) {
        if (i >= 0) {
            return false;
        }
        df5.q(um2.n("Illegal index ", i, ", "), a(), " expects only non-negative indices");
        return false;
    }

    public final String toString() {
        return a() + '(' + this.a + ')';
    }
}
