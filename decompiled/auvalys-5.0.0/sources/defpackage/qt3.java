package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qt3 extends nt3 {
    public mt3 t0;
    public boolean u0;

    @Override // defpackage.nt3, defpackage.h74
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        return this.t0 == mt3.X ? x75Var.E(i) : x75Var.P(i);
    }

    @Override // defpackage.nt3
    public final long r1(x75 x75Var, long j) {
        int iE = this.t0 == mt3.X ? x75Var.E(qi1.g(j)) : x75Var.P(qi1.g(j));
        if (iE < 0) {
            iE = 0;
        }
        if (iE < 0) {
            iq3.a("width must be >= 0");
        }
        return ri1.h(iE, iE, 0, Integer.MAX_VALUE);
    }

    @Override // defpackage.nt3
    public final boolean s1() {
        return this.u0;
    }

    @Override // defpackage.nt3, defpackage.h74
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        return this.t0 == mt3.X ? x75Var.E(i) : x75Var.P(i);
    }
}
