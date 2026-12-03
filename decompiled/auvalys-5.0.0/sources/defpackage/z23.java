package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z23 extends ag1 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final uq5 e;
    public final e86 f;
    public final /* synthetic */ b33 g;

    public z23(b33 b33Var, long j, boolean z, boolean z2, n85 n85Var) {
        this.g = b33Var;
        this.a = j;
        this.b = z;
        this.c = z2;
        uq5 uq5Var = lp7.a;
        this.e = new uq5();
        this.f = new e86(sb6.h0, s57.i0);
    }

    @Override // defpackage.ag1
    public final void a(fg1 fg1Var, v13 v13Var) {
        this.g.b.a(fg1Var, v13Var);
    }

    @Override // defpackage.ag1
    public final uq5 b(fg1 fg1Var, t38 t38Var, v13 v13Var) {
        return this.g.b.b(fg1Var, t38Var, v13Var);
    }

    @Override // defpackage.ag1
    public final void c() {
        b33 b33Var = this.g;
        b33Var.A--;
    }

    @Override // defpackage.ag1
    public final boolean d() {
        return this.g.b.d();
    }

    @Override // defpackage.ag1
    public final boolean e() {
        return this.b;
    }

    @Override // defpackage.ag1
    public final boolean f() {
        return this.c;
    }

    @Override // defpackage.ag1
    public final long g() {
        return this.a;
    }

    @Override // defpackage.ag1
    public final zf1 h() {
        return this.g.h;
    }

    @Override // defpackage.ag1
    public final sb6 i() {
        return (sb6) this.f.getValue();
    }

    @Override // defpackage.ag1
    public final zl1 j() {
        return this.g.b.j();
    }

    @Override // defpackage.ag1
    public final boolean k() {
        return this.g.b.k();
    }

    @Override // defpackage.ag1
    public final void l(fg1 fg1Var) {
        b33 b33Var = this.g;
        ag1 ag1Var = b33Var.b;
        ag1Var.l(b33Var.h);
        ag1Var.l(fg1Var);
    }

    @Override // defpackage.ag1
    public final on5 m(pn5 pn5Var) {
        return this.g.b.m(pn5Var);
    }

    @Override // defpackage.ag1
    public final uq5 n(fg1 fg1Var, t38 t38Var, uq5 uq5Var) {
        return this.g.b.n(fg1Var, t38Var, uq5Var);
    }

    @Override // defpackage.ag1
    public final void o(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.ag1
    public final void p(b33 b33Var) {
        this.e.a(b33Var);
    }

    @Override // defpackage.ag1
    public final void q(zb7 zb7Var) {
        this.g.b.q(zb7Var);
    }

    @Override // defpackage.ag1
    public final void r(fg1 fg1Var) {
        this.g.b.r(fg1Var);
    }

    @Override // defpackage.ag1
    public final et0 s(il1 il1Var) {
        return this.g.b.s(il1Var);
    }

    @Override // defpackage.ag1
    public final void t() {
        this.g.A++;
    }

    @Override // defpackage.ag1
    public final void u(b33 b33Var) {
        HashSet hashSet = this.d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                b33Var.getClass();
                set.remove(b33Var.y());
            }
        }
        if (b33Var != null) {
            this.e.l(b33Var);
        }
    }

    @Override // defpackage.ag1
    public final void v(fg1 fg1Var) {
        this.g.b.v(fg1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w() {
        uq5 uq5Var = this.e;
        if (uq5Var.h()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                Object[] objArr = uq5Var.b;
                long[] jArr = uq5Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    b33 b33Var = (b33) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(b33Var.y());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i == length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            uq5Var.b();
        }
    }
}
