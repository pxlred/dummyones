package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ew5 extends b1 implements t14 {
    public static final ew5 Y = new ew5(u02.t0);

    @Override // defpackage.t14
    public final CancellationException B() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.t14
    public final boolean d() {
        return true;
    }

    @Override // defpackage.t14
    public final ka4 g0() {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.t14
    public final boolean isCancelled() {
        return false;
    }

    @Override // defpackage.t14
    public final m42 n0(h13 h13Var) {
        return gw5.X;
    }

    @Override // defpackage.t14
    public final fy0 s(g24 g24Var) {
        return gw5.X;
    }

    @Override // defpackage.t14
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.t14
    public final Object x0(fk1 fk1Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.t14
    public final m42 y(boolean z, boolean z2, w14 w14Var) {
        return gw5.X;
    }

    @Override // defpackage.t14
    public final void j(CancellationException cancellationException) {
    }
}
