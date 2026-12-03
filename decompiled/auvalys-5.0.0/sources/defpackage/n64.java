package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n64 implements ge7, cm1 {
    public final zl1 X;
    public final v13 Y;
    public final ck1 Z;
    public yi8 h0;

    public n64(zl1 zl1Var, v13 v13Var) {
        this.X = zl1Var;
        this.Y = v13Var;
        this.Z = r55.h(zl1Var.f0(this));
    }

    @Override // defpackage.zl1
    public final Object E(v13 v13Var, Object obj) {
        return v13Var.l(obj, this);
    }

    @Override // defpackage.zl1
    public final zl1 K(yl1 yl1Var) {
        return bi1.C(this, yl1Var);
    }

    @Override // defpackage.ge7
    public final void b() {
        yi8 yi8Var = this.h0;
        if (yi8Var != null) {
            yi8Var.i(new ak2());
        }
        this.h0 = null;
    }

    @Override // defpackage.ge7
    public final void f() {
        yi8 yi8Var = this.h0;
        if (yi8Var != null) {
            yi8Var.i(new ak2());
        }
        this.h0 = null;
    }

    @Override // defpackage.zl1
    public final zl1 f0(zl1 zl1Var) {
        return bi1.I(this, zl1Var);
    }

    @Override // defpackage.xl1
    public final yl1 getKey() {
        return t.W0;
    }

    @Override // defpackage.ge7
    public final void i() {
        yi8 yi8Var = this.h0;
        if (yi8Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            yi8Var.j(cancellationException);
        }
        this.h0 = rr5.Y(this.Z, null, null, this.Y, 3);
    }

    @Override // defpackage.zl1
    public final xl1 k0(yl1 yl1Var) {
        return bi1.r(this, yl1Var);
    }

    @Override // defpackage.cm1
    public final void w(zl1 zl1Var, Throwable th) throws Throwable {
        dg1 dg1Var = (dg1) zl1Var.k0(dg1.Y);
        if (dg1Var != null) {
            sd0.t0(th, new r4(dg1Var, this, (byte) 26));
        }
        cm1 cm1Var = (cm1) this.X.k0(t.W0);
        if (cm1Var == null) {
            throw th;
        }
        cm1Var.w(zl1Var, th);
    }
}
