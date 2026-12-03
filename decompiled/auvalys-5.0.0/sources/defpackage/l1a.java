package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class l1a extends pl5 {
    public final d32 b;
    public final boolean c;
    public final v13 d;
    public final Object e;

    public l1a(d32 d32Var, boolean z, v13 v13Var, Object obj) {
        this.b = d32Var;
        this.c = z;
        this.d = v13Var;
        this.e = obj;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        n1a n1aVar = new n1a();
        n1aVar.s0 = this.b;
        n1aVar.t0 = this.c;
        n1aVar.u0 = this.d;
        return n1aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l1a.class != obj.getClass()) {
            return false;
        }
        l1a l1aVar = (l1a) obj;
        return this.b == l1aVar.b && this.c == l1aVar.c && this.e.equals(l1aVar.e);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        n1a n1aVar = (n1a) kl5Var;
        n1aVar.s0 = this.b;
        n1aVar.t0 = this.c;
        n1aVar.u0 = this.d;
    }

    public final int hashCode() {
        return this.e.hashCode() + u06.d(this.b.hashCode() * 31, 31, this.c);
    }
}
