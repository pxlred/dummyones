package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class q5a extends pl5 {
    public final float b;
    public final Object c;

    public q5a(float f, Object obj) {
        this.b = f;
        this.c = obj;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        s5a s5aVar = new s5a();
        s5aVar.s0 = this.b;
        s5aVar.t0 = this.c;
        return s5aVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q5a)) {
            return false;
        }
        q5a q5aVar = (q5a) obj;
        return q5aVar.b == this.b && tt3.o0(q5aVar.c, this.c);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        s5a s5aVar = (s5a) kl5Var;
        s5aVar.s0 = this.b;
        s5aVar.t0 = this.c;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.b) * 31;
        Object obj = this.c;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }
}
