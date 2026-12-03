package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g88 {
    public final String a;
    public final d88 b;

    public g88(String str, d88 d88Var) {
        this.a = str;
        this.b = d88Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g88.class != obj.getClass()) {
            return false;
        }
        g88 g88Var = (g88) obj;
        return tt3.o0(this.a, g88Var.a) && this.b == g88Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + u06.d(this.a.hashCode() * 961, 31, false);
    }
}
