package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uo3 implements ht7 {
    public final sx4 a;
    public final sx4 b;
    public long c;

    public uo3(long j, long[] jArr, long[] jArr2) {
        sx4 sx4Var;
        sx4 sx4Var2;
        w02.A(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            sx4Var = new sx4(length);
            this.a = sx4Var;
            sx4Var2 = new sx4(length);
            this.b = sx4Var2;
        } else {
            int i = length + 1;
            sx4Var = new sx4(i);
            this.a = sx4Var;
            sx4Var2 = new sx4(i);
            this.b = sx4Var2;
            sx4Var.a(0L);
            sx4Var2.a(0L);
        }
        sx4Var.b(jArr);
        sx4Var2.b(jArr2);
        this.c = j;
    }

    @Override // defpackage.ht7
    public final boolean b() {
        return this.b.b > 0;
    }

    @Override // defpackage.ht7
    public final gt7 e(long j) {
        sx4 sx4Var = this.b;
        if (sx4Var.b == 0) {
            jt7 jt7Var = jt7.c;
            return new gt7(jt7Var, jt7Var);
        }
        int iB = ao9.b(sx4Var, j);
        long jD = sx4Var.d(iB);
        sx4 sx4Var2 = this.a;
        jt7 jt7Var2 = new jt7(jD, sx4Var2.d(iB));
        if (jD == j || iB == sx4Var.b - 1) {
            return new gt7(jt7Var2, jt7Var2);
        }
        int i = iB + 1;
        return new gt7(jt7Var2, new jt7(sx4Var.d(i), sx4Var2.d(i)));
    }

    @Override // defpackage.ht7
    public final long g() {
        return this.c;
    }
}
