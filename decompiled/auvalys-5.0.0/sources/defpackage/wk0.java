package defpackage;

import android.hardware.camera2.CameraManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wk0 implements AutoCloseable {
    public final x89 X;
    public final String Y;
    public final CameraManager Z;
    public final ck1 h0;
    public final ky i0;
    public final sj8 j0;
    public final y67 k0;
    public final f28 l0;
    public final w67 m0;
    public final pj0 n0;
    public final yi8 o0;

    public wk0(a07 a07Var, x89 x89Var, String str, t14 t14Var) {
        a07Var.getClass();
        str.getClass();
        this.X = x89Var;
        this.Y = str;
        this.Z = (CameraManager) a07Var.get();
        ck1 ck1VarH = r55.h(bi1.I(new tr8(t14Var), bi1.I(x89Var.e, new em1("CXCP-CameraStatusMonitor"))));
        this.h0 = ck1VarH;
        this.i0 = rw.t(false);
        sj8 sj8VarK = k75.k(fr0.a);
        this.j0 = sj8VarK;
        this.k0 = s22.k(sj8VarK);
        ek1 ek1Var = null;
        f28 f28VarT = eh9.t(0, 7, null);
        this.l0 = f28VarT;
        this.m0 = new w67(f28VarT, null);
        this.n0 = new pj0(new k0((Object) this, ek1Var, (byte) 19), de2.X, -2, xf0.X);
        this.o0 = rr5.Y(ck1VarH, null, null, new j9(this, ek1Var, (byte) 3), 3);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.i0.a()) {
            this.o0.j(null);
            r55.B(this.h0, null);
        }
    }
}
