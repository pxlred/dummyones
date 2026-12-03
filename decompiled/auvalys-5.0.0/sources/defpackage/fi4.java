package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fi4 implements lf7, qw1 {
    public final ei4 X;
    public final t14 Y;

    public fi4(ei4 ei4Var, t14 t14Var) {
        this.X = ei4Var;
        this.Y = t14Var;
    }

    @Override // defpackage.lf7
    public final Object a(o77 o77Var) {
        return n72.l(this.X, o77Var);
    }

    @Override // defpackage.lf7
    public final void c() {
        this.X.f(this);
    }

    @Override // defpackage.qw1
    public final void onDestroy(bi4 bi4Var) {
        this.Y.j(null);
    }

    @Override // defpackage.lf7
    public final void start() {
        this.X.a(this);
    }
}
