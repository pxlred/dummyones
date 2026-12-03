package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qe0 implements oe0 {
    public final r02 a;
    public final long b;

    public qe0(vq8 vq8Var, long j) {
        this.a = vq8Var;
        this.b = j;
    }

    @Override // defpackage.oe0
    public final ll5 a(ll5 ll5Var, nb0 nb0Var) {
        return ll5Var.c(new be0(nb0Var, false));
    }

    @Override // defpackage.oe0
    public final ll5 b() {
        return new be0(t.n0, true);
    }

    public final float c() {
        long j = this.b;
        if (!qi1.c(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.j0(qi1.g(j));
    }

    public final float d() {
        long j = this.b;
        if (!qi1.d(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.j0(qi1.h(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qe0)) {
            return false;
        }
        qe0 qe0Var = (qe0) obj;
        return tt3.o0(this.a, qe0Var.a) && qi1.b(this.b, qe0Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.a + ", constraints=" + qi1.l(this.b) + ")";
    }
}
