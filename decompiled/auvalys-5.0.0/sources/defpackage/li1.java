package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class li1 implements lt7, ht7 {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final boolean g;
    public final boolean h;
    public final long i;
    public final int j;
    public final int k;
    public final boolean l;
    public final long m;

    public li1(long j, long j2, int i, int i2, boolean z, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        this.h = z2;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            long j3 = j - j2;
            this.d = j3;
            this.f = (Math.max(0L, j3) * 8000000) / i;
        }
        this.i = j2;
        this.j = i;
        this.k = i2;
        this.l = z;
        this.m = j == -1 ? -1L : j;
    }

    @Override // defpackage.lt7
    public final long a() {
        return this.m;
    }

    @Override // defpackage.ht7
    public final boolean b() {
        return this.d != -1 || this.g;
    }

    @Override // defpackage.lt7
    public final long c(long j) {
        return (Math.max(0L, j - this.b) * 8000000) / this.e;
    }

    @Override // defpackage.ht7
    public final boolean d() {
        return this.h;
    }

    @Override // defpackage.ht7
    public final gt7 e(long j) {
        long j2 = this.d;
        long j3 = this.b;
        if (j2 == -1 && !this.g) {
            jt7 jt7Var = new jt7(0L, j3);
            return new gt7(jt7Var, jt7Var);
        }
        int i = this.e;
        long j4 = this.c;
        long jMin = (((i * j) / 8000000) / j4) * j4;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - j4);
        }
        long jMax = Math.max(jMin, 0L) + j3;
        long jMax2 = (Math.max(0L, jMax - j3) * 8000000) / i;
        jt7 jt7Var2 = new jt7(jMax2, jMax);
        if (j2 != -1 && jMax2 < j) {
            long j5 = jMax + j4;
            if (j5 < this.a) {
                return new gt7(jt7Var2, new jt7((Math.max(0L, j5 - j3) * 8000000) / i, j5));
            }
        }
        return new gt7(jt7Var2, jt7Var2);
    }

    @Override // defpackage.lt7
    public final int f() {
        return this.j;
    }

    @Override // defpackage.ht7
    public final long g() {
        return this.f;
    }
}
