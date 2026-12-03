package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cc4 implements bb4 {
    public final /* synthetic */ k94 a;

    public cc4(k94 k94Var) {
        this.a = k94Var;
    }

    @Override // defpackage.bb4
    public final int a() {
        k94 k94Var = this.a;
        return (int) (k94Var.i().t == q26.X ? k94Var.i().i() & 4294967295L : k94Var.i().i() >> 32);
    }

    @Override // defpackage.bb4
    public final float b() {
        k94 k94Var = this.a;
        return (k94Var.g() * 500) + k94Var.h();
    }

    @Override // defpackage.bb4
    public final Object c(int i, ea0 ea0Var) {
        ya4 ya4Var = k94.u;
        k94 k94Var = this.a;
        k94Var.getClass();
        Object objC = k94Var.c(fr5.X, new md3((byte) 1, i, null, k94Var), ea0Var);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objC != jm1Var) {
            objC = dj9Var;
        }
        return objC == jm1Var ? objC : dj9Var;
    }

    @Override // defpackage.bb4
    public final int d() {
        k94 k94Var = this.a;
        return (-k94Var.i().q) + k94Var.i().u;
    }

    @Override // defpackage.bb4
    public final float e() {
        k94 k94Var = this.a;
        int iG = k94Var.g();
        int iH = k94Var.h();
        return k94Var.d() ? (iG * 500) + iH + 100.0f : (iG * 500) + iH;
    }

    @Override // defpackage.bb4
    public final k71 f() {
        return new k71(-1, -1);
    }
}
