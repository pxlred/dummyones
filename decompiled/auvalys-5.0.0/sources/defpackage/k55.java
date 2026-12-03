package defpackage;

import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k55 extends pl5 {
    public final h13 b;
    public final h13 c;
    public final he6 d;

    public k55(h13 h13Var, h13 h13Var2, he6 he6Var) {
        this.b = h13Var;
        this.c = h13Var2;
        this.d = he6Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new m55(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        m55 m55Var = (m55) kl5Var;
        float f = m55Var.u0;
        long j = m55Var.w0;
        float f2 = m55Var.x0;
        boolean z = m55Var.v0;
        float f3 = m55Var.y0;
        boolean z2 = m55Var.z0;
        he6 he6Var = m55Var.A0;
        View view = m55Var.B0;
        r02 r02Var = m55Var.C0;
        m55Var.s0 = this.b;
        m55Var.u0 = Float.NaN;
        m55Var.v0 = true;
        m55Var.w0 = 9205357640488583168L;
        m55Var.x0 = Float.NaN;
        m55Var.y0 = Float.NaN;
        m55Var.z0 = true;
        m55Var.t0 = this.c;
        he6 he6Var2 = this.d;
        m55Var.A0 = he6Var2;
        View viewZ = l6a.z(m55Var);
        r02 r02Var2 = eh9.A0(m55Var).C0;
        if (m55Var.D0 != null) {
            vw7 vw7Var = n55.a;
            if (((!Float.isNaN(Float.NaN) || !Float.isNaN(f)) && Float.NaN != f && !he6Var2.a()) || 9205357640488583168L != j || !d72.b(Float.NaN, f2) || !d72.b(Float.NaN, f3) || true != z || true != z2 || !he6Var2.equals(he6Var) || !viewZ.equals(view) || !tt3.o0(r02Var2, r02Var)) {
                m55Var.s1();
            }
        }
        m55Var.t1();
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + u06.d(yf9.b(Float.NaN, yf9.b(Float.NaN, wl1.c(9205357640488583168L, u06.d(yf9.b(Float.NaN, this.b.hashCode() * 961, 31), 31, true), 31), 31), 31), 31, true)) * 31);
    }
}
