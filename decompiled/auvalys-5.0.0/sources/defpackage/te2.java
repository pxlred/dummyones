package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class te2 {
    public final ti3 a;
    public final boolean b;
    public final zr1 c;
    public final String d;

    public te2(ti3 ti3Var, boolean z, zr1 zr1Var, String str) {
        this.a = ti3Var;
        this.b = z;
        this.c = zr1Var;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te2)) {
            return false;
        }
        te2 te2Var = (te2) obj;
        return tt3.o0(this.a, te2Var.a) && this.b == te2Var.b && this.c == te2Var.c && tt3.o0(this.d, te2Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + u06.d(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ExecuteResult(image=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ", diskCacheKey=" + this.d + ")";
    }
}
