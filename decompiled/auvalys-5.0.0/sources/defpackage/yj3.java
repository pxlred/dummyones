package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yj3 implements fo2 {
    public final ti3 a;
    public final boolean b;
    public final zr1 c;

    public yj3(ti3 ti3Var, boolean z, zr1 zr1Var) {
        this.a = ti3Var;
        this.b = z;
        this.c = zr1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yj3)) {
            return false;
        }
        yj3 yj3Var = (yj3) obj;
        return this.a.equals(yj3Var.a) && this.b == yj3Var.b && this.c == yj3Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + u06.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "ImageFetchResult(image=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ")";
    }
}
