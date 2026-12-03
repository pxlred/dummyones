package defpackage;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aq1 implements me9 {
    public final pe9 a;
    public final cl3 b;
    public final int c;

    public aq1(pe9 pe9Var, cl3 cl3Var, int i) {
        this.a = pe9Var;
        this.b = cl3Var;
        this.c = i;
        if (i > 0) {
            return;
        }
        qi0.n("durationMillis must be > 0.");
        throw null;
    }

    @Override // defpackage.me9
    public final void a() {
        pe9 pe9Var = this.a;
        Drawable drawable = pe9Var.getDrawable();
        cl3 cl3Var = this.b;
        ti3 ti3VarA = cl3Var.a();
        boolean z = cl3Var instanceof lr8;
        wp1 wp1Var = new wp1(drawable, ti3VarA != null ? q42.k(ti3VarA, pe9Var.getView().getResources()) : null, cl3Var.b().p, this.c, (z && ((lr8) cl3Var).g) ? false : true);
        if (z) {
            pe9Var.onSuccess(q42.l(wp1Var));
        } else if (cl3Var instanceof pi2) {
            pe9Var.onError(q42.l(wp1Var));
        } else {
            k91.d();
        }
    }
}
