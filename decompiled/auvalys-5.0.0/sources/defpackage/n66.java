package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n66 implements c85 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final q26 e;
    public final int f;
    public final int g;
    public final int h;
    public final f85 i;
    public final f85 j;
    public final float k;
    public final int l;
    public final boolean m;
    public final s57 n;
    public final c85 o;
    public final boolean p;
    public final List q;
    public final List r;
    public final im1 s;
    public final r02 t;
    public final long u;

    public n66(List list, int i, int i2, int i3, q26 q26Var, int i4, int i5, int i6, f85 f85Var, f85 f85Var2, float f, int i7, boolean z, s57 s57Var, c85 c85Var, boolean z2, List list2, List list3, im1 im1Var, r02 r02Var, long j) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = q26Var;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = f85Var;
        this.j = f85Var2;
        this.k = f;
        this.l = i7;
        this.m = z;
        this.n = s57Var;
        this.o = c85Var;
        this.p = z2;
        this.q = list2;
        this.r = list3;
        this.s = im1Var;
        this.t = r02Var;
        this.u = j;
    }

    @Override // defpackage.c85
    public final int a() {
        return this.o.a();
    }

    @Override // defpackage.c85
    public final int b() {
        return this.o.b();
    }

    @Override // defpackage.c85
    public final void c() {
        this.o.c();
    }

    @Override // defpackage.c85
    public final Map d() {
        return this.o.d();
    }

    @Override // defpackage.c85
    public final h13 e() {
        return this.o.e();
    }

    @Override // defpackage.c85
    public final v13 f() {
        return this.o.f();
    }

    @Override // defpackage.c85
    public final h13 g() {
        return this.o.g();
    }

    public final n66 h(int i) {
        int i2;
        int i3 = this.b + this.c;
        if (this.p) {
            return null;
        }
        List list = this.a;
        if (list.isEmpty() || this.i == null || (i2 = this.l - i) < 0 || i2 >= i3) {
            return null;
        }
        float f = this.k - (i3 != 0 ? i / i3 : 0.0f);
        if (this.j == null || f >= 0.5f || f <= -0.5f) {
            return null;
        }
        f85 f85Var = (f85) i81.J0(list);
        f85 f85Var2 = (f85) i81.R0(list);
        int i4 = this.g;
        int i5 = this.f;
        if (i < 0) {
            if (Math.min((f85Var.j + i3) - i5, (f85Var2.j + i3) - i4) <= (-i)) {
                return null;
            }
        } else if (Math.min(i5 - f85Var.j, i4 - f85Var2.j) <= i) {
            return null;
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((f85) list.get(i6)).a(i);
        }
        List list2 = this.q;
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((f85) list2.get(i7)).a(i);
        }
        List list3 = this.r;
        int size3 = list3.size();
        for (int i8 = 0; i8 < size3; i8++) {
            ((f85) list3.get(i8)).a(i);
        }
        return new n66(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, f, i2, this.m || i > 0, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    public final long i() {
        c85 c85Var = this.o;
        return (c85Var.b() << 32) | (c85Var.a() & 4294967295L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ n66(int i, int i2, int i3, int i4, int i5, int i6, s57 s57Var, c85 c85Var, im1 im1Var, r02 r02Var, long j) {
        ge2 ge2Var = ge2.X;
        this(ge2Var, i, i2, i3, q26.Y, i4, i5, i6, null, null, 0.0f, 0, false, s57Var, c85Var, false, ge2Var, ge2Var, im1Var, r02Var, j);
    }
}
