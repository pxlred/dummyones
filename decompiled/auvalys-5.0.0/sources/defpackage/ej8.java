package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ej8 implements uo9 {
    public final uo9 X;
    public final long Y;

    public ej8(uo9 uo9Var, long j) {
        this.X = uo9Var;
        this.Y = j;
    }

    @Override // defpackage.uo9
    public final wo A(long j, wo woVar, wo woVar2, wo woVar3) {
        long j2 = this.Y;
        return j < j2 ? woVar : this.X.A(j - j2, woVar, woVar2, woVar3);
    }

    @Override // defpackage.uo9
    public final boolean b() {
        return this.X.b();
    }

    @Override // defpackage.uo9
    public final long c(wo woVar, wo woVar2, wo woVar3) {
        return this.X.c(woVar, woVar2, woVar3) + this.Y;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ej8)) {
            return false;
        }
        ej8 ej8Var = (ej8) obj;
        return ej8Var.Y == this.Y && tt3.o0(ej8Var.X, this.X);
    }

    public final int hashCode() {
        return Long.hashCode(this.Y) + (this.X.hashCode() * 31);
    }

    @Override // defpackage.uo9
    public final wo k(long j, wo woVar, wo woVar2, wo woVar3) {
        long j2 = this.Y;
        return j < j2 ? woVar3 : this.X.k(j - j2, woVar, woVar2, woVar3);
    }
}
