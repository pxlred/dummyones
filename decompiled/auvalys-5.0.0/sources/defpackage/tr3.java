package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tr3 implements x46 {
    public final zy9 a;
    public final r02 b;

    public tr3(zy9 zy9Var, r02 r02Var) {
        this.a = zy9Var;
        this.b = r02Var;
    }

    @Override // defpackage.x46
    public final float a() {
        zy9 zy9Var = this.a;
        r02 r02Var = this.b;
        return r02Var.j0(zy9Var.c(r02Var));
    }

    @Override // defpackage.x46
    public final float b(y64 y64Var) {
        zy9 zy9Var = this.a;
        r02 r02Var = this.b;
        return r02Var.j0(zy9Var.d(r02Var, y64Var));
    }

    @Override // defpackage.x46
    public final float c(y64 y64Var) {
        zy9 zy9Var = this.a;
        r02 r02Var = this.b;
        return r02Var.j0(zy9Var.b(r02Var, y64Var));
    }

    @Override // defpackage.x46
    public final float d() {
        zy9 zy9Var = this.a;
        r02 r02Var = this.b;
        return r02Var.j0(zy9Var.a(r02Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr3)) {
            return false;
        }
        tr3 tr3Var = (tr3) obj;
        return tt3.o0(this.a, tr3Var.a) && tt3.o0(this.b, tr3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.a + ", density=" + this.b + ")";
    }
}
