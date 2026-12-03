package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zy5 {
    public final String a;
    public final String b;
    public final String c;
    public final Long d;
    public final boolean e;
    public final boolean f;

    public zy5(String str, String str2, String str3, Long l, boolean z, boolean z2) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = l;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy5)) {
            return false;
        }
        zy5 zy5Var = (zy5) obj;
        return this.a.equals(zy5Var.a) && tt3.o0(this.b, zy5Var.b) && tt3.o0(this.c, zy5Var.c) && tt3.o0(this.d, zy5Var.d) && this.e == zy5Var.e && this.f == zy5Var.f;
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        return Boolean.hashCode(this.f) + u06.d((iHashCode + (l != null ? l.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("OldArtist(id=", this.a, ", name=", this.b, ", thumbnailUrl=");
        sbO.append(this.c);
        sbO.append(", savedAt=");
        sbO.append(this.d);
        sbO.append(", phone=");
        sbO.append(this.e);
        sbO.append(", podcastChannel=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
