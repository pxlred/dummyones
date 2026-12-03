package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lf8 extends t1a {
    public final z44 l;
    public final long m;

    public lf8(ga0 ga0Var, s57 s57Var, wb5 wb5Var) {
        super(ga0Var);
        this.m = wb5Var.b;
        this.l = new z44(s57Var);
    }

    public static long C(long j, z44 z44Var, long j2) {
        if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
            return j;
        }
        long j3 = j - j2;
        return j3 < 0 ? j : z44Var.v(j3) + j2;
    }

    public static long D(long j, z44 z44Var, long j2) {
        if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
            return j;
        }
        long j3 = j - j2;
        return j3 < 0 ? j : z44Var.y(j3) + j2;
    }

    @Override // defpackage.ga0
    public final gd5 b(tf5 tf5Var, be beVar, long j) {
        return new kf8(this.k.b(tf5Var, beVar, j), this.l, this.m);
    }

    @Override // defpackage.ga0
    public final void k(la9 la9Var) {
        n(new y65(this, la9Var, la9Var));
    }

    @Override // defpackage.t1a, defpackage.ga0
    public final void o(gd5 gd5Var) {
        super.o(((kf8) gd5Var).X);
    }
}
