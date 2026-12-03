package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fu5 extends z88 {
    public final h13 e;
    public final z88 f;

    public fu5(long j, d98 d98Var, h13 h13Var, z88 z88Var) {
        super(j, d98Var);
        this.e = h13Var;
        this.f = z88Var;
        z88Var.k();
    }

    @Override // defpackage.z88
    public final void c() {
        z88 z88Var = this.f;
        if (this.c) {
            return;
        }
        if (this.b != z88Var.g()) {
            a();
        }
        z88Var.l();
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
    public final z88 u(h13 h13Var) {
        return new fu5(this.b, this.a, g98.i(h13Var, this.e, true), this.f);
    }
}
