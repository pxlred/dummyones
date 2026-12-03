package defpackage;

import java.math.RoundingMode;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f21 {
    public final k70 a;
    public final vc9 b;
    public final int c;
    public final int d;
    public final long e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;
    public long[] m;
    public int[] n;

    public f21(int i, k70 k70Var, vc9 vc9Var) {
        int i2 = k70Var.d;
        this.a = k70Var;
        int iA = k70Var.a();
        boolean z = true;
        if (iA != 1 && iA != 2) {
            z = false;
        }
        w02.A(z);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (iA == 2 ? 1667497984 : 1651965952) | i3;
        long j = k70Var.b * 1000000;
        long j2 = k70Var.c;
        String str = ao9.a;
        this.e = ao9.S(i2, j, j2, RoundingMode.DOWN);
        this.b = vc9Var;
        this.d = iA == 2 ? i3 | 1650720768 : -1;
        this.l = -1L;
        this.m = new long[512];
        this.n = new int[512];
        this.f = i2;
    }

    public final jt7 a(int i) {
        return new jt7((this.e / this.f) * this.n[i], this.m[i]);
    }

    public final gt7 b(long j) {
        if (this.k == 0) {
            jt7 jt7Var = new jt7(0L, this.l);
            return new gt7(jt7Var, jt7Var);
        }
        int i = (int) (j / (this.e / this.f));
        int iC = ao9.c(this.n, i, true, true);
        if (this.n[iC] == i) {
            jt7 jt7VarA = a(iC);
            return new gt7(jt7VarA, jt7VarA);
        }
        jt7 jt7VarA2 = a(iC);
        int i2 = iC + 1;
        return i2 < this.m.length ? new gt7(jt7VarA2, a(i2)) : new gt7(jt7VarA2, jt7VarA2);
    }
}
