package defpackage;

import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m55 extends kl5 implements d53, m92, ow7, sx5 {
    public he6 A0;
    public View B0;
    public r02 C0;
    public ge6 D0;
    public j12 F0;
    public us3 H0;
    public hg0 I0;
    public h13 s0;
    public h13 t0;
    public float u0 = Float.NaN;
    public boolean v0 = true;
    public long w0 = 9205357640488583168L;
    public float x0 = Float.NaN;
    public float y0 = Float.NaN;
    public boolean z0 = true;
    public final e86 E0 = new e86(null, js5.Z);
    public long G0 = 9205357640488583168L;

    public m55(h13 h13Var, h13 h13Var2, he6 he6Var) {
        this.s0 = h13Var;
        this.t0 = h13Var2;
        this.A0 = he6Var;
    }

    @Override // defpackage.d53
    public final void A0(yv5 yv5Var) {
        this.E0.setValue(yv5Var);
    }

    @Override // defpackage.sx5
    public final void J0() {
        f72.P(this, new l55(this, (byte) 0));
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        r74Var.d();
        hg0 hg0Var = this.I0;
        if (hg0Var != null) {
            hg0Var.b(dj9.a);
        }
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        ww7Var.a(n55.a, new l55(this, (byte) 1));
    }

    @Override // defpackage.kl5
    public final void j1() {
        J0();
        this.I0 = rr5.c(0, null, null, 7);
        rr5.Y(f1(), null, lm1.h0, new lv(this, null, (byte) 5), 1);
    }

    @Override // defpackage.kl5
    public final void k1() {
        ge6 ge6Var = this.D0;
        if (ge6Var != null) {
            ((ie6) ge6Var).b();
        }
        this.D0 = null;
    }

    public final long r1() {
        j12 j12VarB = this.F0;
        if (j12VarB == null) {
            j12VarB = o98.b(new l55(this, (byte) 2));
            this.F0 = j12VarB;
        }
        return ((dy5) j12VarB.getValue()).a;
    }

    public final void s1() {
        ge6 ge6Var = this.D0;
        if (ge6Var != null) {
            ((ie6) ge6Var).b();
        }
        View viewZ = this.B0;
        if (viewZ == null) {
            viewZ = l6a.z(this);
        }
        View view = viewZ;
        this.B0 = view;
        r02 r02Var = this.C0;
        if (r02Var == null) {
            r02Var = eh9.A0(this).C0;
        }
        r02 r02Var2 = r02Var;
        this.C0 = r02Var2;
        this.D0 = this.A0.b(view, this.v0, this.w0, this.x0, this.y0, this.z0, r02Var2, this.u0);
        u1();
    }

    public final void t1() {
        r02 r02Var = this.C0;
        if (r02Var == null) {
            r02Var = eh9.A0(this).C0;
            this.C0 = r02Var;
        }
        long j = ((dy5) this.s0.b(r02Var)).a;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & r1()) == 9205357640488583168L) {
            this.G0 = 9205357640488583168L;
            ge6 ge6Var = this.D0;
            if (ge6Var != null) {
                ((ie6) ge6Var).b();
                return;
            }
            return;
        }
        this.G0 = dy5.f(r1(), j);
        if (this.D0 == null) {
            s1();
        }
        ge6 ge6Var2 = this.D0;
        if (ge6Var2 != null) {
            ge6Var2.a(this.G0, 9205357640488583168L, this.u0);
        }
        u1();
    }

    public final void u1() {
        r02 r02Var;
        ge6 ge6Var = this.D0;
        if (ge6Var == null || (r02Var = this.C0) == null) {
            return;
        }
        ie6 ie6Var = (ie6) ge6Var;
        long jC = ie6Var.c();
        us3 us3Var = this.H0;
        if (us3Var != null && jC == us3Var.a) {
            return;
        }
        h13 h13Var = this.t0;
        if (h13Var != null) {
            h13Var.b(new h72(r02Var.I(y32.e0(ie6Var.c()))));
        }
        this.H0 = new us3(ie6Var.c());
    }
}
