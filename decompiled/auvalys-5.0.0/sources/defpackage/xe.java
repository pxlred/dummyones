package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xe implements ca9, ge7 {
    public final ca9 X;
    public final bd7 Y;
    public float m0;
    public float n0;
    public um o0;
    public final e86 Z = n62.N(new d72(0.0f));
    public final e86 h0 = n62.N(Boolean.FALSE);
    public final kv2 i0 = new kv2();
    public final kv2 j0 = new kv2();
    public final kv2 k0 = new kv2();
    public final kv2 l0 = new kv2();
    public final kr5 p0 = new kr5();

    public xe(ca9 ca9Var, bd7 bd7Var) {
        this.X = ca9Var;
        this.Y = bd7Var;
        this.m0 = ((ca9Var.l() % 12) * 0.5235988f) - 1.5707964f;
        this.n0 = (ca9Var.e() * 0.10471976f) - 1.5707964f;
        this.o0 = rr5.a(this.m0);
    }

    public static float p(float f) {
        double d = f % 6.283185307179586d;
        if (d < 0.0d) {
            d += 6.283185307179586d;
        }
        return (float) d;
    }

    @Override // defpackage.ca9
    public final void a(int i) {
        this.n0 = (i * 0.10471976f) - 1.5707964f;
        ca9 ca9Var = this.X;
        ca9Var.d(i);
        if (ca9Var.j() == 1) {
            this.o0 = rr5.a(this.n0);
        }
    }

    @Override // defpackage.ca9
    public final void c(int i) {
        this.X.c(i);
    }

    @Override // defpackage.ca9
    public final void d(int i) {
        this.X.d(i);
    }

    @Override // defpackage.ca9
    public final int e() {
        return this.X.e();
    }

    @Override // defpackage.ca9
    public final void g(int i) {
        this.X.g(i);
    }

    @Override // defpackage.ca9
    public final void h(int i) {
        this.m0 = ((i % 12) * 0.5235988f) - 1.5707964f;
        ca9 ca9Var = this.X;
        ca9Var.c(i);
        if (ca9Var.j() == 0) {
            this.o0 = rr5.a(this.m0);
        }
    }

    @Override // defpackage.ge7
    public final void i() {
        ca9 ca9Var = this.X;
        this.m0 = ((ca9Var.l() % 12) * 0.5235988f) - 1.5707964f;
        this.n0 = (ca9Var.e() * 0.10471976f) - 1.5707964f;
        this.o0 = rr5.a(ca9Var.j() == 0 ? this.m0 : this.n0);
    }

    @Override // defpackage.ca9
    public final int j() {
        return this.X.j();
    }

    @Override // defpackage.ca9
    public final boolean k() {
        return this.X.k();
    }

    @Override // defpackage.ca9
    public final int l() {
        return this.X.l();
    }

    @Override // defpackage.ca9
    public final int m() {
        return this.X.l();
    }

    public final float n(float f) {
        float fFloatValue = ((Number) this.o0.e()).floatValue() - f;
        while (fFloatValue > 3.1415927f) {
            fFloatValue -= 6.2831855f;
        }
        while (fFloatValue <= -3.1415927f) {
            fFloatValue += 6.2831855f;
        }
        return ((Number) this.o0.e()).floatValue() - fFloatValue;
    }

    public final float o() {
        return ((d72) this.Z.getValue()).X;
    }

    public final void q(boolean z) {
        this.h0.setValue(Boolean.valueOf(z));
    }

    @Override // defpackage.ge7
    public final void b() {
    }

    @Override // defpackage.ge7
    public final void f() {
    }
}
