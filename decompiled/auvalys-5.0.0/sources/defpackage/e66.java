package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e66 implements w94 {
    public final v66 a;

    public e66(v66 v66Var) {
        this.a = v66Var;
    }

    @Override // defpackage.w94
    public final int a() {
        return this.a.n();
    }

    @Override // defpackage.w94
    public final int b() {
        return Math.min(r1.n() - 1, ((f85) i81.R0(this.a.m().a)).a);
    }

    @Override // defpackage.w94
    public final int c() {
        int i;
        v66 v66Var = this.a;
        if (v66Var.m().a.size() == 0) {
            return 0;
        }
        int iS = e32.s(v66Var.m());
        int i2 = v66Var.m().b + v66Var.m().c;
        if (i2 != 0 && (i = iS / i2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.w94
    public final boolean d() {
        return !this.a.m().a.isEmpty();
    }

    @Override // defpackage.w94
    public final int e() {
        return Math.max(0, this.a.e);
    }
}
