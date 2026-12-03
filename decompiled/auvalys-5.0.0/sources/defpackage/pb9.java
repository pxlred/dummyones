package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pb9 {
    public final p08 a;
    public final p08 b;
    public final p08 c;

    public pb9(p08 p08Var, p08 p08Var2, p08 p08Var3) {
        this.a = p08Var;
        this.b = p08Var2;
        this.c = p08Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof pb9)) {
            return false;
        }
        pb9 pb9Var = (pb9) obj;
        return tt3.o0(this.a, pb9Var.a) && tt3.o0(this.b, pb9Var.b) && tt3.o0(this.c, pb9Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }
}
