package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u00 implements Executor {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Handler Y;

    public /* synthetic */ u00(Handler handler, byte b) {
        this.X = b;
        this.Y = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.X;
        this.Y.post(runnable);
    }
}
