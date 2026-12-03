package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p1a implements zf1, zh4 {
    public final rg X;
    public final fg1 Y;
    public boolean Z;
    public ei4 h0;
    public ce1 i0 = ah.j;

    public p1a(rg rgVar, fg1 fg1Var) {
        this.X = rgVar;
        this.Y = fg1Var;
    }

    public final void a() {
        if (!this.Z) {
            this.Z = true;
            rg rgVar = this.X;
            rgVar.getView().setTag(R.id.wrapped_composition_tag, null);
            ei4 ei4Var = this.h0;
            if (ei4Var != null) {
                ei4Var.f(this);
            }
            this.h0 = null;
            n42 n42Var = rgVar.n0;
            if (n42Var != null) {
                n42Var.Y.a();
            }
            rgVar.n0 = null;
        }
        this.Y.m();
    }

    public final void b(v13 v13Var) {
        this.X.setOnReadyForComposition(new rm8((Object) this, v13Var, (byte) 28));
    }

    @Override // defpackage.zh4
    public final void j(bi4 bi4Var, nh4 nh4Var) {
        if (nh4Var == nh4.ON_DESTROY) {
            a();
        } else {
            if (nh4Var != nh4.ON_CREATE || this.Z) {
                return;
            }
            b(this.i0);
        }
    }
}
