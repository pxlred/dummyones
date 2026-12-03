package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qc5 implements Executor {
    public final /* synthetic */ byte X;
    public final /* synthetic */ tc5 Y;

    public /* synthetic */ qc5(tc5 tc5Var, byte b) {
        this.X = b;
        this.Y = tc5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.X;
        tc5 tc5Var = this.Y;
        switch (b) {
            case 0:
                tc5Var.z(runnable);
                break;
            case 1:
                tc5Var.z(runnable);
                break;
            default:
                ao9.P(tc5Var.l, runnable);
                break;
        }
    }
}
