package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i78 {
    public final h13 a;
    public final hq2 b;

    public i78(h13 h13Var, hq2 hq2Var) {
        this.a = h13Var;
        this.b = hq2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i78)) {
            return false;
        }
        i78 i78Var = (i78) obj;
        return this.a == i78Var.a && tt3.o0(this.b, i78Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SlideConfig(slideOffset=" + this.a + ", animationSpec=" + this.b + ")";
    }
}
