package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yr5 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final long e;

    public yr5(int i, long j, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yr5)) {
            return false;
        }
        yr5 yr5Var = (yr5) obj;
        return this.a.equals(yr5Var.a) && this.b.equals(yr5Var.b) && this.c.equals(yr5Var.c) && this.d == yr5Var.d && this.e == yr5Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + fo0.d(this.d, u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("MyShared(key=", this.a, ", code=", this.b, ", title=");
        sbO.append(this.c);
        sbO.append(", count=");
        sbO.append(this.d);
        sbO.append(", updated=");
        return u06.q(sbO, this.e, ")");
    }
}
