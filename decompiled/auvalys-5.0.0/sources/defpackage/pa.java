package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class pa extends pl5 {
    public final v13 b;

    public pa(v13 v13Var) {
        this.b = v13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new qa(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pa) {
            return this.b == ((pa) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((qa) kl5Var).u0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
