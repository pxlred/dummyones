package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jj2 implements zy9 {
    public final zy9 a;
    public final zy9 b;

    public jj2(zy9 zy9Var, zy9 zy9Var2) {
        this.a = zy9Var;
        this.b = zy9Var2;
    }

    @Override // defpackage.zy9
    public final int a(r02 r02Var) {
        int iA = this.a.a(r02Var) - this.b.a(r02Var);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // defpackage.zy9
    public final int b(r02 r02Var, y64 y64Var) {
        int iB = this.a.b(r02Var, y64Var) - this.b.b(r02Var, y64Var);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // defpackage.zy9
    public final int c(r02 r02Var) {
        int iC = this.a.c(r02Var) - this.b.c(r02Var);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // defpackage.zy9
    public final int d(r02 r02Var, y64 y64Var) {
        int iD = this.a.d(r02Var, y64Var) - this.b.d(r02Var, y64Var);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jj2)) {
            return false;
        }
        jj2 jj2Var = (jj2) obj;
        return tt3.o0(jj2Var.a, this.a) && tt3.o0(jj2Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + ")";
    }
}
