package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rd0 {
    public final float a;
    public final nf0 b;

    public rd0(float f, nf0 nf0Var) {
        this.a = f;
        this.b = nf0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rd0)) {
            return false;
        }
        rd0 rd0Var = (rd0) obj;
        return d72.b(this.a, rd0Var.a) && this.b.equals(rd0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + d72.c(this.a) + ", brush=" + this.b + ")";
    }
}
