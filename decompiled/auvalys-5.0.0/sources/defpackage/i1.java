package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i1 implements Runnable {
    public final p1 X;
    public final tk4 Y;

    public i1(p1 p1Var, tk4 tk4Var) {
        this.X = p1Var;
        this.Y = tk4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.X.X != this) {
            return;
        }
        if (p1.j0.t0(this.X, this, p1.h(this.Y))) {
            p1.e(this.X, false);
        }
    }
}
