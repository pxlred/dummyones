package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yh5 implements rl2 {
    public final rl2 a;
    public final sc9 b;

    public yh5(rl2 rl2Var, sc9 sc9Var) {
        this.a = rl2Var;
        this.b = sc9Var;
    }

    @Override // defpackage.rl2
    public final sc9 a() {
        return this.b;
    }

    @Override // defpackage.rl2
    public final void b(boolean z) {
        this.a.b(z);
    }

    @Override // defpackage.rl2
    public final jx2 c(int i) {
        return this.b.d[this.a.e(i)];
    }

    @Override // defpackage.rl2
    public final void d() {
        this.a.d();
    }

    @Override // defpackage.rl2
    public final int e(int i) {
        return this.a.e(i);
    }

    public final boolean equals(Object obj) {
        if (m(obj) && (obj instanceof yh5)) {
            return this.b.equals(((yh5) obj).b);
        }
        return false;
    }

    @Override // defpackage.rl2
    public final void f() {
        this.a.f();
    }

    @Override // defpackage.rl2
    public final int g() {
        return this.a.g();
    }

    @Override // defpackage.rl2
    public final jx2 h() {
        return this.b.d[this.a.g()];
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.rl2
    public final void i(float f) {
        this.a.i(f);
    }

    @Override // defpackage.rl2
    public final void j() {
        this.a.j();
    }

    @Override // defpackage.rl2
    public final void k() {
        this.a.k();
    }

    @Override // defpackage.rl2
    public final int l(int i) {
        return this.a.l(i);
    }

    @Override // defpackage.rl2
    public final int length() {
        return this.a.length();
    }

    public final boolean m(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yh5) {
            return this.a.equals(((yh5) obj).a);
        }
        return false;
    }
}
