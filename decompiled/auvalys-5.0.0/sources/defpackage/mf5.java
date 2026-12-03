package defpackage;

import android.os.Bundle;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mf5 implements ld5 {
    public final jh3 X;
    public final int Y;

    public mf5(jh3 jh3Var, int i) {
        this.X = jh3Var;
        this.Y = i;
    }

    @Override // defpackage.ld5
    public final void a(int i, ey7 ey7Var) {
        this.X.E(i, ey7Var.b(), Bundle.EMPTY);
    }

    @Override // defpackage.ld5
    public final void b() {
        k02.q(this.X);
    }

    @Override // defpackage.ld5
    public final void c(int i) {
        this.X.c(i);
    }

    @Override // defpackage.ld5
    public final void d(int i, int i2, int i3) {
        this.X.d(i, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != mf5.class) {
            return false;
        }
        return Objects.equals(this.X.asBinder(), ((mf5) obj).X.asBinder());
    }

    @Override // defpackage.ld5
    public final void f(int i, List list) {
        int i2 = 0;
        jh3 jh3Var = this.X;
        int i3 = this.Y;
        if (i3 >= 7) {
            cm3 cm3VarJ = fm3.j();
            while (i2 < list.size()) {
                cm3VarJ.c(((ib1) list.get(i2)).n(i3));
                i2++;
            }
            jh3Var.L(i, cm3VarJ.f());
            return;
        }
        jd7 jd7VarI = ib1.i(list, true, true, 9);
        cm3 cm3VarJ2 = fm3.j();
        while (i2 < jd7VarI.size()) {
            cm3VarJ2.c(((ib1) jd7VarI.get(i2)).n(i3));
            i2++;
        }
        jh3Var.f(i, cm3VarJ2.f());
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r2 != 4) goto L26;
     */
    @Override // defpackage.ld5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i, de4 de4Var) {
        String str = de4.j;
        Object obj = de4Var.c;
        int i2 = de4Var.d;
        Bundle bundle = new Bundle();
        bundle.putInt(de4.g, de4Var.a);
        bundle.putLong(de4.h, de4Var.b);
        hc5 hc5Var = de4Var.e;
        if (hc5Var != null) {
            bundle.putBundle(de4.i, hc5Var.b());
        }
        py7 py7Var = de4Var.f;
        if (py7Var != null) {
            bundle.putBundle(de4.l, py7Var.b());
        }
        bundle.putInt(de4.k, i2);
        if (obj != null) {
            if (i2 != 1) {
                int i3 = this.Y;
                if (i2 == 2) {
                    bundle.putBundle(str, ((fc5) obj).c(i3, false));
                } else if (i2 == 3) {
                    fm3 fm3Var = (fm3) obj;
                    cm3 cm3VarJ = fm3.j();
                    for (int i4 = 0; i4 < fm3Var.size(); i4++) {
                        cm3VarJ.c(((fc5) fm3Var.get(i4)).c(i3, false));
                    }
                    bundle.putBinder(str, new tg0(cm3VarJ.f()));
                }
            }
            w57.m();
            return;
        }
        this.X.O(i, bundle);
    }

    @Override // defpackage.ld5
    public final void h(int i, jh6 jh6Var) {
        this.X.y(i, jh6Var.c());
    }

    public final int hashCode() {
        return Objects.hash(this.X.asBinder());
    }

    @Override // defpackage.ld5
    public final void j(int i, uy7 uy7Var) {
        this.X.F0(i, uy7Var.b());
    }

    @Override // defpackage.ld5
    public final void k(int i, String str, hc5 hc5Var) {
        this.X.C(i, Integer.MAX_VALUE, hc5Var == null ? null : hc5Var.b(), str);
    }

    @Override // defpackage.ld5
    public final void l(int i, zh6 zh6Var, jh6 jh6Var, boolean z, boolean z2) {
        Bundle bundleT;
        int i2 = this.Y;
        w02.L(i2 != 0);
        boolean z3 = z || !jh6Var.a(17);
        boolean z4 = z2 || !jh6Var.a(30);
        jh3 jh3Var = this.X;
        if (i2 < 2) {
            jh3Var.s0(i, zh6Var.q(jh6Var, z, true).t(i2), z3);
            return;
        }
        zh6 zh6VarQ = zh6Var.q(jh6Var, z, z2);
        if (jh3Var instanceof mb5) {
            bundleT = new Bundle();
            bundleT.putBinder(zh6.o0, new yh6(zh6VarQ));
        } else {
            bundleT = zh6VarQ.t(i2);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(xh6.d, z3);
        bundle.putBoolean(xh6.e, z4);
        jh3Var.H(i, bundleT, bundle);
    }

    @Override // defpackage.ld5
    public final void m(int i, sy7 sy7Var, boolean z, boolean z2, int i2) {
        this.X.B(i, sy7Var.a(z, z2).c(i2));
    }
}
