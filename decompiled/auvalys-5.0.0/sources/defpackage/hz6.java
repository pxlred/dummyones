package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hz6 implements vc9 {
    public final hn7 a;
    public final hn7 b;
    public final g32 c = new g32();
    public final AtomicReference d = new AtomicReference(gz6.X);

    public hz6(hn7 hn7Var) {
        this.a = hn7Var;
        this.b = hn7Var;
    }

    @Override // defpackage.vc9
    public final void a(long j, int i, int i2, int i3, uc9 uc9Var) {
        h().a(j, i, i2, i3, uc9Var);
        AtomicReference atomicReference = this.d;
        if (atomicReference.get() == gz6.Y) {
            this.b.q(false);
            atomicReference.set(gz6.Z);
        }
    }

    @Override // defpackage.vc9
    public final void b(i86 i86Var, int i, int i2) {
        h().b(i86Var, i, i2);
    }

    @Override // defpackage.vc9
    public final int c(wr1 wr1Var, int i, boolean z) {
        return h().c(wr1Var, i, z);
    }

    @Override // defpackage.vc9
    public final void e(int i, i86 i86Var) {
        h().e(i, i86Var);
    }

    @Override // defpackage.vc9
    public final int f(wr1 wr1Var, int i, boolean z) {
        return h().f(wr1Var, i, z);
    }

    @Override // defpackage.vc9
    public final void g(jx2 jx2Var) {
        this.a.g(jx2Var);
    }

    public final vc9 h() {
        return this.d.get() == gz6.Z ? this.c : this.b;
    }

    @Override // defpackage.vc9
    public final void d(long j) {
    }
}
