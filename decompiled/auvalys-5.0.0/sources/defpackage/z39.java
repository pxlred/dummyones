package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z39 implements w39 {
    public final long X;
    public final /* synthetic */ a49 Y;

    public z39(a49 a49Var, long j) {
        this.Y = a49Var;
        this.X = j;
    }

    @Override // defpackage.w39
    public final qc7 C(x64 x64Var) {
        return n62.k(x(x64Var), 0L);
    }

    @Override // defpackage.w39
    public final v39 k0() {
        return ut8.i(this.Y);
    }

    @Override // defpackage.w39
    public final long x(x64 x64Var) {
        x64 x64Var2 = (x64) this.Y.v0.getValue();
        if (x64Var2 != null) {
            if (x64Var2.N()) {
                return x64Var.h0(x64Var2.R(this.X));
            }
            return 0L;
        }
        jq3.d("Tried to open context menu before the anchor was placed.");
        ju1.j();
        return 0L;
    }
}
