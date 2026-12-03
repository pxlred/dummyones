package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mp5 {
    public final py0 a;
    public final py0 b;

    public mp5(py0 py0Var, py0 py0Var2) {
        this.a = py0Var;
        this.b = py0Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mp5)) {
            return false;
        }
        mp5 mp5Var = (mp5) obj;
        return this.a.equals(mp5Var.a) && this.b.equals(mp5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Shown(sounding=" + this.a + ", shape=" + this.b + ")";
    }
}
