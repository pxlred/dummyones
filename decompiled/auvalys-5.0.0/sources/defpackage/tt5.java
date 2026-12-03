package defpackage;

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class tt5 {
    public t32 a;
    public boolean b;
    public aj0 c;

    public abstract void a();

    public abstract void b();

    public abstract void c(rt5 rt5Var);

    public abstract void d(rt5 rt5Var);

    public final void e() {
        aj0 aj0Var = this.c;
        if (aj0Var == null || !((LinkedHashSet) aj0Var.Z).remove(this)) {
            return;
        }
        wt5 wt5Var = (wt5) aj0Var.Y;
        if (equals(wt5Var.f)) {
            if (wt5Var.g == -1) {
                a();
            }
            wt5Var.f = null;
            wt5Var.g = 0;
            wt5Var.h = null;
        }
        wt5Var.d.remove(this);
        wt5Var.e.remove(this);
        this.c = null;
        wt5Var.b();
    }

    public final void f(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        aj0 aj0Var = this.c;
        if (aj0Var != null) {
            ((wt5) aj0Var.Y).b();
        }
    }
}
