package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l57 implements o81 {
    public static final k57 f = new k57();
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final o57 e;

    public l57(float f2, float f3, float f4, float f5, o57 o57Var) {
        o57Var.getClass();
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.d = f5;
        this.e = o57Var;
    }

    @Override // defpackage.o81
    public final l83 a() {
        l57 l57VarD = d(sm7.Y);
        double d = l57VarD.a;
        double d2 = l57VarD.b;
        double d3 = l57VarD.c;
        double dMin = Math.min(d, Math.min(d2, d3));
        double dMax = Math.max(d, Math.max(d2, d3));
        double d4 = dMax - dMin;
        double d5 = dMin + dMax;
        double d6 = d5 / 2.0d;
        return new l83((float) (((((d4 < 1.0E-7d ? Double.NaN : d == dMax ? (d2 - d3) / d4 : d2 == dMax ? ((d3 - d) / d4) + 2.0d : d3 == dMax ? ((d - d2) / d4) + 4.0d : 0.0d) * 60.0d) % 360.0d) + 360.0d) % 360.0d), (float) (dMax != dMin ? d6 <= 0.5d ? d4 / d5 : d4 / ((2.0d - dMax) - dMin) : 0.0d), (float) d6, this.d);
    }

    @Override // defpackage.o81
    public final z1a b() {
        o57 o57Var = this.e;
        n57 n57VarB = o57Var.B();
        float[] fArrE = o57Var.e();
        fArrE.getClass();
        float fC = n57VarB.c(this.a);
        float fC2 = n57VarB.c(this.b);
        float fC3 = n57VarB.c(this.c);
        float f2 = (fArrE[2] * fC3) + (fArrE[1] * fC2) + (fArrE[0] * fC);
        float f3 = (fArrE[5] * fC3) + (fArrE[4] * fC2) + (fArrE[3] * fC);
        float f4 = (fArrE[8] * fC3) + (fArrE[7] * fC2) + (fArrE[6] * fC);
        a2a a2aVarA = aq8.a(o57Var.v());
        a2aVarA.getClass();
        return new z1a(f2, f3, f4, this.d, a2aVarA);
    }

    @Override // defpackage.o81
    public final l57 c() {
        return d(q57.a);
    }

    public final l57 d(o57 o57Var) {
        o57Var.getClass();
        sm7 sm7Var = sm7.Y;
        n57 n57Var = sm7Var.X.Z;
        o57 o57Var2 = this.e;
        if (tt3.o0(o57Var2, o57Var)) {
            return this;
        }
        boolean zO0 = tt3.o0(o57Var2, sm7Var);
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        float f5 = this.a;
        return (zO0 && o57Var.equals(q57.b)) ? o57Var.t(n57Var.c(f5), n57Var.c(f4), n57Var.c(f3), f2) : (tt3.o0(o57Var2, q57.b) && o57Var.equals(sm7Var)) ? o57Var.t(n57Var.d(f5), n57Var.d(f4), n57Var.d(f3), f2) : b().d(o57Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l57)) {
            return false;
        }
        l57 l57Var = (l57) obj;
        return Float.compare(this.a, l57Var.a) == 0 && Float.compare(this.b, l57Var.b) == 0 && Float.compare(this.c, l57Var.c) == 0 && Float.compare(this.d, l57Var.d) == 0 && tt3.o0(this.e, l57Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "RGB(r=" + this.a + ", g=" + this.b + ", b=" + this.c + ", alpha=" + this.d + ", space=" + this.e + ')';
    }
}
