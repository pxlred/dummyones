package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class pq7 extends pl5 {
    public final wq7 b;
    public final q26 c;
    public final boolean d;
    public final boolean e;
    public final aq5 f;

    public pq7(wq7 wq7Var, q26 q26Var, boolean z, boolean z2, aq5 aq5Var) {
        this.b = wq7Var;
        this.c = q26Var;
        this.d = z;
        this.e = z2;
        this.f = aq5Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new vq7(null, null, this.f, this.c, null, this.b, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq7)) {
            return false;
        }
        pq7 pq7Var = (pq7) obj;
        return tt3.o0(this.b, pq7Var.b) && this.c == pq7Var.c && this.d == pq7Var.d && this.e == pq7Var.e && tt3.o0(this.f, pq7Var.f);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((vq7) kl5Var).M1(null, null, this.f, this.c, null, this.b, this.d, this.e);
    }

    public final int hashCode() {
        int iD = u06.d(u06.d((this.c.hashCode() + (this.b.hashCode() * 31)) * 961, 31, this.d), 961, this.e);
        aq5 aq5Var = this.f;
        return (iD + (aq5Var != null ? aq5Var.hashCode() : 0)) * 31;
    }
}
