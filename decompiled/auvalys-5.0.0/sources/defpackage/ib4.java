package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ib4 implements w94 {
    public final wb4 a;

    public ib4(wb4 wb4Var) {
        this.a = wb4Var;
    }

    @Override // defpackage.w94
    public final int a() {
        return this.a.j().o;
    }

    @Override // defpackage.w94
    public final int b() {
        return Math.min(a() - 1, ((rb4) i81.R0(this.a.j().l)).a);
    }

    @Override // defpackage.w94
    public final int c() {
        int i;
        wb4 wb4Var = this.a;
        if (wb4Var.j().l.isEmpty()) {
            return 0;
        }
        qb4 qb4VarJ = wb4Var.j();
        int i2 = (int) (qb4VarJ.q == q26.X ? qb4VarJ.i() & 4294967295L : qb4VarJ.i() >> 32);
        int iX0 = y12.x0(wb4Var.j());
        if (iX0 != 0 && (i = i2 / iX0) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.w94
    public final boolean d() {
        return !this.a.j().l.isEmpty();
    }

    @Override // defpackage.w94
    public final int e() {
        return Math.max(0, this.a.h());
    }
}
