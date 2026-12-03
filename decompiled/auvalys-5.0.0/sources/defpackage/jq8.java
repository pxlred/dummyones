package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class jq8 extends pl5 {
    public final f13 b;

    public jq8(f13 f13Var) {
        this.b = f13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new kq8(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jq8) {
            return this.b == ((jq8) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((kq8) kl5Var).u0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
