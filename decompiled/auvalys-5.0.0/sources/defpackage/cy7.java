package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cy7 implements Runnable {
    public final ei4 X;
    public final nh4 Y;
    public boolean Z;

    public cy7(ei4 ei4Var, nh4 nh4Var) {
        nh4Var.getClass();
        this.X = ei4Var;
        this.Y = nh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.Z) {
            return;
        }
        this.X.d(this.Y);
        this.Z = true;
    }
}
