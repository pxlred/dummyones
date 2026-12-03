package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class c02 extends kl5 {
    public final int s0 = zv5.e(this);
    public kl5 t0;

    @Override // defpackage.kl5
    public final void h1() {
        super.h1();
        for (kl5 kl5Var = this.t0; kl5Var != null; kl5Var = kl5Var.j0) {
            kl5Var.q1(this.l0);
            if (!kl5Var.r0) {
                kl5Var.h1();
            }
        }
    }

    @Override // defpackage.kl5
    public final void i1() {
        for (kl5 kl5Var = this.t0; kl5Var != null; kl5Var = kl5Var.j0) {
            kl5Var.i1();
        }
        super.i1();
    }

    @Override // defpackage.kl5
    public final void m1() {
        super.m1();
        for (kl5 kl5Var = this.t0; kl5Var != null; kl5Var = kl5Var.j0) {
            kl5Var.m1();
        }
    }

    @Override // defpackage.kl5
    public final void n1() {
        for (kl5 kl5Var = this.t0; kl5Var != null; kl5Var = kl5Var.j0) {
            kl5Var.n1();
        }
        super.n1();
    }

    @Override // defpackage.kl5
    public final void o1() {
        super.o1();
        for (kl5 kl5Var = this.t0; kl5Var != null; kl5Var = kl5Var.j0) {
            kl5Var.o1();
        }
    }

    @Override // defpackage.kl5
    public final void p1(kl5 kl5Var) {
        this.X = kl5Var;
        for (kl5 kl5Var2 = this.t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
            kl5Var2.p1(kl5Var);
        }
    }

    @Override // defpackage.kl5
    public final void q1(yv5 yv5Var) {
        this.l0 = yv5Var;
        for (kl5 kl5Var = this.t0; kl5Var != null; kl5Var = kl5Var.j0) {
            kl5Var.q1(yv5Var);
        }
    }

    public final b02 r1(b02 b02Var) {
        kl5 kl5Var = ((kl5) b02Var).X;
        if (kl5Var != b02Var) {
            kl5 kl5Var2 = b02Var instanceof kl5 ? (kl5) b02Var : null;
            kl5 kl5Var3 = kl5Var2 != null ? kl5Var2.i0 : null;
            if (kl5Var != this.X || !tt3.o0(kl5Var3, this)) {
                qi0.p("Cannot delegate to an already delegated node");
                return null;
            }
        } else {
            if (kl5Var.r0) {
                gq3.b("Cannot delegate to an already attached node");
            }
            kl5Var.p1(this.X);
            int i = this.Z;
            int iF = zv5.f(kl5Var);
            kl5Var.Z = iF;
            int i2 = this.Z;
            int i3 = iF & 2;
            if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof h74)) {
                gq3.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + kl5Var);
            }
            kl5Var.j0 = this.t0;
            this.t0 = kl5Var;
            kl5Var.i0 = this;
            t1(iF | this.Z, false);
            if (this.r0) {
                if (i3 == 0 || (i & 2) != 0) {
                    q1(this.l0);
                } else {
                    go0 go0Var = eh9.A0(this).J0;
                    this.X.q1(null);
                    go0Var.m();
                }
                kl5Var.h1();
                kl5Var.n1();
                if (!kl5Var.r0) {
                    gq3.b("autoInvalidateInsertedNode called on unattached node");
                }
                zv5.a(kl5Var, -1, 1);
            }
        }
        return b02Var;
    }

    public final void s1(b02 b02Var) {
        kl5 kl5Var = null;
        for (kl5 kl5Var2 = this.t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
            if (kl5Var2 == b02Var) {
                boolean z = kl5Var2.r0;
                if (z) {
                    hq5 hq5Var = zv5.a;
                    if (!z) {
                        gq3.b("autoInvalidateRemovedNode called on unattached node");
                    }
                    zv5.a(kl5Var2, -1, 2);
                    kl5Var2.o1();
                    kl5Var2.i1();
                }
                kl5Var2.p1(kl5Var2);
                kl5Var2.h0 = 0;
                kl5 kl5Var3 = kl5Var2.j0;
                if (kl5Var == null) {
                    this.t0 = kl5Var3;
                } else {
                    kl5Var.j0 = kl5Var3;
                }
                kl5Var2.j0 = null;
                kl5Var2.i0 = null;
                int i = this.Z;
                int iF = zv5.f(this);
                t1(iF, true);
                if (this.r0 && (i & 2) != 0 && (iF & 2) == 0) {
                    go0 go0Var = eh9.A0(this).J0;
                    this.X.q1(null);
                    go0Var.m();
                    return;
                }
                return;
            }
            kl5Var = kl5Var2;
        }
        ju1.n("Could not find delegate: ", b02Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void t1(int i, boolean z) {
        kl5 kl5Var;
        int i2 = this.Z;
        this.Z = i;
        if (i2 != i) {
            kl5 kl5Var2 = this.X;
            if (kl5Var2 == this) {
                this.h0 = i;
            }
            boolean z2 = this.r0;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i |= r2.Z;
                    r2.Z = i;
                    if (r2 == kl5Var2) {
                        break;
                    } else {
                        r2 = r2.i0;
                    }
                }
                if (z && r2 == kl5Var2) {
                    i = zv5.f(kl5Var2);
                    kl5Var2.Z = i;
                }
                int i3 = i | ((r2 == 0 || (kl5Var = r2.j0) == null) ? 0 : kl5Var.h0);
                for (kl5 kl5Var3 = r2; kl5Var3 != null; kl5Var3 = kl5Var3.i0) {
                    i3 |= kl5Var3.Z;
                    kl5Var3.h0 = i3;
                }
            }
        }
    }
}
