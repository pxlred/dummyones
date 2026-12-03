package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j84 implements w94 {
    public final k94 a;

    public j84(k94 k94Var) {
        this.a = k94Var;
    }

    @Override // defpackage.w94
    public final int a() {
        return this.a.i().s;
    }

    @Override // defpackage.w94
    public final int b() {
        return ((y84) i81.R0(this.a.i().p)).a;
    }

    @Override // defpackage.w94
    public final int c() {
        int i;
        k94 k94Var = this.a;
        if (k94Var.i().p.isEmpty()) {
            return 0;
        }
        x84 x84VarI = k94Var.i();
        int i2 = (int) (x84VarI.t == q26.X ? x84VarI.i() & 4294967295L : x84VarI.i() >> 32);
        int iU = x32.U(k94Var.i());
        if (iU != 0 && (i = i2 / iU) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.w94
    public final boolean d() {
        return !this.a.i().p.isEmpty();
    }

    @Override // defpackage.w94
    public final int e() {
        return this.a.g();
    }
}
