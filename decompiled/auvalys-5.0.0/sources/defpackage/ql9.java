package defpackage;

import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ql9 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public final /* synthetic */ rl9 j0;
    public boolean k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql9(ek1 ek1Var, rl9 rl9Var, boolean z) {
        super(2, ek1Var);
        this.j0 = rl9Var;
        this.k0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws InterruptedException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((ql9) o(ek1Var, im1Var)).q(dj9Var);
            default:
                ((ql9) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        rl9 rl9Var = this.j0;
        switch (b) {
            case 0:
                return new ql9(ek1Var, rl9Var);
            default:
                return new ql9(ek1Var, rl9Var, this.k0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t90
    public final Object q(Object obj) throws InterruptedException {
        ed1 ed1Var;
        boolean zIsTerminated;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z = this.k0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "Closing " + this.j0);
                }
                nl9 nl9Var = this.j0.a;
                if (nl9Var.e.a()) {
                    qo0 qo0VarA = nl9Var.a();
                    if (qo0VarA instanceof AutoCloseable) {
                        qo0VarA.close();
                    } else {
                        if (!(qo0VarA instanceof ExecutorService)) {
                            w57.a();
                            return null;
                        }
                        ExecutorService executorService = (ExecutorService) qo0VarA;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z2 = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z2) {
                                        executorService.shutdownNow();
                                        z2 = true;
                                    }
                                }
                            }
                            if (z2) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                    sq0 sq0Var = nl9Var.b;
                    synchronized (sq0Var.b) {
                        try {
                            if (tt3.o0(sq0Var.e, qo0VarA)) {
                                dp0 dp0Var = sq0Var.g;
                                dp0 dp0Var2 = dp0.X;
                                boolean z3 = dp0Var == dp0Var2;
                                if (!z3) {
                                    sq0Var.c(dp0.Z, null);
                                    sq0Var.c(dp0Var2, null);
                                }
                                if (z3) {
                                    sq0Var.e = null;
                                    sq0Var.f = null;
                                } else {
                                    sq0Var.f = qo0VarA;
                                }
                                sq0Var.g = dp0Var2;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                qm9 qm9Var = (qm9) this.j0.i.getValue();
                synchronized (qm9Var.e) {
                    try {
                        ed1Var = qm9Var.i;
                        if (ed1Var == null) {
                            qz1 qz1Var = qm9Var.f;
                            if (qz1Var != null) {
                                qz1Var.j(null);
                            }
                            qm9Var.c.f();
                            qm9Var.h = null;
                            ed1Var = new ed1();
                            qm9Var.i = ed1Var;
                            qm9Var.e();
                        } else if (o32.P(5, "CXCP")) {
                            Log.w("CXCP", "UseCaseSurfaceManager is already stopping!");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.k0 = true;
                if (ed1Var.g(this) == jm1Var) {
                    return jm1Var;
                }
                return dj9.a;
            default:
                x32.R(obj);
                if (!this.j0.h.b()) {
                    qo0 qo0VarA2 = this.j0.a.a();
                    boolean z4 = this.k0;
                    nk0 nk0Var = qo0VarA2.i0;
                    synchronized (nk0Var.r) {
                        nk0Var.s = z4;
                    }
                } else if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "UseCaseCamera is closed before setActiveResumeMode, skipping setup.");
                }
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql9(ek1 ek1Var, rl9 rl9Var) {
        super(2, ek1Var);
        this.j0 = rl9Var;
    }
}
