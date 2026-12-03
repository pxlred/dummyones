package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vy2 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public vy2(float f, float f2, float f3, float f4, float f5, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy2)) {
            return false;
        }
        vy2 vy2Var = (vy2) obj;
        return this.a == vy2Var.a && Float.compare(this.b, vy2Var.b) == 0 && Float.compare(this.c, vy2Var.c) == 0 && Float.compare(this.d, vy2Var.d) == 0 && Float.compare(this.e, vy2Var.e) == 0 && Float.compare(this.f, vy2Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + yf9.b(this.e, yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameStats(frames=");
        sb.append(this.a);
        sb.append(", budgetMs=");
        sb.append(this.b);
        sb.append(", p50Ms=");
        u06.A(sb, this.c, ", p90Ms=", this.d, ", slowShare=");
        sb.append(this.e);
        sb.append(", fps=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
