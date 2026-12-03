package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ix0 {
    public final yp4 a;
    public final boolean b;
    public final hx0 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final jx0 h;
    public final int i;
    public final String j;
    public final boolean k;

    public ix0(yp4 yp4Var, boolean z, hx0 hx0Var, boolean z2, boolean z3, boolean z4, boolean z5, jx0 jx0Var, int i, String str, boolean z6) {
        hx0Var.getClass();
        this.a = yp4Var;
        this.b = z;
        this.c = hx0Var;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = jx0Var;
        this.i = i;
        this.j = str;
        this.k = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ix0)) {
            return false;
        }
        ix0 ix0Var = (ix0) obj;
        return this.a.equals(ix0Var.a) && this.b == ix0Var.b && this.c == ix0Var.c && this.d == ix0Var.d && this.e == ix0Var.e && this.f == ix0Var.f && this.g == ix0Var.g && tt3.o0(this.h, ix0Var.h) && this.i == ix0Var.i && tt3.o0(this.j, ix0Var.j) && this.k == ix0Var.k;
    }

    public final int hashCode() {
        int iD = u06.d(u06.d(u06.d(u06.d((this.c.hashCode() + u06.d(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        jx0 jx0Var = this.h;
        int iD2 = fo0.d(this.i, (iD + (jx0Var == null ? 0 : jx0Var.hashCode())) * 31, 31);
        String str = this.j;
        return Boolean.hashCode(this.k) + ((iD2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(msg=");
        sb.append(this.a);
        sb.append(", mine=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", groupStart=");
        sb.append(this.d);
        sb.append(", groupEnd=");
        u06.C(sb, this.e, ", joinAbove=", this.f, ", joinBelow=");
        sb.append(this.g);
        sb.append(", stamp=");
        sb.append(this.h);
        sb.append(", emoji=");
        sb.append(this.i);
        sb.append(", quoteName=");
        sb.append(this.j);
        sb.append(", quoteMine=");
        return u06.t(sb, this.k, ")");
    }
}
