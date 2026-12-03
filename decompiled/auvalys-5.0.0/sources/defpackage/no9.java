package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class no9 implements lt7 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final int e;

    public no9(long[] jArr, long[] jArr2, long j, long j2, long j3, int i) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j3;
        this.e = i;
    }

    @Override // defpackage.lt7
    public final long a() {
        return this.d;
    }

    @Override // defpackage.ht7
    public final boolean b() {
        return true;
    }

    @Override // defpackage.lt7
    public final long c(long j) {
        return this.a[ao9.d(this.b, j, true)];
    }

    @Override // defpackage.ht7
    public final gt7 e(long j) {
        long[] jArr = this.a;
        int iD = ao9.d(jArr, j, true);
        long j2 = jArr[iD];
        long[] jArr2 = this.b;
        jt7 jt7Var = new jt7(j2, jArr2[iD]);
        if (j2 >= j || iD == jArr.length - 1) {
            return new gt7(jt7Var, jt7Var);
        }
        int i = iD + 1;
        return new gt7(jt7Var, new jt7(jArr[i], jArr2[i]));
    }

    @Override // defpackage.lt7
    public final int f() {
        return this.e;
    }

    @Override // defpackage.ht7
    public final long g() {
        return this.c;
    }
}
