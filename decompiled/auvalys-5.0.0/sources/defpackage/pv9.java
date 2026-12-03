package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pv9 implements ep0 {
    public final ia X;
    public final sv9 Y;
    public final qv9 Z;

    public pv9(ep0 ep0Var, qv9 qv9Var, tc7 tc7Var) {
        this.Z = qv9Var;
        this.X = new ia(ep0Var.f(), false);
        this.Y = new sv9(ep0Var.r());
    }

    @Override // defpackage.ep0
    public final tk4 a() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.il9
    public final void c(jl9 jl9Var) {
        kl8.h();
        this.Z.c(jl9Var);
    }

    @Override // defpackage.il9
    public final void e(jl9 jl9Var) {
        kl8.h();
        this.Z.e(jl9Var);
    }

    @Override // defpackage.ep0
    public final rn0 f() {
        return this.X;
    }

    @Override // defpackage.il9
    public final void h(jl9 jl9Var) {
        kl8.h();
        this.Z.h(jl9Var);
    }

    @Override // defpackage.il9
    public final void j(jl9 jl9Var) {
        kl8.h();
        this.Z.j(jl9Var);
    }

    @Override // defpackage.ep0
    public final void m(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.ep0
    public final void n(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.ep0
    public final boolean p() {
        return false;
    }

    @Override // defpackage.ep0
    public final cp0 r() {
        return this.Y;
    }
}
