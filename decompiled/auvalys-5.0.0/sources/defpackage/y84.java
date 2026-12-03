package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y84 implements oa4 {
    public final int a;
    public final Object b;
    public final int c;
    public final y64 d;
    public final int e;
    public final int f;
    public final List g;
    public final long h;
    public final Object i;
    public final ga4 j;
    public final long k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public int s = Integer.MIN_VALUE;
    public int t;
    public int u;
    public final long v;
    public long w;
    public int x;
    public int y;
    public boolean z;

    public y84(int i, Object obj, int i2, int i3, y64 y64Var, int i4, int i5, List list, long j, Object obj2, ga4 ga4Var, long j2, int i6, int i7) {
        this.a = i;
        this.b = obj;
        this.c = i2;
        this.d = y64Var;
        this.e = i4;
        this.f = i5;
        this.g = list;
        this.h = j;
        this.i = obj2;
        this.j = ga4Var;
        this.k = j2;
        this.l = i6;
        this.m = i7;
        int size = list.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iMax = Math.max(iMax, ((ud6) list.get(i8)).Y);
        }
        this.n = iMax;
        this.r = i3;
        this.p = iMax;
        int i9 = this.c;
        this.o = i9;
        this.q = 0;
        this.v = (i9 << 32) | (iMax & 4294967295L);
        this.w = 0L;
        this.x = -1;
        this.y = -1;
    }

    @Override // defpackage.oa4
    public final int a() {
        return this.q;
    }

    @Override // defpackage.oa4
    public final int b() {
        return this.m;
    }

    @Override // defpackage.oa4
    public final int c() {
        return this.p;
    }

    @Override // defpackage.oa4
    public final long d() {
        return this.k;
    }

    @Override // defpackage.oa4
    public final List e() {
        return this.g;
    }

    @Override // defpackage.oa4
    public final int f() {
        return this.r;
    }

    @Override // defpackage.oa4
    public final long g(int i) {
        return this.w;
    }

    @Override // defpackage.oa4
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.oa4
    public final Object getKey() {
        return this.b;
    }

    @Override // defpackage.oa4
    public final int h() {
        return this.l;
    }

    @Override // defpackage.oa4
    public final int i() {
        return this.o;
    }

    @Override // defpackage.oa4
    public final void j() {
        this.z = true;
    }

    @Override // defpackage.oa4
    public final void k(int i, int i2, int i3, int i4) {
        n(i, i2, i3, i4, -1, -1);
    }

    public final int l() {
        return this.p + this.r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(td6 td6Var, boolean z) {
        if (this.s == Integer.MIN_VALUE) {
            jq3.a("position() should be called first");
        }
        List list = this.g;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ud6 ud6Var = (ud6) list.get(i);
            int i2 = this.t - ud6Var.Y;
            int i3 = this.u;
            long j = this.w;
            ca4 ca4VarA = this.j.a(i, this.b);
            v63 v63Var = null;
            Object[] objArr = 0;
            if (ca4VarA != null) {
                if (z) {
                    ca4VarA.n = j;
                } else {
                    long jD = ms3.d(!ms3.b(ca4VarA.n, 9223372034707292159L) ? ca4VarA.n : j, ((ms3) ca4VarA.r.getValue()).a);
                    int i4 = (int) (j & 4294967295L);
                    if (((i4 <= i2 && ((int) (jD & 4294967295L)) <= i2) || (i4 >= i3 && ((int) (jD & 4294967295L)) >= i3)) && ((Boolean) ca4VarA.h.getValue()).booleanValue()) {
                        rr5.Y(ca4VarA.a, null, null, new z94(ca4VarA, objArr == true ? 1 : 0, (byte) 1), 3);
                    }
                    j = jD;
                }
                v63Var = ca4VarA.o;
            }
            long jD2 = ms3.d(j, this.h);
            if (!z && ca4VarA != null) {
                ca4VarA.m = jD2;
            }
            if (v63Var != null) {
                td6Var.u(ud6Var);
                ud6Var.J0(ms3.d(jD2, ud6Var.i0), 0.0f, v63Var);
            } else {
                td6.K(td6Var, ud6Var, jD2, null, 6);
            }
        }
    }

    public final void n(int i, int i2, int i3, int i4, int i5, int i6) {
        this.s = i4;
        if (this.d == y64.Y) {
            i2 = (i3 - i2) - this.c;
        }
        this.w = (i2 << 32) | (i & 4294967295L);
        this.x = i5;
        this.y = i6;
        this.t = -this.e;
        this.u = i4 + this.f;
    }
}
