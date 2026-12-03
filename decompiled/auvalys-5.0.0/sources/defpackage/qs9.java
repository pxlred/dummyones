package defpackage;

import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qs9 implements lh6 {
    public final /* synthetic */ im1 X;
    public final /* synthetic */ um Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ fc5 h0;
    public final /* synthetic */ b86 i0;
    public final /* synthetic */ zq5 j0;
    public final /* synthetic */ Context k0;

    public qs9(im1 im1Var, um umVar, zq5 zq5Var, fc5 fc5Var, b86 b86Var, zq5 zq5Var2, Context context) {
        this.X = im1Var;
        this.Y = umVar;
        this.Z = zq5Var;
        this.h0 = fc5Var;
        this.i0 = b86Var;
        this.j0 = zq5Var2;
        this.k0 = context;
    }

    @Override // defpackage.lh6
    public final void I() {
        ms9.c(false);
        rr5.Y(this.X, null, null, new j47(this.Y, null, (byte) 4), 3);
    }

    @Override // defpackage.lh6
    public final void a(it9 it9Var) {
        it9Var.getClass();
        this.Z.setValue(it9Var);
    }

    @Override // defpackage.lh6
    public final void d(vf6 vf6Var) {
        vf6Var.getClass();
        fc5 fc5Var = this.h0;
        Log.w("AuvalysVideo", um2.k("video player of ", fc5Var.a, " failed: ", vf6Var.b()), vf6Var);
        b86 b86Var = this.i0;
        if (b86Var.h() >= 2) {
            s38.k0(fc5Var, this.k0, false);
            return;
        }
        this.j0.setValue(null);
        rr5.Y(this.X, null, null, new c07((Object) b86Var, (ek1) null, (byte) 15), 3);
    }
}
