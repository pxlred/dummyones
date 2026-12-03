package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x54 implements o81 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final y54 e;

    static {
        y54 y54Var = z54.a;
        y54 y54Var2 = z54.a;
    }

    public x54(float f, float f2, float f3, float f4, y54 y54Var) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = y54Var;
    }

    @Override // defpackage.o81
    public final l83 a() {
        return c().a();
    }

    @Override // defpackage.o81
    public final z1a b() {
        Double dValueOf = Double.valueOf(0.0d);
        xx9 xx9Var = this.e.X;
        a2a a2aVarA = aq8.a(xx9Var);
        float f = this.a;
        if (f == 0.0f) {
            return a2aVarA.a(dValueOf, dValueOf, dValueOf, Float.valueOf(1.0f));
        }
        double d = (16.0f + f) / 116.0d;
        double d2 = d - (this.c / 200.0d);
        double d3 = (this.b / 500.0d) + d;
        double d4 = f;
        double dPow = d4 > 8.0d ? Math.pow(d, 3.0d) : d4 / 903.2962962962963d;
        double dPow2 = Math.pow(d2, 3.0d);
        if (dPow2 <= 0.008856451679035631d) {
            dPow2 = ((d2 * 116.0d) - 16.0d) / 903.2962962962963d;
        }
        double dPow3 = Math.pow(d3, 3.0d);
        if (dPow3 <= 0.008856451679035631d) {
            dPow3 = ((116.0d * d3) - 16.0d) / 903.2962962962963d;
        }
        return a2aVarA.a(Double.valueOf(dPow3 * ((r1.a * r2) / r1.b)), Double.valueOf(dPow * xx9Var.b.c), Double.valueOf(dPow2 * r1.a()), Float.valueOf(this.d));
    }

    @Override // defpackage.o81
    public final l57 c() {
        return this.a == 0.0f ? l57.f.t(0.0f, 0.0f, 0.0f, this.d) : b().d(q57.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x54)) {
            return false;
        }
        x54 x54Var = (x54) obj;
        return Float.compare(this.a, x54Var.a) == 0 && Float.compare(this.b, x54Var.b) == 0 && Float.compare(this.c, x54Var.c) == 0 && Float.compare(this.d, x54Var.d) == 0 && this.e.equals(x54Var.e);
    }

    public final int hashCode() {
        return this.e.X.hashCode() + yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "LAB(l=" + this.a + ", a=" + this.b + ", b=" + this.c + ", alpha=" + this.d + ", space=" + this.e + ')';
    }
}
