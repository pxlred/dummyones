package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg implements Executor {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ fg(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                rg rgVarM69getOutOfFrameExecutor = ((rg) obj).m69getOutOfFrameExecutor();
                if (rgVarM69getOutOfFrameExecutor != null) {
                    rgVarM69getOutOfFrameExecutor.D(new de(0, runnable, Runnable.class, "run", "run()V", 0, (byte) 2));
                    break;
                }
                break;
            case 1:
                ao9.P(((fa5) obj).l0, runnable);
                break;
            case 2:
                ao9.P(((ed5) obj).h0, runnable);
                break;
            default:
                rm9 rm9Var = (rm9) obj;
                rm9Var.b.execute(new vl5((Object) rm9Var, (Object) runnable, (byte) 20));
                break;
        }
    }
}
