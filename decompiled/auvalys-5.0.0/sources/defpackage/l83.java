package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l83 implements o81 {
    public static final ww1 e = new ww1();
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    static {
        zh0 zh0Var = i91.a;
        jk4 jk4VarI = r55.I();
        for (int i = 0; i < 3; i++) {
            char cCharAt = "HSL".charAt(i);
            jk4VarI.add(new zh0(String.valueOf(cCharAt), 0.0f, cCharAt == 'H' ? 360.0f : 1.0f));
        }
        jk4VarI.add(i91.a);
        r55.A(jk4VarI);
    }

    public l83(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static final float d(double d, double d2, double d3, int i) {
        double d4 = (i + d) % 12.0d;
        double dMin = Math.min(d3, 1.0d - d3) * d2;
        double dMin2 = Math.min(d4 - 3.0d, Math.min(9.0d - d4, 1.0d));
        if (dMin2 < -1.0d) {
            dMin2 = -1.0d;
        }
        return (float) (d3 - (dMin * dMin2));
    }

    @Override // defpackage.o81
    public final z1a b() {
        return c().b();
    }

    @Override // defpackage.o81
    public final l57 c() {
        double d = this.b;
        float f = this.d;
        float f2 = this.c;
        if (d < 1.0E-7d) {
            return l57.f.t(f2, f2, f2, f);
        }
        Integer num = 0;
        float fFloatValue = this.a;
        if (Float.isNaN(fFloatValue)) {
            fFloatValue = num.floatValue();
        }
        double d2 = (((fFloatValue % 360.0f) + 360.0f) % 360.0f) / 30.0d;
        double d3 = f2;
        return sm7.Y.t(d(d2, d, d3, 0), d(d2, d, d3, 8), d(d2, d, d3, 4), f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l83)) {
            return false;
        }
        l83 l83Var = (l83) obj;
        return Float.compare(this.a, l83Var.a) == 0 && Float.compare(this.b, l83Var.b) == 0 && Float.compare(this.c, l83Var.c) == 0 && Float.compare(this.d, l83Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "HSL(h=" + this.a + ", s=" + this.b + ", l=" + this.c + ", alpha=" + this.d + ')';
    }

    @Override // defpackage.o81
    public final l83 a() {
        return this;
    }
}
