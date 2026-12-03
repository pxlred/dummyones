package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cu7 extends pl5 {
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
    public final yu7 l;
    public final c30 m;

    public cu7(cp cpVar, b89 b89Var, zv2 zv2Var, h13 h13Var, int i, boolean z, int i2, int i3, List list, h13 h13Var2, yu7 yu7Var, c30 c30Var) {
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
        this.l = yu7Var;
        this.m = c30Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new du7(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu7)) {
            return false;
        }
        cu7 cu7Var = (cu7) obj;
        return tt3.o0(this.b, cu7Var.b) && tt3.o0(this.c, cu7Var.c) && tt3.o0(this.j, cu7Var.j) && tt3.o0(this.d, cu7Var.d) && tt3.o0(this.m, cu7Var.m) && this.e == cu7Var.e && this.f == cu7Var.f && this.g == cu7Var.g && this.h == cu7Var.h && this.i == cu7Var.i && this.k == cu7Var.k && tt3.o0(this.l, cu7Var.l);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    @Override // defpackage.pl5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(kl5 kl5Var) {
        boolean z;
        yu7 yu7Var;
        yu7 yu7Var2;
        du7 du7Var = (du7) kl5Var;
        q39 q39Var = du7Var.v0;
        b89 b89Var = q39Var.t0;
        b89 b89Var2 = this.c;
        if (b89Var2 != b89Var) {
            if (!b89Var2.a.b(b89Var.a)) {
                z = true;
            }
            boolean zW1 = q39Var.w1(this.b);
            boolean zV1 = du7Var.v0.v1(b89Var2, this.j, this.i, this.h, this.g, this.d, this.f, this.m);
            h13 h13Var = this.e;
            h13 h13Var2 = this.k;
            yu7Var = this.l;
            q39Var.r1(z, zW1, zV1, q39Var.u1(h13Var, h13Var2, yu7Var, null));
            if (du7Var.w0 && !tt3.o0(yu7Var, du7Var.u0)) {
                yu7Var2 = du7Var.u0;
                if (yu7Var2 != null) {
                    yu7Var2.b();
                }
                if (yu7Var != null) {
                    yu7Var.a();
                }
            }
            if (yu7Var != null) {
                yu7Var.d = eq.q(yu7Var.d, null, null, du7Var.u1(), 3);
            }
            du7Var.u0 = yu7Var;
            d6.O(du7Var);
        }
        b89Var2.getClass();
        z = false;
        boolean zW12 = q39Var.w1(this.b);
        boolean zV12 = du7Var.v0.v1(b89Var2, this.j, this.i, this.h, this.g, this.d, this.f, this.m);
        h13 h13Var3 = this.e;
        h13 h13Var22 = this.k;
        yu7Var = this.l;
        q39Var.r1(z, zW12, zV12, q39Var.u1(h13Var3, h13Var22, yu7Var, null));
        if (du7Var.w0) {
            yu7Var2 = du7Var.u0;
            if (yu7Var2 != null) {
            }
            if (yu7Var != null) {
            }
        }
        if (yu7Var != null) {
        }
        du7Var.u0 = yu7Var;
        d6.O(du7Var);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + u06.e(this.c, this.b.hashCode() * 31, 31)) * 31;
        h13 h13Var = this.e;
        int iD = (((u06.d(fo0.d(this.f, (iHashCode + (h13Var != null ? h13Var.hashCode() : 0)) * 31, 31), 31, this.g) + this.h) * 31) + this.i) * 31;
        List list = this.j;
        int iHashCode2 = (iD + (list != null ? list.hashCode() : 0)) * 31;
        h13 h13Var2 = this.k;
        int iHashCode3 = (iHashCode2 + (h13Var2 != null ? h13Var2.hashCode() : 0)) * 31;
        yu7 yu7Var = this.l;
        int iHashCode4 = (iHashCode3 + (yu7Var != null ? yu7Var.hashCode() : 0)) * 31;
        c30 c30Var = this.m;
        return (iHashCode4 + (c30Var != null ? c30Var.hashCode() : 0)) * 31;
    }
}
