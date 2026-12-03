package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ko7 implements zh4, AutoCloseable {
    public final String X;
    public final jo7 Y;
    public boolean Z;

    public ko7(String str, jo7 jo7Var) {
        this.X = str;
        this.Y = jo7Var;
    }

    public final void d(ya4 ya4Var, ei4 ei4Var) {
        ya4Var.getClass();
        ei4Var.getClass();
        if (this.Z) {
            qi0.p("Already attached to lifecycleOwner");
            return;
        }
        this.Z = true;
        ei4Var.a(this);
        ya4Var.O(this.X, (nd1) this.Y.a.i0);
    }

    @Override // defpackage.zh4
    public final void j(bi4 bi4Var, nh4 nh4Var) {
        if (nh4Var == nh4.ON_DESTROY) {
            this.Z = false;
            bi4Var.g().f(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
