package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u28 {
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final Integer e;

    public u28(String str, String str2, List list, String str3, Integer num) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u28)) {
            return false;
        }
        u28 u28Var = (u28) obj;
        return tt3.o0(this.a, u28Var.a) && this.b.equals(u28Var.b) && this.c.equals(u28Var.c) && tt3.o0(this.d, u28Var.d) && tt3.o0(this.e, u28Var.e);
    }

    public final int hashCode() {
        int iF = fo0.f(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("SharedSong(id=", this.a, ", title=", this.b, ", artists=");
        sbO.append(this.c);
        sbO.append(", thumb=");
        sbO.append(this.d);
        sbO.append(", dur=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }
}
