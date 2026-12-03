package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sz1 extends bm1 {
    public static final /* synthetic */ long i0 = vt.a.objectFieldOffset(sz1.class.getDeclaredField("h0"));
    public final bm1 Z;
    public volatile /* synthetic */ int h0 = 1;

    public sz1(bm1 bm1Var) {
        this.Z = bm1Var;
    }

    @Override // defpackage.bm1
    public final void C0(zl1 zl1Var, Runnable runnable) {
        G0().C0(zl1Var, runnable);
    }

    @Override // defpackage.bm1
    public final void D0(zl1 zl1Var, Runnable runnable) throws p32 {
        G0().D0(zl1Var, runnable);
    }

    @Override // defpackage.bm1
    public final boolean E0(zl1 zl1Var) {
        return G0().E0(zl1Var);
    }

    @Override // defpackage.bm1
    public final bm1 F0(int i) {
        return G0().F0(i);
    }

    public final bm1 G0() {
        return vt.a.getIntVolatile(this, i0) == 1 ? w32.b : this.Z;
    }

    @Override // defpackage.bm1
    public final String toString() {
        return "DeferredDispatchCoroutineDispatcher(delegate=" + this.Z + ")";
    }
}
