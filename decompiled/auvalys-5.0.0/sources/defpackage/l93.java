package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l93 implements dn2 {
    public final dn2 a;
    public final boolean b;

    public l93(int i) {
        boolean z = (i & 1) != 0;
        this.b = z;
        if (z) {
            this.a = new o58(-1, -1, "image/heif");
        } else {
            this.a = new k93();
        }
    }

    @Override // defpackage.dn2
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        return this.b ? y12.v0((aw1) en2Var, false) : this.a.b(en2Var);
    }

    @Override // defpackage.dn2
    public final int c(en2 en2Var, nk nkVar) {
        return this.a.c(en2Var, nkVar);
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        this.a.d(j, j2);
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.a.f(fn2Var);
    }
}
