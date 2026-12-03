package defpackage;

import android.view.PixelCopy;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yv3 implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ dt0 a;

    public yv3(dt0 dt0Var) {
        this.a = dt0Var;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        dt0 dt0Var = this.a;
        if (dt0Var.p() instanceof mw5) {
            dt0Var.u(Boolean.valueOf(i == 0));
        }
    }
}
