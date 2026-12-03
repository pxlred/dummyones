package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class m12 extends ca0<o12> {
    public final f13 b;
    public final h13 c;
    public final long d;
    public final long e;
    public final bq8 f;
    public final bq8 g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;

    public m12(float f, float f2, float f3, float f4, long j, long j2, f13 f13Var, h13 h13Var, bq8 bq8Var, bq8 bq8Var2) {
        this.b = f13Var;
        this.c = h13Var;
        this.d = j;
        this.e = j2;
        this.f = bq8Var;
        this.g = bq8Var2;
        this.h = f;
        this.i = f2;
        this.j = f3;
        this.k = f4;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new o12(this.i, this.h, this.j, this.k, this.d, this.e, this.b, this.c, this.f, this.g);
    }

    @Override // defpackage.ca0
    public final boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof m12)) {
            return false;
        }
        m12 m12Var = (m12) obj;
        return d72.b(this.i, m12Var.i) && this.b == m12Var.b && this.c == m12Var.c;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        o12 o12Var = (o12) kl5Var;
        p(o12Var);
        float f = o12Var.I0;
        li0 li0Var = o12Var.K0;
        float f2 = this.i;
        if (!d72.b(f, f2)) {
            o12Var.I0 = f2;
            y12.i0(li0Var);
        }
        f13 f13Var = o12Var.G0;
        h13 h13Var = this.c;
        f13 f13Var2 = this.b;
        if (f13Var == f13Var2 && o12Var.H0 == h13Var) {
            return;
        }
        o12Var.G0 = f13Var2;
        o12Var.H0 = h13Var;
        li0Var.r1();
    }

    @Override // defpackage.ca0
    public final long h() {
        return this.d;
    }

    @Override // defpackage.ca0
    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + yf9.b(this.i, super.hashCode() * 31, 31)) * 31);
    }

    @Override // defpackage.ca0
    public final float i() {
        return this.h;
    }

    @Override // defpackage.ca0
    public final bq8 k() {
        return this.f;
    }

    @Override // defpackage.ca0
    public final long l() {
        return this.e;
    }

    @Override // defpackage.ca0
    public final bq8 m() {
        return this.g;
    }

    @Override // defpackage.ca0
    public final float n() {
        return this.k;
    }

    @Override // defpackage.ca0
    public final float o() {
        return this.j;
    }
}
