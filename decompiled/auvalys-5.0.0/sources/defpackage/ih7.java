package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ih7 extends x14 {
    public final y14 i0;

    public ih7(y14 y14Var) {
        this.i0 = y14Var;
    }

    @Override // defpackage.x14
    public final boolean m() {
        return false;
    }

    @Override // defpackage.x14
    public final void n(Throwable th) {
        Object objQ = l().Q();
        boolean z = objQ instanceof hd1;
        y14 y14Var = this.i0;
        if (z) {
            y14Var.u(x32.i(((hd1) objQ).a));
        } else {
            y14Var.u(dt1.q0(objQ));
        }
    }
}
