package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class du7 extends c02 implements h74, m92, d53, gg1, sx5, v64, kj9 {
    public yu7 u0;
    public final q39 v0;
    public boolean w0;

    public du7(cp cpVar, b89 b89Var, zv2 zv2Var, h13 h13Var, int i, boolean z, int i2, int i3, List list, h13 h13Var2, yu7 yu7Var, c30 c30Var) {
        this.u0 = yu7Var;
        q39 q39Var = new q39(cpVar, b89Var, zv2Var, h13Var, i, z, i2, i3, list, h13Var2, yu7Var, c30Var, null);
        r1(q39Var);
        this.v0 = q39Var;
        if (this.u0 == null) {
            throw um2.c("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        }
    }

    @Override // defpackage.d53
    public final void A0(yv5 yv5Var) {
        yu7 yu7Var = this.u0;
        if (yu7Var != null) {
            yu7Var.d = eq.q(yu7Var.d, yv5Var, null, null, 6);
            hw7 hw7Var = yu7Var.b;
            long j = yu7Var.a;
            hw7Var.a = false;
            uu7 uu7Var = hw7Var.e;
            if (uu7Var != null) {
                uu7Var.b(Long.valueOf(j));
            }
        }
    }

    @Override // defpackage.v64
    public final void D(x64 x64Var) {
        if (this.w0) {
            return;
        }
        this.w0 = true;
        yu7 yu7Var = this.u0;
        if (yu7Var != null) {
            yu7Var.a();
        }
    }

    @Override // defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        return this.v0.G0(iz4Var, x75Var, i);
    }

    @Override // defpackage.sx5
    public final void J0() {
        yu7 yu7Var = this.u0;
        if (yu7Var != null) {
            yu7Var.d = eq.q(yu7Var.d, null, null, u1(), 3);
        }
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) throws Throwable {
        this.v0.K0(r74Var);
    }

    @Override // defpackage.h74
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        return this.v0.O0(iz4Var, x75Var, i);
    }

    @Override // defpackage.kj9
    public final void e1() {
        if (this.w0) {
            this.w0 = false;
            yu7 yu7Var = this.u0;
            if (yu7Var != null) {
                yu7Var.b();
            }
        }
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        return this.v0.j(e85Var, x75Var, j);
    }

    @Override // defpackage.kl5
    public final void j1() {
        yu7 yu7Var = this.u0;
        if (yu7Var != null) {
            yu7Var.d = eq.q(yu7Var.d, null, null, u1(), 3);
        }
    }

    @Override // defpackage.kl5
    public final void k1() {
        yu7 yu7Var = this.u0;
        if (yu7Var != null) {
            yu7Var.d = eq.q(yu7Var.d, null, null, null, 3);
        }
    }

    @Override // defpackage.h74
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        return this.v0.u(iz4Var, x75Var, i);
    }

    public final ta4 u1() {
        ad7 ad7Var = new ad7();
        f72.P(this, new sf6(ad7Var, this, (byte) 26));
        return (ta4) ad7Var.X;
    }

    @Override // defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        return this.v0.x0(iz4Var, x75Var, i);
    }
}
