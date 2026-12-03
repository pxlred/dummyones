package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z46 implements x46 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public z46(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            eq3.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.x46
    public final float a() {
        return this.d;
    }

    @Override // defpackage.x46
    public final float b(y64 y64Var) {
        return y64Var == y64.X ? this.a : this.c;
    }

    @Override // defpackage.x46
    public final float c(y64 y64Var) {
        return y64Var == y64.X ? this.c : this.a;
    }

    @Override // defpackage.x46
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z46)) {
            return false;
        }
        z46 z46Var = (z46) obj;
        return d72.b(this.a, z46Var.a) && d72.b(this.b, z46Var.b) && d72.b(this.c, z46Var.c) && d72.b(this.d, z46Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String strC = d72.c(this.a);
        String strC2 = d72.c(this.b);
        return um2.l(um2.o("PaddingValues(start=", strC, ", top=", strC2, ", end="), d72.c(this.c), ", bottom=", d72.c(this.d), ")");
    }
}
