package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p5a extends pl5 {
    public final float b;

    public p5a(float f) {
        this.b = f;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        t5a t5aVar = new t5a();
        t5aVar.s0 = this.b;
        return t5aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p5a) && Float.compare(this.b, ((p5a) obj).b) == 0;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((t5a) kl5Var).s0 = this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return "ZIndexElement(zIndex=" + this.b + ")";
    }
}
