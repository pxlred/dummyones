package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fd1 {
    public final Object a;
    public final zs0 b;
    public final x13 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ fd1(Object obj, zs0 zs0Var, x13 x13Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : zs0Var, (i & 4) != 0 ? null : x13Var, (Object) null, (i & 16) != 0 ? null : th);
    }

    public static fd1 a(fd1 fd1Var, zs0 zs0Var, Throwable th, int i) {
        Object obj = fd1Var.a;
        if ((i & 2) != 0) {
            zs0Var = fd1Var.b;
        }
        zs0 zs0Var2 = zs0Var;
        x13 x13Var = fd1Var.c;
        Object obj2 = fd1Var.d;
        if ((i & 16) != 0) {
            th = fd1Var.e;
        }
        return new fd1(obj, zs0Var2, x13Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fd1)) {
            return false;
        }
        fd1 fd1Var = (fd1) obj;
        return tt3.o0(this.a, fd1Var.a) && tt3.o0(this.b, fd1Var.b) && tt3.o0(this.c, fd1Var.c) && tt3.o0(this.d, fd1Var.d) && tt3.o0(this.e, fd1Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        zs0 zs0Var = this.b;
        int iHashCode2 = (iHashCode + (zs0Var == null ? 0 : zs0Var.hashCode())) * 31;
        x13 x13Var = this.c;
        int iHashCode3 = (iHashCode2 + (x13Var == null ? 0 : x13Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public fd1(Object obj, zs0 zs0Var, x13 x13Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = zs0Var;
        this.c = x13Var;
        this.d = obj2;
        this.e = th;
    }
}
