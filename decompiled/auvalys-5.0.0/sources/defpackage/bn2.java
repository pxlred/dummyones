package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bn2 {
    public final String a;
    public final ns8 b;

    public bn2(String str, ns8 ns8Var) {
        this.a = str;
        this.b = ns8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bn2) {
            bn2 bn2Var = (bn2) obj;
            return tt3.o0(this.a, bn2Var.a) && this.b == bn2Var.b;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "SurfaceCombinationOverride(cameraId=" + this.a + ", combination=" + this.b + ")";
    }
}
