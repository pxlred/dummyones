package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uk9 implements zk9 {
    public final mk9 a;
    public final boolean b;
    public final xr3 c;
    public final boolean d;

    public uk9(mk9 mk9Var, boolean z, xr3 xr3Var, boolean z2) {
        mk9Var.getClass();
        this.a = mk9Var;
        this.b = z;
        this.c = xr3Var;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uk9)) {
            return false;
        }
        uk9 uk9Var = (uk9) obj;
        return tt3.o0(this.a, uk9Var.a) && this.b == uk9Var.b && this.c == uk9Var.c && this.d == uk9Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + u06.d(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "InstallFailed(manifest=" + this.a + ", forced=" + this.b + ", problem=" + this.c + ", canRetry=" + this.d + ")";
    }
}
