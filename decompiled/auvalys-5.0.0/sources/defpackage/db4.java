package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class db4 implements bb4 {
    public final j12 a;
    public final /* synthetic */ wb4 b;
    public final /* synthetic */ boolean c;

    public db4(wb4 wb4Var, boolean z) {
        this.b = wb4Var;
        this.c = z;
        this.a = o98.b(new yv(wb4Var, (byte) 7));
    }

    @Override // defpackage.bb4
    public final int a() {
        wb4 wb4Var = this.b;
        return (int) (wb4Var.j().q == q26.X ? wb4Var.j().i() & 4294967295L : wb4Var.j().i() >> 32);
    }

    @Override // defpackage.bb4
    public final float b() {
        wb4 wb4Var = this.b;
        return (wb4Var.h() * 500) + wb4Var.i();
    }

    @Override // defpackage.bb4
    public final Object c(int i, ea0 ea0Var) {
        Object objL = wb4.l(this.b, i, ea0Var);
        return objL == jm1.X ? objL : dj9.a;
    }

    @Override // defpackage.bb4
    public final int d() {
        wb4 wb4Var = this.b;
        return (-wb4Var.j().m) + wb4Var.j().r;
    }

    @Override // defpackage.bb4
    public final float e() {
        wb4 wb4Var = this.b;
        int iH = wb4Var.h();
        int i = wb4Var.i();
        return wb4Var.d() ? (iH * 500) + i + 100.0f : (iH * 500) + i;
    }

    @Override // defpackage.bb4
    public final k71 f() {
        boolean z = this.c;
        j12 j12Var = this.a;
        return z ? new k71(((Number) j12Var.getValue()).intValue(), 1) : new k71(1, ((Number) j12Var.getValue()).intValue());
    }
}
