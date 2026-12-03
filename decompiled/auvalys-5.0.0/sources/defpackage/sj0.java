package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sj0 extends f3 {
    public final /* synthetic */ tj0 l0;

    public sj0(tj0 tj0Var) {
        this.l0 = tj0Var;
    }

    @Override // defpackage.f3
    public final String g() {
        qj0 qj0Var = (qj0) this.l0.X.get();
        if (qj0Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + qj0Var.a + "]";
    }
}
