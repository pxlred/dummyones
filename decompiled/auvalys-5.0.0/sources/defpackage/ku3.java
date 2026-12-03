package defpackage;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ku3 extends x14 {
    public static final /* synthetic */ long j0 = vt.a.objectFieldOffset(ku3.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile;
    public final w14 i0;

    public ku3(w14 w14Var) {
        this.i0 = w14Var;
    }

    @Override // defpackage.x14
    public final boolean m() {
        return true;
    }

    @Override // defpackage.x14
    public final void n(Throwable th) throws NoSuchAlgorithmException, IOException {
        if (vt.a.compareAndSwapInt(this, j0, 0, 1)) {
            this.i0.b(th);
        }
    }
}
