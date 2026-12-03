package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class we1 extends z3 {
    public final im1 c;
    public v13 d;
    public hg0 e;
    public yi8 f;
    public boolean g;

    public we1(im1 im1Var, au6 au6Var) {
        super(au6Var);
        this.c = im1Var;
        this.d = new vl(2, null, (byte) 4);
    }

    @Override // defpackage.z3
    public final void g() {
        hg0 hg0Var = this.e;
        if (hg0Var != null) {
            hg0Var.e(new CancellationException("onBack cancelled"), true);
        }
        yi8 yi8Var = this.f;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.e = null;
        this.f = null;
        this.g = false;
    }

    @Override // defpackage.z3
    public final void h() {
        if (this.e != null && !this.g) {
            g();
        }
        ek1 ek1Var = null;
        if (this.e == null) {
            this.g = false;
            this.e = rr5.c(-2, xf0.X, null, 4);
            this.f = rr5.Y(this.c, null, null, new k0((Object) this, ek1Var, (byte) 28), 3);
        }
        hg0 hg0Var = this.e;
        if (hg0Var != null) {
            hg0Var.d(null);
        }
        this.g = false;
    }

    @Override // defpackage.z3
    public final void i(y70 y70Var) {
        hg0 hg0Var = this.e;
        if (hg0Var != null) {
            hg0Var.b(y70Var);
        }
    }

    @Override // defpackage.z3
    public final void j() {
        g();
        if (super.f()) {
            this.g = true;
            this.e = rr5.c(-2, xf0.X, null, 4);
            this.f = rr5.Y(this.c, null, null, new k0((Object) this, (ek1) null, (byte) 28), 3);
        }
    }

    @Override // defpackage.z3
    public final void l(boolean z) {
        yi8 yi8Var;
        if (!z && super.f() && (yi8Var = this.f) != null && !yi8Var.d()) {
            g();
        }
        super.l(z);
    }
}
