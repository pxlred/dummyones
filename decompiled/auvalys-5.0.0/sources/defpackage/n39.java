package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n39 extends pl5 {
    public final cp b;
    public final b89 c;
    public final zv2 d;
    public final h13 e;
    public final int f;
    public final boolean g;
    public final int h;
    public final int i;
    public final List j;
    public final h13 k;
    public final c30 l;
    public final h13 m;

    public n39(cp cpVar, b89 b89Var, zv2 zv2Var, h13 h13Var, int i, boolean z, int i2, int i3, List list, h13 h13Var2, c30 c30Var, h13 h13Var3) {
        this.b = cpVar;
        this.c = b89Var;
        this.d = zv2Var;
        this.e = h13Var;
        this.f = i;
        this.g = z;
        this.h = i2;
        this.i = i3;
        this.j = list;
        this.k = h13Var2;
        this.l = c30Var;
        this.m = h13Var3;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new q39(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, null, this.l, this.m);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n39)) {
            return false;
        }
        n39 n39Var = (n39) obj;
        return tt3.o0(this.b, n39Var.b) && tt3.o0(this.c, n39Var.c) && tt3.o0(this.j, n39Var.j) && tt3.o0(this.d, n39Var.d) && this.e == n39Var.e && this.m == n39Var.m && this.f == n39Var.f && this.g == n39Var.g && this.h == n39Var.h && this.i == n39Var.i && this.k == n39Var.k;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        boolean z;
        q39 q39Var = (q39) kl5Var;
        b89 b89Var = q39Var.t0;
        b89 b89Var2 = this.c;
        if (b89Var2 != b89Var) {
            if (!b89Var2.a.b(b89Var.a)) {
                z = true;
            }
            q39Var.r1(z, q39Var.w1(this.b), q39Var.v1(this.c, this.j, this.i, this.h, this.g, this.d, this.f, this.l), q39Var.u1(this.e, this.k, null, this.m));
        }
        b89Var2.getClass();
        z = false;
        q39Var.r1(z, q39Var.w1(this.b), q39Var.v1(this.c, this.j, this.i, this.h, this.g, this.d, this.f, this.l), q39Var.u1(this.e, this.k, null, this.m));
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + u06.e(this.c, this.b.hashCode() * 31, 31)) * 31;
        h13 h13Var = this.e;
        int iD = (((u06.d(fo0.d(this.f, (iHashCode + (h13Var != null ? h13Var.hashCode() : 0)) * 31, 31), 31, this.g) + this.h) * 31) + this.i) * 31;
        List list = this.j;
        int iHashCode2 = (iD + (list != null ? list.hashCode() : 0)) * 31;
        h13 h13Var2 = this.k;
        int iHashCode3 = (iHashCode2 + (h13Var2 != null ? h13Var2.hashCode() : 0)) * 29791;
        h13 h13Var3 = this.m;
        return iHashCode3 + (h13Var3 != null ? h13Var3.hashCode() : 0);
    }
}
