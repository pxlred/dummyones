package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jt3 extends nt3 {
    public mt3 t0;
    public boolean u0;

    @Override // defpackage.nt3, defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        return this.t0 == mt3.X ? x75Var.s0(i) : x75Var.j(i);
    }

    @Override // defpackage.nt3
    public final long r1(x75 x75Var, long j) {
        int iS0 = this.t0 == mt3.X ? x75Var.s0(qi1.h(j)) : x75Var.j(qi1.h(j));
        if (iS0 < 0) {
            iS0 = 0;
        }
        if (iS0 < 0) {
            iq3.a("height must be >= 0");
        }
        return ri1.h(0, Integer.MAX_VALUE, iS0, iS0);
    }

    @Override // defpackage.nt3
    public final boolean s1() {
        return this.u0;
    }

    @Override // defpackage.nt3, defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        return this.t0 == mt3.X ? x75Var.s0(i) : x75Var.j(i);
    }
}
