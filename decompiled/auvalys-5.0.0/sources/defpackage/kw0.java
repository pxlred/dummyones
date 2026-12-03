package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kw0 extends oi3 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final oi3[] g;

    public kw0(String str, int i, int i2, long j, long j2, oi3[] oi3VarArr) {
        super("CHAP");
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.g = oi3VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kw0.class != obj.getClass()) {
            return false;
        }
        kw0 kw0Var = (kw0) obj;
        return this.c == kw0Var.c && this.d == kw0Var.d && this.e == kw0Var.e && this.f == kw0Var.f && this.b.equals(kw0Var.b) && Arrays.equals(this.g, kw0Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
