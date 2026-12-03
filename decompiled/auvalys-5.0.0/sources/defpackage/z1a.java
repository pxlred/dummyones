package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z1a implements o81 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final a2a e;

    static {
        a2a a2aVar = b2a.a;
        a2a a2aVar2 = b2a.a;
    }

    public z1a(float f, float f2, float f3, float f4, a2a a2aVar) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = a2aVar;
    }

    @Override // defpackage.o81
    public final l83 a() {
        return d(q57.a).a();
    }

    @Override // defpackage.o81
    public final l57 c() {
        return d(q57.a);
    }

    public final l57 d(o57 o57Var) {
        char c;
        char c2;
        z1a z1aVar;
        char c3;
        o57Var.getClass();
        a2a a2aVarA = aq8.a(o57Var.v());
        a2aVarA.getClass();
        float[] fArr = oi1.a;
        float[] fArr2 = oi1.b;
        xx9 xx9Var = a2aVarA.X;
        xx9 xx9Var2 = this.e.X;
        if (tt3.o0(xx9Var, xx9Var2)) {
            z1aVar = this;
            c3 = 0;
            c = '\b';
            c2 = 7;
        } else {
            n6a n6aVar = xx9Var2.b;
            fArr2.getClass();
            n6a n6aVar2 = xx9Var.b;
            float f = n6aVar.a;
            c = '\b';
            float f2 = n6aVar.c;
            c2 = 7;
            float[] fArrV = a52.v((f * f2) / n6aVar.b, f2, n6aVar.a(), fArr);
            float f3 = n6aVar2.a;
            float f4 = n6aVar2.c;
            float[] fArrV2 = a52.v((f3 * f4) / n6aVar2.b, f4, n6aVar2.a(), fArr);
            float[] fArrW = a52.w(fArrV2[0] / fArrV[0], fArrV2[1] / fArrV[1], fArrV2[2] / fArrV[2], fArr2);
            float[] fArr3 = {a52.x(0, 0, fArrW, fArr), a52.x(1, 0, fArrW, fArr), a52.x(2, 0, fArrW, fArr), a52.x(0, 1, fArrW, fArr), a52.x(1, 1, fArrW, fArr), a52.x(2, 1, fArrW, fArr), a52.x(0, 2, fArrW, fArr), a52.x(1, 2, fArrW, fArr), a52.x(2, 2, fArrW, fArr)};
            float f5 = fArr3[0];
            float f6 = this.a;
            float f7 = fArr3[1];
            float f8 = this.b;
            float f9 = (f7 * f8) + (f5 * f6);
            float f10 = fArr3[2];
            float f11 = this.c;
            c3 = 0;
            z1aVar = new z1a((f10 * f11) + f9, (fArr3[5] * f11) + (fArr3[4] * f8) + (fArr3[3] * f6), (fArr3[8] * f11) + (fArr3[7] * f8) + (fArr3[6] * f6), this.d, a2aVarA);
        }
        n57 n57VarB = o57Var.B();
        float[] fArrO = o57Var.o();
        fArrO.getClass();
        float f12 = fArrO[c3];
        float f13 = z1aVar.a;
        float f14 = fArrO[1];
        float f15 = z1aVar.b;
        float f16 = (f14 * f15) + (f12 * f13);
        float f17 = fArrO[2];
        float f18 = z1aVar.c;
        return o57Var.t(n57VarB.d((f17 * f18) + f16), n57VarB.d((fArrO[5] * f18) + (fArrO[4] * f15) + (fArrO[3] * f13)), n57VarB.d((fArrO[c] * f18) + (fArrO[c2] * f15) + (fArrO[6] * f13)), this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1a)) {
            return false;
        }
        z1a z1aVar = (z1a) obj;
        return Float.compare(this.a, z1aVar.a) == 0 && Float.compare(this.b, z1aVar.b) == 0 && Float.compare(this.c, z1aVar.c) == 0 && Float.compare(this.d, z1aVar.d) == 0 && this.e.equals(z1aVar.e);
    }

    public final int hashCode() {
        return this.e.X.hashCode() + yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "XYZ(x=" + this.a + ", y=" + this.b + ", z=" + this.c + ", alpha=" + this.d + ", space=" + this.e + ')';
    }

    @Override // defpackage.o81
    public final z1a b() {
        return this;
    }
}
