package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bp9 implements xo9 {
    public final int X;
    public final wo9 Y;
    public final ve7 Z;
    public final long h0;
    public final long i0;

    public bp9(int i, wo9 wo9Var, ve7 ve7Var, long j) {
        this.X = i;
        this.Y = wo9Var;
        this.Z = ve7Var;
        if (i < 1) {
            qi0.n("Iterations count can't be less than 1");
            throw null;
        }
        this.h0 = (wo9Var.z() + wo9Var.x()) * 1000000;
        this.i0 = j * 1000000;
    }

    @Override // defpackage.uo9
    public final wo A(long j, wo woVar, wo woVar2, wo woVar3) {
        return this.Y.A(a(j), woVar, woVar2, d(j, woVar, woVar3, woVar2));
    }

    public final long a(long j) {
        long j2 = this.i0;
        if (j + j2 <= 0) {
            return 0L;
        }
        long j3 = j + j2;
        long j4 = this.h0;
        long jMin = Math.min(j3 / j4, this.X - 1);
        return (this.Z == ve7.X || jMin % 2 == 0) ? j3 - (jMin * j4) : ((jMin + 1) * j4) - j3;
    }

    @Override // defpackage.uo9
    public final long c(wo woVar, wo woVar2, wo woVar3) {
        return (this.X * this.h0) - this.i0;
    }

    public final wo d(long j, wo woVar, wo woVar2, wo woVar3) {
        long j2 = this.i0;
        long j3 = j + j2;
        long j4 = this.h0;
        return j3 > j4 ? k(j4 - j2, woVar, woVar2, woVar3) : woVar2;
    }

    @Override // defpackage.uo9
    public final wo k(long j, wo woVar, wo woVar2, wo woVar3) {
        return this.Y.k(a(j), woVar, woVar2, d(j, woVar, woVar3, woVar2));
    }
}
