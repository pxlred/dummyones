package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u26 extends m52 {
    public final qc7 f;

    public u26(qc7 qc7Var) {
        this.f = qc7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u26) {
            return this.f.equals(((u26) obj).f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    @Override // defpackage.m52
    public final qc7 s() {
        return this.f;
    }
}
