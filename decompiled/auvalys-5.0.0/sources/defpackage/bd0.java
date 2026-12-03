package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class bd0 extends pl5 {
    public final h13 b;

    public bd0(h13 h13Var) {
        this.b = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new cd0(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bd0) {
            return this.b == ((bd0) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        yv5 yv5Var;
        cd0 cd0Var = (cd0) kl5Var;
        h13 h13Var = this.b;
        cd0Var.s0 = h13Var;
        if (cd0Var.X.r0 && (yv5Var = eh9.x0(cd0Var, 2).z0) != null) {
            yv5Var.a2(h13Var, true);
        }
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
