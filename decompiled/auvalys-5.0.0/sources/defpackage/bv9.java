package defpackage;

import android.view.SurfaceView;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bv9 extends SurfaceView {
    public cv9 h0;

    public final cv9 getAttachedState() {
        return this.h0;
    }

    public final void setAttachedState(cv9 cv9Var) {
        if (cv9Var == null) {
            cv9 cv9Var2 = this.h0;
            if (cv9Var2 != null) {
                getHolder().removeCallback(cv9Var2);
            }
        } else {
            getHolder().addCallback(cv9Var);
        }
        this.h0 = cv9Var;
    }
}
