package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cb4 implements bb4 {
    public final /* synthetic */ v66 a;
    public final /* synthetic */ boolean b;

    public cb4(v66 v66Var, boolean z) {
        this.a = v66Var;
        this.b = z;
    }

    @Override // defpackage.bb4
    public final int a() {
        v66 v66Var = this.a;
        return (int) (v66Var.m().e == q26.X ? v66Var.m().i() & 4294967295L : v66Var.m().i() >> 32);
    }

    @Override // defpackage.bb4
    public final float b() {
        return t32.s(this.a);
    }

    @Override // defpackage.bb4
    public final Object c(int i, ea0 ea0Var) {
        Object objT = v66.t(this.a, i, ea0Var);
        return objT == jm1.X ? objT : dj9.a;
    }

    @Override // defpackage.bb4
    public final int d() {
        v66 v66Var = this.a;
        return (-v66Var.m().f) + v66Var.m().d;
    }

    @Override // defpackage.bb4
    public final float e() {
        v66 v66Var = this.a;
        return w66.a(v66Var.m(), v66Var.n());
    }

    @Override // defpackage.bb4
    public final k71 f() {
        boolean z = this.b;
        v66 v66Var = this.a;
        return z ? new k71(v66Var.n(), 1) : new k71(1, v66Var.n());
    }
}
