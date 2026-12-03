package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hy6 {
    public final int a;
    public final boolean b;
    public final int c;
    public final Integer d;
    public final float e;
    public final int f;
    public final int g;
    public final iy6 h;

    public hy6(int i, boolean z, int i2, Integer num, float f, int i3, int i4, iy6 iy6Var) {
        this.a = i;
        this.b = z;
        this.c = i2;
        this.d = num;
        this.e = f;
        this.f = i3;
        this.g = i4;
        this.h = iy6Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hy6)) {
            return false;
        }
        hy6 hy6Var = (hy6) obj;
        return hy6Var.a == this.a && hy6Var.b == this.b && hy6Var.c == this.c && tt3.o0(hy6Var.d, this.d) && hy6Var.e == this.e && hy6Var.f == this.f && hy6Var.g == this.g && hy6Var.h == this.h;
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.c) * 31;
        Integer num = this.d;
        return this.h.hashCode() + ((((((i + (num != null ? num.intValue() : -1)) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("Hero(streak=", this.a, " level=", this.c, " next=");
        sbU.append(this.d);
        sbU.append(" progress=");
        sbU.append(this.e);
        sbU.append(" toNext=");
        u06.v(this.f, this.g, " best=", " ", sbU);
        sbU.append(this.h);
        sbU.append(")");
        return sbU.toString();
    }
}
