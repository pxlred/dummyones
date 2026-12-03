package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hj3 extends qx2 {
    public final /* synthetic */ byte h0 = 1;
    public final Object i0;

    public hj3(nk3 nk3Var, ij3 ij3Var) {
        super(nk3Var);
        this.i0 = new WeakReference(ij3Var);
        d(new gj3(this, (byte) 0));
    }

    @Override // defpackage.qx2, defpackage.ll3, java.lang.AutoCloseable
    public void close() {
        switch (this.h0) {
            case 1:
                if (!((AtomicBoolean) this.i0).getAndSet(true)) {
                    super.close();
                    break;
                }
                break;
            default:
                super.close();
                break;
        }
    }

    public hj3(nk3 nk3Var) {
        super(nk3Var);
        this.i0 = new AtomicBoolean(false);
    }
}
