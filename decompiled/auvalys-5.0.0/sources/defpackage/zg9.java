package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zg9 implements ua2 {
    public final int a;
    public final int b;
    public final dc2 c;

    public zg9(int i, int i2, dc2 dc2Var) {
        this.a = i;
        this.b = i2;
        this.c = dc2Var;
    }

    @Override // defpackage.qo
    public final uo9 a(bh9 bh9Var) {
        return new my5(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zg9) {
            zg9 zg9Var = (zg9) obj;
            if (zg9Var.a == this.a && zg9Var.b == this.b && tt3.o0(zg9Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.a * 31)) * 31) + this.b;
    }

    @Override // defpackage.ua2, defpackage.qo
    public final wo9 a(bh9 bh9Var) {
        return new my5(this.a, this.b, this.c);
    }
}
