package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tv6 implements tx7 {
    public final String a;
    public final rv6 b;

    public tv6(String str, rv6 rv6Var) {
        rv6Var.getClass();
        this.a = str;
        this.b = rv6Var;
    }

    @Override // defpackage.tx7
    public final String a() {
        return this.a;
    }

    public final void b() {
        throw new IllegalStateException(u06.s(new StringBuilder("Primitive descriptor "), this.a, " does not have elements"));
    }

    @Override // defpackage.tx7
    public final int d(String str) {
        str.getClass();
        b();
        throw null;
    }

    @Override // defpackage.tx7
    public final v62 e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tv6)) {
            return false;
        }
        tv6 tv6Var = (tv6) obj;
        return this.a.equals(tv6Var.a) && tt3.o0(this.b, tv6Var.b);
    }

    @Override // defpackage.tx7
    public final int f() {
        return 0;
    }

    @Override // defpackage.tx7
    public final String g(int i) {
        b();
        throw null;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // defpackage.tx7
    public final List i(int i) {
        b();
        throw null;
    }

    @Override // defpackage.tx7
    public final tx7 j(int i) {
        b();
        throw null;
    }

    @Override // defpackage.tx7
    public final boolean k(int i) {
        b();
        throw null;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
