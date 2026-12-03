package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ny0 {
    public static final my0 Companion = new my0();
    public final String a;
    public final kj4 b;

    public /* synthetic */ ny0(int i, String str, kj4 kj4Var) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, ly0.a.d());
            throw null;
        }
        this.a = str;
        this.b = kj4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ny0)) {
            return false;
        }
        ny0 ny0Var = (ny0) obj;
        return tt3.o0(this.a, ny0Var.a) && tt3.o0(this.b, ny0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Chip(title=" + this.a + ", link=" + this.b + ")";
    }

    public ny0(String str, kj4 kj4Var) {
        this.a = str;
        this.b = kj4Var;
    }
}
