package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ur2 {
    public final float a;
    public final float b;
    public final long c;

    public ur2(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur2)) {
            return false;
        }
        ur2 ur2Var = (ur2) obj;
        return Float.compare(this.a, ur2Var.a) == 0 && Float.compare(this.b, ur2Var.b) == 0 && this.c == ur2Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + yf9.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return u06.q(wl1.p("FlingInfo(initialVelocity=", this.a, ", distance=", this.b, ", duration="), this.c, ")");
    }
}
