package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bv5 {
    public final int a;
    public final long b;
    public final long c;
    public final zu5 d;
    public final je8 e;
    public final Object f;

    public bv5(int i, long j, long j2, zu5 zu5Var, je8 je8Var, Object obj) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = zu5Var;
        this.e = je8Var;
        this.f = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bv5)) {
            return false;
        }
        bv5 bv5Var = (bv5) obj;
        return this.a == bv5Var.a && this.b == bv5Var.b && this.c == bv5Var.c && tt3.o0(this.d, bv5Var.d) && tt3.o0(this.e, bv5Var.e) && tt3.o0(this.f, bv5Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.d.a.hashCode() + wl1.c(this.c, wl1.c(this.b, this.a * 31, 31), 31)) * 31;
        je8 je8Var = this.e;
        int iHashCode2 = (iHashCode + (je8Var == null ? 0 : je8Var.X.hashCode())) * 31;
        Object obj = this.f;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkResponse(code=");
        sb.append(this.a);
        sb.append(", requestMillis=");
        sb.append(this.b);
        u06.B(sb, ", responseMillis=", this.c, ", headers=");
        sb.append(this.d);
        sb.append(", body=");
        sb.append(this.e);
        sb.append(", delegate=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
