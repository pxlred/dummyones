package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lr8 implements cl3 {
    public final ti3 a;
    public final yk3 b;
    public final zr1 c;
    public final lg5 d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public lr8(ti3 ti3Var, yk3 yk3Var, zr1 zr1Var, lg5 lg5Var, String str, boolean z, boolean z2) {
        this.a = ti3Var;
        this.b = yk3Var;
        this.c = zr1Var;
        this.d = lg5Var;
        this.e = str;
        this.f = z;
        this.g = z2;
    }

    @Override // defpackage.cl3
    public final ti3 a() {
        return this.a;
    }

    @Override // defpackage.cl3
    public final yk3 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lr8)) {
            return false;
        }
        lr8 lr8Var = (lr8) obj;
        return tt3.o0(this.a, lr8Var.a) && tt3.o0(this.b, lr8Var.b) && this.c == lr8Var.c && tt3.o0(this.d, lr8Var.d) && tt3.o0(this.e, lr8Var.e) && this.f == lr8Var.f && this.g == lr8Var.g;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        lg5 lg5Var = this.d;
        int iHashCode2 = (iHashCode + (lg5Var == null ? 0 : lg5Var.hashCode())) * 31;
        String str = this.e;
        return Boolean.hashCode(this.g) + u06.d((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuccessResult(image=");
        sb.append(this.a);
        sb.append(", request=");
        sb.append(this.b);
        sb.append(", dataSource=");
        sb.append(this.c);
        sb.append(", memoryCacheKey=");
        sb.append(this.d);
        sb.append(", diskCacheKey=");
        sb.append(this.e);
        sb.append(", isSampled=");
        sb.append(this.f);
        sb.append(", isPlaceholderCached=");
        return u06.t(sb, this.g, ")");
    }
}
