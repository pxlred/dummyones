package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ka3 {
    public static final ka3 e = new ka3(null, 15);
    public final float a;
    public final float b;
    public final float c;
    public final sa3 d;

    static {
        sa3.a.getClass();
        new ka3(pa3.c, 7);
        new ka3(pa3.d, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ka3(sa3 sa3Var, int i) {
        if ((i & 8) != 0) {
            sa3.a.getClass();
            sa3Var = pa3.b;
        }
        this(0.5f, 0.25f, 1.0f, sa3Var);
    }

    public static ka3 a(ka3 ka3Var, float f) {
        float f2 = ka3Var.a;
        float f3 = ka3Var.b;
        sa3 sa3Var = ka3Var.d;
        ka3Var.getClass();
        sa3Var.getClass();
        return new ka3(f2, f3, f, sa3Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ka3)) {
            return false;
        }
        ka3 ka3Var = (ka3) obj;
        return d72.b(this.a, ka3Var.a) && d72.b(this.b, ka3Var.b) && Float.compare(this.c, ka3Var.c) == 0 && tt3.o0(this.d, ka3Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Highlight(width=", d72.c(this.a), ", blurRadius=", d72.c(this.b), ", alpha=");
        sbO.append(this.c);
        sbO.append(", style=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }

    public ka3(float f, float f2, float f3, sa3 sa3Var) {
        sa3Var.getClass();
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = sa3Var;
    }
}
