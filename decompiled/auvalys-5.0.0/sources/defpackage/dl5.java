package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dl5 implements hl5 {
    public final fu8 a;
    public final boolean b;

    public dl5(fu8 fu8Var, boolean z) {
        this.a = fu8Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dl5) {
            dl5 dl5Var = (dl5) obj;
            if (this.a == dl5Var.a && this.b == dl5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Confirm(code=" + this.a + ", fromLink=" + this.b + ")";
    }
}
