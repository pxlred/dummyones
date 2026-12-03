package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j24 implements l24 {
    public final String a;
    public final String b;
    public final Integer c;

    public j24(String str, String str2, Integer num) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j24)) {
            return false;
        }
        j24 j24Var = (j24) obj;
        return tt3.o0(this.a, j24Var.a) && tt3.o0(this.b, j24Var.b) && tt3.o0(this.c, j24Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Room(code=", this.a, ", name=", this.b, ", members=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
