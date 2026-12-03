package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qe1 extends ClickableSpan {
    public final nj4 X;

    public qe1(nj4 nj4Var) {
        this.X = nj4Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        nj4 nj4Var = this.X;
        tc tcVarA = nj4Var.a();
        if (tcVarA != null) {
            tcVarA.k(nj4Var);
        }
    }
}
