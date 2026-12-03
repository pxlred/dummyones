package defpackage;

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gp0 implements ep0 {
    public final nm9 X;
    public final cp0 Y;
    public final rn0 Z;
    public final rm9 h0;
    public final sq0 i0;
    public final String j0;
    public kn0 k0;
    public final int l0;
    public final ky m0;

    public gp0(ln0 ln0Var, nm9 nm9Var, cp0 cp0Var, rn0 rn0Var, rm9 rm9Var, sq0 sq0Var) {
        ln0Var.getClass();
        nm9Var.getClass();
        cp0Var.getClass();
        rn0Var.getClass();
        rm9Var.getClass();
        sq0Var.getClass();
        this.X = nm9Var;
        this.Y = cp0Var;
        this.Z = rn0Var;
        this.h0 = rm9Var;
        this.i0 = sq0Var;
        String str = ln0Var.Y;
        this.j0 = str;
        nn0 nn0Var = on0.a;
        nn0Var.getClass();
        this.k0 = nn0Var;
        my myVar = hp0.a;
        myVar.getClass();
        this.l0 = my.b.incrementAndGet(myVar);
        this.m0 = rw.t(false);
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "Created " + this + " for " + vo0.b(str));
        }
    }

    @Override // defpackage.ep0
    public final tk4 a() {
        return sg0.T(new vl1(rr5.Y(this.h0.a, null, null, new fp0(this, null, (byte) 1), 3), (byte) 0));
    }

    @Override // defpackage.il9
    public final void c(jl9 jl9Var) {
        nm9 nm9Var = this.X;
        nm9Var.getClass();
        synchronized (nm9Var.l) {
            if (nm9Var.m.contains(jl9Var)) {
                nm9Var.j(nm9Var.m);
            }
        }
    }

    @Override // defpackage.il9
    public final void e(jl9 jl9Var) {
        nm9 nm9Var = this.X;
        nm9Var.getClass();
        synchronized (nm9Var.l) {
            if (nm9Var.n.add(jl9Var)) {
                nm9Var.k();
            }
        }
    }

    @Override // defpackage.ep0
    public final rn0 f() {
        return this.Z;
    }

    @Override // defpackage.ep0
    public final kn0 g() {
        return this.k0;
    }

    @Override // defpackage.il9
    public final void h(jl9 jl9Var) {
        nm9 nm9Var = this.X;
        nm9Var.getClass();
        synchronized (nm9Var.l) {
            if (nm9Var.m.contains(jl9Var)) {
                nm9Var.k();
            }
        }
    }

    @Override // defpackage.ep0
    public final void i(kn0 kn0Var) {
        kn0 kn0Var2;
        if (kn0Var == null) {
            kn0Var2 = on0.a;
            kn0Var2.getClass();
        } else {
            kn0Var2 = kn0Var;
        }
        this.k0 = kn0Var2;
        if (kn0Var != null) {
            kn0Var.q();
        }
        synchronized (this.X.l) {
        }
    }

    @Override // defpackage.il9
    public final void j(jl9 jl9Var) {
        nm9 nm9Var = this.X;
        nm9Var.getClass();
        synchronized (nm9Var.l) {
            if (nm9Var.n.remove(jl9Var)) {
                nm9Var.k();
            }
        }
    }

    @Override // defpackage.ep0
    public final void k(boolean z) {
        nm9 nm9Var = this.X;
        synchronized (nm9Var.l) {
            nm9Var.o = z;
            rl9 rl9VarG = nm9Var.g();
            if (rl9VarG != null) {
                rr5.Y(rl9VarG.b.e, null, null, new ql9(null, rl9VarG, z), 3);
            }
        }
    }

    @Override // defpackage.ep0
    public final boolean l() {
        return this.m0.b();
    }

    @Override // defpackage.ep0
    public final void m(ArrayList arrayList) {
        this.X.f(i81.s1(arrayList));
    }

    @Override // defpackage.ep0
    public final void n(ArrayList arrayList) {
        this.X.c(i81.s1(arrayList));
    }

    @Override // defpackage.ep0
    public final void o() {
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", this + " received removed signal. Cleaning up.");
        }
        if (this.m0.a()) {
            rr5.Y(this.h0.a, null, null, new fp0(this, null, (byte) 0), 3);
        }
    }

    @Override // defpackage.ep0
    public final void q(boolean z) {
        nm9 nm9Var = this.X;
        synchronized (nm9Var.l) {
            nm9Var.q = z;
        }
    }

    @Override // defpackage.ep0
    public final cp0 r() {
        return this.Y;
    }

    public final String toString() {
        return "CameraInternalAdapter<" + vo0.b(this.j0) + "(" + this.l0 + ")>";
    }
}
