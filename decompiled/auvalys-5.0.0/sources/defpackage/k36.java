package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k36 {
    public final int a;
    public final int b;
    public final vk7 c;
    public final String d;
    public final l36 e;
    public final cs2 f;

    public k36(int i, int i2, vk7 vk7Var, String str, l36 l36Var, cs2 cs2Var) {
        vk7Var.getClass();
        l36Var.getClass();
        this.a = i;
        this.b = i2;
        this.c = vk7Var;
        this.d = str;
        this.e = l36Var;
        this.f = cs2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k36)) {
            return false;
        }
        k36 k36Var = (k36) obj;
        return this.a == k36Var.a && this.b == k36Var.b && this.c == k36Var.c && tt3.o0(this.d, k36Var.d) && this.e == k36Var.e && this.f == k36Var.f;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + fo0.d(this.b, Integer.hashCode(this.a) * 31, 31)) * 31;
        String str = this.d;
        int iHashCode2 = (this.e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        cs2 cs2Var = this.f;
        return iHashCode2 + (cs2Var != null ? cs2Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("OutputNow(encoding=", this.a, ", sampleRate=", this.b, ", route=");
        sbU.append(this.c);
        sbU.append(", deviceName=");
        sbU.append(this.d);
        sbU.append(", precision=");
        sbU.append(this.e);
        sbU.append(", fallback=");
        sbU.append(this.f);
        sbU.append(")");
        return sbU.toString();
    }
}
