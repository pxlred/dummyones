package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class h23 extends mj0 implements g23, n44, w13 {
    public final byte k0;

    /* JADX WARN: Multi-variable type inference failed */
    public h23(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.k0 = i;
    }

    @Override // defpackage.g23
    public final int c() {
        return this.k0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [n44] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h23) {
            h23 h23Var = (h23) obj;
            return this.h0.equals(h23Var.h0) && this.i0.equals(h23Var.i0) && tt3.o0(this.Y, h23Var.Y) && tt3.o0(g(), h23Var.g());
        }
        if (!(obj instanceof h23)) {
            return false;
        }
        ?? r0 = this.X;
        if (r0 == 0) {
            e();
            this.X = this;
        } else {
            this = r0;
        }
        return obj.equals(this);
    }

    public final int hashCode() {
        return this.i0.hashCode() + u06.c(g() == null ? 0 : g().hashCode() * 31, 31, this.h0);
    }

    public final String toString() {
        n44 n44Var = this.X;
        if (n44Var == null) {
            e();
            this.X = this;
            n44Var = this;
        }
        if (n44Var != this) {
            return n44Var.toString();
        }
        String str = this.h0;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : u06.n("function ", str, " (Kotlin reflection is not available)");
    }

    public h23(int i, Class cls, String str, String str2, int i2) {
        this(i, lj0.X, cls, str, str2, i2);
    }
}
