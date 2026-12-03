package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bj9 implements zy9 {
    public final zy9 a;
    public final zy9 b;

    public bj9(zy9 zy9Var, zy9 zy9Var2) {
        this.a = zy9Var;
        this.b = zy9Var2;
    }

    @Override // defpackage.zy9
    public final int a(r02 r02Var) {
        return Math.max(this.a.a(r02Var), this.b.a(r02Var));
    }

    @Override // defpackage.zy9
    public final int b(r02 r02Var, y64 y64Var) {
        return Math.max(this.a.b(r02Var, y64Var), this.b.b(r02Var, y64Var));
    }

    @Override // defpackage.zy9
    public final int c(r02 r02Var) {
        return Math.max(this.a.c(r02Var), this.b.c(r02Var));
    }

    @Override // defpackage.zy9
    public final int d(r02 r02Var, y64 y64Var) {
        return Math.max(this.a.d(r02Var, y64Var), this.b.d(r02Var, y64Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bj9)) {
            return false;
        }
        bj9 bj9Var = (bj9) obj;
        return tt3.o0(bj9Var.a, this.a) && tt3.o0(bj9Var.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ")";
    }
}
