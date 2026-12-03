package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j31 extends vx2 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public j31(la9 la9Var, long j, long j2, boolean z) throws k31 {
        super(la9Var);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new k31(j, j2, 2);
        }
        boolean z2 = false;
        if (la9Var.h() != 1) {
            throw new k31(0);
        }
        ka9 ka9VarM = la9Var.m(0, new ka9(), 0L);
        long jMax = Math.max(0L, j);
        if (!z && !ka9VarM.i && jMax != 0 && !ka9VarM.f) {
            throw new k31(1);
        }
        long jMax2 = j2 == Long.MIN_VALUE ? ka9VarM.k : Math.max(0L, j2);
        long j3 = ka9VarM.k;
        if (j3 != -9223372036854775807L) {
            jMax2 = jMax2 > j3 ? j3 : jMax2;
            if (jMax > jMax2) {
                jMax = jMax2;
            }
        }
        this.f = jMax;
        this.g = jMax2;
        this.h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
        if (ka9VarM.g && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
            z2 = true;
        }
        this.i = z2;
    }

    @Override // defpackage.vx2, defpackage.la9
    public final ia9 f(int i, ia9 ia9Var, boolean z) {
        this.e.f(0, ia9Var, z);
        long j = ia9Var.e - this.f;
        long j2 = this.h;
        ia9Var.i(ia9Var.a, ia9Var.b, 0, j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L, j, ga.f, false);
        return ia9Var;
    }

    @Override // defpackage.vx2, defpackage.la9
    public final ka9 m(int i, ka9 ka9Var, long j) {
        this.e.m(0, ka9Var, 0L);
        long j2 = ka9Var.n;
        long j3 = this.f;
        ka9Var.n = j2 + j3;
        ka9Var.k = this.h;
        ka9Var.g = this.i;
        long j4 = ka9Var.j;
        if (j4 != -9223372036854775807L) {
            long jMax = Math.max(j4, j3);
            ka9Var.j = jMax;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                jMax = Math.min(jMax, j5);
            }
            ka9Var.j = jMax - j3;
        }
        long jZ = ao9.Z(j3);
        long j6 = ka9Var.c;
        if (j6 != -9223372036854775807L) {
            ka9Var.c = j6 + jZ;
        }
        long j7 = ka9Var.d;
        if (j7 != -9223372036854775807L) {
            ka9Var.d = j7 + jZ;
        }
        return ka9Var;
    }
}
