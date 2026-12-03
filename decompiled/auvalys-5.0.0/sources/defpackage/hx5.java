package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hx5 {
    public final Object a;
    public int b;
    public final /* synthetic */ ix5 c;

    public hx5(ix5 ix5Var, int i) {
        this.c = ix5Var;
        this.a = ix5Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        ix5 ix5Var = this.c;
        if (i == -1 || i >= ix5Var.c || !n62.v(obj, ix5Var.a[i])) {
            this.b = ix5Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return ix5Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hx5) {
            hx5 hx5Var = (hx5) obj;
            if (a() == hx5Var.a() && n62.v(this.a, hx5Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        return a() ^ (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        int iA = a();
        if (iA == 1) {
            return strValueOf;
        }
        return strValueOf + " x " + iA;
    }
}
