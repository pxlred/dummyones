package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class vb5 {
    public static final vb5 i = new vb5(new ub5());
    public static final String j = Integer.toString(0, 36);
    public static final String k = Integer.toString(1, 36);
    public static final String l = Integer.toString(2, 36);
    public static final String m = Integer.toString(3, 36);
    public static final String n = Integer.toString(4, 36);
    public static final String o = Integer.toString(5, 36);
    public static final String p = Integer.toString(6, 36);
    public static final String q = Integer.toString(7, 36);
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public vb5(ub5 ub5Var) {
        this.a = ao9.Z(ub5Var.a);
        this.c = ao9.Z(ub5Var.b);
        this.b = ub5Var.a;
        this.d = ub5Var.b;
        this.e = ub5Var.c;
        this.f = ub5Var.d;
        this.g = ub5Var.e;
        this.h = ub5Var.f;
    }

    public final ub5 a() {
        ub5 ub5Var = new ub5();
        ub5Var.a = this.b;
        ub5Var.b = this.d;
        ub5Var.c = this.e;
        ub5Var.d = this.f;
        ub5Var.e = this.g;
        ub5Var.f = this.h;
        return ub5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vb5)) {
            return false;
        }
        vb5 vb5Var = (vb5) obj;
        return this.b == vb5Var.b && this.d == vb5Var.d && this.e == vb5Var.e && this.f == vb5Var.f && this.g == vb5Var.g && this.h == vb5Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) ((j3 >>> 32) ^ j3))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
