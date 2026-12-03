package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fm5 extends l1 implements Runnable {
    public final Runnable l0;

    public fm5(Runnable runnable) {
        runnable.getClass();
        this.l0 = runnable;
    }

    @Override // defpackage.p1
    public final String i() {
        return "task=[" + this.l0 + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.l0.run();
        } catch (Throwable th) {
            l(th);
            throw th;
        }
    }
}
