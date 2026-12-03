package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ty6 {
    public static final ty6 d = new ty6(0.0f, new x31(0.0f, 0.0f), 0);
    public final float a;
    public final x31 b;
    public final int c;

    public ty6(float f, x31 x31Var, int i) {
        this.a = f;
        this.b = x31Var;
        this.c = i;
        if (Float.isNaN(f)) {
            qi0.n("current must not be NaN");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ty6)) {
            return false;
        }
        ty6 ty6Var = (ty6) obj;
        return this.a == ty6Var.a && tt3.o0(this.b, ty6Var.b) && this.c == ty6Var.c;
    }

    public final int hashCode() {
        return ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.a);
        sb.append(", range=");
        sb.append(this.b);
        sb.append(", steps=");
        return u06.p(sb, this.c, ")");
    }
}
