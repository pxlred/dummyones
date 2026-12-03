package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eh5 implements jh5 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final f13 f;

    public eh5(String str, String str2, String str3, boolean z, boolean z2, f13 f13Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
        this.f = f13Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eh5)) {
            return false;
        }
        eh5 eh5Var = (eh5) obj;
        return tt3.o0(this.a, eh5Var.a) && tt3.o0(this.b, eh5Var.b) && tt3.o0(this.c, eh5Var.c) && this.d == eh5Var.d && this.e == eh5Var.e && tt3.o0(this.f, eh5Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.f.hashCode() + u06.d(u06.d(u06.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Confirm(title=", this.a, ", text=", this.b, ", confirm=");
        sbO.append(this.c);
        sbO.append(", destructive=");
        sbO.append(this.d);
        sbO.append(", compact=");
        sbO.append(this.e);
        sbO.append(", action=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
