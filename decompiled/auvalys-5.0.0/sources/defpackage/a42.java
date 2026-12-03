package defpackage;

import android.hardware.display.DisplayManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a42 implements DisplayManager.DisplayListener {
    public final /* synthetic */ b42 X;

    public a42(b42 b42Var) {
        this.X = b42Var;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
        b42 b42Var = this.X;
        synchronized (b42Var.d) {
            b42Var.e = null;
            b42Var.g = null;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        b42 b42Var = this.X;
        synchronized (b42Var.d) {
            b42Var.e = null;
            b42Var.g = null;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        b42 b42Var = this.X;
        synchronized (b42Var.d) {
            b42Var.e = null;
            b42Var.g = null;
        }
    }
}
