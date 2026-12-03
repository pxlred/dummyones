package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qd0 extends pl5 {
    public final float b;
    public final nf0 c;
    public final p08 d;

    public qd0(float f, nf0 nf0Var, p08 p08Var) {
        this.b = f;
        this.c = nf0Var;
        this.d = p08Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new pd0(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qd0)) {
            return false;
        }
        qd0 qd0Var = (qd0) obj;
        return d72.b(this.b, qd0Var.b) && this.c.equals(qd0Var.c) && tt3.o0(this.d, qd0Var.d);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        pd0 pd0Var = (pd0) kl5Var;
        float f = pd0Var.v0;
        li0 li0Var = pd0Var.y0;
        float f2 = this.b;
        if (!d72.b(f, f2)) {
            pd0Var.v0 = f2;
            li0Var.r1();
        }
        nf0 nf0Var = pd0Var.w0;
        nf0 nf0Var2 = this.c;
        if (!tt3.o0(nf0Var, nf0Var2)) {
            pd0Var.w0 = nf0Var2;
            li0Var.r1();
        }
        p08 p08Var = pd0Var.x0;
        p08 p08Var2 = this.d;
        if (tt3.o0(p08Var, p08Var2)) {
            return;
        }
        pd0Var.x0 = p08Var2;
        li0Var.r1();
        y32.L(pd0Var);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (Float.hashCode(this.b) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + d72.c(this.b) + ", brush=" + this.c + ", shape=" + this.d + ")";
    }
}
