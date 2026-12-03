package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kj8 implements x28 {
    public final long X;
    public final long Y;

    public kj8(long j, long j2) {
        this.X = j;
        this.Y = j2;
        if (j < 0) {
            qi0.m(fo0.p(j, "stopTimeout(", " ms) cannot be negative"));
            throw null;
        }
        if (j2 >= 0) {
            return;
        }
        qi0.m(fo0.p(j2, "replayExpiration(", " ms) cannot be negative"));
        throw null;
    }

    @Override // defpackage.x28
    public final js2 a(zq8 zq8Var) {
        return l80.F(new us2(dt2.a(zq8Var, new jj8(this, null)), new i9(2, null, (byte) 10), (byte) 1));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kj8)) {
            return false;
        }
        kj8 kj8Var = (kj8) obj;
        return this.X == kj8Var.X && this.Y == kj8Var.Y;
    }

    public final int hashCode() {
        return Long.hashCode(this.Y) + (Long.hashCode(this.X) * 31);
    }

    public final String toString() {
        jk4 jk4Var = new jk4(2);
        long j = this.X;
        if (j > 0) {
            jk4Var.add("stopTimeout=" + j + "ms");
        }
        long j2 = this.Y;
        if (j2 < Long.MAX_VALUE) {
            jk4Var.add("replayExpiration=" + j2 + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + i81.Q0(r55.A(jk4Var), null, null, null, null, 63) + ')';
    }
}
