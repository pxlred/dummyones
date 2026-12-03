package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h93 {
    public static final ci0 d;
    public static final ci0 e;
    public static final ci0 f;
    public static final ci0 g;
    public static final ci0 h;
    public static final ci0 i;
    public final ci0 a;
    public final ci0 b;
    public final int c;

    static {
        ci0 ci0Var = ci0.h0;
        d = zh0.g(":");
        e = zh0.g(":status");
        f = zh0.g(":method");
        g = zh0.g(":path");
        h = zh0.g(":scheme");
        i = zh0.g(":authority");
    }

    public h93(ci0 ci0Var, ci0 ci0Var2) {
        ci0Var.getClass();
        ci0Var2.getClass();
        this.a = ci0Var;
        this.b = ci0Var2;
        this.c = ci0Var2.d() + ci0Var.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h93)) {
            return false;
        }
        h93 h93Var = (h93) obj;
        return tt3.o0(this.a, h93Var.a) && tt3.o0(this.b, h93Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.q() + ": " + this.b.q();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h93(String str, String str2) {
        this(zh0.g(str), zh0.g(str2));
        str.getClass();
        str2.getClass();
        ci0 ci0Var = ci0.h0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h93(ci0 ci0Var, String str) {
        this(ci0Var, zh0.g(str));
        ci0Var.getClass();
        str.getClass();
        ci0 ci0Var2 = ci0.h0;
    }
}
