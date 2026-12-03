package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d58 extends Thread {
    public final /* synthetic */ e58 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d58(e58 e58Var) {
        super("ExoPlayer:SimpleDecoder");
        this.X = e58Var;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (this.X.k());
    }
}
