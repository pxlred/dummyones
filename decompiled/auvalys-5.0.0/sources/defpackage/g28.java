package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g28 extends n3 {
    public long a;
    public dt0 b;

    @Override // defpackage.n3
    public final boolean a(m3 m3Var) {
        f28 f28Var = (f28) m3Var;
        if (this.a >= 0) {
            return false;
        }
        long j = f28Var.m0;
        if (j < f28Var.n0) {
            f28Var.n0 = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.n3
    public final ek1[] b(m3 m3Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((f28) m3Var).x(j);
    }
}
