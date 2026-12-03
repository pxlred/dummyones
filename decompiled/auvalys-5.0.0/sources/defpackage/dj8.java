package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dj8 implements qo {
    public final qo a;
    public final long b;

    public dj8(hq2 hq2Var, long j) {
        this.a = hq2Var;
        this.b = j;
    }

    @Override // defpackage.qo
    public final uo9 a(bh9 bh9Var) {
        return new ej8(this.a.a(bh9Var), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dj8)) {
            return false;
        }
        dj8 dj8Var = (dj8) obj;
        return dj8Var.b == this.b && tt3.o0(dj8Var.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
