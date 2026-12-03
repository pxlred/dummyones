package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class tz9 extends sz9 {
    public lr3 t;
    public lr3 u;
    public lr3 v;

    public tz9(b0a b0aVar, WindowInsets windowInsets) {
        super(b0aVar, windowInsets);
        this.t = null;
        this.u = null;
        this.v = null;
    }

    @Override // defpackage.yz9
    public lr3 k() {
        lr3 lr3Var = this.u;
        if (lr3Var != null) {
            return lr3Var;
        }
        lr3 lr3VarD = lr3.d(this.c.getMandatorySystemGestureInsets());
        this.u = lr3VarD;
        return lr3VarD;
    }

    @Override // defpackage.yz9
    public lr3 m() {
        lr3 lr3Var = this.t;
        if (lr3Var != null) {
            return lr3Var;
        }
        lr3 lr3VarD = lr3.d(this.c.getSystemGestureInsets());
        this.t = lr3VarD;
        return lr3VarD;
    }

    @Override // defpackage.yz9
    public lr3 o() {
        lr3 lr3Var = this.v;
        if (lr3Var != null) {
            return lr3Var;
        }
        lr3 lr3VarD = lr3.d(this.c.getTappableElementInsets());
        this.v = lr3VarD;
        return lr3VarD;
    }

    @Override // defpackage.qz9, defpackage.yz9
    public b0a r(int i, int i2, int i3, int i4) {
        return b0a.c(this.c.inset(i, i2, i3, i4), null);
    }

    public tz9(b0a b0aVar, tz9 tz9Var) {
        super(b0aVar, tz9Var);
        this.t = null;
        this.u = null;
        this.v = null;
    }

    @Override // defpackage.rz9, defpackage.yz9
    public void z(lr3 lr3Var) {
    }
}
