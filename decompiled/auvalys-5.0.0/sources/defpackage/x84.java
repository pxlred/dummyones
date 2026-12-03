package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x84 implements c85 {
    public final z84 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final c85 e;
    public final float f;
    public final boolean g;
    public final im1 h;
    public final r02 i;
    public final int j;
    public final h13 k;
    public final h13 l;
    public final int m;
    public final xa4 n;
    public final k84 o;
    public final List p;
    public final int q;
    public final int r;
    public final int s;
    public final q26 t;
    public final int u;
    public final int v;

    public x84(z84 z84Var, int i, boolean z, float f, c85 c85Var, float f2, boolean z2, im1 im1Var, r02 r02Var, int i2, h13 h13Var, h13 h13Var2, int i3, xa4 xa4Var, k84 k84Var, List list, int i4, int i5, int i6, q26 q26Var, int i7, int i8) {
        this.a = z84Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = c85Var;
        this.f = f2;
        this.g = z2;
        this.h = im1Var;
        this.i = r02Var;
        this.j = i2;
        this.k = h13Var;
        this.l = h13Var2;
        this.m = i3;
        this.n = xa4Var;
        this.o = k84Var;
        this.p = list;
        this.q = i4;
        this.r = i5;
        this.s = i6;
        this.t = q26Var;
        this.u = i7;
        this.v = i8;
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

    public final x84 h(int i, boolean z) {
        z84 z84Var;
        int i2;
        List list;
        int i3;
        List list2;
        long j;
        int i4;
        if (this.g) {
            return null;
        }
        List list3 = this.p;
        if (list3.isEmpty() || (z84Var = this.a) == null) {
            return null;
        }
        int i5 = z84Var.g;
        int i6 = this.b - i;
        if (i6 < 0 || i6 >= i5) {
            return null;
        }
        y84 y84Var = (y84) i81.J0(list3);
        y84 y84Var2 = (y84) i81.R0(list3);
        if (y84Var.z || y84Var2.z) {
            return null;
        }
        int i7 = this.r;
        int i8 = this.q;
        q26 q26Var = this.t;
        if (i < 0) {
            if (Math.min((y84Var.l() + y32.T(y84Var, q26Var)) - i8, (y84Var2.l() + y32.T(y84Var2, q26Var)) - i7) <= (-i)) {
                return null;
            }
        } else if (Math.min(i8 - y32.T(y84Var, q26Var), i7 - y32.T(y84Var2, q26Var)) <= i) {
            return null;
        }
        int size = list3.size();
        int i9 = 0;
        while (i9 < size) {
            y84 y84Var3 = (y84) list3.get(i9);
            y84Var3.getClass();
            if (y84Var3.z) {
                list = list3;
                i3 = size;
                i2 = i6;
            } else {
                long j2 = y84Var3.w;
                long j3 = 4294967295L;
                i2 = i6;
                y84Var3.w = (((int) (j2 >> 32)) << 32) | ((((int) (j2 & 4294967295L)) + i) & 4294967295L);
                if (z) {
                    int size2 = y84Var3.g.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        ca4 ca4VarA = y84Var3.j.a(i10, y84Var3.b);
                        if (ca4VarA != null) {
                            long j4 = ca4VarA.l;
                            j = j3;
                            list2 = list3;
                            i4 = size;
                            ca4VarA.l = ((((int) (j4 & j)) + i) & j) | (((int) (j4 >> 32)) << 32);
                        } else {
                            list2 = list3;
                            j = j3;
                            i4 = size;
                        }
                        i10++;
                        size = i4;
                        j3 = j;
                        list3 = list2;
                    }
                }
                list = list3;
                i3 = size;
            }
            i9++;
            i6 = i2;
            size = i3;
            list3 = list;
        }
        return new x84(this.a, i6, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, list3, this.q, this.r, this.s, q26Var, this.u, this.v);
    }

    public final long i() {
        c85 c85Var = this.e;
        return (c85Var.b() << 32) | (c85Var.a() & 4294967295L);
    }
}
