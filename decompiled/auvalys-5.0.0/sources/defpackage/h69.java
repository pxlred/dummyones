package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h69 {
    public final cp a;
    public final long b;
    public final q79 c;

    public h69(cp cpVar, long j, q79 q79Var) {
        q79 q79Var2;
        this.a = cpVar;
        this.b = or8.b(cpVar.Y.length(), j);
        if (q79Var != null) {
            q79Var2 = new q79(or8.b(cpVar.Y.length(), q79Var.a));
        } else {
            q79Var2 = null;
        }
        this.c = q79Var2;
    }

    public static h69 a(h69 h69Var, cp cpVar, long j, int i) {
        if ((i & 1) != 0) {
            cpVar = h69Var.a;
        }
        if ((i & 2) != 0) {
            j = h69Var.b;
        }
        q79 q79Var = (i & 4) != 0 ? h69Var.c : null;
        h69Var.getClass();
        return new h69(cpVar, j, q79Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h69)) {
            return false;
        }
        h69 h69Var = (h69) obj;
        return q79.b(this.b, h69Var.b) && tt3.o0(this.c, h69Var.c) && tt3.o0(this.a, h69Var.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = q79.c;
        int iC = wl1.c(this.b, iHashCode, 31);
        q79 q79Var = this.c;
        return iC + (q79Var != null ? Long.hashCode(q79Var.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + q79.h(this.b) + ", composition=" + this.c + ")";
    }

    public h69(long j, int i, String str) {
        this(new cp((i & 1) != 0 ? "" : str), (i & 2) != 0 ? q79.b : j, (q79) null);
    }
}
