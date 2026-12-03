package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fc2 {
    public final int a;
    public final gc2 b;
    public final double c;
    public final double d;
    public final double e;

    public fc2(int i, gc2 gc2Var, double d, double d2, double d3) {
        this.a = i;
        this.b = gc2Var;
        this.c = d;
        this.d = d2;
        this.e = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc2)) {
            return false;
        }
        fc2 fc2Var = (fc2) obj;
        return this.a == fc2Var.a && this.b == fc2Var.b && Double.compare(this.c, fc2Var.c) == 0 && Double.compare(this.d, fc2Var.d) == 0 && Double.compare(this.e, fc2Var.e) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.e) + u06.a(this.d, u06.a(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "Choice(capo=" + this.a + ", family=" + this.b + ", score=" + this.c + ", playableTime=" + this.d + ", playableChanges=" + this.e + ")";
    }
}
