package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wk9 implements zk9 {
    public final mk9 a;
    public final boolean b;

    public wk9(mk9 mk9Var, boolean z) {
        mk9Var.getClass();
        this.a = mk9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk9)) {
            return false;
        }
        wk9 wk9Var = (wk9) obj;
        return tt3.o0(this.a, wk9Var.a) && this.b == wk9Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NeedPermission(manifest=" + this.a + ", forced=" + this.b + ")";
    }
}
