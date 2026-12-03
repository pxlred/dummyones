package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aj2 extends bj2 {
    public final Runnable Z;

    public aj2(long j, Runnable runnable) {
        super(j);
        this.Z = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.Z.run();
    }

    @Override // defpackage.bj2
    public final String toString() {
        return super.toString() + this.Z;
    }
}
