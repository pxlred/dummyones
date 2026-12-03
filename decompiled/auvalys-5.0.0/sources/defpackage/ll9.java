package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ll9 {
    public final h13 a;
    public final q63 b;
    public final ny7 c;
    public final g84 d;

    public ll9(h13 h13Var, q63 q63Var, ny7 ny7Var, g84 g84Var) {
        h13Var.getClass();
        this.a = h13Var;
        this.b = q63Var;
        this.c = ny7Var;
        this.d = g84Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ll9.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        ll9 ll9Var = (ll9) obj;
        return this.c == ll9Var.c && this.b == ll9Var.b;
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.c.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "UseCaseCameraConfig(cameraGraphFactory=" + this.a + ", graphStateToCameraStateAdapter=" + this.b + ", sessionConfigAdapter=" + this.c + ", sessionProcessor=null, lazyGraphConfigBundle=" + this.d + ")";
    }
}
