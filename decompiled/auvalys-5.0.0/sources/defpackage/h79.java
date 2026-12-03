package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h79 {
    public final ke8 a;
    public final ke8 b;
    public final ke8 c;
    public final ke8 d;

    public h79(ke8 ke8Var, ke8 ke8Var2, ke8 ke8Var3, ke8 ke8Var4) {
        this.a = ke8Var;
        this.b = ke8Var2;
        this.c = ke8Var3;
        this.d = ke8Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h79)) {
            return false;
        }
        h79 h79Var = (h79) obj;
        return tt3.o0(this.a, h79Var.a) && tt3.o0(this.b, h79Var.b) && tt3.o0(this.c, h79Var.c) && tt3.o0(this.d, h79Var.d);
    }

    public final int hashCode() {
        ke8 ke8Var = this.a;
        int iHashCode = (ke8Var != null ? ke8Var.hashCode() : 0) * 31;
        ke8 ke8Var2 = this.b;
        int iHashCode2 = (iHashCode + (ke8Var2 != null ? ke8Var2.hashCode() : 0)) * 31;
        ke8 ke8Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (ke8Var3 != null ? ke8Var3.hashCode() : 0)) * 31;
        ke8 ke8Var4 = this.d;
        return iHashCode3 + (ke8Var4 != null ? ke8Var4.hashCode() : 0);
    }
}
