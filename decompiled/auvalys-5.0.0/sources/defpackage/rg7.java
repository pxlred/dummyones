package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class rg7 extends t90 {
    public rg7(ek1 ek1Var) {
        super(ek1Var);
        if (ek1Var == null || ek1Var.z() == de2.X) {
            return;
        }
        qi0.n("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.ek1
    public final zl1 z() {
        return de2.X;
    }
}
