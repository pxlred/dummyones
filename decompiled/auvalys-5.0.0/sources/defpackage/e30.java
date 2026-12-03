package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e30 {
    public final int a;
    public final f30 b;

    public e30(int i, f30 f30Var) {
        if (i == 0) {
            w57.e("Null type");
            throw null;
        }
        this.a = i;
        this.b = f30Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e30)) {
            return false;
        }
        e30 e30Var = (e30) obj;
        if (!wl1.a(this.a, e30Var.a)) {
            return false;
        }
        f30 f30Var = e30Var.b;
        f30 f30Var2 = this.b;
        return f30Var2 == null ? f30Var == null : f30Var2.equals(f30Var);
    }

    public final int hashCode() {
        int iD = (wl1.D(this.a) ^ 1000003) * 1000003;
        f30 f30Var = this.b;
        return (f30Var == null ? 0 : f30Var.hashCode()) ^ iD;
    }

    public final String toString() {
        return "CameraState{type=" + fo0.D(this.a) + ", error=" + this.b + "}";
    }
}
