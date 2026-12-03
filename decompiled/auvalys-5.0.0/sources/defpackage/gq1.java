package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gq1 {
    public final int a;
    public final int b;
    public final Integer c;
    public final boolean d;

    public gq1(int i, int i2, Integer num, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = num;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gq1)) {
            return false;
        }
        gq1 gq1Var = (gq1) obj;
        return this.a == gq1Var.a && this.b == gq1Var.b && tt3.o0(this.c, gq1Var.c) && this.d == gq1Var.d;
    }

    public final int hashCode() {
        int iD = fo0.d(this.b, Integer.hashCode(this.a) * 31, 31);
        Integer num = this.c;
        return Boolean.hashCode(this.d) + ((iD + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("CsvMapping(artist=", this.a, ", title=", this.b, ", url=");
        sbU.append(this.c);
        sbU.append(", header=");
        sbU.append(this.d);
        sbU.append(")");
        return sbU.toString();
    }
}
