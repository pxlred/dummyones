package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i54 {
    public static final i54 c = new i54(null, null, 63);
    public final h13 a;
    public final h13 b;

    public i54(h13 h13Var, h13 h13Var2, int i) {
        h13Var = (i & 1) != 0 ? null : h13Var;
        h13Var2 = (i & 16) != 0 ? null : h13Var2;
        this.a = h13Var;
        this.b = h13Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i54)) {
            return false;
        }
        i54 i54Var = (i54) obj;
        return this.a == i54Var.a && this.b == i54Var.b;
    }

    public final int hashCode() {
        h13 h13Var = this.a;
        int iHashCode = (h13Var != null ? h13Var.hashCode() : 0) * 923521;
        h13 h13Var2 = this.b;
        return (iHashCode + (h13Var2 != null ? h13Var2.hashCode() : 0)) * 31;
    }
}
