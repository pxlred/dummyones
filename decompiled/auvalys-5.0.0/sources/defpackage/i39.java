package defpackage;

import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i39 extends g89 {
    public cd9 h0;
    public ep5 i0;
    public my2 j0;
    public final z33 k0;

    public i39(z33 z33Var, ar9 ar9Var) {
        super(ar9Var);
        this.k0 = z33Var;
    }

    @Override // defpackage.g89
    public final synchronized void b() {
        cd9 cd9Var = this.h0;
        cd9Var.getClass();
        cd9Var.y();
        super.b();
    }

    @Override // defpackage.g89
    public final int d() {
        int size;
        cd9 cd9Var = this.h0;
        cd9Var.getClass();
        synchronized (cd9Var) {
            size = ((ArrayDeque) cd9Var.j0).size();
        }
        return size;
    }

    @Override // defpackage.g89
    public final void f(final int i, final long j) {
        final my2 my2Var = this.j0;
        my2Var.getClass();
        this.i0.getClass();
        this.X.f(new zq9() { // from class: h39
            @Override // defpackage.zq9
            public final void run() {
                i39 i39Var = this.a;
                int i2 = i;
                my2 my2Var2 = my2Var;
                long j2 = j;
                jx2 jx2Var = my2Var2.a;
                h43 h43Var = new h43(i2, -1, jx2Var.v, jx2Var.w);
                cd9 cd9Var = i39Var.h0;
                cd9Var.getClass();
                cd9Var.q(h43Var, j2);
                LinkedHashMap linkedHashMap = et1.a;
                synchronized (et1.class) {
                }
            }
        }, true);
    }

    @Override // defpackage.e43
    public final void j() {
        this.h0.getClass();
        cd9 cd9Var = this.h0;
        Objects.requireNonNull(cd9Var);
        this.X.f(new cz1(cd9Var, (byte) 2), true);
    }

    @Override // defpackage.g89
    public final void k(my2 my2Var, boolean z) {
        this.j0 = my2Var;
    }

    @Override // defpackage.e43
    public final void l(h43 h43Var) {
        this.X.f(new lv0(this, h43Var, (byte) 5), true);
    }

    @Override // defpackage.g89
    public final void m(ep5 ep5Var) {
        this.i0 = ep5Var;
    }

    @Override // defpackage.g89
    public final void n(tx1 tx1Var) {
        this.h0 = new cd9(this.k0, tx1Var, this.X);
    }
}
