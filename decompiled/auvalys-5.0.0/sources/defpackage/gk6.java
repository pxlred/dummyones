package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gk6 implements zc4 {
    public final fk6 a;
    public final int b;

    public gk6(fk6 fk6Var, int i) {
        this.a = fk6Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gk6)) {
            return false;
        }
        gk6 gk6Var = (gk6) obj;
        return this.a.equals(gk6Var.a) && this.b == gk6Var.b;
    }

    @Override // defpackage.zc4
    public final String getKey() {
        return u06.m("p:", this.a.a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PlaylistEntry(p=" + this.a + ", count=" + this.b + ")";
    }
}
