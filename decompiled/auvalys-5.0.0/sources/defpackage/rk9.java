package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rk9 implements zk9 {
    public final mk9 a;
    public final boolean b;
    public final s62 c;

    public rk9(mk9 mk9Var, boolean z, s62 s62Var) {
        this.a = mk9Var;
        this.b = z;
        this.c = s62Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rk9) {
            rk9 rk9Var = (rk9) obj;
            if (this.a == rk9Var.a && this.b == rk9Var.b && this.c == rk9Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + u06.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "DownloadFailed(manifest=" + this.a + ", forced=" + this.b + ", problem=" + this.c + ")";
    }
}
