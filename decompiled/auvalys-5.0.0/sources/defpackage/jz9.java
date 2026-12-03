package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class jz9 extends pz9 {
    public final WindowInsets.Builder e;

    public jz9(b0a b0aVar) {
        super(b0aVar);
        WindowInsets windowInsetsB = b0aVar.b();
        this.e = windowInsetsB != null ? gp8.f(windowInsetsB) : gp8.e();
    }

    @Override // defpackage.pz9
    public b0a b() {
        a();
        b0a b0aVarC = b0a.c(this.e.build(), null);
        lr3[] lr3VarArr = this.b;
        yz9 yz9Var = b0aVarC.a;
        yz9Var.w(lr3VarArr);
        yz9Var.v(null);
        yz9Var.B(this.c);
        yz9Var.C(this.d);
        return b0aVarC;
    }

    @Override // defpackage.pz9
    public void e(lr3 lr3Var) {
        this.e.setMandatorySystemGestureInsets(lr3Var.e());
    }

    @Override // defpackage.pz9
    public void f(lr3 lr3Var) {
        this.e.setStableInsets(lr3Var.e());
    }

    @Override // defpackage.pz9
    public void g(lr3 lr3Var) {
        this.e.setSystemGestureInsets(lr3Var.e());
    }

    @Override // defpackage.pz9
    public void h(lr3 lr3Var) {
        this.e.setSystemWindowInsets(lr3Var.e());
    }

    @Override // defpackage.pz9
    public void i(lr3 lr3Var) {
        this.e.setTappableElementInsets(lr3Var.e());
    }

    public jz9() {
        this.e = gp8.e();
    }
}
