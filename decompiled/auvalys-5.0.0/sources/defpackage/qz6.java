package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qz6 extends mj0 implements v44 {
    public final boolean k0;

    public qz6(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.k0 = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qz6) {
            qz6 qz6Var = (qz6) obj;
            return g().equals(qz6Var.g()) && this.h0.equals(qz6Var.h0) && this.i0.equals(qz6Var.i0) && tt3.o0(this.Y, qz6Var.Y);
        }
        if (obj instanceof v44) {
            return obj.equals(h());
        }
        return false;
    }

    public final n44 h() {
        if (this.k0) {
            return this;
        }
        n44 n44Var = this.X;
        if (n44Var != null) {
            return n44Var;
        }
        n44 n44VarE = e();
        this.X = n44VarE;
        return n44VarE;
    }

    public final int hashCode() {
        return this.i0.hashCode() + u06.c(g().hashCode() * 31, 31, this.h0);
    }

    public final String toString() {
        n44 n44VarH = h();
        return n44VarH != this ? n44VarH.toString() : u06.s(new StringBuilder("property "), this.h0, " (Kotlin reflection is not available)");
    }
}
