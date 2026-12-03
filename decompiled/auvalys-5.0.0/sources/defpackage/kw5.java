package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kw5 implements me9 {
    public final pe9 a;
    public final cl3 b;

    public kw5(pe9 pe9Var, cl3 cl3Var) {
        this.a = pe9Var;
        this.b = cl3Var;
    }

    @Override // defpackage.me9
    public final void a() {
        cl3 cl3Var = this.b;
        boolean z = cl3Var instanceof lr8;
        pe9 pe9Var = this.a;
        if (z) {
            pe9Var.onSuccess(((lr8) cl3Var).a);
        } else if (cl3Var instanceof pi2) {
            pe9Var.onError(((pi2) cl3Var).a);
        } else {
            k91.d();
        }
    }
}
