package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class ve0 extends pl5 {
    public final fm b;

    public ve0(fm fmVar) {
        this.b = fmVar;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new xe0(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ve0) {
            return this.b == ((ve0) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        xe0 xe0Var = (xe0) kl5Var;
        fm fmVar = this.b;
        xe0Var.s0 = fmVar;
        if (xe0Var.r0) {
            fmVar.b(xe0Var.t0);
        }
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
