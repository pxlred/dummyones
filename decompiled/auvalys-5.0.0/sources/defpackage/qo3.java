package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class qo3 extends ca0<so3> {
    public final f13 b;
    public final f13 c;
    public final f13 d;
    public final f13 e;
    public final long f;
    public final long g;
    public final bq8 h;
    public final bq8 i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;

    public qo3(float f, float f2, float f3, float f4, long j, long j2, f13 f13Var, f13 f13Var2, f13 f13Var3, f13 f13Var4, bq8 bq8Var, bq8 bq8Var2) {
        this.b = f13Var;
        this.c = f13Var2;
        this.d = f13Var3;
        this.e = f13Var4;
        this.f = j;
        this.g = j2;
        this.h = bq8Var;
        this.i = bq8Var2;
        this.j = f;
        this.k = f2;
        this.l = f3;
        this.m = f4;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new so3(this.m, this.j, this.k, this.l, this.f, this.g, this.b, this.c, this.d, this.e, this.h, this.i);
    }

    @Override // defpackage.ca0
    public final boolean equals(Object obj) {
        if (super.equals(obj) && (obj instanceof qo3)) {
            return this.m == ((qo3) obj).m;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        so3 so3Var = (so3) kl5Var;
        p(so3Var);
        so3Var.G0 = this.b;
        so3Var.H0 = this.c;
        so3Var.I0 = this.d;
        so3Var.J0 = this.e;
        float f = this.m;
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (so3Var.K0 == f) {
            return;
        }
        so3Var.K0 = f;
        so3Var.v1();
    }

    @Override // defpackage.ca0
    public final long h() {
        return this.f;
    }

    @Override // defpackage.ca0
    public final int hashCode() {
        return Float.hashCode(this.m) + (super.hashCode() * 31);
    }

    @Override // defpackage.ca0
    public final float i() {
        return this.j;
    }

    @Override // defpackage.ca0
    public final bq8 k() {
        return this.h;
    }

    @Override // defpackage.ca0
    public final long l() {
        return this.g;
    }

    @Override // defpackage.ca0
    public final bq8 m() {
        return this.i;
    }

    @Override // defpackage.ca0
    public final float n() {
        return this.l;
    }

    @Override // defpackage.ca0
    public final float o() {
        return this.k;
    }
}
