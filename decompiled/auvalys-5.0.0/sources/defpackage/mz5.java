package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mz5 implements OnBackAnimationCallback {
    public final /* synthetic */ lz5 a;

    public mz5(lz5 lz5Var) {
        this.a = lz5Var;
    }

    public final void onBackCancelled() {
        lz5 lz5Var = this.a;
        aj0 aj0Var = lz5Var.a;
        if (aj0Var == null) {
            qi0.p("This input is not added to any dispatcher.");
            return;
        }
        if (!lz5Var.b) {
            aj0Var.i0(lz5Var, null);
        }
        wt5 wt5Var = (wt5) aj0Var.Y;
        if (lz5Var.equals(wt5Var.h) && -1 == wt5Var.g) {
            tt5 tt5VarC = wt5Var.f;
            if (tt5VarC == null) {
                tt5VarC = wt5Var.c(-1);
            }
            wt5Var.f = null;
            wt5Var.g = 0;
            wt5Var.h = null;
            if (tt5VarC != null) {
                tt5VarC.a();
            }
            wt5Var.a.n(null, xt5.f);
        }
        lz5Var.b = false;
    }

    public final void onBackInvoked() {
        this.a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        rt5 rt5VarE = y32.e(backEvent);
        lz5 lz5Var = this.a;
        aj0 aj0Var = lz5Var.a;
        if (aj0Var == null) {
            qi0.p("This input is not added to any dispatcher.");
            return;
        }
        if (lz5Var.b) {
            wt5 wt5Var = (wt5) aj0Var.Y;
            if (lz5Var.equals(wt5Var.h) && -1 == wt5Var.g) {
                tt5 tt5VarC = wt5Var.f;
                if (tt5VarC == null) {
                    tt5VarC = wt5Var.c(-1);
                }
                if (tt5VarC != null) {
                    tt5VarC.c(rt5VarE);
                }
                wt5Var.a.n(null, new yt5(rt5VarE));
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        rt5 rt5VarE = y32.e(backEvent);
        lz5 lz5Var = this.a;
        aj0 aj0Var = lz5Var.a;
        if (aj0Var == null) {
            qi0.p("This input is not added to any dispatcher.");
        } else {
            if (lz5Var.b) {
                return;
            }
            aj0Var.i0(lz5Var, rt5VarE);
            lz5Var.b = true;
        }
    }
}
