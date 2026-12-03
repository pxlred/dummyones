package defpackage;

import android.view.Choreographer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zl implements Choreographer.FrameCallback {
    public final /* synthetic */ dt0 X;
    public final /* synthetic */ h13 Y;

    public zl(dt0 dt0Var, am amVar, h13 h13Var) {
        this.X = dt0Var;
        this.Y = h13Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object tg7Var;
        try {
            tg7Var = this.Y.b(Long.valueOf(j));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        this.X.u(tg7Var);
    }
}
