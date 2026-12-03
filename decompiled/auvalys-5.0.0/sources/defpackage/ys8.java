package defpackage;

import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ys8 implements hx {
    public final /* synthetic */ at8 X;
    public final /* synthetic */ zs8 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ a40 h0;
    public final /* synthetic */ a40 i0;

    public /* synthetic */ ys8(at8 at8Var, zs8 zs8Var, int i, a40 a40Var, a40 a40Var2) {
        this.X = at8Var;
        this.Y = zs8Var;
        this.Z = i;
        this.h0 = a40Var;
        this.i0 = a40Var2;
    }

    @Override // defpackage.hx
    /* renamed from: apply */
    public final tk4 mo73apply(Object obj) {
        zs8 zs8Var = this.Y;
        Surface surface = (Surface) obj;
        at8 at8Var = this.X;
        at8Var.getClass();
        surface.getClass();
        try {
            zs8Var.d();
            it8 it8Var = new it8(surface, this.Z, at8Var.g.a, this.h0, this.i0);
            it8Var.o0.Y.a(new ws8(zs8Var, (byte) 1), a32.a());
            d6.w("Consumer can only be linked once.", zs8Var.q == null);
            zs8Var.q = it8Var;
            return r55.W(it8Var);
        } catch (nz1 e) {
            return new sl3(e, (byte) 1);
        }
    }
}
