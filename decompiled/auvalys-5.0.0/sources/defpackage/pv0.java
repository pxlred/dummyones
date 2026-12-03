package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pv0 {
    public final qd a;
    public final h13 b;
    public final hq2 c;
    public final boolean d;

    public pv0(qd qdVar, h13 h13Var, hq2 hq2Var, boolean z) {
        this.a = qdVar;
        this.b = h13Var;
        this.c = hq2Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pv0)) {
            return false;
        }
        pv0 pv0Var = (pv0) obj;
        return tt3.o0(this.a, pv0Var.a) && this.b == pv0Var.b && tt3.o0(this.c, pv0Var.c) && this.d == pv0Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSizeConfig(alignment=" + this.a + ", size=" + this.b + ", animationSpec=" + this.c + ", clip=" + this.d + ")";
    }
}
