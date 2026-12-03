package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q25 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final boolean e;

    public q25(long j, String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q25)) {
            return false;
        }
        q25 q25Var = (q25) obj;
        return tt3.o0(this.a, q25Var.a) && tt3.o0(this.b, q25Var.b) && tt3.o0(this.c, q25Var.c) && this.d == q25Var.d && this.e == q25Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + wl1.c(this.d, u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("LyricsPreviousEntity(songId=", this.a, ", text=", this.b, ", source=");
        sbO.append(this.c);
        sbO.append(", savedAt=");
        sbO.append(this.d);
        sbO.append(", handMade=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }
}
