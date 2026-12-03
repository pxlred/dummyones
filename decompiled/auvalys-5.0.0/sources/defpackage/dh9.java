package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dh9 {
    public final b89 a;
    public final b89 b;
    public final b89 c;
    public final b89 d;
    public final b89 e;
    public final b89 f;
    public final b89 g;
    public final b89 h;
    public final b89 i;
    public final b89 j;
    public final b89 k;
    public final b89 l;
    public final b89 m;
    public final b89 n;

    public dh9(b89 b89Var, b89 b89Var2, b89 b89Var3, b89 b89Var4, b89 b89Var5, b89 b89Var6, b89 b89Var7, b89 b89Var8, b89 b89Var9, b89 b89Var10, b89 b89Var11, b89 b89Var12, b89 b89Var13, b89 b89Var14) {
        this.a = b89Var;
        this.b = b89Var2;
        this.c = b89Var3;
        this.d = b89Var4;
        this.e = b89Var5;
        this.f = b89Var6;
        this.g = b89Var7;
        this.h = b89Var8;
        this.i = b89Var9;
        this.j = b89Var10;
        this.k = b89Var11;
        this.l = b89Var12;
        this.m = b89Var13;
        this.n = b89Var14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dh9)) {
            return false;
        }
        dh9 dh9Var = (dh9) obj;
        return tt3.o0(this.a, dh9Var.a) && tt3.o0(this.b, dh9Var.b) && tt3.o0(this.c, dh9Var.c) && tt3.o0(this.d, dh9Var.d) && tt3.o0(this.e, dh9Var.e) && tt3.o0(this.f, dh9Var.f) && tt3.o0(this.g, dh9Var.g) && tt3.o0(this.h, dh9Var.h) && tt3.o0(this.i, dh9Var.i) && tt3.o0(this.j, dh9Var.j) && tt3.o0(this.k, dh9Var.k) && tt3.o0(this.l, dh9Var.l) && tt3.o0(this.m, dh9Var.m) && tt3.o0(this.n, dh9Var.n);
    }

    public final int hashCode() {
        return this.n.hashCode() + u06.e(this.m, u06.e(this.l, u06.e(this.k, u06.e(this.j, u06.e(this.i, u06.e(this.h, u06.e(this.g, u06.e(this.f, u06.e(this.e, u06.e(this.d, u06.e(this.c, u06.e(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "Type(display=" + this.a + ", title=" + this.b + ", item=" + this.c + ", body=" + this.d + ", small=" + this.e + ", label=" + this.f + ", pageTitle=" + this.g + ", playerHeadline=" + this.h + ", itemSmall=" + this.i + ", caption=" + this.j + ", button=" + this.k + ", chip=" + this.l + ", hero=" + this.m + ", headline=" + this.n + ")";
    }
}
