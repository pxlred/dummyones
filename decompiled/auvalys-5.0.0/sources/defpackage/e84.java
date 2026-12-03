package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e84 extends pl5 {
    public final float b;
    public final boolean c;

    public e84(float f, boolean z) {
        this.b = f;
        this.c = z;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        f84 f84Var = new f84();
        f84Var.s0 = this.b;
        f84Var.t0 = this.c;
        return f84Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        e84 e84Var = obj instanceof e84 ? (e84) obj : null;
        return e84Var != null && this.b == e84Var.b && this.c == e84Var.c;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        f84 f84Var = (f84) kl5Var;
        f84Var.s0 = this.b;
        f84Var.t0 = this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }
}
