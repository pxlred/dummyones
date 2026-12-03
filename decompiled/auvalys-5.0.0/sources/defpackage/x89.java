package defpackage;

import android.os.Handler;
import android.util.Log;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x89 {
    public final im1 a;
    public final im1 b;
    public final bm1 c;
    public final bm1 d;
    public final bm1 e;
    public final sw8 f;
    public final sw8 g;

    public x89(im1 im1Var, im1 im1Var2, Executor executor, bm1 bm1Var, Executor executor2, bm1 bm1Var2, Executor executor3, bm1 bm1Var3, f13 f13Var, w78 w78Var) {
        im1Var.getClass();
        im1Var2.getClass();
        this.a = im1Var;
        this.b = im1Var2;
        this.c = bm1Var;
        this.d = bm1Var2;
        this.e = bm1Var3;
        this.f = new sw8(new u50(f13Var, (byte) 24));
        this.g = new sw8(new qg8((Object) w78Var, (byte) 13));
    }

    public final Handler a() {
        return (Handler) this.f.getValue();
    }

    public final Object b(long j, h13 h13Var) {
        try {
            return y06.f0(this.c, new lu0(this, h13Var, j, (ek1) null));
        } catch (InterruptedException e) {
            Log.i("CXCP", "runBlockingCheckedOrNull cancelled by thread interruption", e);
            return null;
        }
    }
}
