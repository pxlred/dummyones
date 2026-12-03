package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ja9 extends la9 {
    public final fm3 e;
    public final fm3 f;
    public final int[] g;
    public final int[] h;

    public ja9(jd7 jd7Var, jd7 jd7Var2, int[] iArr) {
        w02.A(jd7Var.h0 == iArr.length);
        this.e = jd7Var;
        this.f = jd7Var2;
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            this.h[iArr[i]] = i;
        }
    }

    @Override // defpackage.la9
    public final int a(boolean z) {
        if (p()) {
            return -1;
        }
        if (z) {
            return this.g[0];
        }
        return 0;
    }

    @Override // defpackage.la9
    public final int b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.la9
    public final int c(boolean z) {
        if (p()) {
            return -1;
        }
        fm3 fm3Var = this.e;
        if (!z) {
            return fm3Var.size() - 1;
        }
        return this.g[fm3Var.size() - 1];
    }

    @Override // defpackage.la9
    public final int e(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == c(z)) {
            if (i2 == 2) {
                return a(z);
            }
            return -1;
        }
        if (!z) {
            return i + 1;
        }
        return this.g[this.h[i] + 1];
    }

    @Override // defpackage.la9
    public final ia9 f(int i, ia9 ia9Var, boolean z) {
        ia9 ia9Var2 = (ia9) this.f.get(i);
        ia9Var.i(ia9Var2.a, ia9Var2.b, ia9Var2.c, ia9Var2.d, ia9Var2.e, ia9Var2.g, ia9Var2.f);
        return ia9Var;
    }

    @Override // defpackage.la9
    public final int h() {
        return this.f.size();
    }

    @Override // defpackage.la9
    public final int k(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == a(z)) {
            if (i2 == 2) {
                return c(z);
            }
            return -1;
        }
        if (!z) {
            return i - 1;
        }
        return this.g[this.h[i] - 1];
    }

    @Override // defpackage.la9
    public final Object l(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.la9
    public final ka9 m(int i, ka9 ka9Var, long j) {
        ka9 ka9Var2 = (ka9) this.e.get(i);
        ka9Var.b(ka9Var2.a, ka9Var2.b, ka9Var2.c, ka9Var2.d, ka9Var2.e, ka9Var2.f, ka9Var2.g, ka9Var2.h, ka9Var2.j, ka9Var2.k, ka9Var2.l, ka9Var2.m, ka9Var2.n);
        ka9Var.i = ka9Var2.i;
        return ka9Var;
    }

    @Override // defpackage.la9
    public final int o() {
        return this.e.size();
    }
}
