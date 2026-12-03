package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qe7 {
    public static final qe7 c = new qe7(0, false);
    public final int a;
    public final boolean b;

    public qe7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qe7.class == obj.getClass()) {
            qe7 qe7Var = (qe7) obj;
            if (this.a == qe7Var.a && this.b == qe7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.a << 1) + (this.b ? 1 : 0);
    }
}
