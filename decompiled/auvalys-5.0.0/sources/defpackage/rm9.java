package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rm9 {
    public final ck1 a;
    public final sx7 b;
    public final ThreadLocal c;
    public final fg d;
    public final ck1 e;

    public rm9(ck1 ck1Var, Executor executor, bm1 bm1Var) {
        executor.getClass();
        this.a = ck1Var;
        new Handler(Looper.getMainLooper());
        this.b = new sx7(executor);
        this.c = new ThreadLocal();
        fg fgVar = new fg(this, (byte) 3);
        this.d = fgVar;
        this.e = r55.h(ck1Var.X.f0(ur8.a()).f0(q42.v(fgVar)));
    }
}
