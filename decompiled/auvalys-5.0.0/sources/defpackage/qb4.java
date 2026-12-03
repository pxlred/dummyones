package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qb4 implements c85 {
    public final rb4 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final c85 e;
    public final float f;
    public final boolean g;
    public final im1 h;
    public final r02 i;
    public final long j;
    public final int k;
    public final List l;
    public final int m;
    public final int n;
    public final int o;
    public final boolean p;
    public final q26 q;
    public final int r;
    public final int s;

    public qb4(rb4 rb4Var, int i, boolean z, float f, c85 c85Var, float f2, boolean z2, im1 im1Var, r02 r02Var, long j, int i2, List list, int i3, int i4, int i5, boolean z3, q26 q26Var, int i6, int i7) {
        this.a = rb4Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = c85Var;
        this.f = f2;
        this.g = z2;
        this.h = im1Var;
        this.i = r02Var;
        this.j = j;
        this.k = i2;
        this.l = list;
        this.m = i3;
        this.n = i4;
        this.o = i5;
        this.p = z3;
        this.q = q26Var;
        this.r = i6;
        this.s = i7;
    }

    @Override // defpackage.c85
    public final int a() {
        return this.e.a();
    }

    @Override // defpackage.c85
    public final int b() {
        return this.e.b();
    }

    @Override // defpackage.c85
    public final void c() {
        this.e.c();
    }

    @Override // defpackage.c85
    public final Map d() {
        return this.e.d();
    }

    @Override // defpackage.c85
    public final h13 e() {
        return this.e.e();
    }

    @Override // defpackage.c85
    public final v13 f() {
        return this.e.f();
    }

    @Override // defpackage.c85
    public final h13 g() {
        return this.e.g();
    }

    public final qb4 h(int i, boolean z) {
        rb4 rb4Var;
        int i2;
        int i3;
        int i4;
        if (this.g) {
            return null;
        }
        List list = this.l;
        if (list.isEmpty() || (rb4Var = this.a) == null) {
            return null;
        }
        int iM = rb4Var.m();
        int i5 = this.b - i;
        if (i5 < 0 || i5 >= iM) {
            return null;
        }
        rb4 rb4Var2 = (rb4) i81.J0(list);
        rb4 rb4Var3 = (rb4) i81.R0(list);
        if (rb4Var2.w || rb4Var3.w) {
            return null;
        }
        int i6 = rb4Var2.p;
        int i7 = this.n;
        int i8 = this.m;
        if (i < 0) {
            if (Math.min((rb4Var2.m() + i6) - i8, (rb4Var3.m() + rb4Var3.p) - i7) <= (-i)) {
                return null;
            }
        } else if (Math.min(i8 - i6, i7 - rb4Var3.p) <= i) {
            return null;
        }
        int size = list.size();
        int i9 = 0;
        while (i9 < size) {
            rb4 rb4Var4 = (rb4) list.get(i9);
            boolean z2 = rb4Var4.c;
            int[] iArr = rb4Var4.A;
            if (!rb4Var4.w) {
                rb4Var4.p += i;
                int length = iArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = i10 & 1;
                    if ((z2 && i11 != 0) || (!z2 && i11 == 0)) {
                        iArr[i10] = iArr[i10] + i;
                    }
                }
                if (z) {
                    int size2 = rb4Var4.b.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        ca4 ca4VarA = rb4Var4.n.a(i12, rb4Var4.l);
                        if (ca4VarA != null) {
                            long j = ca4VarA.l;
                            if (z2) {
                                i2 = i5;
                                i3 = (int) (j >> 32);
                                i4 = ((int) (j & 4294967295L)) + i;
                            } else {
                                i2 = i5;
                                i3 = ((int) (j >> 32)) + i;
                                i4 = (int) (j & 4294967295L);
                            }
                            ca4VarA.l = (i4 & 4294967295L) | (i3 << 32);
                        } else {
                            i2 = i5;
                        }
                        i12++;
                        i5 = i2;
                    }
                }
            }
            i9++;
            i5 = i5;
        }
        return new qb4(this.a, i5, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, list, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
    }

    public final long i() {
        c85 c85Var = this.e;
        return (c85Var.b() << 32) | (c85Var.a() & 4294967295L);
    }
}
