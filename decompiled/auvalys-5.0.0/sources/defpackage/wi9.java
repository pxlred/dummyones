package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wi9 extends bm1 {
    public static final wi9 Z = new wi9();

    @Override // defpackage.bm1
    public final void C0(zl1 zl1Var, Runnable runnable) {
        e2a e2aVar = (e2a) zl1Var.k0(e2a.Z);
        if (e2aVar != null) {
            e2aVar.Y = true;
        } else {
            w57.p("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // defpackage.bm1
    public final bm1 F0(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.bm1
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
