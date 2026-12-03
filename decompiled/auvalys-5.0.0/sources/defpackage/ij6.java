package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ij6 extends la9 {
    public static final Object j = new Object();
    public final fc5 e;
    public final boolean f;
    public final boolean g;
    public final ac5 h;
    public final long i;

    public ij6(jj6 jj6Var) {
        this.e = jj6Var.a();
        this.f = jj6Var.P0();
        this.g = jj6Var.R0();
        this.h = jj6Var.T0() ? ac5.f : null;
        this.i = ao9.L(jj6Var.y());
    }

    @Override // defpackage.la9
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // defpackage.la9
    public final ia9 f(int i, ia9 ia9Var, boolean z) {
        ia9Var.getClass();
        ga gaVar = ga.f;
        Object obj = j;
        ia9Var.i(obj, obj, 0, this.i, 0L, gaVar, false);
        ia9Var.f = false;
        return ia9Var;
    }

    @Override // defpackage.la9
    public final int h() {
        return 1;
    }

    @Override // defpackage.la9
    public final Object l(int i) {
        return j;
    }

    @Override // defpackage.la9
    public final ka9 m(int i, ka9 ka9Var, long j2) {
        ka9Var.b(j, this.e, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        ka9Var.i = false;
        return ka9Var;
    }

    @Override // defpackage.la9
    public final int o() {
        return 1;
    }
}
