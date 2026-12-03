package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class it7 {
    public static final it7 c;
    public static final it7 d;
    public final long a;
    public final long b;

    static {
        it7 it7Var = new it7(0L, 0L);
        new it7(Long.MAX_VALUE, Long.MAX_VALUE);
        c = new it7(Long.MAX_VALUE, 0L);
        new it7(0L, Long.MAX_VALUE);
        d = it7Var;
    }

    public it7(long j, long j2) {
        w02.A(j >= 0);
        w02.A(j2 >= 0);
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && it7.class == obj.getClass()) {
            it7 it7Var = (it7) obj;
            if (this.a == it7Var.a && this.b == it7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
