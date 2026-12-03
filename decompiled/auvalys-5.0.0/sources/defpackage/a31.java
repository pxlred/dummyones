package defpackage;

import android.view.TextureView;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a31 implements lh6 {
    public final /* synthetic */ b31 X;

    public a31(b31 b31Var) {
        this.X = b31Var;
    }

    @Override // defpackage.lh6
    public final void I() {
        b31 b31Var = this.X;
        q8 q8Var = b31Var.i;
        if (q8Var != null) {
            q8Var.b(Boolean.valueOf(b31Var.k));
        }
        b31Var.k = true;
    }

    @Override // defpackage.lh6
    public final void a(it9 it9Var) {
        it9Var.getClass();
        b31 b31Var = this.X;
        b31Var.h = it9Var;
        TextureView textureView = b31Var.f;
        if (textureView != null) {
            b31Var.a(textureView);
        }
    }

    @Override // defpackage.lh6
    public final void d(vf6 vf6Var) {
        vf6Var.getClass();
        eb ebVar = this.X.j;
        if (ebVar != null) {
            ebVar.a();
        }
    }
}
