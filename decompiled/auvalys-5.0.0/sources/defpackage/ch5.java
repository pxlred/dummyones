package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ch5 implements jh5 {
    public final h13 a;
    public final boolean b;

    public ch5(h13 h13Var) {
        this.a = h13Var;
        this.b = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch5)) {
            return false;
        }
        ch5 ch5Var = (ch5) obj;
        return tt3.o0(this.a, ch5Var.a) && this.b == ch5Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AddTo(load=" + this.a + ", online=" + this.b + ")";
    }

    public ch5(h13 h13Var, boolean z) {
        this.a = h13Var;
        this.b = z;
    }
}
