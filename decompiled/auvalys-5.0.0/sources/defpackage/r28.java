package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r28 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public r28(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r28)) {
            return false;
        }
        r28 r28Var = (r28) obj;
        return this.a.equals(r28Var.a) && this.b.equals(r28Var.b) && tt3.o0(this.c, r28Var.c) && tt3.o0(this.d, r28Var.d);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return um2.l(um2.o("SharedOwner(id=", this.a, ", name=", this.b, ", username="), this.c, ", avatar=", this.d, ")");
    }
}
