package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class sw extends pl5 {
    public final float b;
    public final boolean c;

    public sw(float f, boolean z) {
        this.b = f;
        this.c = z;
        if (f > 0.0f) {
            return;
        }
        eq3.a("aspectRatio " + f + " must be > 0");
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        tw twVar = new tw();
        twVar.s0 = this.b;
        twVar.t0 = this.c;
        return twVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        sw swVar = obj instanceof sw ? (sw) obj : null;
        if (swVar != null && this.b == swVar.b) {
            return this.c == ((sw) obj).c;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        tw twVar = (tw) kl5Var;
        twVar.s0 = this.b;
        twVar.t0 = this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }
}
