package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d68 {
    public static final d68 c = new d68(-1, -1);
    public final int a;
    public final int b;

    static {
        new d68(0, 0);
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public d68(int i, int i2) {
        w02.A((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof d68) {
            d68 d68Var = (d68) obj;
            if (this.a == d68Var.a && this.b == d68Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i << 16;
        return this.b ^ ((i >>> 16) | i2);
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }
}
