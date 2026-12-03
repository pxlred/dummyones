package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e17 implements j42 {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ aj3 b;
    public final /* synthetic */ ExecutorService c;
    public final /* synthetic */ ad7 d;
    public final /* synthetic */ lv6 e;
    public final /* synthetic */ zq5 f;

    public e17(AtomicBoolean atomicBoolean, k42 k42Var, aj3 aj3Var, ExecutorService executorService, ad7 ad7Var, lv6 lv6Var, zq5 zq5Var) {
        this.a = atomicBoolean;
        this.b = aj3Var;
        this.c = executorService;
        this.d = ad7Var;
        this.e = lv6Var;
        this.f = zq5Var;
    }

    @Override // defpackage.j42
    public final void a() {
        this.a.set(true);
        try {
            yv6 yv6Var = (yv6) this.d.X;
            if (yv6Var != null) {
                yv6Var.c(this.e, this.b);
            }
        } catch (Throwable unused) {
        }
        aj3 aj3Var = this.b;
        synchronized (aj3Var.u) {
            try {
                dj3 dj3Var = aj3Var.v;
                if (dj3Var != null) {
                    dj3Var.i(null, null);
                }
                if (aj3Var.x != null) {
                    aj3Var.d = 2;
                    aj3Var.q();
                }
                aj3Var.w = null;
                aj3Var.x = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.shutdown();
        this.f.setValue(null);
    }
}
