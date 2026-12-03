package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fq9 implements yd9 {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ Handler b;
    public final /* synthetic */ dt0 c;
    public final /* synthetic */ dq9 d;
    public final /* synthetic */ ad7 e;
    public final /* synthetic */ HandlerThread f;

    public fq9(AtomicBoolean atomicBoolean, Handler handler, dt0 dt0Var, dq9 dq9Var, ad7 ad7Var, HandlerThread handlerThread) {
        this.a = atomicBoolean;
        this.b = handler;
        this.c = dt0Var;
        this.d = dq9Var;
        this.e = ad7Var;
        this.f = handlerThread;
    }

    @Override // defpackage.yd9
    public final void b(yf1 yf1Var, lm2 lm2Var) {
        yf1Var.getClass();
        iq9.b(this.a, this.b, this.c, this.e, this.f, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable] */
    @Override // defpackage.yd9
    public final void c(yf1 yf1Var, lm2 lm2Var, gm2 gm2Var) {
        yf1Var.getClass();
        Log.w("AuvalysCutout", "video cut-out: reading failed", gm2Var);
        AtomicBoolean atomicBoolean = this.a;
        Handler handler = this.b;
        dt0 dt0Var = this.c;
        ad7 ad7Var = this.e;
        HandlerThread handlerThread = this.f;
        ?? r6 = this.d.O;
        iq9.b(atomicBoolean, handler, dt0Var, ad7Var, handlerThread, r6 == 0 ? gm2Var : r6);
    }
}
