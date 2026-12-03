package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dl2 implements Executor {
    public final /* synthetic */ byte X;
    public final /* synthetic */ dx8 Y;

    public /* synthetic */ dl2(dx8 dx8Var, byte b) {
        this.X = b;
        this.Y = dx8Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.X;
        this.Y.f(runnable);
    }
}
