package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x67 extends z88 {
    public final h13 e;
    public int f;

    public x67(long j, d98 d98Var, h13 h13Var) {
        super(j, d98Var);
        this.e = h13Var;
        this.f = 1;
    }

    @Override // defpackage.z88
    public final void c() {
        if (this.c) {
            return;
        }
        l();
        this.c = true;
        synchronized (g98.c) {
            o();
        }
    }

    @Override // defpackage.z88
    public final h13 e() {
        return this.e;
    }

    @Override // defpackage.z88
    public final boolean f() {
        return true;
    }

    @Override // defpackage.z88
    public final h13 i() {
        return null;
    }

    @Override // defpackage.z88
    public final void k() {
        this.f++;
    }

    @Override // defpackage.z88
    public final void l() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            a();
        }
    }

    @Override // defpackage.z88
    public final void n(yj8 yj8Var) {
        fs7 fs7Var = g98.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.z88
    public final z88 u(h13 h13Var) {
        g98.v(this);
        return new fu5(this.b, this.a, g98.i(h13Var, this.e, true), this);
    }

    @Override // defpackage.z88
    public final void m() {
    }
}
