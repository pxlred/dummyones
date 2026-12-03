package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class rz9 extends qz9 {
    public lr3 s;

    public rz9(b0a b0aVar, rz9 rz9Var) {
        super(b0aVar, rz9Var);
        this.s = null;
        this.s = rz9Var.s;
    }

    @Override // defpackage.yz9
    public b0a b() {
        return b0a.c(this.c.consumeStableInsets(), null);
    }

    @Override // defpackage.yz9
    public b0a c() {
        return b0a.c(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // defpackage.yz9
    public final lr3 l() {
        lr3 lr3Var = this.s;
        if (lr3Var != null) {
            return lr3Var;
        }
        WindowInsets windowInsets = this.c;
        lr3 lr3VarC = lr3.c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.s = lr3VarC;
        return lr3VarC;
    }

    @Override // defpackage.yz9
    public boolean s() {
        return this.c.isConsumed();
    }

    @Override // defpackage.yz9
    public void z(lr3 lr3Var) {
        this.s = lr3Var;
    }

    public rz9(b0a b0aVar, WindowInsets windowInsets) {
        super(b0aVar, windowInsets);
        this.s = null;
    }
}
