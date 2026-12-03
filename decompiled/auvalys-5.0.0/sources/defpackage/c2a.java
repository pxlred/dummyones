package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c2a implements lt7 {
    public final long a;
    public final int b;
    public final long c;
    public final int d;
    public final long e;
    public final long f;
    public final long[] g;

    public c2a(long j, int i, long j2, int i2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = i2;
        this.e = j3;
        this.g = jArr;
        this.f = j3 != -1 ? j + j3 : -1L;
    }

    @Override // defpackage.lt7
    public final long a() {
        return this.f;
    }

    @Override // defpackage.ht7
    public final boolean b() {
        return this.g != null;
    }

    @Override // defpackage.lt7
    public final long c(long j) {
        long j2 = j - this.a;
        if (!b() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.g;
        jArr.getClass();
        double d = (j2 * 256.0d) / this.e;
        int iD = ao9.d(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (iD * j3) / 100;
        long j5 = jArr[iD];
        int i = iD + 1;
        long j6 = (j3 * i) / 100;
        return Math.round((j5 == (iD == 99 ? 256L : jArr[i]) ? 0.0d : (d - j5) / (r0 - j5)) * (j6 - j4)) + j4;
    }

    @Override // defpackage.ht7
    public final gt7 e(long j) {
        double d;
        double d2;
        boolean zB = b();
        int i = this.b;
        long j2 = this.a;
        if (!zB) {
            jt7 jt7Var = new jt7(0L, j2 + i);
            return new gt7(jt7Var, jt7Var);
        }
        long jI = ao9.i(j, 0L, this.c);
        double d3 = (jI * 100.0d) / this.c;
        double d4 = 0.0d;
        if (d3 <= 0.0d) {
            d = 256.0d;
        } else if (d3 >= 100.0d) {
            d = 256.0d;
            d4 = 256.0d;
        } else {
            int i2 = (int) d3;
            long[] jArr = this.g;
            jArr.getClass();
            double d5 = jArr[i2];
            if (i2 == 99) {
                d = 256.0d;
                d2 = 256.0d;
            } else {
                d = 256.0d;
                d2 = jArr[i2 + 1];
            }
            d4 = ((d2 - d5) * (d3 - i2)) + d5;
        }
        long j3 = this.e;
        jt7 jt7Var2 = new jt7(jI, j2 + ao9.i(Math.round((d4 / d) * j3), i, j3 - 1));
        return new gt7(jt7Var2, jt7Var2);
    }

    @Override // defpackage.lt7
    public final int f() {
        return this.d;
    }

    @Override // defpackage.ht7
    public final long g() {
        return this.c;
    }
}
