package defpackage;

import android.os.ConditionVariable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a58 extends Thread {
    public final /* synthetic */ ConditionVariable X;
    public final /* synthetic */ b58 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a58(b58 b58Var, ConditionVariable conditionVariable) {
        super("ExoPlayer:SimpleCacheInit");
        this.Y = b58Var;
        this.X = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.Y) {
            this.X.open();
            this.Y.h();
            this.Y.b.getClass();
        }
    }
}
