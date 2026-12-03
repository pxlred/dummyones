package defpackage;

import java.math.RoundingMode;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rw9 implements qw9 {
    public final fn2 a;
    public final vc9 b;
    public final j86 c;
    public final jx2 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public rw9(fn2 fn2Var, vc9 vc9Var, j86 j86Var, String str, int i) throws m86 {
        this.a = fn2Var;
        this.b = vc9Var;
        this.c = j86Var;
        int i2 = j86Var.a;
        int i3 = j86Var.b;
        int i4 = (j86Var.d * i2) / 8;
        int i5 = j86Var.c;
        if (i5 != i4) {
            throw m86.a(null, "Expected block size: " + i4 + "; got: " + i5);
        }
        int i6 = i3 * i4;
        int i7 = i6 * 8;
        int iMax = Math.max(i4, i6 / 10);
        this.e = iMax;
        ix2 ix2Var = new ix2();
        ix2Var.m = tj5.k("audio/wav");
        ix2Var.n = tj5.k(str);
        ix2Var.h = i7;
        ix2Var.i = i7;
        ix2Var.o = iMax;
        ix2Var.F = i2;
        ix2Var.G = i3;
        ix2Var.H = i;
        this.d = new jx2(ix2Var);
    }

    @Override // defpackage.qw9
    public final void a(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // defpackage.qw9
    public final boolean b(en2 en2Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int iC = this.b.c(en2Var, (int) Math.min(i2 - i, j2), true);
            if (iC == -1) {
                j2 = 0;
            } else {
                this.g += iC;
                j2 -= iC;
            }
        }
        j86 j86Var = this.c;
        int i3 = j86Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = j86Var.b;
            String str = ao9.a;
            long jS = j3 + ao9.S(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(jS, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // defpackage.qw9
    public final void c(int i, long j) {
        tw9 tw9Var = new tw9(this.c, 1, i, j);
        this.a.H(tw9Var);
        jx2 jx2Var = this.d;
        vc9 vc9Var = this.b;
        vc9Var.g(jx2Var);
        vc9Var.d(tw9Var.e);
    }
}
