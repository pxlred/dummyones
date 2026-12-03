package defpackage;

import android.util.Pair;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cl5 implements lt7 {
    public final long[] a;
    public final long[] b;
    public final long c;

    public cl5(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? ao9.L(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair h(long j, long[] jArr, long[] jArr2) {
        int iD = ao9.d(jArr, j, true);
        long j2 = jArr[iD];
        long j3 = jArr2[iD];
        int i = iD + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // defpackage.lt7
    public final long a() {
        return -1L;
    }

    @Override // defpackage.ht7
    public final boolean b() {
        return true;
    }

    @Override // defpackage.lt7
    public final long c(long j) {
        return ao9.L(((Long) h(j, this.a, this.b).second).longValue());
    }

    @Override // defpackage.ht7
    public final gt7 e(long j) {
        Pair pairH = h(ao9.Z(ao9.i(j, 0L, this.c)), this.b, this.a);
        jt7 jt7Var = new jt7(ao9.L(((Long) pairH.first).longValue()), ((Long) pairH.second).longValue());
        return new gt7(jt7Var, jt7Var);
    }

    @Override // defpackage.lt7
    public final int f() {
        return -2147483647;
    }

    @Override // defpackage.ht7
    public final long g() {
        return this.c;
    }
}
