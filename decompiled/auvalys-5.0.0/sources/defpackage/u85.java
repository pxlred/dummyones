package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u85 extends r81 {
    public final /* synthetic */ oc5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u85(oc5 oc5Var) {
        super(oc5Var);
        this.k0 = oc5Var;
    }

    @Override // defpackage.r81
    public final te5 u() {
        oc5 oc5Var = this.k0;
        q85 q85Var = oc5Var.j0;
        if (q85Var == null) {
            qi0.p("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            return null;
        }
        if (q85Var != oc5Var.Z) {
            return q85Var.d;
        }
        t85 t85Var = (t85) this.X;
        t85Var.getClass();
        return new te5(t85Var.getCurrentBrowserInfo());
    }
}
