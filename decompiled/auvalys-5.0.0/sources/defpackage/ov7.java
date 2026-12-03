package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ov7 implements o49 {
    public long a = 9205357640488583168L;
    public long b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ pv7 d;

    public ov7(boolean z, pv7 pv7Var) {
        this.c = z;
        this.d = pv7Var;
    }

    @Override // defpackage.o49
    public final void a(long j, ou7 ou7Var) {
        pv7 pv7Var = this.d;
        if (pv7Var.g() == null) {
            return;
        }
        nu7 nu7VarH = pv7Var.h();
        nu7VarH.getClass();
        boolean z = this.c;
        Object objE = pv7Var.X.c.e((z ? nu7VarH.a : nu7VarH.b).c);
        if (objE == null) {
            jq3.d("SelectionRegistrar should contain the current selection's selectableIds");
            ju1.j();
            return;
        }
        zo5 zo5Var = (zo5) objE;
        x64 x64VarC = zo5Var.c();
        if (x64VarC == null) {
            jq3.d("Current selectable should have layout coordinates.");
            ju1.j();
            return;
        }
        long jA = zo5Var.a(nu7VarH, z);
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            return;
        }
        this.a = pv7Var.m().g0(x64VarC, iv7.a(jA));
        this.b = 0L;
    }

    @Override // defpackage.o49
    public final void b() {
        pv7 pv7Var = this.d;
        pv7Var.p(true);
        pv7Var.t0.setValue(null);
        pv7Var.u0.setValue(null);
    }

    @Override // defpackage.o49
    public final void c() {
        pv7 pv7Var = this.d;
        pv7Var.p(true);
        pv7Var.t0.setValue(null);
        pv7Var.u0.setValue(null);
    }

    @Override // defpackage.o49
    public final void d() {
        nu7 nu7VarH;
        x64 x64VarC;
        boolean z = this.c;
        pv7 pv7Var = this.d;
        if ((z ? (dy5) pv7Var.r0.getValue() : (dy5) pv7Var.s0.getValue()) == null || (nu7VarH = pv7Var.h()) == null) {
            return;
        }
        zo5 zo5VarD = pv7Var.d(z ? nu7VarH.a : nu7VarH.b);
        if (zo5VarD == null || (x64VarC = zo5VarD.c()) == null) {
            return;
        }
        long jA = zo5VarD.a(nu7VarH, z);
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            return;
        }
        pv7Var.u0.setValue(new dy5(pv7Var.m().g0(x64VarC, iv7.a(jA))));
        pv7Var.t0.setValue(z ? m83.Y : m83.Z);
        pv7Var.p(false);
    }

    @Override // defpackage.o49
    public final void e(long j) {
        pv7 pv7Var = this.d;
        if (pv7Var.g() == null) {
            return;
        }
        long jF = dy5.f(this.b, j);
        this.b = jF;
        long jF2 = dy5.f(this.a, jF);
        if (pv7Var.s(jF2, this.a, this.c, s57.x0)) {
            this.a = jF2;
            this.b = 0L;
        }
    }

    @Override // defpackage.o49
    public final void onCancel() {
        pv7 pv7Var = this.d;
        pv7Var.p(true);
        pv7Var.t0.setValue(null);
        pv7Var.u0.setValue(null);
    }
}
