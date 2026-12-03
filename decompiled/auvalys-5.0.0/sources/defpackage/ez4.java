package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ez4 {
    public final boolean a;
    public final boolean b;
    public final x43 c;

    public ez4(boolean z, boolean z2, x43 x43Var) {
        x43Var.getClass();
        this.a = z;
        this.b = z2;
        this.c = x43Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ez4)) {
            return false;
        }
        ez4 ez4Var = (ez4) obj;
        return this.a == ez4Var.a && this.b == ez4Var.b && this.c == ez4Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + u06.d(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "LookState(glass=" + this.a + ", iosMotion=" + this.b + ", material=" + this.c + ")";
    }
}
