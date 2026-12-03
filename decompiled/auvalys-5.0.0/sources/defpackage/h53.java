package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h53 extends yq5 {
    @Override // defpackage.yq5
    public final yq5 C(h13 h13Var, h13 h13Var2) {
        return (yq5) ((z88) g98.b(new mi0(new z8(h13Var, h13Var2, (byte) 21), (byte) 16)));
    }

    @Override // defpackage.yq5, defpackage.z88
    public final void c() {
        synchronized (g98.c) {
            o();
        }
    }

    @Override // defpackage.yq5, defpackage.z88
    public final void k() {
        sd0.u0();
        throw null;
    }

    @Override // defpackage.yq5, defpackage.z88
    public final void l() {
        sd0.u0();
        throw null;
    }

    @Override // defpackage.yq5, defpackage.z88
    public final void m() {
        g98.c();
    }

    @Override // defpackage.yq5, defpackage.z88
    public final z88 u(h13 h13Var) {
        return (x67) ((z88) g98.b(new mi0(new g53(h13Var, (byte) 0), (byte) 16)));
    }

    @Override // defpackage.yq5
    public final o42 w() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
