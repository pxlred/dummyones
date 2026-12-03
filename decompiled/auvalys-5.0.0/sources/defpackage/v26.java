package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v26 extends m52 {
    public final dk7 f;
    public final sj g;

    public v26(dk7 dk7Var) {
        sj sjVarA;
        this.f = dk7Var;
        if (m52.G(dk7Var)) {
            sjVarA = null;
        } else {
            sjVarA = vj.a();
            sj.c(sjVarA, dk7Var);
        }
        this.g = sjVarA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v26) {
            return this.f.equals(((v26) obj).f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    @Override // defpackage.m52
    public final qc7 s() {
        dk7 dk7Var = this.f;
        return new qc7(dk7Var.a, dk7Var.b, dk7Var.c, dk7Var.d);
    }
}
