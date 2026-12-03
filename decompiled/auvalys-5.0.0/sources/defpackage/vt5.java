package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class vt5 {
    public aj0 a;
    public boolean b;

    public final void a() {
        aj0 aj0Var = this.a;
        if (aj0Var == null) {
            qi0.p("This input is not added to any dispatcher.");
            return;
        }
        if (!this.b) {
            aj0Var.i0(this, null);
        }
        wt5 wt5Var = (wt5) aj0Var.Y;
        dp5 dp5Var = (dp5) aj0Var.X;
        if (equals(wt5Var.h) && -1 == wt5Var.g) {
            tt5 tt5VarC = wt5Var.f;
            if (tt5VarC == null) {
                tt5VarC = wt5Var.c(-1);
            }
            wt5Var.f = null;
            wt5Var.g = 0;
            wt5Var.h = null;
            if (tt5VarC == null) {
                ((sz5) dp5Var.Y).a.run();
            } else {
                tt5VarC.b();
            }
            wt5Var.a.n(null, xt5.f);
        }
        this.b = false;
    }

    public void b(boolean z) {
    }
}
