package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ee7 implements Executor {
    public final /* synthetic */ Executor X;
    public final /* synthetic */ ju1 Y;

    public ee7(ExecutorService executorService, ju1 ju1Var) {
        this.X = executorService;
        this.Y = ju1Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.X.execute(runnable);
    }
}
