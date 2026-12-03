package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class qr3 extends pl5 {
    public final zy9 b;

    public qr3(zy9 zy9Var) {
        this.b = zy9Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new sr3(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qr3) {
            return tt3.o0(((qr3) obj).b, this.b);
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        sr3 sr3Var = (sr3) kl5Var;
        zy9 zy9Var = sr3Var.u0;
        zy9 zy9Var2 = this.b;
        if (tt3.o0(zy9Var2, zy9Var)) {
            return;
        }
        sr3Var.u0 = zy9Var2;
        sr3Var.r1();
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
