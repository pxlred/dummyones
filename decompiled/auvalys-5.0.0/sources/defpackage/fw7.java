package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fw7 implements o49 {
    public long a = 9205357640488583168L;
    public long b = 9205357640488583168L;
    public long c = 0;
    public ou7 d = s57.u0;
    public final /* synthetic */ dw7 e;
    public final /* synthetic */ dw7 f;
    public final /* synthetic */ hw7 g;

    public fw7(dw7 dw7Var, dw7 dw7Var2, hw7 hw7Var) {
        this.e = dw7Var;
        this.f = dw7Var2;
        this.g = hw7Var;
    }

    @Override // defpackage.o49
    public final void a(long j, ou7 ou7Var) {
        this.d = ou7Var;
        x64 x64Var = (x64) this.f.a();
        if (x64Var != null) {
            if (!x64Var.N()) {
                return;
            }
            this.g.d(x64Var, j, this.d, true);
            this.a = j;
            this.b = x64Var.m0(0L);
        }
        if (iw7.a(this.g, ((Number) this.e.a()).longValue())) {
            this.c = 0L;
        }
    }

    @Override // defpackage.o49
    public final void b() {
        long jLongValue = ((Number) this.e.a()).longValue();
        hw7 hw7Var = this.g;
        if (iw7.a(hw7Var, jLongValue)) {
            hw7Var.c();
        }
        this.a = 9205357640488583168L;
        this.b = 9205357640488583168L;
    }

    @Override // defpackage.o49
    public final void e(long j) {
        x64 x64Var = (x64) this.f.a();
        if (x64Var == null || !x64Var.N()) {
            return;
        }
        long jLongValue = ((Number) this.e.a()).longValue();
        hw7 hw7Var = this.g;
        if (iw7.a(hw7Var, jLongValue)) {
            this.c = dy5.f(this.c, j);
            long jE = dy5.e(dy5.f(this.a, this.c), dy5.e(x64Var.m0(0L), this.b));
            if (hw7Var.b(x64Var, jE, this.a, this.d, true)) {
                this.a = jE;
                this.b = x64Var.m0(0L);
                this.c = 0L;
            }
        }
    }

    @Override // defpackage.o49
    public final void onCancel() {
        long jLongValue = ((Number) this.e.a()).longValue();
        hw7 hw7Var = this.g;
        if (iw7.a(hw7Var, jLongValue)) {
            hw7Var.c();
        }
        this.a = 9205357640488583168L;
        this.b = 9205357640488583168L;
    }

    @Override // defpackage.o49
    public final void c() {
    }

    @Override // defpackage.o49
    public final void d() {
    }
}
