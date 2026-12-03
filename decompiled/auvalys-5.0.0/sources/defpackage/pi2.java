package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pi2 implements cl3 {
    public final ti3 a;
    public final yk3 b;
    public final Throwable c;

    public pi2(ti3 ti3Var, yk3 yk3Var, Throwable th) {
        this.a = ti3Var;
        this.b = yk3Var;
        this.c = th;
    }

    @Override // defpackage.cl3
    public final ti3 a() {
        return this.a;
    }

    @Override // defpackage.cl3
    public final yk3 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi2)) {
            return false;
        }
        pi2 pi2Var = (pi2) obj;
        return tt3.o0(this.a, pi2Var.a) && tt3.o0(this.b, pi2Var.b) && this.c.equals(pi2Var.c);
    }

    public final int hashCode() {
        ti3 ti3Var = this.a;
        int iHashCode = ti3Var == null ? 0 : ti3Var.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ErrorResult(image=" + this.a + ", request=" + this.b + ", throwable=" + this.c + ")";
    }
}
