package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yf2 {
    public static final int[] m = {35733, 38967, 42495, 46340, 50535, 55109, 60097, 65535};
    public int g;
    public byte[] a = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public long e = 0;
    public int f = 0;
    public int h = 0;
    public long i = 0;
    public long j = 0;
    public long k = 0;
    public int l = 0;

    public final int a(long j) {
        long j2 = this.i;
        long j3 = this.j;
        long j4 = j2 >> ((int) j);
        int i = j3 < j4 ? 1 : 0;
        if (i == 0) {
            this.j = sd0.b(j3 - j4);
        }
        if (i == 0) {
            j4 = j2 - j4;
        }
        this.i = j4;
        f();
        return i;
    }

    public final int b(int i) {
        int i2;
        long jB = this.e;
        int i3 = this.f;
        if (i3 < i) {
            do {
                int i4 = this.d;
                int i5 = this.c;
                if (i4 < i5) {
                    byte[] bArr = this.a;
                    int i6 = this.b;
                    int i7 = i4 + 1;
                    this.d = i7;
                    i2 = bArr[(i5 - i7) + i6] & 255;
                } else {
                    i2 = 0;
                }
                jB = sd0.b(jB | (i2 << i3));
                i3 += 8;
            } while (i3 <= 24);
        }
        int i8 = (int) (((1 << i) - 1) & jB);
        this.e = sd0.b(jB >> i);
        this.f = i3 - i;
        this.g += i;
        return i8;
    }

    public final int c(short[] sArr, int i) {
        long j = this.i;
        long j2 = this.j;
        long j3 = j >> i;
        int i2 = -1;
        while (true) {
            i2++;
            long jB = sd0.b(sArr[i2] * j3);
            if (j2 >= jB) {
                this.j = sd0.b(j2 - jB);
                this.i = sd0.b(j - jB);
                f();
                return i2;
            }
            j = jB;
        }
    }

    public final int d(short[] sArr, int i) {
        long j = this.i;
        long j2 = this.j;
        long j3 = j >> 8;
        int i2 = i - 1;
        while (true) {
            i2++;
            long jB = sd0.b(sArr[i2] * j3);
            if (j2 >= jB) {
                this.j = sd0.b(j2 - jB);
                this.i = sd0.b(j - jB);
                f();
                return i2 - i;
            }
            j = jB;
        }
    }

    public final void e(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        int i3 = 0;
        this.d = 0;
        this.e = 0L;
        this.f = 0;
        this.g = 9;
        this.h = 0;
        this.i = 128L;
        if (i2 > 0) {
            this.h = 1;
            i3 = bArr[i] & 255;
        }
        this.l = i3;
        this.j = sd0.b((128 - 1) - (i3 >> 1));
        f();
    }

    public final void f() {
        int i;
        while (true) {
            long j = this.i;
            if (j > 8388608) {
                return;
            }
            this.g += 8;
            this.i = sd0.b(j << 8);
            int i2 = this.l;
            int i3 = this.h;
            if (i3 < this.c) {
                byte[] bArr = this.a;
                int i4 = this.b;
                this.h = i3 + 1;
                i = bArr[i4 + i3] & 255;
            } else {
                i = 0;
            }
            this.l = i;
            this.j = sd0.b(((this.j << 8) + ((~(((i2 << 8) | i) >> 1)) & 255)) & 2147483647L);
        }
    }

    public final long g(long j) {
        long jB = sd0.b(j);
        sd0.s(jB > 1);
        long j2 = jB - 1;
        int iJ = sd0.j(j2);
        if (iJ <= 8) {
            long jB2 = sd0.b(i(jB));
            h(jB2, jB2 + 1, jB);
            return jB2;
        }
        int i = iJ - 8;
        long jB3 = sd0.b((j2 >> i) + 1);
        long jB4 = sd0.b(i(jB3));
        h(jB4, jB4 + 1, jB3);
        long jB5 = sd0.b((jB4 << i) | b(i));
        return jB5 <= j2 ? jB5 : j2;
    }

    public final void h(long j, long j2, long j3) {
        long jB;
        long jB2 = sd0.b(j);
        long jB3 = sd0.b(j2);
        long jB4 = sd0.b((sd0.b(j3) - jB3) * this.k);
        this.j -= jB4;
        if (jB2 > 0) {
            jB = sd0.b((jB3 - jB2) * this.k);
        } else {
            jB = this.i - jB4;
        }
        this.i = jB;
        f();
    }

    public final long i(long j) {
        long jB = sd0.b(j);
        long jB2 = sd0.b(this.i / jB);
        this.k = jB2;
        long jB3 = sd0.b(sd0.b(this.j / jB2) + 1);
        return sd0.b(jB - (jB3 + ((jB - jB3) & (jB < jB3 ? -1 : 0))));
    }

    public final int j() {
        return this.g - sd0.j(this.i);
    }

    public final int k() {
        long j = (r6 >> 12) - 8;
        return (this.g << 3) - ((int) ((r1 << 3) + sd0.b(j + (((int) (this.i >> (sd0.j(this.i) - 16))) > m[(int) j] ? 1 : 0))));
    }
}
