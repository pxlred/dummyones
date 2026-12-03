package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class wv2 extends pl5 {
    public final aq5 b;

    public wv2(aq5 aq5Var) {
        this.b = aq5Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new xv2(this.b, 1, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wv2) {
            return tt3.o0(this.b, ((wv2) obj).b);
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((xv2) kl5Var).v1(this.b);
    }

    public final int hashCode() {
        aq5 aq5Var = this.b;
        if (aq5Var != null) {
            return aq5Var.hashCode();
        }
        return 0;
    }
}
