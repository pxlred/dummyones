package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h75 {
    public final b91 a;
    public final rh9 b;
    public final u08 c;
    public final en5 d;

    public h75(b91 b91Var, rh9 rh9Var, u08 u08Var, en5 en5Var) {
        this.a = b91Var;
        this.b = rh9Var;
        this.c = u08Var;
        this.d = en5Var;
        int i = wd1.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h75.class != obj.getClass()) {
            return false;
        }
        h75 h75Var = (h75) obj;
        return tt3.o0(this.a, h75Var.a) && tt3.o0(this.b, h75Var.b) && tt3.o0(this.c, h75Var.c) && tt3.o0(this.d, h75Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Values(colorScheme=" + this.a + ", typography=" + this.b + ", shapes=" + this.c + ", motionScheme=" + this.d + ")";
    }
}
