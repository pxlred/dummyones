package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vu9 {
    public final nt8 a;
    public final sm3 b;
    public final sd9 c;

    public vu9(nt8 nt8Var, sm3 sm3Var, sd9 sd9Var) {
        this.a = nt8Var;
        this.b = sm3Var;
        this.c = sd9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vu9) {
            vu9 vu9Var = (vu9) obj;
            if (this.a == vu9Var.a && this.b == vu9Var.b && this.c.equals(vu9Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ViewfinderArgs(surfaceRequest=" + this.a + ", implementationMode=" + this.b + ", transformationInfo=" + this.c + ")";
    }
}
