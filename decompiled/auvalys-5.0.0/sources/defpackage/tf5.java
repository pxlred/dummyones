package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tf5 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public tf5(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final tf5 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new tf5(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf5)) {
            return false;
        }
        tf5 tf5Var = (tf5) obj;
        return this.a.equals(tf5Var.a) && this.b == tf5Var.b && this.c == tf5Var.c && this.d == tf5Var.d && this.e == tf5Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public tf5(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public tf5(int i, long j, Object obj) {
        this(obj, -1, -1, j, i);
    }

    public tf5(Object obj) {
        this(-1L, obj);
    }
}
