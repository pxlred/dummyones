package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wy8 extends vy8 {
    public final Runnable Z;

    public wy8(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.Z = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.Z.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.Z;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(dt1.a0(runnable));
        sb.append(", ");
        sb.append(this.X);
        sb.append(", ");
        sb.append(this.Y ? "Blocking" : "Non-blocking");
        sb.append(']');
        return sb.toString();
    }
}
