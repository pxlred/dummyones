package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rb4 implements oa4 {
    public final int[] A;
    public final int a;
    public final List b;
    public final boolean c;
    public final lb0 d;
    public final mb0 e;
    public final y64 f;
    public final boolean g;
    public final int h;
    public final int i;
    public final int j;
    public final long k;
    public final Object l;
    public final Object m;
    public final ga4 n;
    public final long o;
    public int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public boolean w;
    public int x = Integer.MIN_VALUE;
    public int y;
    public int z;

    public rb4(int i, List list, boolean z, lb0 lb0Var, mb0 mb0Var, y64 y64Var, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, ga4 ga4Var, long j2) {
        this.a = i;
        this.b = list;
        this.c = z;
        this.d = lb0Var;
        this.e = mb0Var;
        this.f = y64Var;
        this.g = z2;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = j;
        this.l = obj;
        this.m = obj2;
        this.n = ga4Var;
        this.o = j2;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            ud6 ud6Var = (ud6) list.get(i6);
            boolean z3 = this.c;
            i5 += z3 ? ud6Var.Y : ud6Var.X;
            iMax = Math.max(iMax, !z3 ? ud6Var.Y : ud6Var.X);
        }
        this.q = i5;
        this.v = iMax;
        this.A = new int[this.b.size() * 2];
        if (this.c) {
            this.u = this.j;
            this.s = i5;
            this.r = iMax;
            this.t = 0;
            return;
        }
        this.u = 0;
        this.s = iMax;
        this.r = i5;
        this.t = this.j;
    }

    @Override // defpackage.oa4
    public final int a() {
        return this.t;
    }

    @Override // defpackage.oa4
    public final int b() {
        return 1;
    }

    @Override // defpackage.oa4
    public final int c() {
        return this.s;
    }

    @Override // defpackage.oa4
    public final long d() {
        return this.o;
    }

    @Override // defpackage.oa4
    public final List e() {
        return this.b;
    }

    @Override // defpackage.oa4
    public final int f() {
        return this.u;
    }

    @Override // defpackage.oa4
    public final long g(int i) {
        if (i == 0 && this.b.size() == 0) {
            int i2 = this.p;
            return this.c ? i2 & 4294967295L : i2 << 32;
        }
        int i3 = i * 2;
        int[] iArr = this.A;
        return (iArr[i3 + 1] & 4294967295L) | (iArr[i3] << 32);
    }

    @Override // defpackage.oa4
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.oa4
    public final Object getKey() {
        return this.l;
    }

    @Override // defpackage.oa4
    public final int h() {
        return 0;
    }

    @Override // defpackage.oa4
    public final int i() {
        return this.r;
    }

    @Override // defpackage.oa4
    public final void j() {
        this.w = true;
    }

    @Override // defpackage.oa4
    public final void k(int i, int i2, int i3, int i4) {
        o(i, i3, i4);
    }

    public final int l(long j) {
        return (int) (this.c ? j & 4294967295L : j >> 32);
    }

    public final int m() {
        int i;
        int i2;
        if (this.c) {
            i = this.s;
            i2 = this.u;
        } else {
            i = this.r;
            i2 = this.t;
        }
        int i3 = i + i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(td6 td6Var, boolean z) {
        List list;
        int i;
        if (this.x == Integer.MIN_VALUE) {
            jq3.a("position() should be called first");
        }
        List list2 = this.b;
        int i2 = 0;
        for (int size = list2.size(); i2 < size; size = i) {
            ud6 ud6Var = (ud6) list2.get(i2);
            int i3 = this.y;
            boolean z2 = this.c;
            int i4 = i3 - (z2 ? ud6Var.Y : ud6Var.X);
            int i5 = this.z;
            long jG = g(i2);
            ca4 ca4VarA = this.n.a(i2, this.l);
            v63 v63Var = null;
            Object[] objArr = 0;
            if (ca4VarA != null) {
                if (z) {
                    ca4VarA.n = jG;
                    list = list2;
                    i = size;
                } else {
                    list = list2;
                    i = size;
                    if (!ms3.b(ca4VarA.n, 9223372034707292159L)) {
                        jG = ca4VarA.n;
                    }
                    long jD = ms3.d(jG, ((ms3) ca4VarA.r.getValue()).a);
                    if (((l(jG) <= i4 && l(jD) <= i4) || (l(jG) >= i5 && l(jD) >= i5)) && ((Boolean) ca4VarA.h.getValue()).booleanValue()) {
                        rr5.Y(ca4VarA.a, null, null, new z94(ca4VarA, objArr == true ? 1 : 0, (byte) 1), 3);
                    }
                    jG = jD;
                }
                v63Var = ca4VarA.o;
            } else {
                list = list2;
                i = size;
            }
            if (this.g) {
                int i6 = this.x;
                if (z2) {
                    jG = (((int) (jG >> 32)) << 32) | (((i6 - ((int) (jG & 4294967295L))) - (z2 ? ud6Var.Y : ud6Var.X)) & 4294967295L);
                } else {
                    jG = (((int) (jG & 4294967295L)) & 4294967295L) | (((i6 - ((int) (jG >> 32))) - (z2 ? ud6Var.Y : ud6Var.X)) << 32);
                }
            }
            long jD2 = ms3.d(jG, this.k);
            if (!z && ca4VarA != null) {
                ca4VarA.m = jD2;
            }
            if (z2) {
                if (v63Var != null) {
                    td6Var.u(ud6Var);
                    ud6Var.J0(ms3.d(jD2, ud6Var.i0), 0.0f, v63Var);
                } else {
                    td6.K(td6Var, ud6Var, jD2, null, 6);
                }
            } else if (v63Var == null) {
                td6.E(td6Var, ud6Var, jD2);
            } else if (td6Var.j() == y64.X || td6Var.l() == 0) {
                td6Var.u(ud6Var);
                ud6Var.J0(ms3.d(jD2, ud6Var.i0), 0.0f, v63Var);
            } else {
                td6Var.u(ud6Var);
                ud6Var.J0(ms3.d((((td6Var.l() - ud6Var.X) - ((int) (jD2 >> 32))) << 32) | (((int) (jD2 & 4294967295L)) & 4294967295L), ud6Var.i0), 0.0f, v63Var);
            }
            i2++;
            list2 = list;
        }
    }

    public final void o(int i, int i2, int i3) {
        int i4;
        this.p = i;
        boolean z = this.c;
        this.x = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            ud6 ud6Var = (ud6) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.A;
            if (z) {
                lb0 lb0Var = this.d;
                if (lb0Var == null) {
                    throw um2.c("null horizontalAlignment when isVertical == true");
                }
                iArr[i6] = lb0Var.a(ud6Var.X, i2, this.f);
                iArr[i6 + 1] = i;
                i4 = ud6Var.Y;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                mb0 mb0Var = this.e;
                if (mb0Var == null) {
                    throw um2.c("null verticalAlignment when isVertical == false");
                }
                iArr[i7] = mb0Var.a(ud6Var.Y, i3);
                i4 = ud6Var.X;
            }
            i += i4;
        }
        this.y = -this.h;
        this.z = this.x + this.i;
    }
}
