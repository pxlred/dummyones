package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ef1 {
    public final int a;
    public final fl b;
    public final Integer c;

    public ef1(int i, fl flVar, Integer num) {
        this.a = i;
        this.b = flVar;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef1)) {
            return false;
        }
        ef1 ef1Var = (ef1) obj;
        return this.a == ef1Var.a && tt3.o0(this.b, ef1Var.b) && tt3.o0(this.c, ef1Var.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        fl flVar = this.b;
        int iHashCode2 = (iHashCode + (flVar == null ? 0 : flVar.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ComposeStackTraceFrame(groupKey=" + this.a + ", sourceInfo=" + this.b + ", groupOffset=" + this.c + ")";
    }
}
