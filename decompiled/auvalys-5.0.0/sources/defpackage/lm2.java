package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lm2 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final v81 i;
    public final int j;
    public final int k;
    public final int l;
    public final String m;
    public final String n;
    public final byte o;
    public final gm2 p;
    public final fm3 q;

    /* JADX WARN: Multi-variable type inference failed */
    public lm2(jd7 jd7Var, long j, long j2, int i, int i2, int i3, String str, String str2, int i4, v81 v81Var, int i5, int i6, int i7, String str3, String str4, int i8, gm2 gm2Var) {
        this.q = jd7Var;
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = v81Var;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = str3;
        this.n = str4;
        this.o = i8;
        this.p = gm2Var;
        a(str2, i8, jd7Var, 1);
        a(str4, i8, jd7Var, 2);
    }

    public static void a(String str, int i, jd7 jd7Var, int i2) {
        if (str == null || i == 1) {
            return;
        }
        char c = 0;
        xt2 xt2VarListIterator = jd7Var.listIterator(0);
        while (xt2VarListIterator.hasNext()) {
            km2 km2Var = (km2) xt2VarListIterator.next();
            if ((i2 == 1 ? km2Var.d : km2Var.e) == null) {
                if (c == 1) {
                    return;
                } else {
                    c = 2;
                }
            } else if (c == 2) {
                return;
            } else {
                c = 1;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lm2)) {
            return false;
        }
        lm2 lm2Var = (lm2) obj;
        return Objects.equals(this.q, lm2Var.q) && this.a == lm2Var.a && this.b == lm2Var.b && this.c == lm2Var.c && this.d == lm2Var.d && this.e == lm2Var.e && Objects.equals(this.f, lm2Var.f) && Objects.equals(this.g, lm2Var.g) && this.h == lm2Var.h && Objects.equals(this.i, lm2Var.i) && this.j == lm2Var.j && this.k == lm2Var.k && this.l == lm2Var.l && Objects.equals(this.m, lm2Var.m) && Objects.equals(this.n, lm2Var.n) && this.o == lm2Var.o && this.p == lm2Var.p;
    }

    public final int hashCode() {
        return Objects.hashCode(this.p) + ((((Objects.hashCode(this.n) + ((Objects.hashCode(this.m) + ((((((((Objects.hashCode(this.i) + ((((Objects.hashCode(this.g) + ((Objects.hashCode(this.f) + (((((((((((Objects.hashCode(this.q) * 31) + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31)) * 31)) * 31) + this.h) * 31)) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31)) * 31)) * 31) + this.o) * 31);
    }
}
